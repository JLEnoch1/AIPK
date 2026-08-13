# Tasks: Intent Redirect Scenario Pack

**Input**: Design documents from `/specs/001-intent-redirect-scenario/`

**Prerequisites**: plan.md (required), spec.md (required), research.md, data-model.md, contracts/

**Tests**: Not explicitly requested in spec; test tasks limited to guard evaluator unit tests only.

**Organization**: Tasks grouped by user story for independent implementation and testing.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Pipeline code**: `ampkit_static/`
- **AppShark rules**: `rules/appshark/`
- **Semgrep rules**: `rules/semgrep/`
- **Guard evaluator**: `ampkit_static/guard_evaluators.py`
- **Scenario pack**: `scenario-pack.json` (project root)
- **Fixtures**: `prototype/intent-redirect/src/` and `prototype/intent-redirect/apks/`
- **Tests**: `tests/test_static_m0.py`
- **Acceptance scripts**: `scripts/`

## Constitution Tags

- `[I]` = Role Separation & Evidence Discipline
- `[II]` = Regression Baseline & Fixture-Gated Expansion
- `[IV]` = Scenario Pack Governance
- `[V]` = Decision Integrity Rules

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization — no tasks needed. M0 bootstrap already
provides JADX, Semgrep, AppShark, and aapt2. No new project structure required.

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Pipeline changes needed before ANY user story can be implemented.
These generalize the single-scenario pipeline for multi-scenario operation.

**⚠️ CRITICAL**: No user story work can begin until this phase is complete.

- [X] T001 [I] Extend `normalize_semgrep()` in `ampkit_static/pipeline.py` to add `scenario_id` field to each Fact dict, derived from the Semgrep rule_id prefix pattern `ampkit.android.{scenario_id}.{kind_suffix}`; fallback to `android.deeplink-webview` for legacy rules without prefix. Must not change existing Fact v1 fields (fact_id, kind, rule_id, anchor, evidence_ref, coverage_ref).
- [X] T002 [P] [IV] Extend `run_semgrep()` in `ampkit_static/pipeline.py` to accept a list of Semgrep rule file paths from the scenario-pack, combining all scenario rule files into one Semgrep invocation (`--config` accepts comma-separated paths). Must still produce a single results.json. Cache key must include hashes of ALL rule files, not just one.
- [X] T003 [IV] Extend `run_appshark()` in `ampkit_static/pipeline.py` to support multi-rule batching: collect all selected rule IDs across scenarios, construct `config.json5` `rules` field as comma-separated list of rule names, and set `rulePath` to `rules/appshark/` directory. `appshark_paths()` must extract per-scenario results using `scenario.appshark_category` and `scenario.appshark_rule_name` to partition the combined output. Must still run exactly one AppShark process per APK.
- [X] T004 [P] [IV] Add `static-m1` profile choice to `ampkit_static/cli.py` argparse `--profile` choices list (`["static-m0", "static-m1"]`). Keep default as `static-m0`. When `static-m1` is selected, `ScenarioPack.load()` reads the same `scenario-pack.json` which now contains both scenarios.
- [X] T005 [IV] Update `render_report()` in `ampkit_static/pipeline.py` to display findings grouped by scenario_id in the human-readable report. Show scenario section headers for each scenario present in findings. Keep the same per-finding display format as M0 (verdict, title, display location, guard status, remediation lines) unchanged for each individual finding. Scenario headers are ONLY added when multiple scenarios produce findings; with `--profile static-m0` (single scenario), the report output MUST be line-by-line identical to M0. With `--profile static-m1`, each scenario gets its own `## <scenario_id>` section header, and within each section the per-finding format matches M0 exactly.

**Stop condition guard tasks** (inline verification, not separate tasks):

- T001 MUST NOT break deeplink-webview Fact identity: run existing M0 fixtures and verify fact_id values unchanged. `[V]`
- T003 MUST NOT drop deeplink-webview taint paths: run existing M0 fixtures with multi-rule batch and verify DeepLinkWebView paths still extracted. `[II]`
- T003 MUST still enforce one AppShark process per APK: verify process_start_count = 1. `[II]`
- T005 MUST NOT change deeplink-webview finding display: run M0 fixtures with updated report and compare line-by-line. `[V]`

**Checkpoint**: Foundation ready — user story implementation can now begin in parallel.

---

## Phase 3: User Story 1 - Multi-Scenario Scan with Intent Redirect (Priority: P1) 🎯 MVP

**Goal**: Developer submits APK, single scan covers deeplink-webview + intent-redirect, produces aggregated report with intent-redirect FindingEnvelope.

**Independent Test**: Scan a vulnerable intent-redirect fixture APK with `--profile static-m1`; output contains FindingEnvelope with `scenario_id = "android.intent-redirect"`, `verdict = actionable_static`, and evidence chain from getIntent() to startActivity().

- [X] T006 [P] [I] [US1] Create AppShark IntentRedirect rule at `rules/appshark/IntentRedirect.json` with source `Activity.getIntent()` (Return kind), sink `Context.startActivity(Intent)` (TaintCheck p0), SliceMode=true, traceDepth=8, category=IntentRisk. Use Jimple method signatures, not Java source patterns.
- [X] T007 [P] [I] [US1] Create Semgrep intent-redirect heuristic rules in `rules/semgrep/static-m0.yml` (append to existing file): source rule `ampkit.android.intent-redirect.source` (pattern: `$ACTIVITY.getIntent()`), sink rule `ampkit.android.intent-redirect.sink` (pattern-either: `startActivity($INTENT)` and `$CTX.startActivity($INTENT)`), guard rules `ampkit.android.intent-redirect.guard-set-package` (`$INTENT.setPackage($PKG)`), `ampkit.android.intent-redirect.guard-set-component` (`$INTENT.setComponent($COMP)`), `ampkit.android.intent-redirect.guard-permission` (pattern-either: `enforcePermission(...)` and `checkPermission(...)`). All guard/source rules severity INFO; sink rule severity WARNING. No rule produces a verdict.
- [X] T008 [P] [I] [IV] [US1] Add `IntentRedirectGuardEvaluator` class to `ampkit_static/guard_evaluators.py` with `scenario_id = "android.intent-redirect"`, `policy = "intent-target-allowlist/v1"`. Implement `evaluate()` with six proof obligations: same_tainted_value, guard_seen, guard_result_controls_branch, fail_closed, allowlist_not_attacker_controlled, guard_dominates_sink. Use `parse_if_blocks()` and regex analysis from existing helpers. Register with `GuardEvaluator.register("android.intent-redirect", IntentRedirectGuardEvaluator)` at module level. Conservative fallback: any unproven obligation → status=seen_not_proven, proven=False, verdict=needs_review.
- [X] T009 [IV] [US1] Add `android.intent-redirect` scenario entry to `scenario-pack.json` per the contract in `specs/001-intent-redirect-scenario/contracts/scenario-pack-entry.md`. Set pack_id to `static-m0@1.1.0` (MINOR bump). Include all fields: scenario_id, title, semgrep_rules, appshark_rules (IntentRedirect, IntentRisk, SliceMode), selector (manifest_required=["exported_activity"], semgrep_required_kinds=["source","sink"], force_deep_on_coverage_degraded=true), guard (policy=intent-target-allowlist/v1, sink_method_signature, fail_closed_required=true, dominates_sink_required=true), verdicts (proven→suppressed, seen_not_proven→needs_review, not_seen→actionable_static), titles, remediation, inconclusive_title, inconclusive_remediation.
- [X] T010 [P] [I] [US1] Extend `judge()` in `ampkit_static/pipeline.py` to populate `extensions.intent_redirect` in FindingEnvelope for intent-redirect findings: add dict with entry_component_exported (boolean from manifest facts), target_intent_control ("tainted"/"constrained"/"unresolved"), target_allowlist (mirror guard.status), signature_permission ("not_proven"/"seen"/"proven"). Only present when scenario_id = "android.intent-redirect"; absent for deeplink-webview (backward compatible).

**Checkpoint**: At this point, `ampkit scan <apk> --profile static-m1` should produce
intent-redirect findings alongside deeplink-webview findings, though guard
evaluation may not yet handle all counter-example patterns correctly.

---

## Phase 4: User Story 2 - Guard Integrity on Intent Redirect (Priority: P2)

**Goal**: Intent redirect guard evaluator correctly distinguishes three guard counter-example types: ignored return value, attacker-controlled allowlist, and wrong branch. Each produces `needs_review` with `seen_not_proven`; none is suppressed.

**Independent Test**: Scan three guard counter-example fixtures; each produces verdict `needs_review` with guard.status `seen_not_proven`.

### Unit Tests for Guard Evaluator

- [X] T011 [P] [US2] Add IntentRedirectGuardEvaluator unit tests to `tests/test_static_m0.py`: test_proven_setPackage_fail_closed, test_guard_seen_but_result_not_controls_branch (guard-ignored), test_attacker_controlled_allowlist, test_wrong_branch_allow_reaches_sink, test_not_seen_no_guard, test_conservative_fallback_custom_validation.

### Implementation for Guard Evaluator Hardening

- [X] T012 [US2] Refine `IntentRedirectGuardEvaluator.evaluate()` in `ampkit_static/guard_evaluators.py` to correctly handle all three counter-example patterns: (1) guard-ignored: setPackage/isTargetAllowed called but return value not used to control startActivity branch → seen_not_proven; (2) attacker-controlled allowlist: setPackage argument derived from external input (getStringExtra, getDataString, getQueryParameter) → seen_not_proven with allowlist_not_attacker_controlled=False; (3) wrong branch: guard check passes into allow-branch that reaches startActivity while reject-branch is unreachable → seen_not_proven with fail_closed=False. Must pass all 6 unit tests from T011.

**Checkpoint**: Guard evaluator now correctly classifies all counter-example
patterns. Vulnerable fixture → actionable_static (not_seen), safe fixture →
suppressed (proven), three counter-examples → needs_review (seen_not_proven).

---

## Phase 5: User Story 3 - Regression Preservation (Priority: P3)

**Goal**: Adding intent-redirect does not change any deeplink-webview regression fixture verdict.

**Independent Test**: Run four deeplink-webview fixtures with `--profile static-m1`; compare all finding_id and verdict values against frozen M0 evidence; all must match exactly.

### Fixture Source Code

- [X] T013 [P] [US3] Write vulnerable fixture source code at `prototype/intent-redirect/src/vulnerable/`: exported Activity JumpActivity.java with `onCreate()` calling `getIntent()` → `startActivity(getIntent())` with no guard. AndroidManifest.xml with `android:exported="true"` and `<intent-filter>` with ACTION_VIEW. Build script `build.sh` with Gradle, fixed SDK, signing, and reproducible build flags.
- [X] T014 [P] [US3] Write safe fixture source code at `prototype/intent-redirect/src/safe/`: exported Activity with `getIntent()` → `intent.setPackage("trusted.package")` → `if (allowed) { startActivity(intent); } else { return; }` fail-closed guard. Same Manifest structure as vulnerable but different class name.
- [X] T015 [P] [US3] Write guard-ignored fixture source code at `prototype/intent-redirect/src/guard-ignored/`: exported Activity with `getIntent()` → `isTargetAllowed(intent)` call (guard seen) but return value unused → `startActivity(intent)` directly. Guard API is called but does not control the branch.
- [X] T016 [P] [US3] Write attacker-allowlist fixture source code at `prototype/intent-redirect/src/attacker-allowlist/`: exported Activity with `getIntent()` → `intent.setPackage(intent.getStringExtra("pkg"))` → `startActivity(intent)`. setPackage argument comes from external input (attacker-controlled).
- [X] T017 [P] [US3] Write wrong-branch fixture source code at `prototype/intent-redirect/src/wrong-branch/`: exported Activity with `getIntent()` → guard check `if (isTargetAllowed(intent)) { startActivity(intent); }` where reject branch is unreachable or dead code. Allow branch reaches sink.

### Fixture Build & Freeze

- [X] T018 [US3] Build all five fixture APKs and record SHA-256 hashes. Run `prototype/intent-redirect/build.sh` to build each APK. Verify each APK installs and the exported Activity launches correctly. Record SHA-256 in `prototype/intent-redirect/apks/sha256.txt`. Freeze build scripts and signing key for reproducibility.

### Regression Verification

- [X] T019 [II] [V] [US3] Extend `scripts/verify_static_slice.sh` to support `--profile static-m1` option (currently only supports `static-m0`). Run deeplink-webview fixtures with both `static-m0` and `static-m1`; compare finding_id and verdict for each fixture; assert exact match.
- [X] T020 [II] [V] [US3] Extend `scripts/verify_contracts.sh` to validate JSON schemas for both scenario_ids in findings.json. Verify scenario_id field presence, extensions.intent_redirect presence only for intent-redirect findings, and absence for deeplink-webview findings.
- [X] T021 [II] [V] [US3] Create `scripts/verify_intent_redirect.sh`: scan each of the five intent-redirect fixture APKs with `--profile static-m1`, verify verdict and guard.status match expected values per SC-001..003. Record evidence directory for each fixture.

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: Performance, documentation, and final regression verification.

- [X] T022 [II] [V] Extend `scripts/benchmark_static_m0.sh` to support `--profile static-m1`. Run cold/warm benchmarks with FIX-STD-001 on both profiles. Verify cold full P95 ≤ 300s for `static-m1` or document evidence of why target is not met. `[SC-006]`
- [X] T022a [II] [V] Extend `scripts/run_fault_matrix.sh` to support `--profile static-m1`. Run fault injection (jadx, semgrep, appshark-timeout, appshark-corrupt, oom) with intent-redirect fixture. Verify that intent-redirect findings degrade to `inconclusive` with `coverage_gaps` listed under each fault type. Must NOT produce "no finding = safe" conclusion for intent-redirect under any fault. `[SC-004]`
- [X] T023 [P] [V] Add `scenario_id` field to `normalize_semgrep()` unit test in `tests/test_static_m0.py`: verify intent-redirect rule_ids map to `android.intent-redirect` scenario_id; verify deeplink-webview rule_ids map to `android.deeplink-webview`; verify unknown rule_ids fallback to first_scenario().
- [X] T024 [P] [V] Run full M0 regression suite with `--profile static-m1`: `scripts/verify_static_slice.sh`, `scripts/verify_contracts.sh`, `scripts/run_fault_matrix.sh` (with `--profile static-m1`), `scripts/benchmark_static_m0.sh`. All existing deeplink-webview verdicts must match frozen M0 evidence exactly.
- [X] T025 [P] Update `ampkit_static/__init__.py` version to `0.2.0` (MINOR: new scenario).

---

## Dependencies & Execution Order

### Phase Dependencies

- **Foundational (Phase 2)**: No dependencies — can start immediately. MUST complete before user stories.
- **US1 (Phase 3)**: Depends on Phase 2 completion. T006/T007/T008/T010 can run in parallel after T001→T002→T003 chain is done.
- **US2 (Phase 4)**: Depends on T008 (guard evaluator skeleton). Can start after Phase 3 checkpoint.
- **US3 (Phase 5)**: Depends on T008 (guard evaluator) for fixture verdict correctness. T013-T017 can start in parallel after Phase 2.
- **Polish (Phase 6)**: Depends on all user stories being complete.

### Task Dependency Chain

```text
T001 → T002 → T003 → T004 → T005  (Foundational, sequential)
T006, T007, T008, T010             (US1, parallel after Foundational)
T009                                (US1, after T003 and T008 ready)
T011 → T012                         (US2, after T008)
T013-T017 → T018                    (US3 fixtures, parallel after Foundational)
T019-T021                           (US3 verification, after T008 + T018)
T022-T025                           (Polish, after all stories)
```

### Within Each User Story

- Guard evaluator skeleton before guard hardening
- Fixture source before fixture build
- Verification scripts after fixtures built and pipeline ready

### Parallel Opportunities

```text
# After Foundational complete, launch US1 + US3 fixtures together:
Task: "T006 IntentRedirect rule"   # rules/appshark/
Task: "T007 Semgrep rules"         # rules/semgrep/
Task: "T008 Guard evaluator"       # ampkit_static/guard_evaluators.py
Task: "T013-T017 Fixture sources"  # prototype/intent-redirect/src/
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 2: Foundational (T001-T005)
2. Complete Phase 3: US1 core (T006-T010)
3. **STOP and VALIDATE**: Scan vulnerable intent-redirect fixture with `--profile static-m1`; verify intent-redirect FindingEnvelope appears in output alongside deeplink-webview findings
4. Verify M0 regression still passes with `--profile static-m1`

### Incremental Delivery

1. Foundational → US1 core → validate fixture
2. US2 guard hardening → validate counter-examples
3. US3 fixtures + regression → validate regression preservation
4. Polish → performance benchmark + final regression suite

---

## Notes

- `[P]` tasks = different files, no dependencies
- `[Story]` label maps task to specific user story for traceability
- `[I]/[II]/[IV]/[V]` = constitution principle tags for governance tracking
- No src/ directory — project uses `ampkit_static/` as main code directory
- No new acceptance scripts — extending existing M0 scripts
- Dynamic/AI/cross-APK explicitly excluded
- AppShark source fork/IR modification excluded
