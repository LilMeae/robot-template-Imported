# Team 610 Controls

| Field | Value |
| --- | --- |
| Status | Living document |
| Owner | Programming lead |
| Last reviewed | 2026-11-05 |
| Related | [`standards/team-610-code-and-agent-standards.md`](standards/team-610-code-and-agent-standards.md) |

## Purpose

This document maps physical controls to robot commands. It must match `RobotContainer` and the labels on the physical controllers.

## Current bindings

| Controller | Port | Input | Command | Behavior | Notes |
| --- | --- | --- | --- | --- | --- |
| Driver Xbox | 0 | B | `ExampleMechanism.exampleMethodCommand()` | `whileTrue` | Template binding. Replace with a real mechanism command. |
| Driver Xbox | 0 | A | TBD | TBD | Add when the first mechanism is integrated. |
| Operator controller | TBD | TBD | TBD | TBD | Assign a port only after the build owner approves. |

## Rules

- Every binding is documented here in the same PR that adds it.
- Every controller is physically labeled with its role and port.
- Default commands are safe idle or manual control. No default command causes unexpected motion on enable.
- Safety-critical actions have an interlock or a timeout. Do not bind them to a held button without one.
- Do not bind the same button to conflicting commands.
- Do not put robot logic in the binding. Bind a command or command factory.
- Use `onTrue`, `whileTrue`, or `toggleOnTrue` intentionally. Document the choice.
- Update the controller map when the drive team changes controls.

## Autonomous selection

- Autonomous routines are OpModes in `frc.robot.opmodes`. Select one on the Driver Station.
- Every OpMode is listed below in the same PR that adds it.
- If no OpMode is selected, the robot runs no autonomous command.
- Validate the starting pose and path before a full-speed run.

## OpModes

Select one OpMode per mode on the Driver Station. Teleop also needs a selection before it can be enabled.

| Mode | Name | Class | Behavior |
| --- | --- | --- | --- |
| Autonomous | Example Auto | `ExampleAuto` | Runs `Autos.exampleAuto`. Template routine with no motion. |
| Teleop | Example Teleop | `ExampleTeleop` | Driver bindings from `RobotContainer`. |
| Utility | Example Utility | `ExampleUtility` | Cancels all commands on start. Replaces test mode. |

## Future placeholders

| Controller | Port | Purpose | Status |
| --- | --- | --- | --- |
| Driver Xbox | 0 | Drive and primary mechanism controls | Active |
| Operator controller | 1 or TBD | Secondary mechanism controls | Not assigned |

## Related documents

- [`architecture.md`](architecture.md)
- [`hardware/README.md`](hardware/README.md)
- [`standards/team-610-code-and-agent-standards.md`](standards/team-610-code-and-agent-standards.md)