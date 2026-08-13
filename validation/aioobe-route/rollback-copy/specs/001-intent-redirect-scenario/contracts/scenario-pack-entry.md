# Contract: Scenario-Pack Entry — android.intent-redirect

**Date**: 2026-07-27

## Schema

The `android.intent-redirect` entry follows `scenario-pack/v1` schema,
adding to the existing `scenarios` array in `scenario-pack.json`.

## Required Fields

| Field | Type | Description |
|-------|------|-------------|
| `scenario_id` | string | `android.intent-redirect` |
| `title` | string | Human-readable scenario description |
| `semgrep_rules` | string | Path to Semgrep rule file (shared `static-m0.yml`) |
| `appshark_rules.rule_file` | string | Path to AppShark rule JSON |
| `appshark_rules.rule_name` | string | `IntentRedirect` |
| `appshark_rules.category` | string | `IntentRisk` |
| `appshark_rules.slice_mode` | boolean | `true` |
| `selector.manifest_required` | string[] | `["exported_activity"]` |
| `selector.semgrep_required_kinds` | string[] | `["source", "sink"]` |
| `selector.force_deep_on_coverage_degraded` | boolean | `true` |
| `guard.policy` | string | `intent-target-allowlist/v1` |
| `guard.sink_method_signature` | string | Jimple descriptor of startActivity |
| `guard.fail_closed_required` | boolean | `true` |
| `guard.dominates_sink_required` | boolean | `true` |
| `verdicts.proven` | string | `suppressed` |
| `verdicts.seen_not_proven` | string | `needs_review` |
| `verdicts.not_seen` | string | `actionable_static` |
| `titles.*` | string | Human-readable title per guard status |
| `remediation` | string | Fix recommendation |
| `inconclusive_title` | string | Title for inconclusive findings |
| `inconclusive_remediation` | string | Fix recommendation for inconclusive |

## Selector Gating

The selector for intent-redirect gates on:
1. **Manifest**: `exported_activity` fact must be true
2. **Semgrep**: at least one `source` fact (getIntent) and one `sink`
   fact (startActivity) must exist for this scenario_id
3. **Coverage**: if manifest/jadx/semgrep is degraded, force_deep
   triggers unless coverage is complete and no candidates found

This mirrors the deeplink-webview selector pattern but uses
`exported_activity` instead of `exported_browsable` as the Manifest
requirement, since Intent redirect can originate from any exported
Activity, not just BROWSABLE ones.

## Versioning

Pack version increments from `1.0.0` to `1.1.0` (MINOR: new scenario).
Every FindingEnvelope and report records the pack version.
