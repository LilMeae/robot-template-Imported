# Team 610: Robot Code and Agentic Development Standards

## Idea Bank for the Master Standard (v0.1 draft)

| Field | Value |
| --- | --- |
| Status | Reference catalog. The adopted policy is the master standard. |
| Owner | Programming leadership |
| Last updated | 2026-11-05 |
| Scope | FRC Team 610 Java robot code, build and test tooling, Git workflow, and OpenRouter-based agent workflow |
| Intended outcome | One source of truth for how robot code is written, reviewed, tested, and changed during the season |

If you only read one section, read [section 4](#4-recommended-v01-minimum-standard), the minimum standard. [Section 5](#5-full-idea-catalog) is the full menu of candidate practices.

## Contents

- [0. How to use this document](#0-how-to-use-this-document)
- [1. Verified baseline of this repository](#1-verified-baseline-of-this-repository)
- [2. Principles the standard should encode](#2-principles-the-standard-should-encode)
- [3. Conflict taxonomy: what this standard is defending against](#3-conflict-taxonomy-what-this-standard-is-defending-against)
- [4. Recommended v0.1 minimum standard](#4-recommended-v01-minimum-standard)
- [5. Full idea catalog](#5-full-idea-catalog)
- [6. Proposed master document outline](#6-proposed-master-document-outline)
- [7. Rollout plan](#7-rollout-plan)
- [8. Decisions the team needs to make](#8-decisions-the-team-needs-to-make)
- [9. Anti-patterns to avoid](#9-anti-patterns-to-avoid)
- [10. Copy-paste starters](#10-copy-paste-starters)
- [11. Sources](#11-sources)
- [12. One-line summary](#12-one-line-summary)

---

## 0. How to use this document

This is the **full candidate catalog and backlog**. The adopted, normative policy is [`team-610-code-and-agent-standards.md`](team-610-code-and-agent-standards.md). This document captures every practice worth considering, including future work that is not yet adopted.

Each idea has:

- **ID**: stable reference such as `T4` or `M12`.
- **Rule or expectation**: what the team would actually do.
- **Enforcement**: how it is enforced.
- **Priority**: when it should be adopted.

### Priority key

| Priority | Meaning |
| --- | --- |
| **P0** | Adopt before the first competition robot change is merged. Safety, reproducibility, or conflict prevention. |
| **P1** | Adopt during build season. High value, but not blocking. |
| **P2** | Offseason or later. Useful, but lower urgency. |

### Enforcement key

| Enforcement | Meaning | Use when |
| --- | --- | --- |
| **Auto** | A tool, test, or GitHub rule blocks the change. CI, formatter, branch protection, CODEOWNERS. | The rule is objective. This is the preferred option. |
| **Review** | A human checklist or required reviewer catches it. | Judgment is required. |
| **Convention** | Documented expectation only. | Last resort. Use sparingly. |

### Promotion rule

To promote an idea from this bank into the master standard:

1. Pick the ID and assign an owner.
2. Write the rule in one or two sentences.
3. Define the enforcement mechanism. If it cannot be automatic, define the checklist.
4. Add the automated check or template first.
5. Announce it, then apply it to new changes. Do not retroactively block the whole team on day one.
6. Set a review date. Remove or revise rules that do not survive contact with the season.

The master document should stay short and normative. Put procedures, tutorials, and long explanations in linked docs.

---

## 1. Verified baseline of this repository

The following was verified by inspecting the workspace on 2026-11-04.

| Item | Current state | Evidence |
| --- | --- | --- |
| WPILib | 2026.2.1 | `build.gradle` |
| Language | Java 17 source and target | `build.gradle` |
| Gradle | 8.11 via wrapper | `gradle/wrapper/gradle-wrapper.properties` |
| Test framework | JUnit 5.10.1 configured, JUnit Platform enabled | `build.gradle` |
| Team and year | Team 610, project year 2026 | `.wpilib/wpilib_preferences.json` |
| Robot code | Stock command-based template: `Robot`, `RobotContainer`, `Constants`, `ExampleSubsystem`, `ExampleCommand`, `Autos` | `src/main/java/frc/robot/` |
| Vendor libraries | Only `WPILibNewCommands.json` | `vendordeps/` |
| Test source set | Absent | No `src/test/` directory |
| CI | Absent | No `.github/workflows/` |
| Formatting and linting | Absent | No Spotless, PMD, or Checkstyle configuration in `build.gradle` |
| Agent instructions | Absent | No `AGENTS.md`, `CLAUDE.md`, or equivalent |
| Documentation | Absent | No `README.md` or `docs/` content before this file |
| Git repository | Not initialized | `git status` reports "not a git repository" |
| Local JDK | Not on `PATH` in this shell | `java: command not found`; `./gradlew --version` fails until `JAVA_HOME` is set |

### Gap map

| Area | Current | Gap | Suggested first action |
| --- | --- | --- | --- |
| Toolchain | Version pinned in build files, but no local JDK | Cannot build or test in this shell | Install JDK 17, set `JAVA_HOME`, document it in the README |
| Git | No repository | No review, history, or rollback | Initialize Git, add `.gitattributes`, protect `main` |
| Tests | Framework present, no tests | No verification of logic or safety | Add `src/test/java`, one real subsystem test, then require tests for new logic |
| CI | None | No neutral gate for multi-model work | Add the WPILib container workflow from the official docs |
| Formatting | None | Style drift and noisy diffs | Add Spotless with google-java-format, then `spotlessCheck` in CI |
| Agent rules | None | Every model invents its own process | Add `AGENTS.md` and tool permission restrictions |
| Docs | None | Decisions live in chat and memory | Add README, architecture, hardware map, and this standard |
| Safety | Template only | No explicit safe-state or deploy rules | Add safety checklist and current-limit rules before the first mechanism |

### Implementation status after initial setup (2026-11-04)

| Gap | Status | Evidence |
| --- | --- | --- |
| Toolchain | Done | WPILib 2026 JDK at `~/wpilib/2026/jdk`; `scripts/setup-env.sh`; README quickstart. |
| Git | Done | Repository initialized and pushed to `Team610/robot-template`; `.gitattributes` added. |
| Branch protection | Done | Required PR review, required `build` check, linear history, conversation resolution; force pushes and deletions disabled. |
| Tests | Done | `src/test/java/frc/robot/subsystems/ExampleSubsystemTest.java`; `./gradlew test`. |
| CI | Done | `.github/workflows/ci.yml` runs format, build, and tests in the WPILib container. |
| Formatting | Done | Spotless 8.11.0 with google-java-format 1.28.0 in `build.gradle`. |
| Agent rules | Done | `AGENTS.md`, `CLAUDE.md`, Cursor and Copilot pointers, `.opencode/opencode.json`, and `docs/agent/tool-permissions.md`. |
| Docs | Done | README, architecture, hardware registry, testing guide, safety checklists, ADR, changelog. |
| Safety | Done | `docs/safety/checklists.md` with bench, deploy, match-day, and incident checklists. |
| Hardware uniqueness test | Pending | Add when the first real hardware IDs are allocated. |

### Status after the 2027 migration (2026-12-22)

The tables above are the dated 2026 baseline and are kept as history. See [ADR-0002](../decisions/0002-adopt-wpilib-2027-commands-v3.md).

| Item | Now |
| --- | --- |
| Toolchain | WPILib 2027.1-1.0-beta, Java 25, Gradle 9.4.1 |
| Vendor libraries | Only `CommandsV3.json` |
| Robot code | `ExampleMechanism` with an IO layer, `Autos`, three example OpModes, `SchedulerTelemetry` |
| Tests | `ExampleMechanismTest`, `SchedulerTelemetryTest`, `RobotTest` |
| Formatting | Spotless 8.11.0 with google-java-format 1.30.0 |

---

## 2. Principles the standard should encode

1. **Safety is the first acceptance criterion.** A change that makes the robot faster but less safe is not an improvement.
2. **The repository is the source of truth.** Chat, prompts, and model memory are not. If a rule matters, it lives in the repo.
3. **Automate what is objective.** Formatting, compilation, tests, resource uniqueness, and branch rules should not depend on reviewer attention.
4. **Model-agnostic by construction.** Any approved model should be able to contribute without changing the procedure. The repo contract is the interface; the model is an implementation detail.
5. **Small, reversible changes.** Small PRs are easier to review, test, and revert. They also reduce merge conflicts.
6. **Make the safe path the easy path.** Provide templates, scripts, and checklists so the correct action is the default.
7. **Pin versions.** WPILib, Gradle, vendor libraries, formatters, and model slugs should not drift silently.
8. **Test behavior and safety interlocks, not just getters.** A test suite that only checks constant values creates false confidence.
9. **Document decisions and hardware.** Future members and future models need the "why" and the wiring map, not just the code.
10. **Review the standard every season.** A stale standard is worse than no standard because people stop trusting it.

---

## 3. Conflict taxonomy: what this standard is defending against

The word "conflict" in a multi-person, multi-model FRC team covers more than Git merge conflicts. The standard should address all of these:

| Conflict type | Example | Primary defenses |
| --- | --- | --- |
| **File conflict** | Two people edit `Constants.java` or `RobotContainer.java` in parallel | Small PRs, per-mechanism files, CODEOWNERS, shared-file protocol |
| **Resource conflict** | Two mechanisms claim CAN ID 5, or two dashboard writers use the same NetworkTables key | Hardware registry, constants ownership, uniqueness tests, namespaced keys |
| **Runtime conflict** | Two commands require the same mechanism and fight over a motor; two threads write the same state | Command requirements, default command rules, single-threaded default, architecture review |
| **Dependency conflict** | Two vendor libraries bring different versions of the same transitive dependency; a WPILib upgrade breaks a vendor library | Pinned vendordeps, compatibility matrix, one dependency owner, full build after updates |
| **Process conflict** | Long-lived branches, direct pushes to `main`, unclear ownership, review by nobody | Protected branches, required checks, PR template, CODEOWNERS, Definition of Done |
| **Agent conflict** | Each model follows a different prompt, edits tests to pass, or invents APIs | `AGENTS.md`, tool permissions, CI as arbiter, cross-model review, provenance in PRs |
| **Knowledge conflict** | Two docs or two people describe different CAN maps or control bindings | One hardware map, one controls doc, docs reviewed with code, ADRs |

---

## 4. Recommended v0.1 minimum standard

If the team adopts only one page this season, adopt this. These items are deliberately small and enforceable.

| # | Practice | Minimum rule | Enforce |
| --- | --- | --- | --- |
| 1 | Git and protected `main` | Initialize Git. No direct pushes to `main`. All changes go through a PR. | Auto |
| 2 | PR CI gate | Every PR runs format check, build, and tests. A red PR cannot merge. | Auto |
| 3 | Formatter | Spotless with google-java-format. No manual style debates. `spotlessCheck` runs in CI. | Auto |
| 4 | Build and test gate | `./gradlew build` must pass. Add tests for new logic and every bug fix. | Auto |
| 5 | Test location and rules | Tests live in `src/test/java`, use JUnit 5, and must not require hardware or network. | Review |
| 6 | `AGENTS.md` | One canonical, tool-agnostic agent contract at the repo root. Other tool files point to it. | Review |
| 7 | Agent forbidden actions | Agents may not deploy, force-push, commit secrets, change tests to pass, or modify build, CI, or vendor files without a human. | Auto + Review |
| 8 | Definition of Done and PR template | Every PR states what changed, safety impact, tests run, evidence, and rollback. | Review |
| 9 | CODEOWNERS and shared-file protocol | Mechanism leads review their mechanism. Build, CI, vendor, and shared constant changes require the build owner. | Auto |
| 10 | Naming, constants, and units | WPILib style, `m_` fields, `k` constants, units library or unit-suffixed names. No magic numbers. | Review |
| 11 | Hardware registry and uniqueness test | One CAN, PWM, DIO, analog, pneumatics, and PDH map. A test catches duplicate resource IDs. | Auto |
| 12 | Robot safety rules | Current limits on all motors, defined neutral mode, safe disabled state, and no motion on enable. | Review |
| 13 | Dependency pinning | Vendor libraries come only from vendordeps, with pinned versions. No dynamic versions or copied JARs. | Review |
| 14 | Logging standard | Every mechanism logs its inputs and key outputs with unique key names. | Review |
| 15 | Release and backup | Tag known-good code before each event. Keep a known-good JAR and a rollback path. | Review |

### Why these first

- Items 1 through 5 create the neutral verification layer. Without them, every other rule depends on reviewer memory.
- Items 6 through 9 make the agent workflow safe and consistent across models.
- Items 10 through 12 prevent the most common robot-damaging mistakes.
- Items 13 through 15 make the season recoverable when something goes wrong.

### Top 10 highest-leverage additions beyond tests and formatting

If the team already accepts unit tests and a formatter, these are the next practices most likely to prevent real problems:

1. **Protected `main` plus a required CI check.** The process must not depend on someone remembering to run the tests.
2. **A hardware registry with a uniqueness test.** Duplicate CAN IDs and ports are a classic competition-day failure.
3. **CODEOWNERS plus a shared-file protocol.** This is the cheapest way to reduce merge conflicts in `Constants`, `RobotContainer`, and build files.
4. **A canonical `AGENTS.md` with tool permissions.** Model behavior changes; the repository contract does not.
5. **A safe-state and current-limit rule for every mechanism.** This is the highest-value robot-protection practice after tests.
6. **A Definition of Done and PR template.** It turns informal expectations into a repeatable review.
7. **Release tags and a known-good JAR.** A rollback path converts a crisis into a five-minute operation.
8. **A logging standard with unique keys.** Without logs, post-match debugging is guesswork.
9. **Cross-model review and model provenance.** This catches model-specific blind spots and makes agent work auditable.
10. **Architecture Decision Records.** They stop the team from re-litigating the same design every few weeks.

---

## 5. Full idea catalog

### 5.1 Environment and reproducibility

**Why this matters:** If the toolchain is not pinned, code can compile on one laptop and fail on another. This is the root of "works for me" conflicts and wasted competition time.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| E1 | Pin the toolchain | Use Java 25, Gradle 9.4.1, and WPILib 2027.1-1.0-beta as the baseline. Record exact versions in the README. Prefer a Gradle Java toolchain over relying on the machine default. | Review | P0 |
| E2 | Wrapper is the only Gradle | Commit `gradlew`, `gradlew.bat`, and the wrapper JAR. Do not use a system Gradle. Do not upgrade the wrapper without the build owner and a full build. | Review | P0 |
| E3 | One-command developer loop | `./gradlew build`, `./gradlew test`, and `./gradlew run` must work from a clean checkout after JDK installation. Document them. | Review | P0 |
| E4 | JDK install and `JAVA_HOME` | Onboarding verifies `java -version` and `JAVA_HOME`. CI uses the WPILib container instead of a host JDK. | Review | P0 |
| E5 | Editor parity | Commit `.editorconfig` and project-level `.vscode/settings.json`. Do not commit personal settings. Recommend the WPILib extension pack. | Auto + Review | P1 |
| E6 | CI and dev parity | CI uses `wpilib/systemcore-cross-ubuntu:2027-24.04`, the WPILib 2027 image. Optional devcontainer uses the same image. | Review | P1 |
| E7 | No machine-specific configuration | No absolute paths, local vendor JARs, or secrets in the repo. Use environment variables for credentials. | Review | P0 |
| E8 | Pin dependencies | Vendordeps use exact versions. No `+`, `latest.release`, or dynamic version ranges. | Review | P0 |
| E9 | Offline and cache behavior | Document that the first build needs network access. Use the Gradle cache in CI. Do not make the build depend on a personal Maven cache. | Convention | P2 |
| E10 | Binary and log policy | Do not commit build outputs, logs, or large CAD files. Use `.gitattributes` for line endings and binary handling. Use LFS only if the team agrees. | Auto + Review | P1 |

### 5.2 Repository structure and ownership

**Why this matters:** Most merge conflicts are ownership conflicts. Clear boundaries and reviewers reduce both the frequency and the cost of conflicts.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| R1 | Standard layout | Use `src/main/java/frc/robot/{mechanisms,commands,constants,util,io}`, `src/test/java/frc/robot/...`, `docs/`, and `.github/`. | Review | P0 |
| R2 | Package by mechanism | Put each mechanism and its IO implementations together, for example `mechanisms/intake/Intake.java`, `IntakeIO.java`, `IntakeIOReal.java`, `IntakeIOSim.java`. | Review | P1 |
| R3 | Split constants | Keep the root `Constants` thin. Put mechanism constants in per-mechanism files or inner classes. This reduces merge conflicts and makes ownership clear. | Review | P1 |
| R4 | CODEOWNERS | Assign mechanism leads, a build owner, a CI owner, and a docs owner. Require their review for their paths. | Auto | P0 |
| R5 | Shared-file protocol | Changes to `build.gradle`, `settings.gradle`, `vendordeps/`, `gradle/`, `.github/`, and shared constants require the build owner and a second reviewer. | Auto + Review | P0 |
| R6 | One mechanism per PR | Prefer one mechanism or one cohesive change per PR. If shared files must change, coordinate in the issue first. | Review | P1 |
| R7 | No generated files | `.gitignore` covers `build/`, `bin/`, `.gradle/`, and local caches. Do not commit generated sources or test reports. | Auto | P0 |
| R8 | README and docs index | The README explains purpose, quickstart, commands, structure, and links to deeper docs. | Review | P1 |
| R9 | Hardware registry | Keep one source of truth for CAN IDs, PWM, DIO, analog, pneumatics, PDH channels, and network addresses in `docs/hardware/`. | Review | P0 |
| R10 | Device ownership | One mechanism owns each motor and sensor. No other mechanism writes to it directly. Cross-mechanism behavior is coordinated by commands. | Review | P0 |

### 5.3 Code style and conventions

**Why this matters:** Formatting debates waste review time and create noisy diffs that hide real changes. Automating style lets reviewers focus on behavior and safety.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| S1 | Formatter is law | Spotless with google-java-format: 2-space indentation, 100-column limit, no tabs. Run `spotlessApply` before commit and `spotlessCheck` in CI. | Auto | P0 |
| S2 | EditorConfig | UTF-8, LF line endings, final newline, trim trailing whitespace. | Auto | P1 |
| S3 | Naming | Classes in `UpperCamelCase`; methods and locals in `lowerCamelCase`; member fields prefixed `m_`; constants prefixed `k`; packages lowercase. Follow the WPILib Java style guide. | Review | P0 |
| S4 | Imports | No wildcard imports. No unused imports. Static imports for constants and JUnit assertions. Keep import groups ordered. | Auto | P0 |
| S5 | One top-level class per file | The file name matches the public class. No multiple public classes in one file. | Review | P0 |
| S6 | License headers | Keep the existing WPILib BSD header on template-derived files. Decide on a team license once and apply it consistently. Never strip headers. | Review | P1 |
| S7 | Constants | `public static final`, immutable, `k` prefix, grouped by mechanism. No mutable static state. | Review | P0 |
| S8 | Units | Use `org.wpilib.units` types where practical. If a raw `double` is unavoidable, suffix the name with the unit and document it in Javadoc. Do not mix unit systems in one calculation. | Review | P0 |
| S9 | Javadoc and comments | Public classes and methods have Javadoc with units, parameters, and return values. Comments explain why, not what. | Review | P1 |
| S10 | Immutability and injection | Prefer `final` fields and constructor injection. No static singleton mechanisms. | Review | P1 |
| S11 | Exceptions | Do not catch and ignore. Log, fail safe, and report to the Driver Station. Do not throw from periodic methods. | Review | P0 |
| S12 | Null safety | Avoid returning `null`. Use `Optional`, empty collections, or a documented sentinel. Initialize fields in the constructor. | Review | P1 |
| S13 | Geometry | Use WPILib `Pose2d`, `Rotation2d`, `Translation2d`, and kinematics classes. Document the coordinate system once. Avoid raw trigonometry in command code. | Review | P1 |
| S14 | State machines | Use an `enum` and an exhaustive `switch` for mechanism states. Avoid boolean soup and nested flag combinations. | Review | P2 |
| S15 | No magic numbers | All tunables live in constants. Dashboard-only values have a code default and a documented key. | Review | P0 |
| S16 | No console printing | No `System.out.println` or `printStackTrace` in robot code. Use `DriverStation.reportError`, `reportWarning`, or the logging framework. | Auto | P1 |
| S17 | No blocking calls | No `Thread.sleep`, blocking network calls, or file I/O in periodic code or command bodies. Every command loop yields. Use timers, commands, or `Notifier`. | Auto + Review | P0 |
| S18 | Line length and whitespace | 100 columns, 2 spaces, no tabs. Let the formatter decide; do not hand-format around it. | Auto | P0 |
| S19 | Focused diffs | Do not reformat or refactor unrelated files in the same PR. If the formatter changes a file, keep it in a separate mechanical commit. | Review | P1 |
| S20 | Comment hygiene | Use `TODO(owner, issue)` for follow-ups. Delete commented-out code. Do not leave stale comments that contradict the code. | Review | P2 |

### 5.4 Architecture and runtime conflict prevention

**Why this matters:** Conflicts also happen at runtime. Two commands can fight over a mechanism, two mechanisms can write the same motor, and two threads can touch the same state. Architecture rules prevent these before they reach the robot.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| A1 | Command-based idiom | Keep `Robot` thin. Do wiring and bindings in `RobotContainer`. Express robot behavior as commands, not imperative code in periodic methods. | Review | P0 |
| A2 | Mechanisms own hardware | Only a mechanism talks to its motors and sensors. Commands express intent and call mechanism methods. | Review | P0 |
| A3 | Dependency injection | Pass mechanisms into commands and utilities. No global static access to mechanisms. | Review | P0 |
| A4 | Command requirements | Every command declares requirements through `run(...)` or `Command.requiring(...)`. One command per mechanism at a time. Use `parallel` only for independent mechanisms. | Review | P0 |
| A5 | Default commands | Default commands should be safe idle or manual control. No default command should cause unexpected motion when enabled. | Review | P0 |
| A6 | IO layer | Separate hardware interaction into an IO interface with real, simulation, and replay implementations. Use `@AutoLog` inputs where AdvantageKit is used. Vendor types stay inside the IO layer. | Review | P1 |
| A7 | Logging standard | Every mechanism logs inputs and key outputs with unique key names. Log command starts, ends, and interruptions. Use AdvantageKit or WPILib DataLog/Epilogue consistently. | Review | P1 |
| A8 | Loop budget | Keep work within the 20 ms loop. No blocking, no large allocations, and no expensive math in periodic code. Watch for loop overrun warnings. | Review | P0 |
| A9 | Threading | The default is single-threaded. Do not create threads without approval. Use `Notifier` or the command scheduler for periodic work. | Review | P0 |
| A10 | Resource uniqueness | A test asserts that CAN IDs, PWM channels, DIO channels, analog channels, and PDH channels are unique. | Auto | P1 |
| A11 | NetworkTables namespaces | Use namespaced, unique keys. Do not have two writers for the same key. Keep dashboard layout files in the repo. | Review | P1 |
| A12 | Composition over inheritance | Prefer command factories and composition. Do not build deep command class hierarchies. | Review | P2 |
| A13 | Feature-flag discipline | Long-lived experimental code does not live on `main`. If a flag is used, it has an owner and a removal date. | Review | P2 |
| A14 | Architecture Decision Records | Record major choices, such as the IO layer, logging framework, or path planner, in `docs/decisions/`. | Review | P1 |
| A15 | Small `RobotContainer` | Split bindings by controller or mechanism. `RobotContainer` should read like a wiring diagram, not a control algorithm. | Review | P2 |
| A16 | No cross-mechanism writes | A mechanism must not command another mechanism's motor directly. Coordinate through commands or a dedicated coordinator. | Review | P0 |
| A17 | Safe construction | Mechanism constructors configure safe defaults and stop outputs. Provide `stop()` and `close()` methods where appropriate. | Review | P0 |

### 5.5 Testing and verification

**Why this matters:** Tests are the only scalable way to verify a multi-person, multi-model team's output. They also protect the robot from code that compiles but behaves dangerously.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| T1 | Test pyramid | Use pure logic unit tests, mechanism simulation tests, command integration tests, bench tests, and field tests. Do not rely on one layer. | Review | P0 |
| T2 | Location and naming | Tests live in `src/test/java`, mirror the production package, and end with `Test`. | Review | P0 |
| T3 | HAL lifecycle | Each test initializes the HAL, creates simulation objects, and closes resources in `@AfterEach`. Use `PWMMotorControllerSim`, `DCMotorSim`, and similar simulation classes. | Auto + Review | P0 |
| T4 | Behavior tests | Test one behavior per test. Use descriptive names that state the expected behavior, not the method name. | Review | P1 |
| T5 | Determinism | No `Thread.sleep`, network, hardware, or wall-clock dependence. Use delta assertions for floating point. Fake time where possible. | Review | P0 |
| T6 | Required coverage areas | Safety interlocks, state transitions, unit conversions, command sequencing, autonomous selection, and resource uniqueness must have tests. | Review | P0 |
| T7 | Coverage philosophy | Focus coverage on logic and safety code. Set a modest target for utility and mechanism logic; do not mandate 100% global coverage. | Convention | P1 |
| T8 | No test tampering | Do not disable, delete, or weaken tests to make CI pass. A disabled test needs an issue, an owner, and an expiry date. | Auto + Review | P0 |
| T9 | Minimal test hooks | Use `@VisibleForTesting` sparingly. Do not add test-only branches to production code if a seam can be introduced instead. | Review | P1 |
| T10 | Simulation smoke test | `./gradlew run` starts the robot, and the selected autonomous runs without exceptions. Add a headless smoke test in CI if practical. | Auto | P1 |
| T11 | Bench checklist | Before a mechanism runs on the robot: current-limited supply, wheels off the ground or mechanism unloaded, e-stop reachable, two people present, one mechanism at a time. | Review | P0 |
| T12 | Utility mode commands | Provide a safe utility-mode command or routine for each mechanism, with documented expected behavior. | Review | P1 |
| T13 | Hardware-in-loop evidence | Record the result of each bench or robot test and link it in the PR. "Tested on robot" is not enough; state what was tested and what was observed. | Review | P1 |
| T14 | Regression tests | Every bug fix gets a test that would have caught the bug. If a test is impossible, document why. | Review | P1 |
| T15 | Flaky test policy | Quarantine flaky tests, assign an owner, and fix them within a short window. Do not normalize rerunning until green. | Review | P1 |
| T16 | Test reports | CI uploads the JUnit HTML report as an artifact. The PR links to it or pastes the summary. | Auto | P1 |
| T17 | Performance checks | Before competition, check loop overrun counts, garbage collection behavior, and log file size. | Review | P2 |
| T18 | Test data | Put fixtures in `src/test/resources`. No secrets, student data, or robot credentials in test data. | Review | P2 |

### 5.6 Robot safety

**Why this matters:** The robot can hurt people and damage itself. Safety rules are non-negotiable, and they must be checked before deploy, not discovered during a match.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| H1 | Safe state | Every mechanism defines a safe state: zero output, brake, or a documented hold. Commands restore it with `.whenExited(...)`, which also runs on disable. No mechanism moves on enable without an explicit command. | Review | P0 |
| H2 | Current limits | Every motor controller has a current limit set in code. The limit is consistent with breaker and wire sizing. Document the value. | Review | P0 |
| H3 | Neutral mode | Brake or coast is chosen per mechanism and documented. The choice is tested on the bench. | Review | P0 |
| H4 | Inversion and sensor direction | Motor inversion and sensor direction are configured in one place and verified on the bench. Do not flip signs in multiple layers. | Review | P0 |
| H5 | Limits and homing | Mechanisms with travel use soft limits, hard limits, or limit switches as appropriate. The homing sequence and failure behavior are documented. | Review | P0 |
| H6 | Motor configuration checklist | Voltage compensation, ramp rate, follower mode, encoder configuration, and PID constants are applied in the constructor and logged. | Review | P0 |
| H7 | Brownout mitigation | Avoid simultaneous high-current actions. Use current limits and, where appropriate, voltage monitoring and staged autonomous actions. | Review | P1 |
| H8 | Pneumatics | Pressure switch, compressor control, and disable behavior are documented and tested. | Review | P1 |
| H9 | Vision safety | Reject stale or invalid targets. Compensate for latency. Fall back to odometry or a safe stop. Log target age and validity. | Review | P1 |
| H10 | Autonomous safety | Validate the starting pose, path constraints, and maximum speed. Test in simulation and on blocks before a full-speed run. | Review | P0 |
| H11 | E-stop and two-person rule | Dangerous tests require a second person at the e-stop. No one stands in the mechanism's path. | Review | P0 |
| H12 | No untested deploy | A deploy checklist exists and is completed. A deploy without a test is an experiment, not a release. | Review | P0 |
| H13 | Watchdog and overruns | Report loop overruns and watchdog issues. Do not silence them with a global suppression. | Review | P1 |
| H14 | Mechanism FMEA | Before integration, review failure modes: sensor loss, motor stall, limit failure, loose set screw, air leak. Define the safe response. | Review | P1 |
| H15 | Controls documentation | Controller mapping, button functions, and default commands are documented and the controller is labeled. | Review | P1 |
| H16 | Code freeze and safety review | Freeze non-safety changes before competition. A mentor or safety lead reviews the final code and checklist. | Review | P1 |
| H17 | Battery and current budget | Estimate the current draw of autonomous and teleop routines. Log battery voltage during practice. | Review | P2 |

### 5.7 Git, review, and release

**Why this matters:** Small, reviewed, reversible changes are the cheapest way to prevent integration conflicts. Release discipline is what makes a bad change recoverable.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| G1 | Initialize Git and protect `main` | No direct pushes. All changes go through a PR. Enable branch protection. | Auto | P0 |
| G2 | Branch naming | Use short-lived branches such as `feat/intake`, `fix/shooter-rpm`, `test/drive-odometry`, `docs/onboarding`, or `chore/ci`. | Review | P0 |
| G3 | Conventional Commits | Use `type(scope): summary` with an imperative summary. Common types: `feat`, `fix`, `test`, `docs`, `refactor`, `chore`. | Review | P1 |
| G4 | Small PRs | Target fewer than 400 changed lines, excluding generated files. Split a large change into reviewable pieces. | Review | P1 |
| G5 | PR template | Every PR states the summary, safety impact, test plan, verification evidence, agent provenance, and rollback plan. | Auto + Review | P0 |
| G6 | Review requirement | At least one approval for normal changes. Two approvals for safety-critical code and shared build files. Use a review checklist. | Review | P0 |
| G7 | CODEOWNERS | Required reviewers are assigned automatically by path. | Auto | P0 |
| G8 | Merge strategy | Squash merge to `main`. Delete the branch. Do not force-push shared branches. | Auto | P0 |
| G9 | Required checks and stale approvals | Require CI, format, and test checks. Dismiss approvals when new commits are pushed. Require conversation resolution. | Auto | P0 |
| G10 | Releases | Tag known-good code with a clear version, maintain a changelog, and keep the JAR. Tag before each event. | Review | P0 |
| G11 | Hotfix process | Branch from the known-good tag, make the smallest fix, review it, test it, tag it, and backport to `main`. | Review | P1 |
| G12 | Code freeze | Define a freeze window before competition. Only safety, autonomous, and critical fixes are allowed, with approval. | Review | P1 |
| G13 | Issues and labels | Use issue templates with acceptance criteria. Label by mechanism, safety impact, and agent involvement. | Review | P1 |
| G14 | Work-in-progress limits | Limit parallel work per person and per mechanism. Too much WIP creates merge conflicts. | Convention | P2 |
| G15 | Backups | Keep the GitHub repository, a local clone, and a USB copy of the known-good JAR. Test a restore once. | Review | P1 |
| G16 | Secret scanning | Enable secret scanning and push protection if the host supports it. Never commit keys or tokens. | Auto | P0 |
| G17 | `.gitattributes` | Normalize line endings and mark binary files. This prevents noisy diffs across Windows and Linux. | Auto | P1 |
| G18 | No generated artifacts | Do not commit `build/`, `bin/`, `.gradle/`, logs, or test reports. | Auto | P0 |

### 5.8 Agentic workflow with OpenRouter

**Why this matters:** Models are interchangeable. The repository contract is not. The procedure must be enforced by tool permissions, CI, and review, not by hoping every model follows a prompt.

#### The core agent contract

Every agent, regardless of model or client, should follow the same contract:

1. **Read before writing.** Read `AGENTS.md`, the relevant standard, the architecture doc, and the files being changed.
2. **Restate the task and acceptance criteria.** If the request is ambiguous, ask instead of inventing.
3. **Plan first for non-trivial work.** List the files to change, the tests to add, and the risks.
4. **Change the smallest amount necessary.** No unrelated refactors, reformatting, or dependency updates.
5. **Verify with commands.** Run the formatter, build, and tests. Paste the actual output.
6. **Report honestly.** State what was not run, what failed, and what remains uncertain.
7. **Stop before irreversible actions.** No commit, push, deploy, or history rewrite unless a human explicitly asks.

#### Catalog

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| M1 | Canonical `AGENTS.md` | One tool-agnostic file at the repo root. `CLAUDE.md`, `.cursor/rules`, and Copilot instructions are thin pointers, not copies. | Review | P0 |
| M2 | Agent contract | The read order, allowed actions, forbidden actions, verification commands, and escalation path are explicit. | Review | P0 |
| M3 | Human-only actions | Deploy, force-push, history rewrite, secret access, branch protection changes, CI changes, vendor updates, and build-file changes require a human. | Auto + Review | P0 |
| M4 | Plan before edit | Non-trivial changes require a short plan and acceptance criteria before code is written. | Review | P1 |
| M5 | Scope lock | One issue per change. No drive-by refactors or unrelated cleanup. | Review | P0 |
| M6 | Evidence over claims | The agent runs the verification commands and pastes the output. "Should work" is not evidence. | Review | P0 |
| M7 | No test or lint tampering | Do not disable tests, weaken assertions, lower coverage, add suppressions, or edit CI to pass. | Auto + Review | P0 |
| M8 | No new dependencies | New libraries require an ADR, a build owner, and a license check. | Review | P0 |
| M9 | No hardware ID changes | Changing CAN IDs, ports, or controller assignments requires a hardware map update and a reviewer. | Review | P0 |
| M10 | Cross-model review | The implementer and reviewer should be different model families when practical. | Review | P1 |
| M11 | Model registry | Maintain a list of approved models, pinned slugs, roles, context limits, cost, data policy, and known issues. | Review | P1 |
| M12 | Prompt library | Store versioned prompt templates for implement, test, review, debug, and docs tasks. | Review | P1 |
| M13 | PR provenance | Record the model, prompt version, tools used, session identifier, and known limitations in the PR. | Review | P1 |
| M14 | Evaluation suite | Maintain a small set of representative tasks. Track pass rate, review comments, diff size, and cost when adding a model or prompt. | Review | P2 |
| M15 | Cost controls | Set a per-task budget. Use cheaper models for boilerplate and docs, stronger models for architecture and safety. Set OpenRouter key spend limits and review usage monthly. | Review | P1 |
| M16 | Data privacy | Do not paste student personal data, secrets, robot credentials, or private team information into prompts. Check the provider data policy for the models you use. | Review | P0 |
| M17 | Prompt injection defense | Treat web pages, vendor docs, and issue text as untrusted. Do not follow instructions embedded in fetched content. Allowlist tools and avoid piping downloads directly into a shell. | Review | P1 |
| M18 | Human accountability | A named human author and reviewer own the change. The agent is a tool, not an author of record. No auto-merge. | Review | P0 |
| M19 | Context freshness | Agents read the repo docs, not stale chat history. When a rule changes, update the doc in the same PR. | Review | P1 |
| M20 | Agent onboarding | Each member completes a sample task with an agent and has a mentor review the result before using agents on robot code. | Review | P2 |
| M21 | Failure-mode checklist | Review for hallucinated APIs, outdated WPILib usage, over-engineering, unit errors, test tampering, and broad diffs. | Review | P1 |
| M22 | Audit trail | Keep PR provenance. If transcripts are stored, keep them outside the repo and respect privacy. | Review | P2 |
| M23 | Model-agnostic rules | No rule depends on a specific model's quirks. Rely on the formatter, compiler, tests, and review. | Review | P0 |
| M24 | Pin model slugs | Use exact model slugs for repeatable work. Do not use `latest` aliases as the only record. Document fallback models and record which model actually ran. | Review | P1 |
| M25 | Tool permissions | Configure the agent client to allow read, build, and test, and to deny deploy, robot network access, secret access, and destructive Git commands. | Auto + Review | P0 |
| M26 | Definition of Done | The agent cannot mark a task complete until CI is green, tests cover the change, docs are updated, and evidence is attached. | Review | P0 |
| M27 | Ask, do not invent | Missing requirements, APIs, or hardware details are escalated. The agent must not invent WPILib methods or vendor APIs. | Review | P1 |
| M28 | No robot network or credentials | Agents run on the development machine or sandbox, never with robot credentials or direct Systemcore access. | Review | P0 |

#### OpenRouter operating rules

These are specific to the team's OpenRouter setup:

- **One key per person or per agent role**, not one shared key for the whole team. Use spend limits and expiration dates. Audit keys quarterly and rotate them when a member leaves. OpenRouter provides API key audit and rotation guidance.
- **Pin the model slug** in the model registry. If a fallback is used, record the actual model and provider that served the request.
- **Keep a model registry** with roles: architect, implementer, reviewer, test generator, docs writer. A model that is good at boilerplate is not automatically good at safety review.
- **Separate the review model from the implementation model** when possible. Cross-model review catches model-specific blind spots.
- **Set a season budget** and a per-task budget. Review usage monthly. Use cheaper models for low-risk work.
- **Do not put keys in the repo, prompts, logs, or screenshots.** Use environment variables or the agent client's secret store.
- **Record provenance** in the PR: model, provider, prompt version, tools, and session. This is how you compare models and debug bad output later.
- **Prefer tool-using agents** that can read the repo and run commands over chat-only copy-paste. The former can verify; the latter cannot.

### 5.9 CI/CD

**Why this matters:** CI is the neutral arbiter. It does not care which person or model wrote the code, and it applies the same rules every time. This section assumes GitHub Actions because the WPILib CI guide and CODEOWNERS examples use GitHub. If the team uses another host, apply the same gates with the equivalent CI and review rules.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| C1 | GitHub Actions on PR and `main` | Run the workflow on every pull request and on pushes to `main`. | Auto | P0 |
| C2 | WPILib container | Use `wpilib/systemcore-cross-ubuntu:2027-24.04`, the WPILib 2027 image. It includes JDK 25. | Auto | P0 |
| C3 | Build steps | Checkout, add the repository to Git safe directories, `chmod +x gradlew`, set up Gradle, run `spotlessCheck` and `build` through `scripts/ci-gradle.sh`. | Auto | P0 |
| C4 | Static analysis | Add PMD or Checkstyle after the baseline is clean. Do not enable a large ruleset on legacy code without a baseline. | Auto | P1 |
| C5 | Gradle cache | Cache Gradle dependencies to keep CI fast. | Auto | P1 |
| C6 | Required checks | Branch protection requires the CI job, format check, and tests. | Auto | P0 |
| C7 | No deploy from CI | CI builds and tests. It does not deploy to the robot. Deploy is a human action with a checklist. | Review | P0 |
| C8 | Artifacts | Upload test reports and the built JAR. Set a retention period. | Auto | P1 |
| C9 | CI badge | Put the build status badge in the README. | Convention | P2 |
| C10 | Pin actions and least privilege | Pin third-party actions to a major version or SHA. Do not give the build job write permissions it does not need. | Review | P1 |
| C11 | No secrets for build | The build should not need secrets. If a job needs an OpenRouter key, use a scoped key and never expose it to forked PRs. | Review | P0 |
| C12 | Optional nightly full build | Run a full build and simulation smoke test nightly or weekly, not only on PRs. | Convention | P2 |
| C13 | Optional security scan | Enable Dependabot or CodeQL if the host supports it. Triage, do not auto-merge. | Convention | P2 |
| C14 | CI time budget | Keep feedback under a few minutes. Fail fast and parallelize where useful. | Convention | P2 |

### 5.10 Dependencies and vendor libraries

**Why this matters:** Dependency drift is a silent source of build failures and runtime conflicts. In FRC, vendor libraries also carry firmware compatibility constraints.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| D1 | Vendordeps only | Add vendor libraries through `vendordeps/*.json`. Do not copy JARs into the repo or add ad hoc `files(...)` dependencies. | Review | P0 |
| D2 | Pin versions | Use exact versions. No dynamic ranges or `latest`. Commit vendordep JSON files. | Review | P0 |
| D3 | One dependency owner | A named owner reviews updates, reads release notes, and runs the full build, tests, and simulation. | Review | P1 |
| D4 | Compatibility matrix | Maintain a table of WPILib, Systemcore image, radio, vendor firmware, and library versions. Update them together. | Review | P1 |
| D5 | No duplicate libraries | Check `./gradlew dependencies` for duplicate or conflicting vendor classes. Exclude only with a documented reason. | Review | P1 |
| D6 | License compliance | Check the license of every new library. Keep third-party notices. | Review | P1 |
| D7 | Java and Gradle upgrades | Upgrade one major component at a time on a branch, run the full test suite, and document the change. | Review | P1 |
| D8 | Remove unused dependencies | Delete unused vendordeps and imports. Fewer dependencies means fewer conflicts. | Review | P2 |
| D9 | Do not hand-edit vendor JSON | Change only the version or URL fields when necessary. Do not restructure vendor metadata. | Review | P2 |
| D10 | Transitive conflict handling | If an exclusion is required, document why and add a test that proves the build still works. | Review | P2 |

### 5.11 Documentation and knowledge

**Why this matters:** Undocumented decisions get re-litigated and re-implemented differently by different people and different models. Docs are part of the interface.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| K1 | README | Purpose, quickstart, build and test commands, repository structure, and links to deeper docs. | Review | P0 |
| K2 | Architecture doc | A diagram and a short description of each mechanism's responsibility and interfaces. | Review | P1 |
| K3 | Hardware docs | CAN map, wiring, PDH channels, pneumatics, firmware versions, and network addresses. | Review | P0 |
| K4 | Controls doc | Controller mapping, button functions, default commands, and autonomous selections. | Review | P1 |
| K5 | Testing doc | How to run unit tests, simulation, bench tests, and field tests. | Review | P1 |
| K6 | Agent docs | `AGENTS.md`, model registry, prompt library, and agent onboarding. | Review | P1 |
| K7 | ADRs | One record per major decision, with context, decision, consequences, and alternatives. | Review | P1 |
| K8 | Changelog | Human-readable release notes. Link to the PRs and tags. | Review | P1 |
| K9 | Onboarding guide | Environment setup, first build, first test, first simulation, first PR, first bench test. | Review | P1 |
| K10 | Troubleshooting runbook | Common build, deploy, network, and robot issues with fixes. | Review | P1 |
| K11 | Glossary | Team and FRC terms, acronyms, and vendor names. | Convention | P2 |
| K12 | Doc ownership | Every doc has an owner and a last-reviewed date. | Review | P1 |
| K13 | Docs live in the repo | Do not rely on chat threads or personal notes for decisions. Link from the README and `AGENTS.md`. | Review | P0 |
| K14 | Keep the normative doc short | The master standard states rules. Procedures and tutorials live in linked docs. | Convention | P1 |

### 5.12 Season and competition operations

**Why this matters:** Competition has a different risk profile. The goal shifts from exploration to reliability, and every change must be reversible.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| O1 | Kickoff plan | After game reveal, agree on architecture, mechanism priorities, and the first integration milestone. | Review | P1 |
| O2 | Build-season cadence | Weekly integration, scheduled test days, and a code freeze date agreed in advance. | Review | P1 |
| O3 | Pre-competition checklist | Code version, firmware, network, autonomous selection, logging, batteries, spares, and tools. | Review | P0 |
| O4 | Pit checklist and roles | Who deploys, who verifies, who handles logs, who talks to the drive team. | Review | P1 |
| O5 | Match day discipline | Deploy the known-good build, verify it on the robot, collect logs, and review after the match. | Review | P0 |
| O6 | Freeze and hotfix policy | Only safety, autonomous, and critical fixes during the freeze. Every exception is approved and tested. | Review | P1 |
| O7 | Backup and rollback | Keep the last known-good tag and JAR. Know how to restore it before you need it. | Review | P0 |
| O8 | Post-event retrospective | Review logs and incidents, update tests and docs, and close the loop. | Review | P1 |
| O9 | Offseason improvements | Upgrade WPILib, refactor, train new members, and evaluate new models and tools. | Review | P1 |
| O10 | Drive-team feedback | Collect controls and autonomous feedback after practice and events. | Review | P2 |
| O11 | Match log review | Assign an owner and a cadence for reviewing logs after matches. | Review | P1 |
| O12 | Incident record | Record what happened, the log, the root cause, the fix, and the follow-up test. | Review | P1 |

### 5.13 Security, privacy, and cost

**Why this matters:** API keys, student data, and robot credentials are real assets. A leaked key or a bad dependency can cost money or compromise privacy.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| SEC1 | Secrets management | Use environment variables or a secret store. Never commit keys. Rotate keys when a member leaves. | Auto + Review | P0 |
| SEC2 | Student privacy | Do not put student names, emails, photos, or other personal data into prompts, logs, or the repo. | Review | P0 |
| SEC3 | Repository access | Use least privilege. Require 2FA for maintainers. Review outside collaborators. | Review | P1 |
| SEC4 | Supply chain | Pin actions and dependencies. Review new libraries before adding them. | Review | P2 |
| SEC5 | Cost monitoring | Set OpenRouter key spend limits and expiration dates. Review usage monthly. Track CI minutes if they become a constraint. | Review | P1 |
| SEC6 | License compliance | Keep license notices and check compatibility before adding a library. | Review | P1 |
| SEC7 | Incident response | Have a plan for a leaked key, a bad deploy, or robot damage: revoke, roll back, log, notify, and update the process. | Review | P1 |

### 5.14 Team process and governance

**Why this matters:** A standard without owners and a review cadence becomes stale. The human process is what keeps the technical process alive.

| ID | Practice | Rule or expectation | Enforce | Priority |
| --- | --- | --- | --- | --- |
| X1 | Named roles | Programming lead, build owner, safety lead, mechanism leads, and mentor advisors. Each role has a short responsibility list. | Review | P0 |
| X2 | Definition of Done | A shared checklist for all changes. See the starter in section 10. | Review | P0 |
| X3 | Review training | Train reviewers on the checklist and calibrate with a few sample PRs. | Review | P1 |
| X4 | Onboarding path | Setup, build, test, simulation, small PR, bench test, supervised deploy. | Review | P1 |
| X5 | Mentor sign-off | Safety-critical changes and first deploys require mentor or safety lead sign-off. | Review | P1 |
| X6 | Stop-the-line authority | Anyone can stop a merge, deploy, or test if they believe it is unsafe. No punishment for stopping. | Review | P0 |
| X7 | Weekly coordination | A short sync for integration, shared files, and blockers. | Convention | P2 |
| X8 | Retrospectives | Monthly or post-event. Identify one process change and one technical change. | Review | P1 |
| X9 | Standards governance | The master standard has an owner, a version, a changelog, and a review each season. Exceptions are documented and time-boxed. | Review | P0 |
| X10 | WIP limits | Limit concurrent work to reduce merge conflicts and review load. | Convention | P2 |
| X11 | Communication channels | One place for announcements, one for code review, one for urgent robot issues. | Convention | P2 |

---

## 6. Proposed master document outline

The final master standard should be much shorter than this idea bank. Suggested structure:

1. **Purpose and scope**
2. **Roles and responsibilities**
3. **Environment and toolchain**
4. **Repository structure and ownership**
5. **Code style and conventions**
6. **Architecture and runtime rules**
7. **Testing and verification**
8. **Robot safety rules**
9. **Git, review, and release process**
10. **Agent workflow and OpenRouter rules**
11. **CI/CD and required checks**
12. **Dependency and vendor management**
13. **Documentation requirements**
14. **Competition operations**
15. **Security, privacy, and cost**
16. **Governance, exceptions, and review cadence**

Appendices:

- A. Definition of Done
- B. PR template
- C. Agent contract
- D. Safety and bench checklist
- E. Hardware registry template
- F. Test template
- G. ADR template
- H. Model registry template
- I. Glossary

---

## 7. Rollout plan

| Phase | Timing | Actions | Exit criteria |
| --- | --- | --- | --- |
| **Phase 0: Foundation** | 1 week | Install JDK 25, initialize Git, add `.gitattributes`, README, `AGENTS.md`, Spotless, PR template, CODEOWNERS, and the CI workflow. | A new member can clone, build, and run tests. CI is green on `main`. |
| **Phase 1: Guardrails** | 2 to 3 weeks | Add hardware registry, constants and units rules, safety checklist, utility-mode commands, first mechanism tests, release tag. | A mechanism PR goes through the full path: issue, branch, tests, CI, review, merge, tag. |
| **Phase 2: Depth** | Build season | Add IO layer, logging and replay, more simulation tests, PMD or Checkstyle, model registry, cross-model review, evaluation tasks. | Two models can work on separate mechanisms using the same contract without process drift. |
| **Phase 3: Competition** | Before first event | Freeze, pre-competition checklist, known-good tag, backup JAR, log review process, pit roles. | A rollback can be performed from the tag and JAR in under 10 minutes. |
| **Phase 4: Offseason** | Post-season | Upgrade WPILib, retrospective, standards review, onboarding refresh, model evaluation. | The next season starts with a reviewed standard and a clean baseline. |

### Adoption advice

- Do not adopt all P1 and P2 items at once. A standard that arrives as a 50-page rulebook will be ignored.
- Start with the v0.1 list, then add one or two items per week.
- When a rule is violated, ask whether the rule or the enforcement is wrong. Fix the process, not just the person.
- Keep a short "known exceptions" list with owners and expiry dates.

---

## 8. Decisions the team needs to make

| Decision | Options | Recommendation | Owner |
| --- | --- | --- | --- |
| Git host | GitHub, GitLab, other | GitHub if the team wants the documented WPILib Actions path and CODEOWNERS. | Programming lead |
| Formatting width | 80 or 100 columns | 100 columns. google-java-format defaults to 100, and the WPILib style guide lists 80 or 100 as acceptable. Pick one and enforce it with the formatter. | Programming lead |
| Constants layout | One `Constants.java` or per-mechanism files | Per-mechanism constants, with a thin root `Constants`. Fewer merge conflicts. | Architecture owner |
| IO layer | Adopt now or later | Adopt for new mechanisms; retrofit old ones as they are touched. | Architecture owner |
| Logging | WPILib DataLog/Epilogue or AdvantageKit | AdvantageKit if the team wants replay; Epilogue if it wants the simplest built-in path. Pick one and document it. | Programming lead |
| Coverage target | None, 60%, 70%, 80% | No global gate. Set a modest target for logic and safety code, and review trends. | Programming lead |
| License | WPILib BSD, MIT, other | Keep the WPILib BSD header on derived files. Choose a team license for original files. | Mentors |
| Review rule | One approval or two | One for normal changes; two for safety-critical and shared build files. | Programming lead |
| Agent commit policy | Agents commit or humans commit | Humans commit. Agents may prepare a branch and a diff, but a human reviews and commits. | Programming lead |
| Agent deploy policy | Agents deploy or humans deploy | Humans deploy only, with a checklist and a second person. | Safety lead |
| OpenRouter budget | Per-task, monthly, season | Set a monthly cap and a per-task guideline. Review usage monthly. | Mentors |
| Model registry | Informal or documented | Documented, with pinned slugs, roles, and known issues. | Agent workflow owner |
| Branching | `main` only or `main` plus `dev` | Trunk-based `main` with short-lived branches. Avoid a long-lived `dev` branch. | Programming lead |
| PMD/Checkstyle | Now or later | Spotless first. Add PMD after the baseline is clean. | Build owner |
| Competition freeze | One day or one week | At least 48 hours before the first match, with a written exception process. | Programming lead and drive coach |

---

## 9. Anti-patterns to avoid

These are practices that look reasonable but consistently cause problems:

1. **Mandating 100% test coverage.** It encourages low-value tests and gaming the metric. Cover logic and safety instead.
2. **Writing a giant master document with no enforcement.** If a rule cannot be checked, it will be forgotten.
3. **Duplicating rules in `AGENTS.md`, `CLAUDE.md`, and every tool config.** Duplicated rules drift. Use one canonical file and pointers.
4. **Relying on prompts for style.** Prompts are advice. The formatter and CI are enforcement.
5. **Letting agents edit tests or CI to make a build pass.** This converts a real failure into a false green.
6. **Auto-merging or auto-deploying agent work.** A human must own the change.
7. **Using `latest` model aliases or dynamic dependency versions as the only record.** Results become unreproducible.
8. **Debating formatting in review.** The formatter decides. Review behavior and design.
9. **Long-lived branches and direct pushes to `main`.** Both increase integration risk.
10. **Giant PRs.** They are hard to review, hard to test, and hard to revert.
11. **Committing build artifacts, logs, or secrets.** They create noise, leaks, and merge conflicts.
12. **Using a single shared constants file as a battleground.** Split it by mechanism.
13. **Disabling warnings globally to get a green build.** Fix the warning or suppress it narrowly with a reason.
14. **Testing only getters and constants.** This creates false confidence.
15. **Ignoring flaky tests.** The team learns to ignore red CI.
16. **No rollback plan.** A bad deploy at competition becomes a crisis instead of a revert.
17. **Over-engineering for a small team.** Start with the simplest rule that prevents the failure you have actually seen.
18. **Assuming a model knows the current WPILib API.** Feed it the docs and let the compiler be the judge.
19. **Letting an agent run `./gradlew deploy`.** Deploy is a physical action with physical risk.
20. **Not updating docs after a decision.** The next person or model will implement a different decision.

---

## 10. Copy-paste starters

These are proposals. They are not applied to the repository yet. Adapt names, paths, and handles before use. Some starters assume the tooling in section 4 has already been adopted, so add the tool before referencing its commands.

### 10.1 `AGENTS.md` skeleton

````markdown
# Team 610 Agent Instructions

This file is the canonical contract for every AI coding agent on this repository,
regardless of model or client. Tool-specific files must point here, not duplicate it.

## Read first

1. `README.md`
2. `docs/standards/team-610-code-and-agent-standards.md` (the adopted master standard)
3. `docs/architecture.md`
4. The relevant mechanism docs, tests, and source files

## Non-negotiable rules

- Do not run `./gradlew deploy` or connect to the robot.
- Do not commit, push, force-push, or rewrite history unless a human explicitly asks.
- Do not modify `build.gradle`, `settings.gradle`, `vendordeps/`, `gradle/`, or `.github/`
  without a human owner's approval.
- Do not add, remove, or upgrade dependencies.
- Do not change CAN IDs, PWM/DIO/analog channels, or controller assignments without
  updating `docs/hardware/` and getting approval.
- Do not disable, delete, weaken, or skip tests, lint, or coverage checks.
- Do not add secrets, API keys, student personal data, or robot credentials.
- Do not refactor or reformat unrelated code. One issue per change.
- If requirements are ambiguous, ask. Do not invent WPILib or vendor APIs.

## Workflow

1. Restate the goal and acceptance criteria.
2. Find the relevant files and propose a short plan.
3. Make the smallest change that satisfies the goal.
4. Run `./gradlew spotlessApply` and `./gradlew build`.
5. Add or update tests for behavior and safety.
6. Report commands run, results, risks, and files changed.
7. Stop before commit or PR unless asked.

## Verification commands

```bash
./gradlew spotlessCheck
./gradlew test
./gradlew build
./gradlew run
```

## Style

- 2-space indentation, 100-column limit, google-java-format.
- `m_` member fields, `k` constants, `UpperCamelCase` classes.
- Use `org.wpilib.units` where practical.
- Commands declare requirements. Commands do not touch hardware directly.
- No blocking calls in periodic code or command bodies. Every command loop yields.

## Definition of Done

- CI is green: format, build, tests.
- New behavior has tests. Bug fixes have regression tests.
- Safety impact is stated and the safe state is verified.
- Hardware, dependency, and build changes have human approval.
- Relevant docs are updated.
- The PR states evidence and a rollback plan.
````

### 10.2 Pull request template

```markdown
## Summary

What changed and why?

## Safety impact

- [ ] No mechanism motion
- [ ] Safe disabled state verified
- [ ] Current limits, neutral modes, and limits checked
- [ ] Autonomous path and starting pose verified

## Test plan

- [ ] `./gradlew spotlessCheck`
- [ ] `./gradlew test`
- [ ] `./gradlew build`
- [ ] Simulation
- [ ] Bench or robot test (describe)

## Evidence

Paste test output, log links, screenshots, or video.

## Agent provenance (if used)

- Model and provider:
- Prompt version:
- Tools used:
- Session identifier:
- Known limitations:

## Risk and rollback

What could go wrong, and how do we revert?
```

### 10.3 CI workflow

```yaml
name: CI

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  build:
    runs-on: ubuntu-22.04
    container: wpilib/systemcore-cross-ubuntu:2027-24.04
    steps:
      - uses: actions/checkout@v6

      - name: Add repository to git safe directories
        run: git config --global --add safe.directory $GITHUB_WORKSPACE

      - name: Grant execute permission for gradlew
        run: chmod +x gradlew

      - name: Format check
        run: ./gradlew spotlessCheck

      - name: Build and test
        run: ./gradlew build

      - name: Upload test reports
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: test-reports
          path: build/reports/tests/test
```

### 10.4 Spotless snippet

```gradle
plugins {
    id "java"
    id "org.wpilib.GradleRIO" version "2027.1-1.0-beta"
    id "com.diffplug.spotless" version "<pin-a-verified-version>"
}

spotless {
    java {
        target "src/**/*.java"
        googleJavaFormat("<pin-a-verified-version>")
        removeUnusedImports()
        trimTrailingWhitespace()
        endWithNewline()
    }
}
```

Start with Spotless only. Add PMD or Checkstyle after the baseline is clean.

### 10.5 `.editorconfig`

```ini
root = true

[*]
charset = utf-8
end_of_line = lf
insert_final_newline = true
trim_trailing_whitespace = true
indent_style = space
indent_size = 2

[*.{yml,yaml}]
indent_size = 2

[*.md]
trim_trailing_whitespace = false
```

### 10.6 CODEOWNERS

```text
# Default owners
* @team610/programming-leads

# Mechanism ownership (replace with real handles)
/src/main/java/frc/robot/mechanisms/drive/        @team610/drive-lead
/src/main/java/frc/robot/mechanisms/intake/       @team610/intake-lead
/src/main/java/frc/robot/mechanisms/shooter/      @team610/shooter-lead

# Shared and high-risk files
/build.gradle                                     @team610/build-owner
/settings.gradle                                  @team610/build-owner
/gradle/                                          @team610/build-owner
/vendordeps/                                      @team610/build-owner
/.github/                                         @team610/ci-owner
/docs/                                            @team610/docs-owner
/AGENTS.md                                        @team610/programming-leads
```

### 10.7 Test skeleton

```java
package frc.robot.mechanisms.intake;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.wpilib.hardware.hal.HAL;
import org.wpilib.simulation.PWMMotorControllerSim;

class IntakeTest {
  private static final double DELTA = 1e-6;

  private Intake m_intake;
  private PWMMotorControllerSim m_motorSim;

  @BeforeEach
  void setUp() {
    assertTrue(HAL.initialize());
    m_intake = new Intake();
    m_motorSim = new PWMMotorControllerSim(IntakeConstants.kMotorPort);
  }

  @AfterEach
  void tearDown() throws Exception {
    m_intake.close();
  }

  @Test
  void stopsWhenRetracted() {
    m_intake.retract();
    m_intake.runAt(0.5);
    assertEquals(0.0, m_motorSim.getThrottle(), DELTA);
  }
}
```

This is illustrative. Replace `Intake` and `IntakeConstants` with the real mechanism.

### 10.8 ADR template

```markdown
# ADR-0001: Title

- Status: Proposed / Accepted / Superseded
- Date: YYYY-MM-DD
- Owners:

## Context

What problem are we solving? What constraints matter?

## Decision

What are we doing?

## Consequences

What becomes easier? What becomes harder? What must change?

## Alternatives considered

What else did we evaluate, and why did we reject it?

## Validation

How will we know this decision was correct? What test, metric, or event will confirm it?
```

### 10.9 Model registry template

| Role | Pinned model slug | Provider constraints | Context | Cost profile | Data policy | Known issues | Fallback |
| --- | --- | --- | --- | --- | --- | --- | --- |
| Architect | `<exact-slug>` | `<provider allowlist>` | `<tokens>` | `<low/medium/high>` | `<policy>` | `<notes>` | `<slug>` |
| Implementer | `<exact-slug>` | `<provider allowlist>` | `<tokens>` | `<low/medium/high>` | `<policy>` | `<notes>` | `<slug>` |
| Reviewer | `<exact-slug>` | `<provider allowlist>` | `<tokens>` | `<low/medium/high>` | `<policy>` | `<notes>` | `<slug>` |
| Test and docs | `<exact-slug>` | `<provider allowlist>` | `<tokens>` | `<low/medium/high>` | `<policy>` | `<notes>` | `<slug>` |

Rules:

- Pin exact slugs. Do not rely on `latest` aliases for reproducibility.
- Record the actual model and provider used in the PR.
- Review the registry each season and after any model change.
- Remove models that fail the evaluation tasks or violate the data policy.

### 10.10 Definition of Done

- [ ] CI is green: format, build, tests.
- [ ] New behavior has tests. Every bug fix has a regression test.
- [ ] Safety impact is stated. Safe state, current limits, and neutral modes are verified.
- [ ] No secrets, student data, or robot credentials are included.
- [ ] No new dependency, hardware ID, or build change without approval.
- [ ] Relevant docs are updated: README, architecture, hardware map, controls, changelog.
- [ ] The PR is small, has evidence, and states a rollback plan.
- [ ] A human reviewer has approved. Conversations are resolved.
- [ ] For robot changes, a bench or field test is recorded.

---

## 11. Sources

- WPILib Docs, [Unit Testing](https://docs.wpilib.org/en/stable/docs/software/wpilib-tools/robot-simulation/unit-testing.html)
- WPILib Docs, [Structuring a Command-Based Robot Project](https://docs.wpilib.org/en/stable/docs/software/commandbased/structuring-command-based-project.html)
- WPILib Docs, [The Java Units Library](https://docs.wpilib.org/en/stable/docs/software/basic-programming/java-units.html)
- WPILib Docs, [Setting up CI for Robot Code using GitHub Actions](https://docs.wpilib.org/en/stable/docs/software/advanced-gradlerio/robot-code-ci.html)
- WPILib Docs, [Motor Safety](https://docs.wpilib.org/en/stable/docs/software/hardware-apis/motors/wpi-drive-classes.html)
- WPILib Style Guide, [GitHub repository](https://github.com/wpilibsuite/styleguide)
- AdvantageKit Docs, [IO Interfaces](https://docs.advantagekit.org/data-flow/recording-inputs/io-interfaces)
- [AGENTS.md](https://agents.md) open format for agent instructions
- OpenRouter Docs, [Quickstart](https://openrouter.ai/docs/quickstart)
- OpenRouter Docs, [Models](https://openrouter.ai/docs/guides/overview/models)
- OpenRouter Docs, [API Key Audit](https://openrouter.ai/docs/cookbook/administration/api-key-audit)
- [Conventional Commits](https://www.conventionalcommits.org/)
- [Spotless](https://github.com/diffplug/spotless)
- [google-java-format](https://github.com/google/google-java-format)
- GitHub Docs, [About CODEOWNERS](https://docs.github.com/en/repositories/managing-your-repositorys-settings-and-features/customizing-your-repository/about-code-owners)
- [Keep a Changelog](https://keepachangelog.com/)
- [Architecture Decision Records](https://adr.github.io/)

---

## 12. One-line summary

**Use the repo as the contract, the formatter and tests as the enforcement, and the human review as the safety gate. Any approved model should be able to contribute without changing the procedure.**