# Team 610 Robot Architecture

| Field | Value |
| --- | --- |
| Status | Living document |
| Owner | Programming leadership |
| Last reviewed | 2026-11-04 |
| Related | [`standards/team-610-code-and-agent-standards.md`](standards/team-610-code-and-agent-standards.md), [ADR-0002](decisions/0002-adopt-wpilib-2027-commands-v3.md), [ADR-0003](decisions/0003-adopt-io-layer.md) |

## Purpose

This document explains how the robot code is organized, which layer owns which responsibility, and where a new mechanism, command, or OpMode belongs. It is deliberately short. The standard contains the enforceable rules; this document explains the shape of the code.

## Current structure

This repository currently contains a WPILib 2027 (2027.1-1.0-beta) Java template that uses Commands v3 and the OpMode framework:

```text
Robot.java
  Extends OpModeRobot. Runs inputs, the Scheduler, and telemetry every loop.

RobotContainer.java
  Creates mechanisms, sets default commands, and binds controllers.

Constants.java
  Holds robot-wide constants.

mechanisms/ExampleMechanism.java
  Example mechanism. Holds its single-mechanism command factories.

mechanisms/ExampleMechanismIO.java
  Hardware interface and its inputs. IOSim simulates the hardware; IOBlank does nothing.

commands/Autos.java
  Example autonomous command factory.

opmodes/ExampleAuto.java, ExampleTeleop.java, ExampleUtility.java
  One OpMode per robot mode. Selected on the Driver Station.

util/SchedulerTelemetry.java
  Records scheduler events and state to the data log.

Main.java
  Starts the robot. Do not modify unless the robot class changes.
```

The data flow is:

```text
Driver Station
  |  OpMode selection        controllers
  v                               |
OpModes ----------+               v
                  +--->  RobotContainer  --->  Commands  --->  Mechanisms  --->  IO  --->  Hardware
                                  ^                                |
                                  |                                v
                          Robot / Scheduler                 Sensors and logs
```

Each loop runs in this order:

1. The selected OpMode's callbacks (`start()` once on enable, then `periodic()`).
2. `RobotContainer.updateInputs()`, so triggers and commands see this loop's sensor data.
3. `Scheduler.getDefault().run()`: triggers, then default commands, then running commands.
4. `SchedulerTelemetry.update()`.

## Layer responsibilities

| Layer | Owns | Must not do |
| --- | --- | --- |
| `Robot` | Loop order, `Scheduler.run()`, data log startup | Mechanism logic, controller bindings, mode-specific behavior |
| `RobotContainer` | Mechanism construction, choice of IO implementation, default commands, controller bindings | Mechanism control algorithms, autonomous selection |
| OpModes | What one autonomous, teleop, or utility selection does | Hardware access, trigger bindings in the constructor |
| Commands | Intent, sequencing, timeouts, requirements | Direct motor or sensor access |
| Mechanisms | Hardware ownership through an IO object, safe state, control logic, single-mechanism command factories, telemetry | Vendor or HAL calls, global static access, writes to another mechanism's motors |
| Constants | Immutable robot-wide values | Mutable state or behavior |
| IO layer | Hardware reads and writes, simulation | Command logic or driver intent |

## Rules

1. **Keep `Robot` thin.** It should contain the loop order and scheduler wiring, not robot behavior.
2. **Mechanisms own hardware.** Only a mechanism talks to its motors and sensors, and only through its IO object. Keep actuator methods private and expose commands and read-only state.
3. **Commands declare requirements.** `run(...)` and `runRepeatedly(...)` on a mechanism do this automatically. For several mechanisms use `Command.requiring(...)`. Use `Command.noRequirements(...)` only for work that owns no hardware.
4. **One command per mechanism.** A conflicting command of equal or higher priority interrupts the running one. A lower-priority command is discarded.
5. **Set a safe default command explicitly.** Call `setDefaultCommand` in `RobotContainer` with `idle()`, manual drive, or a documented hold. It must not move a mechanism on enable without driver input. Give it a priority below `Command.DEFAULT_PRIORITY`, or it blocks normal commands. In 2027.1-1.0-beta a mechanism with no default set runs nothing at all, although the Javadoc says it idles.
6. **Use constructor injection.** Pass mechanisms into command factories. Do not use static singletons or global access.
7. **Yield in every loop.** A command is one coroutine. Every `while` loop must call `coroutine.yield()` or another waiting method such as `wait`, `waitUntil`, or `await`. A loop that does not yield freezes the whole robot. The WPILib compiler plugin rejects most of these.
8. **No blocking work.** The loop budget is 20 ms for commands, `updateInputs`, and scheduler listeners together. `coroutine.wait` is not blocking; `Thread.sleep` is.
9. **Single-threaded by default.** Do not create threads without approval and a documented reason. Never touch the `Scheduler` from another thread.
10. **Log with unique names.** Log inputs and key outputs once per mechanism. Avoid duplicate NetworkTables keys.
11. **Document hardware.** Every CAN bus and ID, PWM/DIO/analog channel, pneumatics channel, and PDH channel belongs in [`hardware/README.md`](hardware/README.md).
12. **Record major decisions.** Use [`decisions/`](decisions/) for choices such as the logging framework, path planner, or vision system.
13. **Keep `RobotContainer` readable.** Split bindings by controller or mechanism if the constructor gets busy.

## Scopes

Commands v3 ties every command, trigger binding, and default command to the scope that created it, and cleans it up when that scope ends.

| Created in | Lives until | Use it for |
| --- | --- | --- |
| `Robot` or `RobotContainer` constructor | The program ends | Default commands, driver bindings, safety bindings |
| An OpMode | A different OpMode is selected | Starting an autonomous routine |
| A running command | That command ends | Child commands and temporary bindings |

**Do not bind triggers in an OpMode constructor.** The framework builds a new OpMode object after every disable, but the scope only ends when the *selection* changes. Constructor bindings therefore accumulate, and after two disables one trigger schedules its command three times. Schedule from `start()` instead, as `ExampleAuto` does. `RobotTest` covers this.

## Adding a mechanism

1. Create `src/main/java/frc/robot/mechanisms/<name>/<Name>Mechanism.java` that implements `Mechanism`.
2. Put hardware IDs and tunables in `constants/<Name>Constants.java` or a dedicated inner class.
3. Add the hardware rows to `docs/hardware/README.md`.
4. Create the IO classes described in [IO layer](#io-layer). In the real implementation's constructor, configure motors and sensors with safe defaults, current limits, neutral modes, and inversion.
5. Take the IO object in the mechanism's constructor. Implement `updateInputs()` with `m_io.updateInputs(m_inputs)`, and call it from `RobotContainer.updateInputs()`. Mechanisms have no `periodic()`, so nothing calls it for you. Keep it short and do not command actuators there.
6. Implement a private `stop()` and any safe-state method.
7. Add command factories for its behavior.
8. Create the mechanism in `RobotContainer` with the IO implementation for the robot and for simulation, and set its default command.
9. Add tests under `src/test/java/frc/robot/mechanisms/<name>/`.
10. Run `./gradlew spotlessApply` and `./gradlew build`.
11. Update this document and `docs/hardware/README.md`.

If two actuators can move independently, give each its own mechanism.

## IO layer

Each mechanism reaches its hardware through an IO interface. The structure and names follow AdvantageKit, but the AdvantageKit library is not installed. See [ADR-0003](decisions/0003-adopt-io-layer.md).

| Class | Purpose |
| --- | --- |
| `<Name>IO` | Interface with `updateInputs(inputs)` and one `void` method per actuator action |
| `<Name>IO.<Name>IOInputs` | Public fields for everything read from hardware, each with a safe default |
| `<Name>IO<Hardware>` | Real hardware, for example `ElevatorIOTalonFX` |
| `<Name>IOSim` | Simulated hardware |
| `<Name>IOBlank` | Does nothing. For hardware that is not on the robot |

- Only IO implementations may use vendor or HAL classes.
- Read sensors only in `updateInputs`. The mechanism uses the values in `m_inputs`, so a whole loop sees the same data.
- Actuator methods return `void`. If the mechanism needs to know a result, add an input for it.
- Put the unit in the name of every numeric field, for example `positionMeters`.
- Keep decisions in the mechanism. An IO class only reads and writes.

## Adding a command

1. Write a factory method on the mechanism if the command uses only that mechanism. Put multi-mechanism commands in a factory class in `commands/`. Write a class that implements `Command` only when the logic is too long to read as a method.
2. Write the body in the order the robot acts: set up, wait or loop, finish. The command ends when the body returns.
3. Give it a clear name with `.named(...)`. Names are required and appear in the logs.
4. Reset outputs with `.whenExited(this::stop)`. It runs when the command finishes, is interrupted, or is canceled. Code after a wait does not run if the command is canceled.
5. Bound every wait on a sensor with a timeout, for example `coroutine.waitUntil(condition, timeout)`.
6. Add a test for the command sequence or state change.
7. Bind the command in `RobotContainer`, not in the mechanism.

```java
public Command raise() {
  return run(coroutine -> {
        setVoltage(kRaiseVolts);
        coroutine.waitUntil(this::atTop, kRaiseTimeout);
      })
      .whenExited(this::stop)
      .named("Raise");
}
```

### Choosing a composition

| Use | When |
| --- | --- |
| `Command.sequence`, `parallel`, `race` | The routine should own every mechanism from start to finish. This is the default choice for autonomous. |
| `coroutine.await`, `awaitAll`, `awaitAny` inside `Command.requiring(...)` | The routine needs branching or shared state but should still own its mechanisms. |
| The same inside `Command.noRequirements(...)` | Mechanisms should return to their default commands between steps. |

On disable, the scheduler cancels every command that requires a mechanism. A `noRequirements` parent is only canceled if a child that requires a mechanism is running at that moment. If it is between steps, it keeps running while disabled and can carry on moving the robot after the next enable. Do not use it for an autonomous routine without handling that case.

## Adding an OpMode

1. Create a public class in `frc.robot.opmodes` that implements `OpMode`.
2. Annotate it with `@Autonomous`, `@Teleop`, or `@Utility` and a unique `name` of 32 characters or fewer. It is found automatically.
3. Take `Robot` as the only constructor argument if it needs mechanisms.
4. Start its command in `start()`. Do not bind triggers in the constructor; see [Scopes](#scopes).
5. Add it to [`controls.md`](controls.md) and to the expected list in `RobotTest`.

Every mode needs at least one OpMode. The robot does nothing in a mode with no OpMode selected.

## Adding a controller binding

1. Add the controller to `RobotContainer` with a constant port.
2. Document the mapping in [`controls.md`](controls.md).
3. Bind commands with `onTrue`, `whileTrue`, or `toggleOnTrue`, depending on the desired behavior.
4. Avoid binding safety-critical actions to a held button without a timeout or interlock.
5. Label the physical controller.

## Logging

- WPILib DataLog records Driver Station state, joysticks, NetworkTables, and scheduler activity. Files are written to `logs/` in simulation.
- `SchedulerTelemetry` writes `Scheduler/Events` (scheduled, completed, interrupted, canceled, failed) and `Scheduler/State` (what is running each loop). To find out why a command stopped, look for its `Interrupted` event, which names the command that interrupted it.
- The framework for logging mechanism inputs and outputs is not chosen yet. Use AdvantageKit or WPILib Telemetry/Epilogue consistently. Pick one and document it. AdvantageKit had no release for this WPILib version on 2026-12-22.
- Log mechanism inputs and key outputs.
- Use unique, stable key names. Do not rename keys casually; dashboards and logs depend on them.
- Keep log volume reasonable. Do not log high-frequency data you never review.

## Simulation

- Use WPILib simulation classes for mechanisms, for example `DCMotorSim`, `ElevatorSim`, `FlywheelSim`, and `SingleJointedArmSim`.
- Keep simulation code in the `IOSim` classes, not scattered through commands.
- Run `./gradlew run` when behavior, commands, or autonomous code changes. It replaces `simulateJava`, which was removed in 2027.
- Autonomous routines should be exercised in simulation before a full-speed robot test.

## Safety architecture

- Each mechanism defines a safe state: zero output, brake, or a documented hold.
- On disable, the scheduler cancels the commands that require a mechanism and runs their `whenExited` hooks. The hook is what returns the mechanism to its safe state, so every command that moves something needs one. `idle()` does not stop a motor by itself.
- Mechanisms cannot be commanded while disabled unless they override `controllableDuringDisabled()`. If a mechanism must do so, document the reason and the failure mode.
- Current limits, neutral modes, and inversion are configured in one place and logged.
- Mechanisms with travel use soft limits, hard limits, or limit switches.
- Autonomous routines validate the starting pose and path constraints.
- Vision code rejects stale or invalid targets and falls back safely.

## Current limitations

- WPILib 2027.1-1.0-beta is a beta. APIs may change before the final release.
- There is no robot-specific mechanism yet.
- There is no logging framework for mechanism data yet. Choose one before the first competition mechanism is integrated.

## Related documents

- [`standards/team-610-code-and-agent-standards.md`](standards/team-610-code-and-agent-standards.md)
- [`decisions/0002-adopt-wpilib-2027-commands-v3.md`](decisions/0002-adopt-wpilib-2027-commands-v3.md)
- [`decisions/0003-adopt-io-layer.md`](decisions/0003-adopt-io-layer.md)
- [`controls.md`](controls.md)
- [`hardware/README.md`](hardware/README.md)
- [`testing.md`](testing.md)
- [`safety/checklists.md`](safety/checklists.md)
- [`agent/tool-permissions.md`](agent/tool-permissions.md)
