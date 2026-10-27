# Output Format Reference

## Overview

The AMPKIT static scanner produces several output files in the scan output directory. This document describes the format and semantics of each file.

## Output Files

| File | Format | Description |
|------|--------|-------------|
| `findings.json` | JSON | All merged findings (post-UNION, post-demotion) |
| `findings-raw.json` | JSON | All findings before UNION merge (for evidence replay) |
| `report.md` | Markdown | Human-readable scan report |
| `coverage.json` | JSON | Coverage status and gaps per stage |
| `run.json` | JSON | Scan metadata (timing, tool versions, host info) |
| `facts.jsonl` | JSONL | All Semgrep/manifest facts |
| `candidates.jsonl` | JSONL | All taint candidates |
| `detection-matrix.json` | JSON | 70-item detection matrix (static-m2 profile) |
| `manifest.json` | JSON | Evidence manifest (file checksums, sizes) |
| `evidence-index.json` | JSON | Complete artifact inventory |

## findings.json Schema

### Finding Envelope (v2)

Each finding is a dict with the following fields:

```json
{
  "schema_version": "finding/v2",
  "finding_id": "fnd_<sha256_prefix>",
  "scenario_id": "android.intent-redirect",
  "verdict": "actionable_static | needs_review | suppressed | proven | not_seen | inconclusive | info | heuristic_only | llm_actionable",
  "evidence_level": "static_taint_path | static_heuristic_no_taint_path | static_manifest | static_llm_analysis | static_incomplete",
  "evidence_type": "static_taint_path | static_heuristic_no_taint_path | ...",
  "confidence": "high | medium | low",
  "location": {
    "file": "com/example/Activity.java",
    "line": 42,
    "method_signature": "<com.example.Activity: void onCreate(Bundle)>",
    "precision": "exact | approximate"
  },
  "artifact_sha256": "sha256_of_apk",
  "entry": {
    "package": "com.example.app",
    "method": "onCreate",
    "exported_browsable": true
  },
  "source": {
    "engine_anchor": "appshark:source_id",
    "display": {
      "path": "com/example/Activity.java",
      "line": 27,
      "method_signature": "<com.example.Activity: Intent getIntent()>"
    }
  },
  "sink": {
    "method_signature": "<android.content.Context: void startActivity(Intent)>",
    "engine_anchor": "appshark:sink_id",
    "display": {
      "path": "com/example/Activity.java",
      "line": 42
    }
  },
  "taint_path": ["<node1>", "<node2>", "..."],
  "taint_path_mapped": [
    {
      "node": "...",
      "method_signature": "...",
      "source_file": "com/example/Activity.java",
      "line_number": 42,
      "precision": "statement | method | class_only | unmapped",
      "statement": "virtualinvoke $r0.<...>()",
      "access_path": "$r0"
    }
  ],
  "guard": {
    "status": "proven | seen_not_proven | not_seen | not_evaluated | llm_proven",
    "policy": "intent-target-allowlist/v1",
    "proven": false,
    "proof_obligations": {
      "same_tainted_value": true,
      "guard_seen": true,
      "fail_closed": false,
      "allowlist_not_attacker_controlled": false,
      "guard_dominates_sink": false
    },
    "assessment_method": "formal_evaluator | llm_semantic | regex_heuristic"
  },
  "engines": ["appshark", "flowdroid"],
  "cross_validation": {
    "judgment": "corroborated | tool_confirmed | unconfirmed | single_engine | not_validated",
    "reasoning": "AppShark and FlowDroid both report this finding",
    "advisory_only": true,
    "engines_agreeing": ["appshark", "flowdroid"],
    "model_used": "n/a"
  },
  "verdict_demotion": {
    "original_verdict": "needs_review",
    "reason": "taint_required scenario without real taint path (evidence_level='static_heuristic_no_taint_path') — not a confirmed vulnerability"
  },
  "coverage_gaps": [],
  "evidence_refs": ["stage/appshark/results.json", "stage/flowdroid/results.json"],
  "title": "Intent Redirect: startActivity without target constraint",
  "remediation": "Use setPackage() or setComponent() to constrain the target...",
  "extensions": {
    "llm_analysis": { ... },
    "llm_guard_assessment": { ... },
    "intent_redirect": { ... }
  },
  "report": {
    "finding_id": "...",
    "title": "...",
    "severity": "High | Medium | Low | Info",
    "owasp_mobile_top_10": [...],
    "description": "...",
    "impact": "...",
    "evidence": {
      "code_locations": [...],
      "api_trace": [...],
      "runtime_screenshots": [...]
    },
    "remediation_steps": [...],
    "cvss": {
      "version": "3.1",
      "base_score": 7.8,
      "vector": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:L/I:H/A:L",
      "rating": "High",
      "rationale": "..."
    }
  }
}
```

### Verdict Semantics

| Verdict | Meaning | Report Section |
|---------|---------|----------------|
| `actionable_static` | Tool-confirmed vulnerability with taint path | Findings (vulnerability) |
| `proven` | Taint path confirmed AND guard proven effective | Findings (suppressed) |
| `suppressed` | Taint path confirmed but guard blocks the attack | Findings (suppressed) |
| `needs_review` | Source/sink seen but no taint path (heuristic evidence) | **Demoted to `info`** for taint_required scenarios |
| `heuristic_only` | Pattern-matched security defect (no taint analysis needed) | Findings (vulnerability) |
| `llm_actionable` | LLM confident this is a real vulnerability | Findings (vulnerability) |
| `not_seen` | No evidence found | Not in report |
| `inconclusive` | Analysis incomplete | Not in report |
| `info` | Demoted finding (taint_required without real taint path) | **待确认项** (Information/Pending) |
| `fact` | Compliance fact (not a vulnerability) | Not in report |

### Report Staging (DEC-028)

**Key rule**: For `taint_required` scenarios, findings without a real taint path are NOT confirmed vulnerabilities. The demotion discriminator is `evidence_level`, NOT `taint_path` presence:

- `evidence_level == "static_taint_path"` → real taint path from AppShark/FlowDroid → stays in vulnerability section
- `evidence_level != "static_taint_path"` → no real taint path → demoted to `info` → appears in "待确认项" section

Heuristic paired source+sink findings set `taint_path=[source_anchor, sink_anchor]`, but this is just two anchors, NOT a machine-confirmed taint path. These findings are correctly demoted by the `evidence_level` check.

### Cross-Validation (Tool↔Tool)

Cross-validation uses different-modalities, never LLM↔LLM:

| Judgment | Condition | Meaning |
|----------|-----------|---------|
| `corroborated` | AppShark AND FlowDroid both report | Strongest validation |
| `tool_confirmed` | LLM finding + tool taint path | LLM validated by tool |
| `unconfirmed` | LLM finding without tool confirmation | Needs tool validation |
| `single_engine` | Only one engine reports | No cross-validation possible |
| `not_validated` | Not applicable | No cross-validation |

### Evidence Level Hierarchy

From weakest to strongest:

1. `static_llm_analysis` — LLM opinion
2. `static_manifest` — manifest fact
3. `static_heuristic` / `static_heuristic_no_taint_path` — pattern match
4. `static_pattern` — semgrep pattern
5. `static_taint_path` — **taint path confirmed** (strongest)

### Mapping Precision

The `precision` field in `taint_path_mapped` and `location` indicates how reliable the line number mapping is:

| Precision | Meaning | Confidence |
|-----------|---------|------------|
| `statement` | Exact line matched by API name + literals | High |
| `method` | Method declaration matched (not exact line) | Medium |
| `class_only` | Only class file found | Low |
| `class_not_found` | Class file not found in JADX output | None |
| `unmapped` | No Soot signature in node | None |

## Report.md Structure

```markdown
# AMPKIT 静态扫描报告

- Scan ID, APK SHA-256, 场景, 结论统计
- 证据类型统计
- 70 项检测矩阵 (if applicable)

## Findings

### fnd_xxx · Title
- Severity, OWASP, 结论, 证据类型, 置信度
- 交叉验证 (if corroborated/unconfirmed)
- Description + Impact
- Evidence: 代码片段, Source→Sink 数据流, API 追踪
- Remediation Steps

## 待确认项（Information / Pending）

> 以下发现仅为候选（source/sink 存在但未确认 taint path），不代表已确认的漏洞。

- Title (scenario_id)
  - 原结论 → 降级为 info
  - 证据类型
  - 降级原因

## Coverage

- 覆盖缺口, 阶段摘要
```

## LLM Input Strategy

The LLM reads Jimple IR + Callgraph instead of raw Java source when available:

| Input | Size | Precision | When Available |
|-------|------|-----------|----------------|
| Jimple IR + Callgraph | ~10-50KB | High (3-address code) | After FlowDroid run |
| Guard-related source snippets | ~5-15KB | Medium (Java source) | Always |
| Full Java source (fallback) | ~512KB | Low (decompiled) | When Jimple unavailable |

## LLM Roles

The LLM serves three specific roles where it adds value over regex:

1. **Guard semantic understanding**: Evaluates whether guards like `contains()`, custom validators, or `setPackage()` with dynamic arguments are truly effective
2. **No-path triage**: When tools find no taint path, the LLM can help determine if data flow truly doesn't exist
3. **Cross-engine conflict explanation**: When AppShark and FlowDroid disagree, the LLM provides semantic analysis

The LLM does NOT:
- Produce `actionable_static` verdicts (that's a tool-level verdict)
- Validate tool findings (tools are more precise than LLM)
- Replace regex-based guard evaluators (formal evaluators take precedence)
