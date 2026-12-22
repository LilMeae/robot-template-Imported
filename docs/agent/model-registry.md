# Team 610 Model Registry

| Field | Value |
| --- | --- |
| Status | Template. Populate before the first agent-assisted robot change. |
| Owner | Agent workflow owner |
| Last reviewed | 2026-11-05 |
| Related | [`../../AGENTS.md`](../../AGENTS.md), [`../standards/team-610-code-and-agent-standards.md`](../standards/team-610-code-and-agent-standards.md), [`tool-permissions.md`](tool-permissions.md) |

## Purpose

Different models have different strengths, costs, context limits, and data policies. The registry records which models Team 610 has approved for which roles, so members can choose a model without guessing and reviewers can interpret the result.

The registry does not grant permissions. Tool permissions and human gates live in `.opencode/opencode.json` and are independent of the model.

## Roles

| Role | Use for | Notes |
| --- | --- | --- |
| Architect | Architecture proposals, mechanism boundaries, trade-off analysis | Use a strong reasoning model. A human makes the final decision. |
| Implementer | Normal code changes with tests | Must run the build and report evidence. |
| Reviewer | Cross-model review of a diff or design | Use a different model family from the implementer when practical. |
| Test and docs | Test generation, documentation drafts, mechanical edits | Lower-cost models are acceptable. |

## Registry

| Role | Pinned model slug | Provider constraints | Context | Cost profile | Data policy | Known issues | Fallback |
| --- | --- | --- | --- | --- | --- | --- | --- |
| Architect | `<exact-slug>` | `<provider allowlist>` | `<tokens>` | `<low/medium/high>` | `<policy>` | `<notes>` | `<slug>` |
| Implementer | `<exact-slug>` | `<provider allowlist>` | `<tokens>` | `<low/medium/high>` | `<policy>` | `<notes>` | `<slug>` |
| Reviewer | `<exact-slug>` | `<provider allowlist>` | `<tokens>` | `<low/medium/high>` | `<policy>` | `<notes>` | `<slug>` |
| Test and docs | `<exact-slug>` | `<provider allowlist>` | `<tokens>` | `<low/medium/high>` | `<policy>` | `<notes>` | `<slug>` |

## Rules

- Pin exact model slugs. Do not rely on `latest` aliases as the only record.
- Record the actual model and provider that served the request in the PR. A fallback may have run instead of the requested model.
- Set OpenRouter key spend limits and expiration dates. Review usage monthly.
- Do not paste student personal data, secrets, robot credentials, or private team information into prompts.
- Check the provider data policy before approving a model for team use.
- A model that fails the evaluation tasks or violates the data policy is removed from the registry.
- The registry is reviewed each season and after any major model or provider change.
- A model never gets deploy, commit, push, or merge permission. Those are human actions.

## Adding a model

1. Run the evaluation tasks below with the candidate model.
2. Check its data policy and provider options.
3. Add a row with the exact slug, provider constraints, context, cost, data policy, known issues, and fallback.
4. Get approval from the agent workflow owner.
5. Announce the model and the role it is approved for.
6. Re-evaluate after a major model update or a change in provider.

## Evaluation tasks

Use a small, representative set of tasks. Score each on correctness, test pass, review comments, diff size, cost, and time.

1. Add a small mechanism with a safe state and a unit test.
2. Fix a failing test without weakening or deleting it.
3. Review a PR for safety, units, and test coverage.
4. Refactor a raw constant into a unit-safe constant and update the tests.
5. Add a command with correct requirements and a test.

Do not evaluate a model by asking it trivia. Evaluate it on the work the team actually does.

## Current status

No models are pinned yet. Populate this table before the first agent-assisted robot change. Until then, agents may use the team's default OpenRouter configuration, but the PR must still include provenance and verification evidence.

## Related documents

- [`../../AGENTS.md`](../../AGENTS.md)
- [`../standards/team-610-code-and-agent-standards.md`](../standards/team-610-code-and-agent-standards.md)
- [`tool-permissions.md`](tool-permissions.md)
- [`../../.opencode/opencode.json`](../../.opencode/opencode.json)