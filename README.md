# FRC Team 610 Robot Template

Team 610's command-based robot code base for the 2027 season. This repository is the source of truth for how robot code is written, tested, reviewed, and changed.

## Status

This is a WPILib 2027.1-1.0-beta Java template that uses Commands v3 and OpModes, with Team 610 development standards, tests, formatting, and CI added. Robot-specific mechanisms will be added as the season progresses.

## Prerequisites

- **JDK 25**: prefer the JDK bundled with WPILib 2027. A standalone Temurin 25 also works. Older JDKs cannot build this project.
- **WPILib 2027.1-1.0-beta** and the WPILib VS Code extension
- **Git**
- Network access for the first Gradle dependency download

Check Java:

```bash
java -version
```

If `JAVA_HOME` is not set to a JDK 25 installation, source the project helper:

```bash
source scripts/setup-env.sh
```

The helper keeps `JAVA_HOME` if it is already JDK 25. Otherwise it prefers the JDK bundled with WPILib 2027, then searches common JDK 25 locations.

### Windows

Use `gradlew.bat` instead of `./gradlew`, and set `JAVA_HOME` to the JDK bundled with WPILib, usually `C:\Users\Public\wpilib\2027\jdk\25`. The `scripts/*.sh` helpers require Git Bash or WSL.

## Quickstart

```bash
source scripts/setup-env.sh
./gradlew build
./gradlew test
./gradlew run
```

To run the same gates as CI:

```bash
./scripts/verify.sh
```

## Common commands

| Command | Purpose |
| --- | --- |
| `./gradlew build` | Compile, run tests, and build the robot JAR. |
| `./gradlew test` | Run unit tests only. |
| `./gradlew spotlessApply` | Format Java source. Run this before committing. |
| `./gradlew spotlessCheck` | Verify formatting without changing files. |
| `./gradlew run` | Launch desktop simulation. |
| `./gradlew deploy` | **Human only.** Deploy to a connected robot. |
| `./scripts/verify.sh` | Format check, tests, and build. |

## Project structure

```text
src/main/java/frc/robot/
  Robot.java              Loop order and scheduler wiring
  RobotContainer.java     Mechanism, command, and controller wiring
  Constants.java          Global constants
  mechanisms/             Mechanism code and hardware IO classes
  commands/               Multi-mechanism and autonomous command factories
  opmodes/                Autonomous, teleop, and utility OpModes
  util/                   Small shared utilities
src/test/java/frc/robot/  JUnit 5 tests
docs/                     Standards, architecture, hardware, safety, ADRs
scripts/                  Environment and verification helpers
.github/                  CI, PR template, CODEOWNERS
```

## Development workflow

1. Create a short-lived branch, for example `feat/intake` or `fix/auto-start-pose`.
2. Make one focused change.
3. Add or update tests.
4. Run `./gradlew spotlessApply` and `./gradlew build`.
5. Open a pull request using the template.
6. Get a human review and a green CI run before merging.

`main` is protected. Do not push directly to it.

## Standards and documentation

- [`AGENTS.md`](AGENTS.md): canonical contract for AI coding agents.
- [`docs/standards/team-610-code-and-agent-standards.md`](docs/standards/team-610-code-and-agent-standards.md): normative Team 610 standard.
- [`docs/standards/team-610-code-and-agent-standards-idea-bank.md`](docs/standards/team-610-code-and-agent-standards-idea-bank.md): full candidate catalog and future ideas.
- [`docs/architecture.md`](docs/architecture.md): architecture and layering rules.
- [`docs/controls.md`](docs/controls.md): controller bindings and autonomous selection.
- [`docs/hardware/README.md`](docs/hardware/README.md): CAN, PWM, DIO, analog, pneumatics, PDH, and network registry.
- [`docs/testing.md`](docs/testing.md): test strategy and examples.
- [`docs/safety/checklists.md`](docs/safety/checklists.md): bench, deploy, and match-day checklists.
- [`docs/agent/tool-permissions.md`](docs/agent/tool-permissions.md): agent permissions and human gates.
- [`docs/agent/model-registry.md`](docs/agent/model-registry.md): approved models, roles, and evaluation tasks.
- [`docs/decisions/`](docs/decisions/): architecture decision records.

## Safety

- Every mechanism has a safe state and stops on disable.
- Every motor has a current limit and a documented neutral mode.
- No untested deploy.
- Dangerous tests use the two-person rule and a reachable e-stop.
- Agents do not deploy. Humans deploy with the checklist.

## License

The WPILib template and derived files retain the WPILib BSD license header. A team license for original Team 610 files will be decided by the mentors and programming leadership.

## Questions

Ask the programming lead or a mentor. If a requirement is ambiguous, do not guess; update the relevant doc with the decision.