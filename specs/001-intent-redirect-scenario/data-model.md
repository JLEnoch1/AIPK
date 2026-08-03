# Data Model: Intent Redirect Scenario Pack

**Date**: 2026-07-27 | **Spec**: `specs/001-intent-redirect-scenario/spec.md`

## Existing v1 Contracts (UNCHANGED)

These data contracts remain immutable per Principle III:

| Contract | Producer | Consumer | Key constraint |
|----------|----------|----------|---------------|
| ScanRequest v1 | C01 | C02 | `scan_id`, `artifact sha256`, `profile`, `scenario_pack` |
| StageResult v1 | C03/C04/C05/C07 | C02/C08 | `stage`, `status`, `producer`, `timing`, `coverage` |
| Fact v1 | C03/C05 | C06/C08 | `fact_id`, `kind`, `rule_id`, `anchor`, `evidence_ref` |
| DeepAnalysisRequest v1 | C06 | C07 | `APK sha`, `rule IDs`, `timeouts`, `config/rule hashes` |
| DeepAnalysisResult v1 | C07 | C08 | `completion`, `rule results`, `engine anchors`, `coverage` |
| FindingEnvelope v1 | C08 | C09 | `finding_id`, `scenario_id`, `verdict`, `evidence_level`, `source/sink/guard/coverage_gaps/evidence_refs` |
| EvidenceIndex v1 | C09 | Audit/replay | `path`, `sha256`, `producer`, `schema`, `retention` |

No v1 field is removed, renamed, or re-typed. New data is additive.

## New Additions

### Scenario Pack — intent-redirect Entry

The `scenario-pack.json` gains a new scenario entry. Pack version
increments from `static-m0@1.0.0` to `static-m0@1.1.0` (MINOR: new
scenario added).

```json
{
  "schema_version": "scenario-pack/v1",
  "pack_id": "static-m0@1.1.0",
  "scenarios": [
    {
      "scenario_id": "android.deeplink-webview",
      "...": "(unchanged from existing config)"
    },
    {
      "scenario_id": "android.intent-redirect",
      "title": "外部 Intent 对象通过 startActivity 传递到非预期组件",
      "semgrep_rules": "rules/semgrep/static-m0.yml",
      "appshark_rules": {
        "rule_file": "rules/appshark/IntentRedirect.json",
        "rule_name": "IntentRedirect",
        "category": "IntentRisk",
        "slice_mode": true
      },
      "selector": {
        "manifest_required": ["exported_activity"],
        "semgrep_required_kinds": ["source", "sink"],
        "force_deep_on_coverage_degraded": true
      },
      "guard": {
        "policy": "intent-target-allowlist/v1",
        "sink_method_signature": "<android.content.Context: void startActivity(android.content.Intent)>",
        "set_package_pattern": "$INTENT.setPackage($PKG)",
        "set_component_pattern": "$INTENT.setComponent($COMP)",
        "permission_check_pattern": "enforcePermission|checkPermission",
        "fail_closed_required": true,
        "dominates_sink_required": true,
        "attacker_controlled_allowlist_check": true
      },
      "verdicts": {
        "proven": "suppressed",
        "seen_not_proven": "needs_review",
        "not_seen": "actionable_static"
      },
      "titles": {
        "proven": "Intent 目标已被 fail-closed allowlist 约束",
        "seen_not_proven": "Intent 重定向路径存在 guard，但 guard 未能证明有效",
        "not_seen": "外部 Intent 对象通过 startActivity 传递到非预期组件"
      },
      "remediation": "使用 setPackage/setComponent 限定目标组件，或添加签名级 permission 保护入口。",
      "inconclusive_title": "Intent 重定向路径分析未完成",
      "inconclusive_remediation": "修复工具链或提高受控资源后重扫；当前结果不能解释为安全。"
    }
  ]
}
```

**Key fields**:
- `selector.manifest_required`: `["exported_activity"]` — exported
  Activity is the entry, no BROWSABLE requirement (Intent redirect
  can come from any exported Activity, not just DeepLink targets).
- `selector.semgrep_required_kinds`: `["source", "sink"]` — Semgrep
  getIntent() source and startActivity() sink facts gate the selector.
- `guard.policy`: `intent-target-allowlist/v1` — registered in the
  GuardEvaluator registry, parallel to `deeplink-webview-allowlist/v1`.
- `guard.sink_method_signature`: uses `startActivity(Intent)` Jimple
  descriptor as the canonical sink identity for stable_hash.

### Fact v1 — scenario_id Extension (Additive)

Each Fact gains an optional `scenario_id` field derived from the
Semgrep rule_id prefix. This is additive — no existing Fact field is
changed.

```json
{
  "schema_version": "fact/v1",
  "fact_id": "fact_abc123...",
  "kind": "source",
  "rule_id": "ampkit.android.intent-redirect.source",
  "scenario_id": "android.intent-redirect",
  "anchor": {
    "engine": "semgrep",
    "rule_id": "ampkit.android.intent-redirect.source",
    "path": "dev/ampkit/fixture/vulnerable/JumpActivity.java",
    "line": 18,
    "column": 25
  },
  "evidence_ref": "stage/semgrep/results.json",
  "coverage_ref": "coverage.json"
}
```

**Derivation rule**: `scenario_id` is extracted from `rule_id` by
matching the pattern `ampkit.android.{scenario_id}.{kind_suffix}`.
If no match, `scenario_id` is `null` (legacy Facts from deeplink-webview
rules that don't follow the prefix convention get
`scenario_id = "android.deeplink-webview"` based on the existing
rule_id pattern).

### FindingEnvelope v1 — extensions.intent_redirect (Additive)

FindingEnvelope v1 fields remain unchanged. Intent-redirect-specific
data is added in `extensions.intent_redirect`:

```json
{
  "schema_version": "finding/v1",
  "finding_id": "fnd_7a3b...",
  "scenario_id": "android.intent-redirect",
  "verdict": "actionable_static",
  "evidence_level": "static_taint_path",
  "artifact_sha256": "...",
  "entry": {
    "component": "dev.ampkit.fixture.vulnerable.JumpActivity",
    "exported": true
  },
  "source": {
    "engine_anchor": "...",
    "display": {"file": "...", "line": 18}
  },
  "sink": {
    "method_signature": "<android.content.Context: void startActivity(android.content.Intent)>",
    "engine_anchor": "...",
    "display": {"file": "...", "line": 27}
  },
  "guard": {"status": "not_seen"},
  "coverage_gaps": [],
  "evidence_refs": ["..."],
  "extensions": {
    "intent_redirect": {
      "entry_component_exported": true,
      "target_intent_control": "tainted",
      "target_allowlist": "not_proven",
      "signature_permission": "not_proven"
    }
  }
}
```

**Extensions fields** (all optional, additive):
- `entry_component_exported`: boolean — whether the entry Activity is
  exported (from Manifest facts).
- `target_intent_control`: `tainted` | `constrained` | `unresolved` —
  whether the Intent object's target was modified before forwarding.
- `target_allowlist`: `not_proven` | `seen_not_proven` | `proven` —
  mirrors guard.status for Intent-target constraints.
- `signature_permission`: `not_proven` | `seen` | `proven` — whether
  a signature-level permission protects the exported entry.

### GuardEvaluator Registry — intent-target-allowlist/v1

The `GuardEvaluator._registry` gains a new entry:

```python
GuardEvaluator.register(
    "android.intent-redirect",
    IntentRedirectGuardEvaluator,
)
```

The evaluator implements six proof obligations:
1. same_tainted_value
2. guard_seen (setPackage/setComponent/resolveActivity/permission)
3. guard_result_controls_branch
4. fail_closed
5. allowlist_not_attacker_controlled
6. guard_dominates_sink

## Stable Identity (Constitution V)

`finding_id` = `stable_hash(
  artifact_sha256,
  scenario_id,
  position,      # AppShark Jimple entry_method
  source_json,   # AppShark Source field (sorted keys)
  sink_json      # AppShark Sink field (sorted keys)
)`

No JADX line number participates in `finding_id`. Display location
(JADX file + line) is separate and mutable.
