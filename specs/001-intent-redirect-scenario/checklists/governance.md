# Security-Scanning Governance Checklist: Intent Redirect Scenario Pack

**Purpose**: Validate the completeness, clarity, consistency, and measurability of requirements governing evidence discipline, decision integrity, scenario-pack governance, and data contract backward compatibility for the intent-redirect scenario addition.
**Created**: 2026-07-27
**Feature**: [spec.md](../spec.md)
**Depth**: Review-level (PR gate) — reviewer uses during spec/plan review; author self-checks before submission
**Focus**: Evidence discipline & decision integrity + scenario governance & backward compatibility (combined)

**Note**: This checklist tests the REQUIREMENTS THEMSELVES — not whether the implementation works. Every item asks whether a requirement is well-specified, complete, unambiguous, or measurable.

## Evidence Discipline & Role Separation

- [ ] CHK001 Are the boundary conditions for what constitutes a "Fact" (vs. a verdict) explicitly defined for intent-redirect Semgrep rules, matching the M0 pattern where Semgrep severity INFO = Fact and WARNING = signal-but-not-verdict? [Clarity, Spec §FR-004a]
- [ ] CHK002 Is the requirement that Semgrep intent-redirect rules MUST NOT produce verdicts directly specified with enough specificity to prevent accidental severity misuse (e.g., a developer setting severity ERROR)? [Completeness, Spec §FR-004a]
- [ ] CHK003 Are the conditions under which AppShark's IntentRedirect rule output is treated as a "Fact" (taint path observation) vs. a "finding" (admitted evidence) explicitly documented, preventing confusion between engine output and Judge admission? [Clarity, Gap]
- [ ] CHK004 Is the requirement that the Intent redirect guard evaluator MUST prove ALL six obligations before marking `proven` specified with explicit enumeration of each obligation (same_tainted_value, guard_seen, guard_result_controls_branch, fail_closed, allowlist_not_attacker_controlled, guard_dominates_sink)? [Completeness, Spec §FR-006, Contract §guard-evaluator-registry.md]
- [ ] CHK005 Is the conservative fallback rule ("seen_not_proven → needs_review, never suppressed") stated for intent-redirect with the same explicitness as it is for deeplink-webview, including the rationale that unmodelable custom validation cannot be silently pruned? [Consistency, Spec §FR-006, Assumptions]
- [ ] CHK006 Are the exact API patterns recognized by IntentRedirectGuardEvaluator (setPackage, setComponent, resolveActivity, enforcePermission, checkPermission) enumerated in the requirements, not left as "custom validation methods" without definition? [Clarity, Spec §FR-006, Contract §guard-evaluator-registry.md]
- [x] CHK007 Is the boundary between "guard_seen" and "guard_result_controls_branch" clearly specified for intent-redirect — i.e., does calling setPackage count as guard_seen, or must the evaluator also prove the setPackage argument controls the startActivity branch? [Ambiguity, Spec §FR-006] → **Resolved**: FR-006 now explicitly states that calling setPackage counts as guard_seen but does NOT automatically satisfy guard_result_controls_branch — the evaluator must prove the setPackage result reaches startActivity and the target package is not attacker-controlled.

## Decision Integrity & Verdict Mapping

- [ ] CHK008 Is the verdict mapping (proven → suppressed, seen_not_proven → needs_review, not_seen → actionable_static) specified identically for both deeplink-webview and intent-redirect, ensuring no scenario-specific verdict divergence exists that could confuse downstream consumers? [Consistency, Spec §FR-003 vs. scenario-pack.json]
- [ ] CHK009 Is the requirement that `inconclusive` findings MUST include explicit `coverage_gaps` listing specified with enough detail to define what constitutes a coverage gap (e.g., "AppShark timeout" vs. "Semgrep parse error on entry class")? [Clarity, Spec §FR-010, Edge Cases]
- [ ] CHK010 Is the prohibition against interpreting "no finding = safe" stated for intent-redirect with the same force as M0, including the explicit rule that a selector skip (no exported Activity with getIntent→startActivity) produces "scenario skipped" audit trail, not a safety conclusion? [Completeness, Spec §FR-010, Edge Cases]
- [ ] CHK011 Is the finding identity formula (stable_hash of artifact_sha256 + scenario_id + position + source + sink) specified for intent-redirect with explicit exclusion of JADX line numbers, matching the M0 formula in FR-009? [Consistency, Spec §FR-009, Constitution V]
- [ ] CHK012 Is the dedup key (scenario_id + source semantic anchor + sink semantic anchor) specified for intent-redirect with enough detail to handle the case where the same exported Activity appears as source in both deeplink-webview and intent-redirect findings — are the two findings guaranteed to have different dedup keys? [Clarity, Clarification Q1 answer]
- [ ] CHK013 Is the requirement that AppShark batch completion MUST be verified per rule (not just per process) specified, given that both DeepLinkWebView and IntentRedirect rules run in a single AppShark process? [Completeness, Spec §FR-013, Edge Cases]

## Scenario-Pack Governance & Versioning

- [ ] CHK014 Is the scenario-pack version bump type (MINOR: 1.0.0 → 1.1.0) specified with explicit rationale matching the constitution versioning rules (MINOR for new principle/section, which maps to new scenario)? [Clarity, Spec Assumptions, Constitution IV]
- [ ] CHK015 Is the requirement that every FindingEnvelope and report MUST record the scenario-pack version specified with enough detail to define where the version appears (e.g., run.json tool_lock.scenario_pack field, finding.schema_version, report header)? [Completeness, Spec §FR-002]
- [ ] CHK016 Is the rule pre-review requirement (IntentRedirect AppShark rule + Semgrep rules tested on fixture APKs before pack inclusion) specified with enough detail to define what "tested" means (e.g., fixture verdicts match expected, SHA-256 fixed)? [Clarity, Spec Assumptions, Constitution IV]
- [ ] CHK017 Is the pluggability requirement for guard policies (intent-target-allowlist/v1 swap without pipeline code change) specified with enough detail to define what constitutes a "pipeline code change" — e.g., does adding a new evaluator class and register() call count as a pipeline change, or is it allowed? [Ambiguity, Spec §FR-007]
- [ ] CHK018 Is the selector gating requirement for intent-redirect (Manifest exported_activity + Semgrep source/sink) specified with explicit mapping to the `selector.manifest_required` and `selector.semgrep_required_kinds` fields in scenario-pack.json? [Traceability, Spec §FR-004, Contract §scenario-pack-entry.md]
- [x] CHK019 Is the `exported_activity` Manifest fact definition specified — does it require `android:exported=true` on an Activity, or does it also include implicitly exported Activities (no explicit exported attribute but intent-filter present)? [Clarity, Spec §FR-004, Gap] → **Resolved**: FR-004 now explicitly defines exported_activity: true when `android:exported="true"` is set OR when an Activity has an `<intent-filter>` without explicit `android:exported="false"` (Android implicit-export rule). Activities with explicit `android:exported="false"` are excluded even with intent-filters.

## Data Contract Backward Compatibility

- [ ] CHK020 Is the requirement that no v1 FindingEnvelope field is removed, renamed, or re-typed stated for intent-redirect with a concrete enumeration of which fields are v1 (finding_id, scenario_id, verdict, evidence_level, artifact_sha256, entry, source, sink, guard, coverage_gaps, evidence_refs)? [Completeness, Spec §FR-008, Constitution III]
- [ ] CHK021 Are the extensions.intent_redirect fields (entry_component_exported, target_intent_control, target_allowlist, signature_permission) specified with explicit type definitions (boolean vs. string enum) and allowed values? [Clarity, Contract §finding-envelope-extensions.md]
- [ ] CHK022 Is the requirement that extensions are optional (absent for deeplink-webview findings) specified with enough detail to confirm backward compatibility for downstream consumers that don't know about extensions.intent_redirect? [Completeness, Spec §FR-008, Contract §finding-envelope-extensions.md]
- [x] CHK023 Is the Fact v1 `scenario_id` additive field specified with enough detail to define its derivation rule (rule_id prefix → scenario_id mapping), including how legacy deeplink-webview rules without the prefix are handled? [Clarity, Research §R5, Gap] → **Resolved**: New FR-009a specifies the derivation rule: extract `ampkit.android.{scenario_id}.{kind_suffix}` pattern from rule_id; if no prefix match, fall back to first_scenario() default. This is now in the spec's FR section, not just research.
- [ ] CHK024 Is the requirement that the extensions.intent_redirect fields are additive-only across future versions specified, matching the same backward compatibility discipline as v1 static fields? [Consistency, Constitution III, Contract §finding-envelope-extensions.md]

## Regression Preservation & Fixture Governance

- [ ] CHK025 Is the regression preservation requirement (FR-011: "adding intent-redirect MUST NOT change any deeplink-webview regression fixture verdict") specified with enough detail to define what "change" means — does a finding_id string change count, or only verdict flips? [Clarity, Spec §FR-011, SC-005]
- [ ] CHK026 Is SC-005's requirement "no finding_id change" for deeplink-webview regression fixtures specified with enough precision to define what finding_id formula is being compared (the same stable_hash formula as M0)? [Traceability, Spec §SC-005, Constitution V]
- [ ] CHK027 Are the intent-redirect fixture naming conventions specified (FIX-IR-VULN-001, FIX-IR-SAFE-001, FIX-IR-GUARD-IGNORED-001, etc.) with explicit mapping to the fixture governance assumptions? [Consistency, Spec Assumptions, Clarification Q3]
- [ ] CHK028 Is the requirement that each fixture APK has fixed SHA-256, fixed build commands, and reproducible build specified for intent-redirect, matching the same governance as M0 fixtures? [Completeness, Spec Assumptions]
- [ ] CHK029 Is the requirement for a dedicated regression verification script (verify_regression.sh) that compares deeplink-webview findings with frozen M0 evidence specified with enough detail to define the comparison method (finding_id + verdict exact match)? [Completeness, Plan §Source Code, Quickstart §V2]

## Edge Cases & Exception Flows

- [ ] CHK030 Are requirements defined for what happens when the Intent-redirect selector is skipped on an APK with no exported Activities — does the output include an explicit "scenario skipped" audit record in coverage.json? [Completeness, Edge Cases, Gap]
- [ ] CHK031 Are requirements defined for the case where AppShark finds a taint path for Intent redirect but the path is incomplete or rule-dropped — is the finding guaranteed to be `inconclusive` with the specific coverage_gap listed (e.g., "IntentRedirect rule dropped")? [Completeness, Edge Cases, Spec §FR-010]
- [x] CHK032 Are requirements defined for what happens when two scenarios produce findings with the same source anchor on the same exported Activity — is the requirement for independent, non-merged findings (Clarification Q1) specified in the FR section, not just in the Clarifications session? [Consistency, Clarification Q1 vs. Spec §FR-009] → **Resolved**: FR-009 now explicitly states findings MUST NOT be merged even when the same exported Activity appears as source in both scenarios; dedup key is scenario_id + source anchor + sink anchor, ensuring different scenario_ids produce different keys.
- [ ] CHK033 Are requirements defined for the case where Semgrep parse errors occur specifically on the intent-redirect entry class — does the selector force_deep for intent-redirect independently of deeplink-webview's selector decision? [Clarity, Edge Cases, Spec §FR-010]

## Assumptions & Dependencies Validation

- [ ] CHK034 Is the assumption that Intent redirect targets only exported Activities (not Services or Broadcast Receivers) validated as a deliberate scope boundary, not an accidental omission — i.e., is there an explicit "not included" statement? [Completeness, Spec Assumptions]
- [ ] CHK035 Is the assumption that the AppShark IntentRedirect rule is pre-reviewed and tested on fixtures before pack inclusion stated as a gating requirement (blocks pack inclusion), not just a process note? [Clarity, Spec Assumptions, Constitution IV]
- [ ] CHK036 Is the dependency on aapt2 Manifest parsing for `exported_activity` fact documented, including the fallback behavior if aapt2 is unavailable (does the selector degrade to force_deep or mark inconclusive)? [Dependency, Spec §FR-004, Gap]

## Notes

- Check items off as completed: `[x]`
- Add findings inline (e.g., "Found: FR-006 lists 3 guard types but contract lists 6 proof obligations — gap identified")
- Items are numbered CHK001–CHK036 for cross-reference
- This checklist complements (not replaces) the existing `requirements.md` general quality checklist
- Recommended usage: author self-checks before submitting spec/plan for review; reviewer validates during PR review
