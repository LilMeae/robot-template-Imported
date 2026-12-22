# ADR-0002: Adopt WPILib 2027, Commands v3, and OpModes

- Status: Proposed
- Date: 2026-12-22
- Owners: Programming leadership

## Context

The 2027 season replaces the roboRIO with Systemcore. WPILib 2027 is required to target it, moves every package from `edu.wpi.first` to `org.wpilib`, and needs Java 25.

WPILib 2027 ships two command libraries that cannot be installed together. Commands v2 keeps the 2026 model of subsystems and `initialize`/`execute`/`isFinished`/`end`. Commands v3 replaces subsystems with mechanisms and writes each command as one coroutine. WPILib 2027 also adds OpModes, which the Driver Station can select directly.

This template has no robot-specific code yet, so changing now is cheap.

## Decision

1. Use WPILib 2027.1-1.0-beta, Java 25, and Gradle 9.4.1.
2. Use Commands v3. Code that owns hardware implements `Mechanism` and lives in `mechanisms/`.
3. Use `OpModeRobot`. Autonomous selection moves from `RobotContainer.getAutonomousCommand()` to OpModes in `opmodes/`.
4. Keep `RobotContainer`. The WPILib template puts mechanisms and bindings in `Robot`, but our rule is that `Robot` stays thin.
5. Record scheduler events and state with WPILib DataLog. This does not choose the framework for mechanism data.
6. Keep the `frc.robot` package and the `m_` and `k` naming rules. New WPILib templates use other names, but renaming adds noise and no benefit.

## Consequences

Positive:

- Command logic reads in the order the robot acts.
- The scheduler cancels mechanism commands on disable and mode commands on a mode change.
- Every command has a name and shows up in the log, including what interrupted it.
- Drivers pick the autonomous routine on the Driver Station, without a dashboard chooser.

Negative:

- The release is a beta. Expect API changes before the final version.
- Members must learn coroutines. A loop that does not yield freezes the robot.
- Most online examples still show Commands v2.
- Commands v3 is Java only.
- Every vendor library needs a 2027 release that supports Commands v3 before we can use it.
- This code cannot run on a roboRIO.

## Alternatives considered

- **Commands v2 on WPILib 2027.** Rejected: the smallest change, but the team would migrate again later with real robot code in place.
- **`TimedRobot` with Commands v3.** Rejected: it is supported, but autonomous selection would need a dashboard chooser, and the WPILib guidance for v3 is `OpModeRobot`.
- **Stay on WPILib 2026.** Rejected: it does not support Systemcore.

## Validation

- `./gradlew build` passes, including `spotlessCheck` and all tests.
- `RobotTest` runs the full program in simulation through autonomous, disable, re-enable, teleop, and utility.
- Before the first competition mechanism: deploy to a Systemcore on the bench with the checklist and confirm the OpModes appear on the Driver Station.
- Revisit when the final 2027 release ships.
