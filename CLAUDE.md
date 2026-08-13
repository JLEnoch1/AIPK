# AIPK — Current State Document

> **This is the single source of truth for every new Claude session.**
> Read this first, then branch into specific files as needed.
> Last updated: 2026-08-11

## What This Project Is

AIPK Static is an **AI-augmented Android security scanner** for internal enterprise apps.
Developer submits APK → pipeline runs static analysis → produces a vulnerability report with evidence chain and verdict grading.

**Target user**: Developers who are NOT security experts. They self-serve via `ampkit scan`.

## Current Version

- **Code version**: `2.0.0` (`ampkit_static/__init__.py`)
- **Scenario pack**: `static-m2@2.0.0` (28 scenarios)
- **Active branch**: `002-xxx`
- **Main branch**: `main`

## Pipeline Architecture (Current — As Implemented)

```
APK → preflight → manifest → JADX → Semgrep
                                     ↓
                              ┌─ selector (per scenario)
                              ├─ AppShark (1 process, all rules)
                              ├─ FlowDroid (1 process, shared source/sink model)
                              ├─ LLM semantic reviewer (opt-in, --llm)
                              ├─ Judge (per scenario)
                              ├─ UNION merge (dedup by scenario+source+sink)
                              ├─ DEC-028 demotion (taint_required w/o taint path → info)
                              ├─ Cross-validation (tool↔tool, LLM→tool, never LLM↔LLM)
                              ├─ LLM guard assessment (advisory, never overrides formal evaluator)
                              ├─ Evidence chain + Verdict grading (4-dimension scoring)
                              ├─ Report fields enrichment
                              └─ Report (Markdown + HTML)
```

**Key invariant**: AppShark runs 1 process per APK. FlowDroid runs 1 process per APK. LLM is opt-in.

## Module Map

| Module | Lines | Role |
|--------|-------|------|
| `pipeline.py` | 4165 | Orchestrator — all stages, scan_apk() entry point |
| `llm_adapter.py` | 2622 | LLM integration — multi-scenario review, guard assessment, prompt construction |
| `flowdroid_adapter.py` | 2660 | FlowDroid subprocess — taint analysis, Jimple/Callgraph export, CallGraph edge export, TerminationState parsing, AIOOBE diagnostics, Soot classpath-first patches (DEC-030) |
| `callgraph_verifier.py` | 280 | Callgraph-verified LLM trace — verifies LLM method signatures against CHA callgraph (DEC-028) |
| `scenario_reachability.py` | 260 | Callgraph-first scenario triage — P0/P1/P2 reachability, solver budget allocation (Plan B) |
| `guard_evaluators.py` | 804 | Guard proof obligations — per-scenario formal evaluators + LLM semantic |
| `evidence_chain.py` | 791 | 4-dimension scoring (exposure, dataflow, guard, completeness) → verdict; solver_exception/OOM/timeout → completeness=0 (DEC-029) |
| `report_fields.py` | 532 | Per-finding report contract — severity, OWASP, CVSS, remediation |
| `full_validation.py` | 514 | Detection matrix — coverage taxonomy, item-level evidence status |
| `cross_validation.py` | 481 | Tool↔Tool and LLM→Tool validation (no LLM↔LLM) |
| `union_aggregator.py` | 327 | Multi-engine dedup by scenario+source+sink |
| `source_mapper.py` | 253 | Jimple→JADX source mapping |
| `scenario_pack.py` | 241 | Scenario-pack.json loader — scenarios, profiles, selectors |
| `signature_discovery.py` | 179 | Semgrep source anchors → Soot signatures |
| `cli.py` | 81 | CLI entry point — argparse, profile selection |

## Verdict Levels

| Verdict | Meaning | Evidence Required |
|---------|---------|-------------------|
| `proven` | Static taint path confirmed, no guard | dataflow≥2, guard≥2, completeness≥2, exposure≥1, total≥6 |
| `suppressed` | Taint path + guard proven | Same as proven but guard=0 |
| `needs_review` | Single engine / heuristic / LLM semantic | Partial evidence |
| `info` | Demoted (DEC-028) — taint_required scenario without real taint path | Evidence insufficient |
| `heuristic_only` | Semgrep source+sink pair only | No taint path |
| `not_seen` | No evidence | — |

## LLM Positioning (Final — 7 iterations resolved)

The LLM's role in the pipeline went through 7 revisions (DEC-020→021→026→027→028). Current state:

1. **LLM is a semantic reviewer, not a taint engine.** Its output is `evidence_level: llm_semantic_analysis` (dataflow=0 by default)
2. **LLM reads Jimple + Callgraph** (not raw Java source) when FlowDroid has run
3. **LLM never validates LLM** — cross-validation is tool↔tool and LLM→tool only
4. **LLM guard assessment is advisory** — never overrides formal_evaluator proofs
5. **LLM findings are attached to deterministic findings** as reviews, not as independent findings
6. **Exception (DEC-028)**: When FlowDroid ran `callgraph_only=True` (solver didn't execute), LLM semantic findings are NOT demoted to `info` — they are the only taint evidence available
7. **LLM Gap pass is superseded** — the single bounded reviewer already consumes path/no-path diagnostics
8. **LLM→FlowDroid feedback loop is superseded** — LLM-discovered sources/sinks are persisted as declarative extensions for future scans

### DEC-028 `callgraph_verified_llm` (implemented)

- LLM produces structured method signatures → Callgraph verifies reachability
- Verified → `dataflow=1` (not 0), verdict=needs_review, confidence=medium
- Not verified → dataflow=0 (same as current llm_semantic_analysis)
- Key files: `callgraph_verifier.py`, `tools/CallGraphExporter.java`, modified `evidence_chain.py`, `llm_adapter.py`, `pipeline.py`, `flowdroid_adapter.py`
- Status: **implemented** — 39 unit tests passing

## Active Decision Log (Effective DECs)

Superseded DECs are struck through. Only the **effective** decision matters:

| DEC | Effective Decision | Supersedes |
|-----|-------------------|------------|
| DEC-001 | Fixed fixture + JUDGE-DL-WEBVIEW-001 v1.0.0 accepted | — |
| ~~DEC-002~~ | — | → DEC-005 |
| ~~DEC-003~~ | — | → DEC-006 |
| ~~DEC-004~~ | — | → DEC-005 |
| DEC-005 | Command-level repro sufficient; project → product candidate | DEC-002,004 |
| DEC-006 | Target user = developers (not security engineers) | DEC-003 |
| ~~DEC-007~~ | — | → DEC-013 |
| DEC-008 | Self-owned APK accepted as FIX-DEV-001 | — |
| DEC-009 | Network isolation verified; no dynamic probe yet | — |
| DEC-010 | Operator declaration closes account-status gate | — |
| DEC-011 | Environment blocked (Wi-Fi on, device offline) | — |
| DEC-012 | AI Intent produced evidence; PATH-DEV-001 = inconclusive | — |
| DEC-013 | Scope → static scanner M0; dynamic deferred | DEC-007 |
| DEC-014 | Module stack: Manifest + JADX + Semgrep + AppShark + Static Judge | — |
| DEC-015 | Semantic anchors (not line numbers); guard = independent verification | — |
| DEC-016 | M0 baseline accepted: 4 fixtures, 5-min AppShark, gated recall | — |
| DEC-017 | Intent-redirect as next scenario on same static trunk | — |
| DEC-018 | AppShark → secondary; 3-layer degradation (AppShark + heuristic + FlowDroid/LLM) | — |
| DEC-019 | 3-layer doc governance: frozen (00-05) / living (DEC, scenario-pack) / milestone (06+) | — |
| DEC-020 | No real device; FlowDroid mandatory; verdict max=proven (no confirmed) | — |
| DEC-021 | LLM output ≠ formal taint path; guard = structured proof obligations; LLM "90%+" claim revoked | DEC-020 (LLM claims) |
| DEC-022 | FlowDroid IFDS solver NPE: nocallbacks fallback; solver_exception → break | — |
| DEC-023 | Each FlowDroid Source → independent taint path (was sources[0] only) | — |
| DEC-024 | Taint path nodes → JADX source mapping + short labels | — |
| DEC-025 | LLM prompt includes structured taint paths as evidence | — |
| DEC-026 | 4-dimension scoring (exposure/dataflow/guard/completeness) replaces engine-count | DEC-020 (≥2 engines) |
| DEC-027 | LLM = semantic reviewer; coverage ≠ taint coverage; 14 taint-required items | — |
| DEC-028 | `callgraph_verified_llm` evidence level — implemented | — |
| DEC-029 | AIOOBE/OOM/timeout/TerminationState≠Success → PARTIAL/ERROR; completeness=0; AbstractHost sync patch; Soot bootclasspath override | DEC-022 (solver_exception handling) |
| DEC-030 | Classpath-first patch loading (no -Xbootclasspath/p); unified _classify_flowdroid_result(); two-pass AIOOBE parser; callgraph-only classification; result_reliability check; AMPKIT_VERIFY_SOOT_PATCH gate | DEC-029 (bootclasspath on JDK 17+) |

## Known Issues & Open Questions

1. **pipeline.py is 4165 lines** — needs decomposition into stage modules
2. **implementation-run.json is stale** — shows T006 as active but all tasks are done
3. **No CLAUDE.md existed** (this file is the fix)
4. ~~**callgraph_verifier.py not implemented**~~ — DEC-028 is now implemented (callgraph_verifier.py + CallGraphExporter.java)
5. **FlowDroid solver AIOOBE on large APKs** — DEC-029/030: all runtime validation fixes applied; AbstractHost sync patch via classpath-first (verified on 89MB APK: patch loads, AIOOBE=0 both runs, race is nondeterministic); _classify_flowdroid_result() checks result_reliability + exit_code; callgraph-only uses classifier (not hard-coded complete); AIOOBE parser has exception boundary, wrapper_sites, text_occurrence_count; class-load logging gated by AMPKIT_VERIFY_SOOT_PATCH; SimpleLocalDefs and OOM are independent failure modes not covered by AIOOBE patch
6. **Memory files are fragmented** — 16 files, many overlapping, need consolidation

## How to Work Here

### Running the pipeline
```bash
# Basic scan (no LLM)
ampkit scan <apk> --profile static-m2 --output out/scan-1

# With LLM semantic review
ampkit scan <apk> --profile static-m2 --llm --output out/scan-2

# Specific profile
ampkit scan <apk> --profile static-m0  # deeplink-webview only
ampkit scan <apk> --profile static-m1  # + intent-redirect
ampkit scan <apk> --profile static-m2  # all 28 scenarios
```

### Running tests
```bash
pytest tests/ -v
```

### Key files to read first
1. This file (CLAUDE.md)
2. `decision_log.md` — for the full reasoning behind any DEC
3. `scenario-pack.json` — for scenario definitions and guard configs
4. `ampkit_static/pipeline.py` — for the actual pipeline flow

### Before making changes
- Check `decision_log.md` for relevant DECs
- If you find a design flaw, **stop and critique** before implementing (per `dont-execute-bad-design` feedback)
- New scenarios go through `scenario-pack.json`, not hardcoded
- LLM findings are never equivalent to tool findings — they are advisory/semantic

## Document Hierarchy

```
00-05 (frozen, M0 history)  ← never modify
06-11 (milestone specs)     ← new milestones only
decision_log.md             ← append-only, each DEC has status
scenario-pack.json          ← version-incremented
specs/00-master-pipeline.md ← 19 spec execution plan
docs/                       ← architecture docs, diagrams, onboarding
```
