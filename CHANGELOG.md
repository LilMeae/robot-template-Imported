# Changelog

All notable changes to the Team 610 robot code base are recorded here.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project uses semantic versioning for robot releases.

## [Unreleased]

### Added

- Team 610 master code and agent standard.
- Canonical `AGENTS.md` contract and tool-specific pointers.
- opencode permission configuration.
- Spotless formatting with google-java-format.
- GitHub Actions CI workflow.
- JUnit 5 subsystem test.
- README, architecture, hardware registry, testing, and safety documentation.
- Pull request template, CODEOWNERS, and ADR process.
- Controls map.
- Branch protection, squash-only merges, and automatic branch deletion.
- Gradle caching and retries for transient CI distribution failures.
- Example autonomous, teleop, and utility OpModes.
- `SchedulerTelemetry`, which records command events and scheduler state to the data log.
- `RobotTest`, which runs the whole program in simulation, and `SchedulerTelemetryTest`.
- ADR-0002 for WPILib 2027, Commands v3, and OpModes.
- AdvantageKit-style IO layer: `ExampleMechanismIO` with simulated and blank implementations, tests, and ADR-0003. The AdvantageKit library is not installed, because it has no release for this WPILib version.

### Changed

- Migrated to WPILib 2027.1-1.0-beta, Java 25, Gradle 9.4.1, and Systemcore.
- Replaced Commands v2 with Commands v3. `ExampleSubsystem` is now `ExampleMechanism`, and `ExampleCommand` is now the factory method `exampleCommand()`.
- `Robot` extends `OpModeRobot`. Autonomous is selected on the Driver Station.
- Mechanisms have no `periodic()`. `RobotContainer` calls `updateInputs()` before the scheduler runs. Simulated hardware lives in the `IOSim` classes.
- `Autos.exampleAuto` is a Commands v3 sequence that owns its mechanism for the whole routine.
- Ported `ExampleSubsystemTest` to `ExampleMechanismTest` and added interruption and disable tests.
- Desktop simulation runs with `./gradlew run` instead of `./gradlew simulateJava`.
- CI uses the `wpilib/systemcore-cross-ubuntu:2027-24.04` container and makes the helper scripts executable.
- google-java-format is 1.30.0, the oldest version that Spotless supports on Java 25.
- `build.gradle` now enforces formatting and UTF-8 compilation.
- `scripts/setup-env.sh` now prefers the WPILib 2027 bundled JDK, rejects a `JAVA_HOME` that is not JDK 25, and no longer depends on the old Android project JDK.
- Rewrote `docs/architecture.md` for mechanisms, OpModes, scopes, and coroutine commands.
- Team standard is now v0.3. `AGENTS.md`, README, testing, controls, and safety documents match WPILib 2027.
- The hardware registry lists Systemcore and has a CAN bus column.

### Removed

- Commands v2, `RobotContainer.getAutonomousCommand()`, the `simulateJava` task, and roboRIO support.

### Safety

- Commands that require a mechanism are canceled on disable and refused while disabled.
- The example mechanism has an explicit idle default command. In this beta, a mechanism with no default set runs nothing.
- Documented two hazards: trigger bindings in an OpMode constructor accumulate after each disable, and a `Command.noRequirements` routine can keep running through a disable.
- Added safe-state, current-limit, neutral-mode, bench, and deploy requirements.

## [0.1.0] - 2026-11-04

### Added

- Initial WPILib 2026.2.1 command-based template.
- Development standards idea bank and initial adopted standard.
