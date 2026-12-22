# Team 610 Hardware Registry

| Field | Value |
| --- | --- |
| Status | Living document |
| Owner | Build owner or electrical lead |
| Last reviewed | 2026-11-04 |
| Related | [`../standards/team-610-code-and-agent-standards.md`](../standards/team-610-code-and-agent-standards.md) |

## Purpose

This file is the single source of truth for hardware resources used by robot code. It must match the code constants and the physical robot. If the wiring changes, update this file and the related constants in the same change.

This registry covers:

- CAN buses, CAN IDs, and motor controllers.
- PWM, DIO, and analog channels.
- Pneumatics module and solenoid channels.
- PDH/PDP channels and breakers.
- Network devices and addresses.
- Firmware versions.

## Change procedure

1. Get approval from the build owner or electrical lead.
2. Update this file.
3. Update the relevant constants in `src/main/java/frc/robot/`.
4. Update or add a test that checks resource uniqueness.
5. Update the wiring diagram or link to it.
6. Include the change in the PR summary.
7. Verify on the bench before the robot is enabled.

Do not change a hardware ID in code without this file. Do not change this file without the code.

## Proposed CAN ID ranges

These ranges are a starting convention, not an allocation. Adjust them with the build owner before the first mechanism is wired.

| Range | Owner | Notes |
| --- | --- | --- |
| 1 to 9 | Drivetrain | Drive motors and followers |
| 10 to 19 | Intake | Intake and indexer |
| 20 to 29 | Shooter | Flywheel, hood, turret |
| 30 to 39 | Arm or elevator | Main and follower motors |
| 40 to 49 | Climber | Climber motors |
| 50 to 59 | Auxiliary | Sensors, PCM, PDH, misc |

## CAN devices

Systemcore has more than one CAN bus. WPILib device constructors take the bus as a `CANPort`, for example `CANPort.CAN_S0`.

| CAN bus | CAN ID | Mechanism | Device | Controller | Firmware | Notes |
| --- | --- | --- | --- | --- | --- | --- |
| TBD | TBD | Example | Example motor | TBD | TBD | Replace this row when hardware is assigned. |

## PWM, DIO, and analog channels

| Channel | Type | Mechanism | Device | Notes |
| --- | --- | --- | --- | --- |
| TBD | PWM | Example | Example | Replace this row. |
| TBD | DIO | Example | Example | Replace this row. |
| TBD | Analog | Example | Example | Replace this row. |

## Pneumatics

| Module | Channel | Mechanism | Device | Notes |
| --- | --- | --- | --- | --- |
| TBD | TBD | Example | Example | Replace this row. |

## PDH or PDP channels

| Channel | Mechanism | Device | Breaker | Notes |
| --- | --- | --- | --- | --- |
| TBD | Example | Example | TBD | Replace this row. |

## Network devices

| Device | Address | Purpose | Notes |
| --- | --- | --- | --- |
| Systemcore | `10.6.10.2` | Robot controller | Assigned by the robot radio. |
| Radio | `10.6.10.1` | Robot radio | Verify with the FRC radio configuration tool. |
| Driver Station | DHCP | Laptop | Do not hardcode a laptop address. |
| Coprocessor | TBD | Vision or logging | Assign only with the build owner. |

## Firmware and software matrix

| Component | Version | Owner | Notes |
| --- | --- | --- | --- |
| WPILib | 2027.1-1.0-beta | Build owner | Must match `build.gradle`. |
| Java | 25 | Build owner | Must match `build.gradle`. |
| Gradle | 9.4.1 | Build owner | Must match the wrapper. |
| Systemcore image | TBD | Build owner | Record the image version after imaging. |
| Radio firmware | TBD | Build owner | Record after configuration. |
| Vendor firmware | TBD | Mechanism lead | Record per motor controller. |

## Rules

- Every CAN ID and channel is unique.
- Every motor has a current limit, a neutral mode, and verified inversion.
- Every mechanism with travel has a soft limit, hard limit, or limit switch.
- Every PDH/PDP channel has a documented breaker size.
- No two mechanisms command the same motor.
- Update this file before or with the code change, never after.
- The robot's physical labels must match this file.

## Validation

When hardware exists, add a test such as:

```java
@Test
void canIdsAreUnique() {
  assertEquals(
      HardwareMap.allCanIds().size(),
      new HashSet<>(HardwareMap.allCanIds()).size());
}
```

The exact API depends on the registry implementation. The test must cover CAN, PWM, DIO, analog, pneumatics, and PDH resources.

## Related documents

- [`../architecture.md`](../architecture.md)
- [`../standards/team-610-code-and-agent-standards.md`](../standards/team-610-code-and-agent-standards.md)
- [`../safety/checklists.md`](../safety/checklists.md)