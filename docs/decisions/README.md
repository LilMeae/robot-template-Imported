# Architecture Decision Records

An Architecture Decision Record (ADR) captures a decision, the context around it, and its consequences. Use one when the team makes a choice that future members or models are likely to question.

## When to write an ADR

Write an ADR for choices such as:

- Adopting an IO layer or a logging framework.
- Choosing AdvantageKit, WPILib DataLog, or Epilogue.
- Choosing a path planner, vision system, or drive train architecture.
- Changing the build, test, or deployment toolchain.
- Changing the agent workflow or model policy.
- Accepting a significant trade-off.

Do not write an ADR for routine code changes.

## Naming

Use `NNNN-short-title.md`, for example `0004-adopt-advantagekit.md`. Number sequentially.

## Template

```markdown
# ADR-NNNN: Title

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

## Index

| ADR | Status | Decision |
| --- | --- | --- |
| [0001](0001-adopt-agent-contract.md) | Accepted | Use a repository-enforced agent contract with human gates. |
| [0002](0002-adopt-wpilib-2027-commands-v3.md) | Proposed | Use WPILib 2027, Commands v3 mechanisms, and OpModes. |
| [0003](0003-adopt-io-layer.md) | Proposed | Give every mechanism an AdvantageKit-style IO layer. |