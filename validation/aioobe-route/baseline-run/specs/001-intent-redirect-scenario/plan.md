# Implementation Plan: Intent Redirect Scenario Pack

**Branch**: `001-intent-redirect-scenario` | **Date**: 2026-07-27 | **Spec**: `specs/001-intent-redirect-scenario/spec.md`

**Input**: Feature specification from `specs/001-intent-redirect-scenario/spec.md`

## Summary

Add `android.intent-redirect` as the second scenario in AMPKIT's
versioned scenario-pack. A single scan command covers all approved
scenarios; each scenario independently runs selector → AppShark →
judge. The key implementation work is: (1) AppShark IntentRedirect
rule + normalizer, (2) Semgrep intent-redirect source/sink/guard
heuristic rules, (3) IntentRedirectGuardEvaluator registered under
`intent-target-allowlist/v1`, (4) five intent-redirect fixtures
(vulnerable + safe + three guard counter-examples), and (5) acceptance
verification proving regression preservation + new-scenario four-fixture
gate.

## Technical Context

**Language/Version**: Python 3.11+

**Primary Dependencies**: aapt2 (Android SDK), JADX CLI 1.5.5, Semgrep
CE, AppShark JDK11 JAR (commit `60ab8911eabd6b93c0967dbcf634468d274402b0`)

**Storage**: Local filesystem + JSON/JSONL (no database)

**Testing**: pytest + 5-fixture E2E + fault injection + benchmark;
`scripts/verify_static_slice.sh` pattern extended for intent-redirect

**Target Platform**: macOS/Linux CLI

**Project Type**: CLI tool (`ampkit scan`)

**Performance Goals**: cold full P95 ≤ 300s per APK; fast stage
shared across scenarios; AppShark batches all selected rules in one
process per APK

**Constraints**: one AppShark process per APK; per-scenario
selector/judge; no network/no credentials; no Blackboard/Scheduler/
Agent loop; no AppShark source fork or IR modification

**Scale/Scope**: single APK, single user, single machine; two
scenarios in pack (deeplink-webview + intent-redirect)

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Principle | Gate Question | Pass Condition | Status |
|-----------|---------------|----------------|--------|
| I. Role Separation & Evidence Discipline | Intent-redirect Scanner produces only Facts (Manifest exported-activity + Semgrep source/sink/guard); no role produces a verdict directly; Judge does evidence admission; Guard evaluator proves all obligations before pruning | Intent-redirect normalizer outputs Facts not findings; judge() maps guard status to verdict via scenario config; evaluator must prove fail-closed + dominance before `proven` | ☑ |
| II. Regression Baseline & Fixture-Gated Expansion | Intent-redirect MUST pass five-fixture acceptance (vulnerable=actionable_static, safe=suppressed, 3 counter-examples=needs_review); adding it MUST NOT flip any deeplink-webview regression verdict | Run M0 regression fixtures with updated pack; all finding_id and verdict unchanged; intent-redirect fixtures pass independently | ☑ |
| III. Data Contract Backward Compatibility | FindingEnvelope v1 static fields unchanged; intent-redirect data in `extensions.intent_redirect` additive-only | No v1 field removed/renamed/re-typed; extensions are optional dict | ☑ |
| IV. Scenario Pack Governance | Pack carries semver (1.0.0 → 1.1.0 MINOR); IntentRedirect rule pre-reviewed on fixtures; `intent-target-allowlist/v1` pluggable via registry, no pipeline code change to swap | scenario-pack.json has version; guard evaluator registered by scenario_id; switching evaluator requires no change to pipeline.py | ☑ |
| V. Decision Integrity Rules | No regression verdict flip; failures labeled inconclusive not safe; finding identity uses stable_hash (class+method+sink API), no JADX line | Regression test proves no flip; AppShark incomplete → inconclusive with coverage_gaps; finding_id = stable_hash(sha256 + scenario_id + position + source + sink) | ☑ |

## Project Structure

### Documentation (this feature)

```text
specs/001-intent-redirect-scenario/
├── plan.md              # This file
├── research.md          # Phase 0 output
├── data-model.md        # Phase 1 output
├── quickstart.md        # Phase 1 output
├── contracts/           # Phase 1 output
│   ├── cli-profile.md
│   ├── scenario-pack-entry.md
│   ├── guard-evaluator-registry.md
│   └── finding-envelope-extensions.md
└── tasks.md             # Phase 2 output (/speckit-tasks)
```

### Source Code (repository root)

```text
ampkit_static/
├── __init__.py
├── cli.py               # --profile choices: static-m0, static-m1
├── pipeline.py           # scan_apk() multi-scenario loop (already done)
├── scenario_pack.py      # ScenarioPack loader (already done)
├── guard_evaluators.py   # + IntentRedirectGuardEvaluator registration

rules/
├── semgrep/
│   ├── static-m0.yml     # existing deeplink-webview rules
│   └── intent-redirect.yml  # NEW: source/sink/guard heuristic rules
├── appshark/
│   ├── DeepLinkWebView.json  # existing
│   └── IntentRedirect.json    # NEW: source→sink taint rule

scenario-pack.json        # + intent-redirect scenario entry (pack 1.1.0)

prototype/intent-redirect/
├── apks/
│   ├── vulnerable.apk
│   ├── safe.apk
│   ├── guard-ignored.apk
│   ├── attacker-allowlist.apk
│   └── wrong-branch.apk
├── src/                  # fixture source + build scripts
└── Makefile / build.sh

scripts/
├── verify_intent_redirect.sh   # NEW: 5-fixture acceptance
├── verify_regression.sh         # NEW: deeplink-webview unchanged
├── verify_static_slice.sh       # existing, extended
└── verify_contracts.sh          # existing, extended

tests/
└── test_static_m0.py            # + IntentRedirect guard evaluator tests
```

**Structure Decision**: Single project, matching existing layout.
New files added in the same directories as M0 counterparts.

## Complexity Tracking

No constitution violations requiring justification.
