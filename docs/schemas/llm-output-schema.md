# LLM Output Schema — Frozen (PLAN-006)

> **Version**: 1.0.0
> **Frozen date**: 2026-08-13
> **Source**: `ampkit_static/llm_adapter.py` (build_system_prompt, parse_llm_response)
> **Consumers**: `callgraph_verifier.py`, `evidence_chain.py`, `pipeline.py`

This document is the single source of truth for the LLM's structured output format.
Any changes to this schema require updating all consumers and incrementing the version.

## Top-Level Structure

```json
{
  "findings": [Finding],
  "discovered_sources": [DiscoveredMethod],
  "discovered_sinks": [DiscoveredMethod]
}
```

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `findings` | `Finding[]` | Yes | Semantic review records (may be empty) |
| `discovered_sources` | `DiscoveredMethod[]` | No | Source methods not covered by static tools |
| `discovered_sinks` | `DiscoveredMethod[]` | No | Sink methods not covered by static tools |

If no reviewable candidate exists, return `{"findings": []}`.

## Finding

```json
{
  "vulnerability_type": "string",
  "severity": "high|medium|low",
  "confidence": "high|medium|low",
  "description": "string",
  "source_location": Location,
  "sink_location": Location,
  "source_method_signature": "string",
  "sink_method_signature": "string",
  "intermediate_method_signatures": ["string"],
  "guard_analysis": GuardAnalysis,
  "guard_assessment": GuardAssessment,
  "taint_flow_description": "string",
  "remediation": "string"
}
```

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `vulnerability_type` | `string` | Yes | Must match the requested scenario pattern |
| `severity` | `enum` | Yes | `high`, `medium`, or `low` |
| `confidence` | `enum` | Yes | `high`, `medium`, or `low` |
| `description` | `string` | Yes | Human-readable vulnerability description |
| `source_location` | `Location` | Yes | Where attacker-controlled data enters |
| `sink_location` | `Location` | Yes | Where dangerous API is called |
| `source_method_signature` | `string` | Conditional | Jimple signature of source method (DEC-028) |
| `sink_method_signature` | `string` | Conditional | Jimple signature of sink method (DEC-028) |
| `intermediate_method_signatures` | `string[]` | Conditional | Call chain intermediates (DEC-028) |
| `guard_analysis` | `GuardAnalysis` | Yes | Per-obligation assessment |
| `guard_assessment` | `GuardAssessment` | Yes | Overall guard verdict |
| `taint_flow_description` | `string` | Yes | Description of source→sink flow |
| `remediation` | `string` | Yes | Fix suggestion |

### Method Signature Fields (DEC-028)

These fields enable callgraph verification of the LLM's taint trace:

- **`source_method_signature`**: Jimple format `<package.Class: ReturnType method(Args)>`
  where attacker-controlled data enters (e.g., `<com.example.A: void onCreate(android.os.Bundle)>`)
- **`sink_method_signature`**: Jimple format where the dangerous API is called
  (e.g., `<com.example.A: void loadUrl(java.lang.String)>`)
- **`intermediate_method_signatures`**: Ordered list of Jimple method signatures
  in the call chain between source and sink. If A→B→C→D, this is `["<...B>", "<...C>"]`.
  Empty array if source and sink are in the same method.

**Rules**:
- If uncertain about the exact signature, **omit the field** rather than guess
- Omitted fields → unverified (dataflow=0)
- Wrong signatures → false claim (still unverified)
- Verified signatures → `callgraph_verified_llm` evidence level (dataflow=1)

## Location

```json
{
  "file": "string",
  "line": "integer",
  "method": "string"
}
```

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `file` | `string` | Yes | Relative file path |
| `line` | `integer` | Yes | Line number (1-based) |
| `method` | `string` | No | Method name |

## GuardAnalysis

```json
{
  "guard_seen": "boolean",
  "description": "string",
  "proof_obligations": {
    "obligation_name": {
      "satisfied": "boolean",
      "evidence": "string"
    }
  },
  "limitations": ["string"]
}
```

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `guard_seen` | `boolean` | Yes | Whether a guard check was observed |
| `description` | `string` | Yes | Description of the guard mechanism |
| `proof_obligations` | `object` | Yes | Per-obligation assessment (keyed by obligation name) |
| `limitations` | `string[]` | No | Known limitations of the assessment |

### Proof Obligations per Scenario

| Scenario | Obligations |
|----------|------------|
| `android.deeplink-webview` | `same_tainted_value`, `https_allowlist`, `host_allowlist`, `fail_closed`, `dominates_sink`, `not_reassigned` |
| `android.intent-redirect` | `same_tainted_value`, `guard_seen`, `guard_result_controls_branch`, `fail_closed`, `allowlist_not_attacker_controlled`, `guard_dominates_sink` |
| `android.provider-risk` | `same_tainted_value`, `guard_seen`, `guard_result_controls_branch`, `fail_closed`, `authorization_not_attacker_controlled`, `guard_dominates_sink` |

## GuardAssessment

```json
{
  "source": "llm_advisory",
  "assessment": "fail_closed|bypassable|not_seen",
  "reasoning": "string",
  "confidence": "high|medium|low"
}
```

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `source` | `string` | Yes | Always `"llm_advisory"` — never overrides formal_evaluator |
| `assessment` | `enum` | Yes | `fail_closed` (guard blocks path), `bypassable` (guard has gap), `not_seen` (no guard) |
| `reasoning` | `string` | Yes | Why the guard blocks or fails to block |
| `confidence` | `enum` | Yes | `high`, `medium`, or `low` |

## DiscoveredMethod

```json
{
  "method_signature": "string",
  "evidence": "string"
}
```

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| `method_signature` | `string` | Yes | Jimple format method signature |
| `evidence` | `string` | Yes | Why this is a source/sink |

These are fed back as declarative extensions for future scans — not used in the current scan.

## Downstream Processing

After `parse_llm_response()` transforms the LLM output:

1. **Finding envelope**: Each finding gets `finding_id`, `evidence_level: "llm_semantic_analysis"`,
   `evidence_type: "llm_semantic_analysis"`, and standard fields
2. **LLM trace extraction**: `source_method_signature`, `sink_method_signature`,
   `intermediate_method_signatures` → `finding["llm_trace"]`
3. **Callgraph verification**: `callgraph_verifier.verify_llm_trace()` checks trace
   against CHA edges. Verified → `evidence_level: "callgraph_verified_llm"` (dataflow=1)
4. **Guard assessment**: `guard_assessment.source = "llm_advisory"` — advisory only,
   never overrides formal_evaluator proofs
5. **Evidence chain**: `evidence_chain.py` scores 4 dimensions (exposure, dataflow, guard, completeness)
   and produces verdict. Default path: max verdict = `needs_review`

## Version History

| Version | Date | Change |
|---------|------|--------|
| 1.0.0 | 2026-08-13 | Initial frozen schema — DEC-028 method signatures, guard_assessment |
