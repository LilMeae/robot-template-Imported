# Team 610 Agent Instructions

This file is the canonical contract for every AI coding agent in this repository, regardless of model or client. Tool-specific files such as `CLAUDE.md`, `.cursor/rules/`, and `.github/copilot-instructions.md` must point here instead of duplicating the rules.

## Project facts

- FRC Team 610, WPILib 2027.1-1.0-beta, Java 25, Gradle 9.4.1, Commands v3 with OpModes.
- Use the JDK 25 bundled with WPILib 2027. `scripts/setup-env.sh` finds it. Older JDKs cannot build this project.
- Imports come from `org.wpilib`. Do not use `edu.wpi.first` or Commands v2 (`org.wpilib.command2`); most online examples still do.
- Main code: `src/main/java/frc/robot/`.
- Tests: `src/test/java/frc/robot/`.
- Build: `./gradlew build`.
- Format: `./gradlew spotlessApply` and `./gradlew spotlessCheck`.

## Read first

1. This file.
2. `docs/standards/team-610-code-and-agent-standards.md`.
3. `docs/architecture.md`.
4. `docs/hardware/README.md` for any hardware or port change.
5. The relevant mechanism, command, constants, and test files.

## Non-negotiable rules

- Do not run `./gradlew deploy` or connect to the robot.
- Do not commit, push, force-push, or rewrite history unless a human explicitly asks.
- Do not modify `build.gradle`, `settings.gradle`, `vendordeps/`, `gradle/`, or `.github/` without human approval.
- Do not add, remove, or upgrade dependencies.
- Do not change CAN IDs, PWM/DIO/analog channels, pneumatics channels, PDH channels, or controller assignments without updating `docs/hardware/README.md` and getting approval.
- Do not disable, delete, weaken, or skip tests, lint, or coverage checks.
- Do not add `@Disabled`, `@SuppressWarnings`, or lint suppressions without a linked issue and human approval.
- Do not add secrets, API keys, student personal data, or robot credentials.
- Do not refactor or reformat unrelated code. One issue per change.
- Do not add new threads or blocking calls. No `Thread.sleep` in robot code.
- If requirements are ambiguous, ask. Do not invent WPILib or vendor APIs.

## Workflow

1. Restate the goal and acceptance criteria.
2. Inspect the relevant files and write a short plan.
3. Make the smallest change that satisfies the goal.
4. Run `./gradlew spotlessApply`.
5. Run `./gradlew build`.
6. Add or update tests for behavior and safety.
7. Report the commands run, their output, the files changed, and any remaining risk.
8. Stop before commit or PR unless a human explicitly asks.

## Verification commands

```bash
source scripts/setup-env.sh
./gradlew spotlessCheck
./gradlew test
./gradlew build
./gradlew run
./scripts/verify.sh
```

`./scripts/verify.sh` runs the same gates as CI: format check, tests, and build. Use `./gradlew run` for desktop simulation when the change affects robot behavior, commands, or autonomous code.

## Style

- 2-space indentation, 100-column limit, google-java-format.
- `m_` member fields, `k` constants, `UpperCamelCase` classes, `lowerCamelCase` methods.
- Use `org.wpilib.units` where practical. If a raw `double` is unavoidable, suffix the name with its unit.
- Write commands as factory methods on the mechanism. `run(...)` declares the requirement. Commands do not touch hardware directly.
- Every loop in a command calls `coroutine.yield()` or another waiting method. A loop that does not yield freezes the robot.
- Do not bind triggers in an OpMode constructor. See the scopes section of `docs/architecture.md`.
- Constants belong in `Constants`; no magic numbers.
- Access hardware only in a mechanism's IO implementation. Mechanisms read sensors only from their cached inputs.
- Log inputs and key outputs with unique names.
- Keep `Robot` thin. Do not put robot logic in `Robot.java`.

## Robot safety

- Every mechanism defines a safe state. Commands that move something restore it with `.whenExited(...)`. No mechanism moves on enable without an explicit command.
- Every motor has a current limit, a documented neutral mode, and verified inversion.
- Mechanisms with travel need soft limits, hard limits, or limit switches as appropriate.
- No untested deploy. Use `docs/safety/checklists.md`.
- Dangerous tests use the two-person rule and a reachable e-stop.
- When in doubt, stop and ask.

## Definition of Done

- `./gradlew build` passes, including `spotlessCheck` and tests.
- New behavior has tests. Bug fixes have regression tests.
- Safety impact is stated, and the safe state is verified.
- No secrets, student data, or robot credentials are included.
- No new dependency, hardware ID, or build change without approval.
- Relevant docs are updated: README, architecture, hardware map, controls, changelog.
- The change is small, has verification evidence, and has a rollback plan.
- A human reviewer has approved.

## Escalation

Ask a human before:

- Changing build, CI, vendor, or branch-protection configuration.
- Changing hardware IDs, ports, controller assignments, or safety behavior.
- Adding a dependency or upgrading WPILib, Gradle, or a vendor library.
- Deleting or weakening a test, or suppressing a warning.
- Deploying, committing, pushing, or merging.
- Working with an API or WPILib version you cannot verify.

If blocked, state what you tried, what failed, and exactly what you need. Do not guess.

## Tool permissions

Tool-level restrictions live in `.opencode/opencode.json` for opencode users. Other clients must apply equivalent restrictions. Humans commit, push, deploy, merge, and change repository settings.