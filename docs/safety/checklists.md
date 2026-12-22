# Team 610 Safety Checklists

| Field | Value |
| --- | --- |
| Status | Living document |
| Owner | Safety lead |
| Last reviewed | 2026-11-04 |
| Related | [`../standards/team-610-code-and-agent-standards.md`](../standards/team-610-code-and-agent-standards.md) |

These checklists are mandatory for bench tests, deploys, and competition operation. If a step cannot be completed, stop and ask the safety lead or a mentor.

## 1. Bench test checklist

Use this before a mechanism runs for the first time, after a wiring change, or after a motor controller replacement.

### Preparation

- [ ] Robot is secured on blocks or the mechanism is unloaded.
- [ ] Wheels are off the ground if the drivetrain will move.
- [ ] A current-limited power supply is used for first tests.
- [ ] The e-stop is reachable by the person at the controls.
- [ ] At least two people are present.
- [ ] The code version and branch are recorded.
- [ ] The expected behavior is written down.
- [ ] The hardware registry rows match the physical wiring.
- [ ] The robot is disabled before wiring changes.

### Configuration

- [ ] Every motor has a current limit.
- [ ] Every motor has a documented neutral mode.
- [ ] Motor inversion and sensor direction are verified.
- [ ] Soft limits, hard limits, or limit switches are configured.
- [ ] Homing behavior is defined and tested.
- [ ] Voltage compensation and ramp rates are set.
- [ ] Follower motors are aligned with their leaders.
- [ ] PID and feedforward constants are the intended values.
- [ ] The safe state is defined and verified.

### Test

- [ ] Start with the mechanism unloaded and at low speed.
- [ ] Test one mechanism at a time.
- [ ] Verify manual controls before automated commands.
- [ ] Verify the robot stops when disabled.
- [ ] Verify the e-stop stops motion.
- [ ] Verify limits stop motion in the expected direction.
- [ ] Verify no motor stalls or overheats.
- [ ] Check battery voltage and current draw.
- [ ] Collect logs.
- [ ] Record the result and any follow-up issue.

### Sign-off

- [ ] Tester:
- [ ] Safety observer:
- [ ] Date:
- [ ] Result: Pass / Fail / Needs work
- [ ] Notes:

## 2. Deploy checklist

Use this before deploying to the robot, especially at competition.

### Before deploy

- [ ] CI is green on the commit being deployed.
- [ ] The commit is tagged or the tag is recorded.
- [ ] The known-good JAR is backed up.
- [ ] The robot is on blocks or in a safe position.
- [ ] The battery is charged and above the team's minimum voltage.
- [ ] The robot is disabled.
- [ ] The correct robot and team number are selected.
- [ ] The correct branch and commit are checked out.
- [ ] No uncommitted local changes are being deployed.
- [ ] A second person is present.

### Deploy

- [ ] Build succeeds locally.
- [ ] Deploy completes without errors.
- [ ] The robot code starts.
- [ ] The Driver Station reports no unexpected faults.
- [ ] The robot remains stopped while disabled.
- [ ] Enable in utility mode or with the robot on blocks.
- [ ] Verify one safe mechanism at a time.
- [ ] Verify the e-stop.
- [ ] Collect a startup log.

### After deploy

- [ ] Record the deployed commit and tag.
- [ ] Record who deployed and when.
- [ ] Verify the expected autonomous and teleop OpModes appear on the Driver Station and are selected.
- [ ] Verify controller bindings.
- [ ] Update the pit log.
- [ ] If anything is wrong, roll back to the known-good JAR.

## 3. Match-day checklist

### Before the match

- [ ] Robot code version matches the event-approved tag.
- [ ] Battery is charged and logged.
- [ ] Radio and network are connected.
- [ ] Driver Station and controllers are connected.
- [ ] Autonomous and teleop OpModes are selected and verified.
- [ ] Robot is disabled and on the cart or field.
- [ ] E-stop is reachable.
- [ ] Logging is enabled.
- [ ] Pit crew knows the rollback JAR location.

### After the match

- [ ] Collect the log.
- [ ] Record any faults, disconnects, or unexpected behavior.
- [ ] Review the match with the drive team.
- [ ] File an issue for any defect.
- [ ] Do not change code between matches without a review and a bench test.
- [ ] If a change is required, use the hotfix process and re-test.

## 4. Incident checklist

Use this after a robot collision, mechanism failure, brownout, disconnected sensor, or unexpected motion.

- [ ] Stop the robot and disable it.
- [ ] Make the area safe.
- [ ] Preserve the log and note the time.
- [ ] Record what happened and what was expected.
- [ ] Identify the immediate cause.
- [ ] Identify the root cause.
- [ ] Add a regression test or a bench test that would catch it.
- [ ] Update the hardware registry or standard if needed.
- [ ] Record the corrective action and owner.
- [ ] Share the lesson with the team.

## 5. Stop-the-line rule

Anyone may stop a test, deploy, or match preparation if they believe it is unsafe. No one is punished for stopping. The safety lead or a mentor resolves the concern before work continues.

## Related documents

- [`../standards/team-610-code-and-agent-standards.md`](../standards/team-610-code-and-agent-standards.md)
- [`../hardware/README.md`](../hardware/README.md)
- [`../testing.md`](../testing.md)