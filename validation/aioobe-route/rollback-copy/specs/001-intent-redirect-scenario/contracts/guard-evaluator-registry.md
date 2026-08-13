# Contract: GuardEvaluator Registry

**Date**: 2026-07-27

## Interface

```python
class GuardEvaluator:
    _registry: dict[str, type[GuardEvaluator]]

    @classmethod
    def register(cls, scenario_id: str, evaluator_cls: type[GuardEvaluator]) -> None

    @classmethod
    def for_scenario(cls, scenario_id: str) -> GuardEvaluator

    @classmethod
    def has_evaluator(cls, scenario_id: str) -> bool

    def evaluate(self, source_file: Path | None) -> dict[str, Any]
```

## Registration Protocol

Each evaluator MUST:
1. Set `scenario_id` class attribute to match the scenario-pack entry
2. Set `policy` class attribute to match the guard.policy field
3. Implement `evaluate(source_file)` returning a dict with:
   - `policy`: str (must match class attribute)
   - `status`: `"proven"` | `"seen_not_proven"` | `"not_seen"`
   - `proven`: bool (True only when ALL proof obligations satisfied)
   - `source_file`: str | None
   - `proof_obligations`: dict with per-scenario obligation names and
     bool values
   - `trace`: list of strings or dicts describing evaluation steps
4. Register at module level: `GuardEvaluator.register(scenario_id, Class)`

## Current Registrations

| scenario_id | Class | Policy |
|-------------|-------|--------|
| `android.deeplink-webview` | `DeeplinkWebViewGuardEvaluator` | `deeplink-webview-allowlist/v1` |
| `android.intent-redirect` | `IntentRedirectGuardEvaluator` | `intent-target-allowlist/v1` (NEW) |

## IntentRedirectGuardEvaluator — Proof Obligations

| Obligation | Description | Verification method |
|-----------|-------------|-------------------|
| `same_tainted_value` | getIntent() result (or derivation) reaches startActivity argument | Regex match: getIntent() assignment → startActivity(var) with same variable name or taint chain |
| `guard_seen` | setPackage/setComponent/resolveActivity/permission-check called on tainted Intent before sink | Regex match on source file for guard API patterns |
| `guard_result_controls_branch` | Guard call result determines whether startActivity is reached | parse_if_blocks() checks: guard predicate in if-condition, startActivity in controlled branch |
| `fail_closed` | If guard check fails, sink is unreachable | Same analysis as deeplink-webview: reject branch has return/throw, or implicit method-end reject |
| `allowlist_not_attacker_controlled` | setPackage/setComponent argument is compile-time constant, not from external input | Check argument source: string literal or static final field → proven; getIntent().getStringExtra() or similar → attacker-controlled |
| `guard_dominates_sink` | Guard's allow-branch contains the sink, or reject-branch prevents reaching it | parse_if_blocks() + sink location analysis |

## Conservative Default

If any proof obligation cannot be verified (e.g., custom validation
method with complex logic), the evaluator MUST set `status =
seen_not_proven` and `proven = False`. The finding MUST be
`needs_review`, never `suppressed`.

## Pipeline Integration

`pipeline.evaluate_guard()` calls:
```python
evaluator = GuardEvaluator.for_scenario(scenario.scenario_id)
return evaluator.evaluate(source_file)
```

No change to pipeline.py is needed to add a new evaluator — only the
new class and its `register()` call are required.
