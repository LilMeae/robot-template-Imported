# Team 610 Testing Guide

| Field | Value |
| --- | --- |
| Status | Living document |
| Owner | Programming leadership |
| Last reviewed | 2026-11-04 |
| Related | [`standards/team-610-code-and-agent-standards.md`](standards/team-610-code-and-agent-standards.md) |

## Why test

Tests are the only scalable way to verify code written by many people and many models. They catch logic errors before the robot moves, and they give reviewers evidence that a change behaves as intended.

Tests do not replace bench testing. A green unit test suite is necessary, not sufficient, for a safe robot.

## Test levels

| Level | What it checks | Where it runs |
| --- | --- | --- |
| Unit | Pure logic, math, state transitions, constants | Desktop, every build |
| Mechanism simulation | Motor/sensor behavior through WPILib sim classes | Desktop, every build |
| Command integration | Command sequencing, requirements, interruptions | Desktop, every build |
| Bench | Real hardware, unloaded or on blocks | Robot with a current-limited supply |
| Field | Full robot in the real environment | Practice field or event |

## Commands

```bash
source scripts/setup-env.sh
./gradlew test
./gradlew build
./scripts/verify.sh
```

`./gradlew build` runs the tests. `./scripts/verify.sh` runs the same gates as CI.

## Test structure

```text
src/test/java/frc/robot/
  mechanisms/
    ExampleMechanismTest.java
  util/
    SchedulerTelemetryTest.java
  RobotTest.java            Whole program: OpModes, enable, disable
```

Rules:

- The test package mirrors the production package.
- Test classes end with `Test`.
- Test methods describe the expected behavior, not the method name.
- One behavior per test.
- Tests are independent. Do not depend on execution order.
- Tests must not use real hardware, network, or wall-clock sleeps.

## HAL and simulation lifecycle

A typical mechanism test:

```java
package frc.robot.mechanisms;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.wpilib.command3.Command;
import org.wpilib.command3.Scheduler;
import org.wpilib.hardware.hal.HAL;
import org.wpilib.hardware.hal.RobotMode;
import org.wpilib.simulation.DriverStationSim;

class ExampleMechanismTest {
  private final Scheduler m_scheduler = Scheduler.getDefault();
  private ExampleMechanismIOSim m_io;
  private ExampleMechanism m_mechanism;

  @BeforeEach
  void setUp() {
    assertTrue(HAL.initialize());
    m_io = new ExampleMechanismIOSim();
    m_mechanism = new ExampleMechanism(m_io);
    // Commands that require a mechanism cannot run while the robot is disabled.
    DriverStationSim.setDsAttached(true);
    DriverStationSim.setRobotMode(RobotMode.TELEOPERATED);
    DriverStationSim.setEnabled(true);
    DriverStationSim.notifyNewData();
  }

  @AfterEach
  void tearDown() {
    m_scheduler.cancelAll();
    DriverStationSim.resetData();
    DriverStationSim.notifyNewData();
  }

  @Test
  void exampleMethodCommandFinishesAfterOneRun() {
    Command command = m_mechanism.exampleMethodCommand();

    assertTrue(m_scheduler.schedule(command).successful());
    m_scheduler.run();

    assertFalse(m_scheduler.isScheduledOrRunning(command));
  }
}
```

Guidelines:

- Initialize the HAL in `@BeforeEach`.
- Enable the simulated robot before scheduling a command that requires a mechanism. Otherwise the scheduler refuses it.
- Check the result of `schedule(...)`. A refused command also counts as "not running", which can hide a failure.
- `Scheduler.getDefault()` is shared by every test in the JVM. Ask a mechanism for its running commands instead of asking the scheduler, or use `Scheduler.createIndependentScheduler()`.
- Give the mechanism its `IOSim` class. Change the simulated sensor, call `updateInputs()`, then check the behavior.
- Create simulation objects such as `PWMSim`, `DCMotorSim`, or `DoubleSolenoidSim` for hardware.
- Close resources in `@AfterEach` if the mechanism implements `AutoCloseable`.
- Cancel scheduled commands in `@AfterEach` to keep tests isolated.
- Use a delta for floating-point comparisons.

## What to test

Prioritize:

1. Safety interlocks and safe states.
2. State machine transitions and invalid transitions.
3. Unit conversions and geometry.
4. Command requirements, sequencing, timeouts, and interruption.
5. OpMode selection, disable and re-enable, and starting pose validation.
6. Hardware resource uniqueness.
7. Bug fixes: add a regression test that would have caught the bug.

Do not write tests that only assert a constant equals itself or a getter returns the value just set, unless that behavior is genuinely important.

## Determinism

- No `Thread.sleep`.
- No network calls.
- No dependence on the current wall-clock time.
- No dependence on test execution order.
- No flaky timing assertions. Use simulation time or command scheduler ticks.

If a test is flaky, quarantine it, assign an owner, and fix it within a short window. Do not normalize rerunning until green.

## Coverage

Coverage is a guide, not a target to game. Focus on logic and safety code. There is no global 100% coverage requirement. A small, meaningful suite is better than a large suite of trivial assertions.

## Bench testing

Follow [`safety/checklists.md`](safety/checklists.md). At minimum:

- Robot secured or wheels off the ground.
- Current-limited power supply.
- E-stop reachable.
- Two people present.
- One mechanism at a time.
- Code version and expected behavior recorded.
- Current limits, neutral modes, inversion, and limits verified.
- Result and logs linked in the PR.

## Field testing

- Test autonomous at low speed first.
- Verify the starting pose and field orientation.
- Confirm the robot stops when disabled.
- Confirm the e-stop works.
- Collect logs and review after the run.
- Record the result and any follow-up issue.

## What not to do

- Do not disable a test to make CI pass.
- Do not weaken an assertion without a documented reason.
- Do not test only getters and constants.
- Do not require hardware for a unit test.
- Do not hide a flaky test with a retry loop.
- Do not commit test reports or logs.

## Related documents

- [`standards/team-610-code-and-agent-standards.md`](standards/team-610-code-and-agent-standards.md)
- [`safety/checklists.md`](safety/checklists.md)
- [`architecture.md`](architecture.md)