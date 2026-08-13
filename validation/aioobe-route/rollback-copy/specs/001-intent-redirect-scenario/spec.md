# Feature Specification: Intent Redirect Scenario Pack

**Feature Branch**: `001-intent-redirect-scenario`

**Created**: 2026-07-27

**Status**: Draft

**Input**: User description: "研发工程师提交 APK 到 AMPKIT，系统自动检测多个安全场景并给出聚合整改报告。首个新增场景为 Intent 重定向漏洞——exported Activity 接收外部 Intent，tainted Intent 对象通过 startActivity 传递到非预期组件。"

## Clarifications

### Session 2026-07-27

- Q: What happens when the same source anchor appears in findings from two different scenarios (e.g., an exported Activity that is both a deeplink-webview source and an intent-redirect source)? → A: Independent findings per scenario; shared source anchors when overlap occurs, but each finding has distinct scenario_id, sink anchor, guard status, and verdict. Dedup key is scenario_id + source semantic anchor + sink semantic anchor.
- Q: Should Semgrep fast-scan rules for intent-redirect be required (gating selector) or optional (supplementary facts)? → A: Required — selector gates on Manifest exported-activity facts + Semgrep source/sink facts for intent-redirect, mirroring the deeplink-webview selector pattern.
- Q: Should the three guard counter-example types (ignored return value, attacker-controlled allowlist, wrong branch) be three separate APK fixtures or fewer combined fixtures? → A: Three separate APK fixtures — FIX-IR-GUARD-IGNORED, FIX-IR-ATTACKER-ALLOWLIST, FIX-IR-WRONG-BRANCH. Each isolates one counter-example type for independent verification, following the M0 fixture pattern.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Multi-Scenario Scan with Intent Redirect Detection (Priority: P1)

研发工程师提交一个企业自有 APK，选择批准的 scenario profile。
系统对 APK 执行一次扫描，覆盖 scenario-pack 中的全部已批准场景
（当前为 deeplink-webview 和 intent-redirect），每个场景独立走
selector/appshark/judge 流程。所有场景的 findings 合入同一份聚合
报告。研发无需为每个场景单独触发扫描或理解底层工具差异。

**Why this priority**: This is the core value — a single scan action
producing multi-scenario coverage. Without multi-scenario orchestration,
each new scenario would require separate invocations and manual
cross-referencing, which contradicts the product's "one-click" promise.

**Independent Test**: Submit a APK containing an Intent redirect
vulnerability (tainted getIntent → startActivity). Verify that the
scan output contains a FindingEnvelope with scenario_id
`android.intent-redirect`, verdict `actionable_static`, and a
complete evidence chain from Manifest entry to taint sink.

**Acceptance Scenarios**:

1. **Given** an APK with an exported Activity that receives an
   external Intent and passes its tainted object to startActivity
   without guard, **When** the engineer runs a single scan command,
   **Then** the report contains an `actionable_static` finding under
   `android.intent-redirect` with source anchor at getIntent(),
   sink anchor at startActivity(), and guard.status = not_seen.

2. **Given** an APK with an exported Activity that calls
   setPackage/setComponent on the received Intent before
   startActivity, and the allowlist is fail-closed and dominates
   the sink, **When** the engineer runs a single scan command,
   **Then** the Intent redirect finding has guard.status = proven
   and verdict = suppressed.

3. **Given** an APK that contains both a deeplink-webview path and
   an intent-redirect path, **When** the engineer runs a single scan,
   **Then** the report contains findings under both scenario_ids,
   each independently judged, and neither scenario's verdict
   interferes with the other.

---

### User Story 2 - Guard Integrity on Intent Redirect (Priority: P2)

研发工程师收到 Intent redirect findings where a guard pattern
exists but is insufficient. The system correctly distinguishes
three guard states: proven (allowlist fail-closed and dominates
sink), seen_not_proven (guard API called but result not proven
to control the sink branch), and not_seen (no guard pattern
found). A finding with seen_not_proven MUST appear as
`needs_review`, not as `suppressed`, to prevent invisible
suppression.

**Why this priority**: Guard integrity is the constitution's core
discipline (Principle I & V). Mis-classifying a weak guard as safe
is the most dangerous error the system can make.

**Independent Test**: Submit three Intent redirect fixtures:
vulnerable (no guard), safe (proven fail-closed allowlist), and
guard-ignored (allowlist return value unused). Verify that verdicts
are actionable_static, suppressed, and needs_review respectively.

**Acceptance Scenarios**:

1. **Given** an APK where an Intent redirect path has an allowlist
   whose return value is not used to control the startActivity
   branch, **When** the scan completes, **Then** the finding has
   guard.status = seen_not_proven and verdict = needs_review.

2. **Given** an APK where an Intent redirect path has an
   attacker-controlled allowlist (e.g., host from external input),
   **When** the scan completes, **Then** the finding has
   guard.status = seen_not_proven and verdict = needs_review.

3. **Given** an APK where the Intent redirect allowlist checks
   the wrong branch (allow branch reaches sink while reject branch
   is unreachable), **When** the scan completes, **Then** the
   finding has guard.status = seen_not_proven and verdict =
   needs_review.

---

### User Story 3 - Regression Preservation (Priority: P3)

After adding the intent-redirect scenario to the scenario-pack,
the engineer re-runs the scan on the same deeplink-webview
regression fixtures that passed M0 acceptance. All four M0
fixture verdicts remain identical to their previously recorded
results. No new scenario, rule, or guard policy causes a
previously correct verdict to flip.

**Why this priority**: Regression preservation is a constitution
non-negotiable (Principle II & V). Without it, every new scenario
risks eroding existing guarantees.

**Independent Test**: Run the scan with the updated scenario-pack
on the four deeplink-webview fixtures (FIX-VULN-001, FIX-SAFE-001,
FIX-GUARD-IGNORED-001, FIX-GUARD-WRONG-BRANCH-001). Compare every
finding_id and verdict against the frozen M0 evidence. All must
match.

**Acceptance Scenarios**:

1. **Given** the four deeplink-webview regression fixtures and an
   updated scenario-pack containing both deeplink-webview and
   intent-redirect, **When** the engineer runs a scan, **Then**
   all deeplink-webview finding identities and verdicts match the
   frozen M0 evidence exactly (no flip, no new suppressed finding).

2. **Given** an APK with no Intent redirect entry (no exported
   Activity passing getIntent() to startActivity), **When** the
   scan runs with the updated scenario-pack, **Then** no
   intent-redirect finding is produced and the deeplink-webview
   findings are unchanged.

---

### Edge Cases

- What happens when AppShark finds a taint path for Intent redirect
  but the path is incomplete (e.g., timeout or rule dropped)? The
  finding MUST be `inconclusive` with coverage_gaps listed, not
  labeled as safe.
- What happens when JADX or Semgrep has parse errors on the Intent
  redirect entry class? The selector MUST force deep analysis or
  mark the finding as `inconclusive`; degraded coverage MUST NOT
  produce a "no finding = safe" conclusion.
- What happens when a single APK has both deeplink-webview and
  intent-redirect findings, and AppShark runs both rule batches
  in one process? The findings MUST remain independent per
  scenario; batch completion MUST be verified for each rule.
- What happens when the Intent redirect guard uses a custom
  validation method that the evaluator cannot model? The finding
  MUST be `needs_review`, not `suppressed`.
- What happens when finding identity is computed and the APK has
  multiple exported Activities each with a separate startActivity
  sink? Each distinct source-sink anchor pair MUST produce a
  separate finding, deduplicated by semantic anchors, not by
  JADX line numbers.
- What happens when the same exported Activity is both a
  deeplink-webview source (receives DeepLink URL) and an
  intent-redirect source (forwards received Intent)? Each scenario
  MUST produce its own independent finding; the two findings share
  the source anchor but have distinct scenario_id, sink anchor,
  guard status, and verdict. They MUST NOT be merged.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: System MUST accept a single APK and produce findings
  for all scenarios in the active scenario-pack in one scan run.
- **FR-002**: System MUST load the scenario-pack from a versioned
  configuration file; the pack MUST carry a semver version and the
  version MUST appear in every FindingEnvelope and report output.
- **FR-003**: System MUST execute the selector/appshark/judge
  pipeline independently per scenario, using scenario-specific
  selector criteria, deep rule IDs, and guard policies.
- **FR-004**: For `android.intent-redirect`, the selector MUST
  identify exported Activities that receive external Intent data
  (via getIntent/getIntent extras) and have reachable
  startActivity calls. The selector MUST gate on both Manifest
  exported-activity facts and Semgrep source/sink facts for
  intent-redirect (mirroring the deeplink-webview selector pattern);
  Semgrep intent-redirect rules are REQUIRED, not optional.
  The `exported_activity` Manifest fact MUST be true when the
  Activity has `android:exported="true"` explicitly set, OR when
  it has an `<intent-filter>` element without an explicit
  `android:exported="false"` (Android's implicit-export rule for
  activities with intent-filters, per Android SDK documentation).
  Activities with explicit `android:exported="false"` MUST NOT
  be marked as exported, even if they contain intent-filters.
- **FR-004a**: New Semgrep fast-scan rules MUST be added for
  intent-redirect source (getIntent/getIntent extras on exported
  Activities), sink (startActivity), and guard-like APIs
  (setPackage, setComponent, signature-level permission checks).
  These rules MUST produce Facts with kind = source/sink/guard
  and MUST NOT produce verdicts directly.
- **FR-005**: For `android.intent-redirect`, the deep analysis
  MUST run the IntentRedirect AppShark rule to produce taint
  paths from getIntent() source to startActivity() sink.
- **FR-006**: The Intent redirect guard evaluator MUST check
  package/component allowlists (setPackage, setComponent),
  signature-level permissions on the entry, and custom validation
  methods. A guard MUST only be marked `proven` when it is
  fail-closed and dominates the sink. The evaluator distinguishes
  two stages: `guard_seen` means the guard API pattern (setPackage,
  setComponent, resolveActivity, or permission check) is present in
  the source; `guard_result_controls_branch` means the evaluator
  proves the guard call's return value or side-effect determines
  whether startActivity is reached. Calling setPackage on a tainted
  Intent counts as `guard_seen`, but does NOT automatically satisfy
  `guard_result_controls_branch` — the evaluator MUST prove that
  the setPackage result (modified Intent) is the one that reaches
  startActivity, and that the target package is not attacker-controlled.
- **FR-007**: Guard policy MUST be pluggable per scenario_id —
  deeplink-webview uses `deeplink-webview-allowlist/v1`,
  intent-redirect uses `intent-target-allowlist/v1`. Switching
  policies MUST NOT require modifying pipeline code.
- **FR-008**: FindingEnvelope v1 static fields MUST remain
  unchanged. Intent-redirect-specific data MUST be added only in
  the `extensions.intent_redirect` additive layer.
- **FR-009**: Finding identity MUST use semantic anchors
  (class_descriptor + method_signature + sink API signature), not
  JADX line numbers. Dedup key is `scenario_id + source semantic
  anchor + sink semantic anchor`; findings from different scenarios
  MAY share a source anchor but MUST remain independent records
  with distinct scenario_id, sink, guard status, and verdict. They
  MUST NOT be merged even when the same exported Activity appears as
  source in both deeplink-webview and intent-redirect findings.
- **FR-009a**: Each Semgrep-normalized Fact MUST carry a
  `scenario_id` field derived from the Semgrep rule_id prefix by
  extracting the pattern `ampkit.android.{scenario_id}.{kind_suffix}`
  and mapping to the corresponding scenario_id (e.g.,
  `ampkit.android.intent-redirect.source` →
  `android.intent-redirect`). If no prefix match is found, the
  Fact inherits its scenario_id from the existing scenario-pack
  first_scenario() default. This field is additive and MUST NOT
  change any existing Fact v1 field.
- **FR-010**: When AppShark, JADX, or Semgrep produces incomplete
  or degraded results for any scenario, the affected findings MUST
  be `inconclusive` with coverage_gaps explicitly listed. Degraded
  results MUST NOT be misread as safety.
- **FR-011**: Adding the intent-redirect scenario MUST NOT change
  any deeplink-webview regression fixture verdict.
- **FR-012**: Remediation for intent-redirect findings MUST
  recommend using setPackage/setComponent to constrain the target
  component, or adding a signature-level permission to protect
  the exported entry.
- **FR-013**: AppShark MUST continue to run one rule batch per
  APK per process. Multiple scenario rules MUST be batched into
  a single AppShark invocation, not launched separately per
  scenario.

### Key Entities

- **Scenario Pack**: A versioned collection of approved scenarios.
  Each scenario defines its selector criteria, deep rule IDs,
  guard policy, verdict mapping, and remediation text. The pack
  version is recorded in all outputs.
- **FindingEnvelope**: The immutable v1 data contract for a
  single finding. Contains scenario_id, source anchor, sink
  anchor, guard status, verdict, remediation, and evidence_refs.
  Intent-redirect extensions are additive in
  `extensions.intent_redirect`.
- **Guard Policy**: A pluggable, versioned rule set that defines
  how guard evidence is evaluated per scenario. Each policy
  specifies what constitutes proven, seen_not_proven, and
  not_seen; which API patterns are recognized; and what
  conditions must hold for fail-closed + sink dominance.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Intent-redirect vulnerable fixture MUST produce
  verdict `actionable_static` with guard.status = not_seen and a
  complete taint path from getIntent() to startActivity().
- **SC-002**: Intent-redirect safe fixture (setPackage/component
  allowlist, fail-closed, dominates sink) MUST produce verdict
  `suppressed` with guard.status = proven.
- **SC-003**: Intent-redirect guard counter-examples MUST each
  produce verdict `needs_review` with guard.status =
  seen_not_proven; none MUST be suppressed. Three separate
  fixtures verify this independently: FIX-IR-GUARD-IGNORED
  (allowlist return value unused), FIX-IR-ATTACKER-ALLOWLIST
  (attacker-controlled allowlist), and FIX-IR-WRONG-BRANCH
  (allow branch reaches sink).
- **SC-004**: Any degradation, tool failure, or coverage gap in
  Intent redirect analysis MUST produce verdict `inconclusive`
  with coverage_gaps listed; MUST NOT produce a "no finding = safe"
  conclusion.
- **SC-005**: After adding intent-redirect to the scenario-pack,
  all four deeplink-webview regression fixture verdicts MUST match
  the frozen M0 evidence exactly (no verdict flip, no new finding
  suppressed, no finding_id change).
- **SC-006**: A single scan command covering both scenarios MUST
  complete within the existing performance envelope (cold full
  P95 ≤ 300 seconds on the standard APK fixture, or documented
  evidence of why the target is not met).

## Assumptions

- The Intent redirect scenario targets only exported Activities
  receiving external Intent objects and forwarding them to
  startActivity; exported Services and Broadcast Receivers passing
  tainted Intents are future scenarios not covered in this feature.
- The AppShark IntentRedirect rule is pre-reviewed and tested on
  fixture APKs before inclusion in the scenario-pack; its entry,
  source, sink, and sanitizer definitions are based on Jimple
  method signatures, not JADX line numbers.
- Semgrep intent-redirect fast-scan rules (source: getIntent on
  exported Activity; sink: startActivity; guard: setPackage/
  setComponent/permission) are REQUIRED and MUST gate the
  selector before deep analysis, mirroring the deeplink-webview
  selector discipline.
- Guard evaluation for Intent redirect covers setPackage,
  setComponent, signature-level permission on the entry, and
  custom validation methods. Complex custom validation that the
  evaluator cannot model is conservatively marked
  seen_not_proven → needs_review.
- The scenario-pack version increments from 1.0.0 to 1.1.0
  (MINOR: new scenario added) per constitution versioning rules.
- Five Intent redirect fixtures (vulnerable, safe, guard-ignored,
  attacker-allowlist, wrong-branch) will be built with fixed source,
  fixed SHA-256, and fixed build commands, following the same fixture
  governance as deeplink-webview. Per Constitution Principle II
  (v1.1.0), this covers four verdict-class fixtures (vulnerable→
  actionable_static, safe→suppressed, environment failure→inconclusive,
  coverage-gaps documented) plus three guard counter-example fixtures
  (guard-ignored, attacker-allowlist, wrong-branch → each needs_review
  with seen_not_proven).
- Guard counter-example fixtures are three separate APKs:
  FIX-IR-GUARD-IGNORED (allowlist return value unused),
  FIX-IR-ATTACKER-ALLOWLIST (attacker-controlled allowlist),
  FIX-IR-WRONG-BRANCH (allow branch reaches sink). Each isolates
  one counter-example type for independent verification, matching
  the M0 pattern of separate FIX-GUARD-IGNORED-001 and
  FIX-GUARD-WRONG-BRANCH-001 APKs.
- Dynamic device verification (adb/Frida/logcat), AI Intent
  generation, cross-APK scan orchestration, and all coverage
  areas from 覆盖范围.md sections 3.1–3.7 (except 3.4 which
  contains deeplink-webview and intent-redirect) are explicitly
  excluded from this feature.

## Constitution Compliance

| Principle | Compliance Check | Status |
|-----------|-----------------|--------|
| I. Role Separation & Evidence Discipline | Scanner produces only Manifest/Semgrep/AppShark Facts; no role produces a verdict directly; Judge performs evidence admission; Guard must prove all obligations before pruning | ☑ |
| II. Regression Baseline & Fixture-Gated Expansion | Intent-redirect MUST pass fixture-gated acceptance (4 verdict-class + 3 guard counter-examples per Constitution v1.1.0); adding it MUST NOT flip any deeplink-webview regression verdict | ☑ |
| III. Data Contract Backward Compatibility | FindingEnvelope v1 fields unchanged; intent-redirect data in extensions.intent_redirect additive-only | ☑ |
| IV. Scenario Pack Governance | Scenario-pack carries semver; rules pre-reviewed; guard policy intent-target-allowlist/v1 pluggable without pipeline code changes | ☑ |
| V. Decision Integrity Rules | No regression verdict flip; failures labeled inconclusive not safe; finding identity uses semantic anchors not JADX lines | ☑ |
