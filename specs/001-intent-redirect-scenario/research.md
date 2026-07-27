# Research: Intent Redirect Scenario Pack

**Date**: 2026-07-27 | **Spec**: `specs/001-intent-redirect-scenario/spec.md`

## R1: AppShark IntentRedirect Rule — Source-to-Sink Taint Modeling

**Decision**: Create `IntentRedirect.json` with AppShark-native
source/sink/sanitizer definitions expressed in Jimple method
signatures, mirroring the `DeepLinkWebView.json` pattern.

**Rationale**: AppShark rules use Jimple method descriptors, not Java
source. The Intent redirect source is `Activity.getIntent()` (the
external Intent object received by an exported Activity). The sink is
`Context.startActivity(Intent)` where the tainted Intent object is
forwarded. AppShark's taint engine propagates the whole Intent object
from getIntent() return value through variable assignments to the
startActivity call argument. The `SliceMode` entry mechanism allows
AppShark to start from the exported Activity's onCreate method and
trace the Intent forward.

**Proposed rule structure**:
```json
{
  "IntentRedirect": {
    "SliceMode": true,
    "traceDepth": 8,
    "desc": {
      "name": "IntentRedirect",
      "category": "IntentRisk",
      "detail": "External Intent data forwarded to startActivity"
    },
    "source": {
      "Return": [
        "<android.app.Activity: android.content.Intent getIntent()>"
      ]
    },
    "sink": {
      "<android.content.Context: void startActivity(android.content.Intent)>": {
        "TaintCheck": ["p0"]
      }
    }
  }
}
```

**Alternatives considered**:
- DirectMode with explicit entry methods: requires per-APK entry
  specification; SliceMode auto-discovers exported entries, matching
  the deeplink-webview pattern.
- Multiple sinks (startActivity variants): startActivity has several
  overload signatures; the primary sink is
  `startActivity(Intent)` with `TaintCheck: ["p0"]`. Secondary
  overloads like `startActivity(Intent, Bundle)` can be added if the
  primary rule misses paths on real APKs.
- Source as Intent.getData()/getExtras(): too narrow — the full
  Intent object is the tainted value, not just specific fields.

**Constraints**:
- No AppShark source code fork or IR modification (constitution
  boundary).
- No AI CFG fed into AppShark (excluded from feature).
- Rule must be pre-reviewed on fixture APKs before pack inclusion.

**Risk**: AppShark's taint engine may treat the Intent object as a
whole-unit propagation. If it cannot distinguish "the Intent was
modified before forwarding" (e.g., setPackage was called), the taint
path will still exist but the guard evaluator must handle the
proof-of-obligation check. This is the correct behavior per Principle
I — AppShark produces the path as a Fact; the guard evaluator decides
admission.

## R2: Multi-Scenario Orchestration — scan_apk() Migration

**Decision**: The codebase already implements the multi-scenario loop.
`pipeline.py:scan_apk()` (lines 1170-1246) iterates over
`pack.all_scenario_ids()`, running selector/AppShark/judge per
scenario and merging findings into a single report. No migration
needed; only the scenario-pack config and new evaluator/rule must be
added.

**Rationale**: The `ScenarioPack` class already supports
`all_scenario_ids()` and per-scenario `ScenarioConfig`. The
`select_deep()` function accepts a `scenario` parameter. `run_appshark()`
and `judge()` both accept a `scenario` parameter. The loop structure
is complete. Adding intent-redirect to `scenario-pack.json` is the
only change needed for the orchestration layer.

**Alternatives considered**:
- Refactoring scan_apk() into per-scenario sub-functions: unnecessary;
  the existing loop is clear and already handles the shared fast
  stage + per-scenario deep stage pattern.
- Blackboard/Scheduler/Agent orchestration: explicitly excluded per
  the feature scope and constitution.

**Remaining change**: The `run_semgrep()` function currently uses a
single hardcoded rule file (`rules/semgrep/static-m0.yml`). It needs
to accept a scenario-specific Semgrep rule path from the
scenario-pack config, or merge all scenario rule files into one
invocation. The simplest approach is to run Semgrep once with a
combined rule file that includes both deeplink-webview and
intent-redirect rules, since Semgrep can scan against multiple rule
sets in a single pass. This preserves the "fast stage shared" model.

## R3: Guard Evaluator Registry — intent-target-allowlist/v1

**Decision**: Add `IntentRedirectGuardEvaluator` as a new subclass
registered under `android.intent-redirect` in the existing
`GuardEvaluator._registry` dict. The evaluator function-pattern
checks for setPackage, setComponent, signature-level permission, and
custom validation. It follows the same proof-obligation model as
`DeeplinkWebViewGuardEvaluator`.

**Rationale**: The registry pattern (`GuardEvaluator.register()` +
`GuardEvaluator.for_scenario()`) is already in place. Adding a new
evaluator requires: (1) a new subclass with `scenario_id` and
`policy` fields, (2) an `evaluate()` method implementing the
proof-obligation checks, and (3) a `register()` call at module level.
No change to pipeline.py is needed — `evaluate_guard()` already calls
`GuardEvaluator.for_scenario(scenario.scenario_id)`.

**Proof obligations for intent-redirect**:
1. **Same tainted value**: The Intent object from getIntent() is the
   same one (or a derivation of it) that reaches startActivity().
2. **Guard seen**: setPackage, setComponent, resolveActivity, or
   custom validation method is called on the tainted Intent before
   the sink.
3. **Guard result controls branch**: The guard call's return value or
   effect (e.g., setPackage rewrites the target) must control whether
   startActivity is reached.
4. **Fail-closed**: If the guard check fails, the sink must not be
   reached (return, throw, or method-end implicit reject).
5. **Allowlist not attacker-controlled**: The package/component string
   passed to setPackage/setComponent must be a compile-time constant
   or derived from a trusted source, not from external input.
6. **Guard dominates sink**: The guard's allow-path must contain the
   sink, or the guard's reject-path must prevent reaching the sink.

**Alternatives considered**:
- Abstract base class + subclass hierarchy (OOP): rejected per user
  input — the registry pattern with per-scenario_id function dispatch
  is simpler and matches the existing code.
- Configuration-driven guard (rule file declares guard logic): too
  complex for M1; the evaluator is Python code that reads decompiled
  source and applies regex/AST heuristics, which can't be expressed
  in a JSON rule file without a new DSL.

**Conservative fallback**: If the evaluator cannot fully prove all
obligations (e.g., custom validation method with complex logic), the
finding MUST be `seen_not_proven → needs_review`, never `suppressed`.

## R4: Semgrep Intent-Redirect Heuristic Rules

**Decision**: Create `rules/semgrep/static-m0.yml` (extend existing)
with new intent-redirect source/sink/guard rules, prefixed with
`ampkit.android.intent-redirect.*`. Semgrep runs once against all
rules; the normalizer tags each Fact with its scenario_id based on
the rule_id prefix.

**Rationale**: Semgrep CE can scan against multiple rule sets in one
pass. Running Semgrep once with all rules is more efficient than
running it twice per scenario. The existing `normalize_semgrep()`
function determines `kind` from `check_id` suffixes (`.source`,
`.sink`, `.guard-`). Adding `ampkit.android.intent-redirect.source`,
`.sink`, and `.guard-*` rules follows the same naming convention.

**Proposed Semgrep rules**:
```yaml
# Intent redirect source: getIntent() on exported Activity
- id: ampkit.android.intent-redirect.source
  languages: [java]
  message: getIntent() returns external Intent on exported Activity
  severity: INFO
  pattern: $ACTIVITY.getIntent()

# Intent redirect sink: startActivity with Intent argument
- id: ampkit.android.intent-redirect.sink
  languages: [java]
  message: startActivity forwards Intent to target component
  severity: WARNING
  pattern-either:
    - pattern: startActivity($INTENT)
    - pattern: $CTX.startActivity($INTENT)

# Intent redirect guard: setPackage constrains target
- id: ampkit.android.intent-redirect.guard-set-package
  languages: [java]
  message: setPackage constrains Intent target package
  severity: INFO
  pattern: $INTENT.setPackage($PKG)

# Intent redirect guard: setComponent constrains target
- id: ampkit.android.intent-redirect.guard-set-component
  languages: [java]
  message: setComponent constrains Intent target component
  severity: INFO
  pattern: $INTENT.setComponent($COMP)

# Intent redirect guard: signature-level permission
- id: ampkit.android.intent-redirect.guard-permission
  languages: [java]
  message: Signature permission protects exported entry
  severity: INFO
  pattern-either:
    - pattern: enforcePermission($PERM, ...)
    - pattern: checkPermission($PERM, ...)
```

**Constraint**: Semgrep rules MUST only produce Facts (severity INFO
for source/guard, WARNING for sink as a signal, not a verdict). The
normalizer converts them to `kind = source/sink/guard` Facts; no
Semgrep rule produces a finding or verdict directly (Principle I).

## R5: Normalizer Extension for Intent-Redirect Facts

**Decision**: Extend `normalize_semgrep()` to derive scenario_id from
the rule_id prefix (`ampkit.android.intent-redirect` →
`android.intent-redirect`). Add the `scenario_id` field to each Fact
so the selector can partition Facts by scenario.

**Rationale**: Currently Facts don't carry `scenario_id`. The selector
needs to know which Facts belong to which scenario to gate per-scenario
deep analysis. Adding `scenario_id` to the Fact dict is additive —
it doesn't change the v1 `fact_id` computation or remove any existing
field.

**Implementation**: Extract scenario_id from the rule_id by splitting
on `ampkit.android.` prefix and taking the next segment before `.source/
.sink/.guard-`. This maps `ampkit.android.intent-redirect.source` →
`android.intent-redirect` and `ampkit.android.deeplink-webview.sink`
→ `android.deeplink-webview`.

## R6: Fixture Design — Intent Redirect APKs

**Decision**: Build five separate APK fixtures, each with fixed
source, fixed SHA-256, and fixed build commands, following the same
governance as deeplink-webview fixtures.

| Fixture ID | Vulnerability Pattern | Expected verdict | Expected guard.status |
|-----------|----------------------|-----------------|---------------------|
| FIX-IR-VULN-001 | exported Activity receives Intent → forwards to startActivity without guard | actionable_static | not_seen |
| FIX-IR-SAFE-001 | exported Activity calls setPackage("trusted.package") fail-closed before startActivity | suppressed | proven |
| FIX-IR-GUARD-IGNORED-001 | exported Activity calls isTargetAllowed(intent) but ignores return value before startActivity | needs_review | seen_not_proven |
| FIX-IR-ATTACKER-ALLOWLIST-001 | exported Activity calls intent.setPackage(intent.getStringExtra("pkg")) — attacker-controlled allowlist | needs_review | seen_not_proven |
| FIX-IR-WRONG-BRANCH-001 | exported Activity checks guard but allow branch reaches startActivity while reject branch is unreachable | needs_review | seen_not_proven |

**Rationale**: Three separate guard counter-example APKs (per
clarification Q3) isolate each failure mode for independent
verification, matching the M0 pattern where FIX-GUARD-IGNORED-001 and
FIX-GUARD-WRONG-BRANCH-001 are separate APKs.

**Build approach**: Minimal Android projects with one exported
Activity each. Source code and build scripts stored in
`prototype/intent-redirect/src/`. Gradle build with fixed SDK version,
signing key, and reproducible build flags. SHA-256 recorded and
verified in acceptance scripts.

## R7: AppShark Rule Batching — Multi-Scenario in Single Process

**Decision**: The current `run_appshark()` runs one AppShark process
per APK with a single rule batch. For multi-scenario, the selected
rule IDs from all scenarios are batched into one `config.json5`'s
`rules` field. This is a minor extension to the existing code.

**Rationale**: AppShark supports comma-separated rule names in
`config.json5`. The `rules` field currently uses
`scenario.appshark_rule_name + ".json"` and `rulePath` pointing to
the rule directory. To batch multiple rules, the `rules` field becomes
a comma-separated list of rule names, and all rule JSON files must be
in the same `rulePath` directory (they already are under
`rules/appshark/`).

**Change**: In `run_appshark()`, replace
`scenario.appshark_rule_name + ".json"` with a comma-separated list
of all selected rule names. The selector for each scenario determines
whether its rule is selected; only selected rules go into the batch.
This preserves the "one process per APK" constraint.

**Risk**: If AppShark's SliceMode + multiple rules causes interaction
(e.g., one rule's entry selection affects another), each rule's paths
must be independently extracted from the results. The `appshark_paths()`
function already uses `scenario.appshark_category` and
`scenario.appshark_rule_name` to select the right result subset.
