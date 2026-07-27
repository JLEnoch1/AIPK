<!--
Sync Impact Report
- Version change: 1.0.0 → 1.1.0 (MINOR: material expansion of Principle II fixture gate definition)
- Modified principles:
  - II. Regression Baseline & Fixture-Gated Expansion (expanded fixture gate to include guard counter-example class)
- Added sections: none
- Removed sections: none
- Templates requiring updates:
  - .specify/templates/plan-template.md ✅ (Constitution Check table already generic)
  - .specify/templates/spec-template.md ✅ (Constitution Compliance section already generic)
  - .specify/templates/tasks-template.md ✅ (Constitution tags already generic)
- Follow-up TODOs: none
-->

# AMPKIT Constitution

## Core Principles

### I. Role Separation & Evidence Discipline

Scanner MUST produce only Facts (static observations extracted from
APK); Agent MUST submit only Intents (proposed verification actions);
Judge MUST perform evidence admission (decide which facts and runtime
observations qualify as admissible evidence); Guard MUST prove all
obligations before pruning — a finding MUST NOT be suppressed unless
every guard condition is demonstrably met.

Rationale: Without role separation, a scanner hit is easily mistaken
for a confirmed vulnerability; without Guard proof-of-obligation,
pruning becomes invisible suppression. The four-role discipline
ensures every conclusion traces through Fact → Intent → Evidence →
Admission, making the pipeline auditable and falsifiable.

### II. Regression Baseline & Fixture-Gated Expansion

The M0-frozen `android.deeplink-webview` scenario MUST serve as the
regression baseline. Every new scenario MUST pass fixture-gated
acceptance before entering the active scenario pack. The fixture gate
requires four verdict-class fixtures (vulnerable fixture confirmed,
safe fixture suppressed, environment failure inconclusive, and
coverage-gaps explicitly listed) AND guard counter-example fixtures
for every guard state the scenario produces (each counter-example
MUST yield `needs_review` with `seen_not_proven`; none MUST be
suppressed). No scenario MUST be added that causes a previously
correct regression verdict to flip.

Rationale: Adding scenarios without fixture validation risks
regression — a new rule or guard could misclassify a previously
correct verdict. The verdict-class fixtures guarantee baseline
correctness; guard counter-example fixtures guarantee that no
guard pattern can cause invisible suppression. Together they
ensure new coverage does not degrade existing quality.

### III. Data Contract Backward Compatibility

FindingEnvelope v1 static facts MUST remain immutable once emitted;
the dynamic layer MUST only append evidence records. No field in the
v1 static contract MUST be removed, renamed, or re-typed across
versions. New fields MUST be additive and optional.

Rationale: Downstream consumers (reports, audit logs, comparison
tools) rely on the v1 schema. Breaking the static contract forces
all consumers to re-validate; additive-only changes preserve backward
compatibility while allowing the evidence chain to grow.

### IV. Scenario Pack Governance

The scenario pack MUST carry a semver version; rules MUST undergo
pre-review (logic review + fixture test) before inclusion; guard
policies MUST be pluggable (swap a guard rule without modifying
pipeline code). The scenario-pack version MUST be recorded in every
FindingEnvelope and report output.

Rationale: Versioned scenario packs enable reproducible audits and
rollback. Pre-review prevents untested rules from reaching production.
Pluggable guard policies allow domain experts to tune admission
criteria without touching core pipeline code.

### V. Decision Integrity Rules

- Adding a new scenario MUST NOT break existing regression verdicts.
- A downgrade or tool failure MUST NOT be misread as safety — the
  system MUST label inconclusive and coverage-gaps explicitly.
- Finding identity MUST NOT depend on JADX line numbers (use
  stable_hash of class + method + sink call instead).

Rationale: Regression integrity ensures the system's guarantees
compound rather than erode. The inconclusive/coverage-gaps rule
prevents the most dangerous misinterpretation: assuming "we couldn't
verify" means "it's safe." Stable identity removes the fragility of
line-number-based deduplication across JADX versions.

## Operational Boundaries

- **Scope**: Only test APKs owned by the deploying enterprise; test
  accounts and devices MUST be explicitly authorized per run.
- **Safety**: All verification MUST be non-destructive; the system
  MUST NOT execute data deletion, persistent modification, denial of
  service, credential harvesting, or out-of-scope backend probes.
- **Intent control**: Every Intent MUST pass target, parameter,
  authorization scope, and side-effect checks before Worker execution;
  all actions and results MUST leave an audit trail.
- **Environment isolation**: AppShark MUST run as an isolated
  subprocess; the pipeline MUST NOT embed upstream source code.

## Quality & Acceptance Gates

- **Exit gate**: All PAC and SAT tests MUST pass; no blocking unknowns
  MUST remain; guard pruning MUST demonstrate zero mis-suppression on
  regression fixtures; gated recall MUST reach 100%.
- **Stop conditions**: Guard mis-suppression, fast-gate path loss,
  JADX-line identity, AppShark OOM/restart, false-negative skip
  without coverage, and unauthorized scope expansion MUST each trigger
  an immediate stop and investigation.
- **5-minute target**: The full scan pipeline MUST complete within 5
  minutes on regression fixtures under nominal conditions.
- **Reproducibility**: One-command execution MUST be replayable; every
  conclusion MUST trace to APK hash, command, input, timestamp, raw
  tool output, and Judge rule version.

## Governance

This constitution supersedes all other practices and ad-hoc decisions.
Amendments MUST include: a written proposal, version bump rationale
(MAJOR for principle removal/redefinition, MINOR for new principle or
material expansion, PATCH for clarification), approval by the project
owner, and a migration plan for affected artifacts. Every spec, plan,
and task MUST verify compliance against current principles before
advancing. Use `.specify/memory/constitution.md` for runtime
constitution reference.

**Version**: 1.1.0 | **Ratified**: 2026-07-27 | **Last Amended**: 2026-07-27
