# ADR-0003: Adopt an IO layer for mechanisms

- Status: Proposed
- Date: 2026-12-22
- Owners: Programming leadership

## Context

Mechanisms that call vendor libraries directly are hard to simulate and test, and their inputs cannot be replayed from a log.

We want AdvantageKit logging and replay. Its newest release, 27.0.0-alpha-7, targets an older WPILib alpha. GradleRIO rejects it, and with that check bypassed the robot program crashes on 2027.1-1.0-beta with a `NoSuchMethodError`. The unreleased development branch targets our version.

The IO layer that AdvantageKit relies on is a code structure. It does not need the library.

## Decision

1. Every mechanism reaches its hardware through an IO interface, with real, simulated, and blank implementations as needed.
2. Use AdvantageKit's names: `<Name>IO`, `<Name>IOInputs`, `<Name>IOSim`, `<Name>IOBlank`.
3. Do not install AdvantageKit until it has a release for our WPILib version. WPILib DataLog stays in use for now.

## Consequences

Positive:

- Mechanism logic can be tested and simulated without hardware.
- Swapping a motor controller changes one class.
- Adding AdvantageKit later changes little mechanism code.

Negative:

- Each mechanism needs more files.
- Inputs are not logged yet, and logs cannot be replayed.

## Alternatives considered

- **AdvantageKit 27.0.0-alpha-7.** Rejected: it crashes on our WPILib version.
- **An AdvantageKit build made from its development branch.** Not adopted: it is unreleased code, and we would have to build and maintain it for every platform.
- **Wait for the release before adding an IO layer.** Rejected: mechanisms written before then would need a rewrite.

## Validation

- `ExampleMechanismTest` runs the mechanism with simulated and blank hardware.
- When AdvantageKit supports our version: add the vendordep, extend `LoggedOpModeRobot`, annotate the inputs with `@AutoLog`, call `Logger.processInputs` in `updateInputs()`, and replace the hand-written blank classes with `@GenerateBlank`.
