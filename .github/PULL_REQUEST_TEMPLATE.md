## Summary

What changed and why?

## Related issue

Closes #

## Safety impact

- [ ] No mechanism motion
- [ ] Safe disabled state verified
- [ ] Current limits, neutral modes, and limits checked
- [ ] Autonomous path and starting pose verified
- [ ] Hardware registry updated, if IDs or ports changed

## Test plan

- [ ] `./gradlew spotlessCheck`
- [ ] `./gradlew test`
- [ ] `./gradlew build`
- [ ] Simulation (`./gradlew run`)
- [ ] Bench or robot test (describe below)

## Evidence

Paste test output, log links, screenshots, or video. State what was not tested.

## Agent provenance (if used)

- Model and provider:
- Prompt or instruction version:
- Tools used:
- Session identifier:
- Known limitations:

## Risk and rollback

What could go wrong, and how do we revert?

## Reviewer checklist

- [ ] The change is small and focused.
- [ ] Behavior and safety are correct.
- [ ] Tests cover the new behavior or regression.
- [ ] No test, lint, or coverage check was weakened.
- [ ] No secrets, student data, or robot credentials.
- [ ] Docs, hardware map, and constants are updated.
- [ ] The rollback plan is clear.