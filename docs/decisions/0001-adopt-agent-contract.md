# ADR-0001: Adopt a Repository-Enforced Agent Contract

- Status: Accepted
- Date: 2026-11-04
- Owners: Programming leadership

## Context

Team 610 uses OpenRouter so members can work with different models. Without a shared contract, each model tends to invent its own workflow, style, and safety assumptions. That creates inconsistent code, noisy reviews, and risk around the robot.

Prompts alone are not enforcement. A model can ignore a prompt, especially when the context is large or the task is ambiguous. The team needs a single source of truth and deterministic gates that do not depend on the model.

## Decision

1. `AGENTS.md` is the canonical, tool-agnostic agent contract.
2. Tool-specific files (`CLAUDE.md`, `.cursor/rules/`, Copilot instructions) are thin pointers, not copies.
3. Tool permissions in `.opencode/opencode.json` block deploy, commit, push, history rewrite, secret access, and other destructive actions. Other clients must apply equivalent restrictions.
4. CI is the neutral arbiter: `spotlessCheck`, `build`, and tests run for every PR.
5. Humans commit, push, deploy, merge, and change build, CI, vendor, or hardware configuration.
6. Agents provide evidence: commands run, output, files changed, and remaining risk.
7. Agent-assisted PRs record model, provider, prompt version, tools, session, and limitations.
8. Cross-model review is encouraged for non-trivial changes.
9. Tests and safety behavior may not be weakened to make CI pass.

## Consequences

Positive:

- Any approved model can contribute without changing the procedure.
- Review focuses on behavior and safety instead of style.
- Failures are caught by CI rather than by the robot.
- Agent work is auditable.
- Deploy risk is owned by a human with a checklist.

Negative:

- More up-front setup and documentation.
- Some tasks require a human gate and therefore take longer.
- The team must maintain the standard and the model registry.
- Tool permissions must be kept in sync across clients.

## Alternatives considered

- **Per-model prompts only.** Rejected: they drift, duplicate, and cannot be enforced.
- **No agents.** Rejected: the team wants to use multiple models and benefit from the productivity gain.
- **Fully autonomous agents with deploy access.** Rejected: unacceptable physical and safety risk.
- **A single shared API key and no provenance.** Rejected: no audit trail, no cost control, and no way to compare models.

## Validation

- CI is required on `main` and passes on every PR.
- Agent-assisted PRs include provenance and verification evidence.
- The team reviews the standard before each kickoff.
- Incidents are reviewed for process gaps, not just code defects.
- The model registry is reviewed each season and after any model change.