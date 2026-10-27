"""Multi-engine UNION aggregator for ampkit_static.

Merges findings from all engines (semgrep/AppShark/FlowDroid/heuristic/LLM)
using set union by (scenario_id, location_key). When multiple engines report
the same vulnerability at the same location, the findings are merged into a
single finding with an `engines` field listing all contributing engines.

Key constraints (Spec-004):
  - UNION is set union by (scenario_id, location.file, location.line)
  - Same location from multiple engines → merge into one finding
  - Different severity → take the highest
  - Aggregator MUST NOT delete any finding (Judge iron rule)
  - Each merged finding has an `engines` field (list of engine names)

Usage:
    from ampkit_static.union_aggregator import union_merge
    merged = union_merge(all_findings)
"""
from __future__ import annotations

import json
from collections import Counter
from typing import Any


# ─── Severity / verdict ordering ───

# Verdict ordering: higher index = more severe / more actionable
VERDICT_ORDER = [
    "not_seen",        # 0 — no evidence found
    "info",            # 1 — unconfirmed observation or compliance fact
    "fact",            # 2 — compliance fact (not a vulnerability)
    "heuristic_only",  # 3 — only heuristic evidence
    "needs_review",    # 4 — some evidence but not proven
    "actionable_static",  # 5 — clear evidence, actionable
    "suppressed",      # 6 — proven but guard blocks
    "proven",          # 7 — taint path confirmed + guard ineffective
    "inconclusive",    # special — analysis incomplete
    "not_applicable",  # special — method structurally inapplicable (DEC-034 baseline track)
]

# Special verdicts do NOT participate in max-merge dedup (R3/DEC-034):
# they must neither override actionable findings nor be silently swallowed.
# A6 minimal-change contract: this set is the only semantic addition.
SPECIAL_VERDICTS = frozenset({"inconclusive", "not_applicable"})

# Evidence level ordering: higher = stronger evidence
EVIDENCE_ORDER = [
    "static_llm_analysis",               # weakest — LLM opinion
    "static_manifest",                   # manifest fact
    "static_heuristic",                  # heuristic pattern match
    "static_heuristic_no_taint_path",    # heuristic with source+sink
    "static_heuristic_no_taint_path_source_only",
    "static_incomplete",                 # analysis incomplete
    "static_pattern",                    # pattern-based
    "static_absence",                    # absence evidence
    "static_taint_path",                 # strongest — taint path confirmed
]


def _verdict_rank(verdict: str) -> int:
    """Return rank of verdict (higher = more actionable)."""
    try:
        return VERDICT_ORDER.index(verdict)
    except ValueError:
        return 2  # default: needs_review rank


def _evidence_rank(evidence_level: str) -> int:
    """Return rank of evidence level (higher = stronger)."""
    try:
        return EVIDENCE_ORDER.index(evidence_level)
    except ValueError:
        return 4  # default: heuristic_no_taint_path rank


def _location_key(finding: dict[str, Any]) -> str:
    """Derive a stable location key from a finding for UNION dedup.

    Key = (scenario_id, source_file, source_line, sink_file_or_method, sink_line)
    This ensures different taint paths (same source but different sinks)
    are NOT merged — they represent distinct vulnerability paths.

    For findings without location info, uses finding_id (no dedup possible).
    """
    scenario_id = finding.get("scenario_id", "unknown")

    # Source location
    source = finding.get("source") or {}
    source_method = source.get("method_signature") or ""
    source_display = source.get("display") or {}
    if isinstance(source_display, dict):
        source_file = source_display.get("path") or ""
        source_line = source_display.get("line") or 0
    else:
        source_file = ""
        source_line = 0

    # Also try location field (Spec-002 format)
    location = finding.get("location") or {}
    if not source_file and location.get("file"):
        source_file = location.get("file", "")
        source_line = location.get("line", 0)

    # Sink location — important for taint paths: same source + different sink = different finding
    sink = finding.get("sink") or {}
    sink_display = sink.get("display") or {}
    if isinstance(sink_display, dict):
        sink_file = sink_display.get("path") or ""
        sink_line = sink_display.get("line") or 0
    else:
        sink_file = ""
        sink_line = 0

    # Also use sink method_signature for uniqueness (different methods = different findings)
    sink_method = sink.get("method_signature") or ""

    # Prefer stable semantic endpoint identities over inferred source lines.
    # AppShark often exposes only a Jimple local while FlowDroid exposes the
    # exact statement; their JADX line estimates can differ even for the same
    # flow.  Entry + source API + sink API + sink callsite merges those engines
    # without collapsing distinct source APIs (for example getData vs
    # getQueryParameter) that reach the same sink.
    entry_method = str((finding.get("entry") or {}).get("method") or "")
    if source_method and sink_method:
        return (
            f"{scenario_id}::entry={entry_method}::source={source_method}::"
            f"sink={sink_method}::{sink_file}::{sink_line}"
        )

    # If no source location, fall back to sink location
    if not source_file:
        source_file = sink_file
        source_line = sink_line

    # If still no location, use finding_id as key (no dedup possible)
    if not source_file and not sink_file:
        return f"{scenario_id}::finding_id={finding.get('finding_id', '')}"

    # Build key: source_file:source_line + sink_file:sink_line:method
    # This differentiates taint paths that reach different sinks from the same source
    source_part = f"{source_file}::{source_line}"
    sink_part = f"{sink_file}::{sink_line}::{sink_method}" if sink_file or sink_method else ""

    return f"{scenario_id}::{source_part}::{sink_part}"


def _engine_name(finding: dict[str, Any]) -> str:
    """Derive the engine name from a finding."""
    evidence_level = finding.get("evidence_level", "")

    # Check explicit engines field
    if finding.get("engines"):
        return finding["engines"][0] if isinstance(finding["engines"], list) else str(finding["engines"])

    # Derive from evidence_level
    if evidence_level == "static_taint_path":
        # Could be AppShark or FlowDroid — check source
        source = finding.get("source") or {}
        anchor = source.get("engine_anchor") or ""
        if isinstance(anchor, str):
            if "flowdroid" in anchor.lower():
                return "flowdroid"
        return "appshark"
    elif evidence_level.startswith("static_heuristic"):
        return "heuristic"
    elif evidence_level == "static_manifest":
        return "manifest"
    elif evidence_level == "static_llm_analysis":
        return "llm"
    elif evidence_level == "static_pattern":
        return "semgrep_pattern"
    elif evidence_level == "static_incomplete":
        return "unknown"
    elif evidence_level == "static_absence":
        return "absence_check"
    else:
        return "unknown"


def _merge_findings(findings_group: list[dict[str, Any]]) -> dict[str, Any]:
    """Merge a group of findings at the same location into one.

    Merge strategy:
      - Take the finding with the highest evidence level as the base
      - Add engines field listing all contributing engines
      - Take the highest verdict (by VERDICT_ORDER)
      - Take the highest evidence_level (by EVIDENCE_ORDER)
      - Combine evidence_refs from all findings
      - Combine coverage_gaps from all findings
      - Keep the longest title and remediation
      - Merge extensions from all findings
    """
    if len(findings_group) == 1:
        f = findings_group[0]
        explicit = f.get("engines") or []
        if not isinstance(explicit, list):
            explicit = [str(explicit)]
        f["engines"] = list(dict.fromkeys(explicit or [_engine_name(f)]))
        return f

    # Sort by evidence rank (strongest first)
    sorted_group = sorted(findings_group, key=lambda f: _evidence_rank(f.get("evidence_level", "")), reverse=True)
    base = sorted_group[0].copy()  # start with strongest evidence finding

    # Collect all engine names
    engines: list[str] = []
    for finding in findings_group:
        explicit = finding.get("engines") or []
        if isinstance(explicit, list):
            engines.extend(str(engine) for engine in explicit)
        elif explicit:
            engines.append(str(explicit))
        else:
            engines.append(_engine_name(finding))
    # Dedup engine names while preserving order
    seen = set()
    unique_engines = []
    for e in engines:
        if e not in seen:
            seen.add(e)
            unique_engines.append(e)
    base["engines"] = unique_engines

    # Take highest verdict
    highest_verdict = max(findings_group, key=lambda f: _verdict_rank(f.get("verdict", "")))
    # Special verdicts (inconclusive / not_applicable) must not override
    # actionable findings — and a real finding present in the group wins over
    # them (R3/DEC-034: not_applicable 不参与 max 归并).
    if highest_verdict.get("verdict") in SPECIAL_VERDICTS:
        # Find the highest non-special verdict
        non_special = [f for f in findings_group if f.get("verdict") not in SPECIAL_VERDICTS]
        if non_special:
            highest_verdict = max(non_special, key=lambda f: _verdict_rank(f.get("verdict", "")))
    base["verdict"] = highest_verdict.get("verdict", base.get("verdict", "needs_review"))

    # Take highest evidence level
    highest_evidence = sorted_group[0].get("evidence_level", "")
    base["evidence_level"] = highest_evidence

    # Combine evidence_refs
    all_refs = []
    for f in findings_group:
        refs = f.get("evidence_refs") or []
        for ref in refs:
            if ref not in all_refs:
                all_refs.append(ref)
    base["evidence_refs"] = all_refs

    # Combine coverage_gaps
    all_gaps = []
    for f in findings_group:
        gaps = f.get("coverage_gaps") or []
        for gap in gaps:
            if gap not in all_gaps:
                all_gaps.append(gap)
    base["coverage_gaps"] = all_gaps

    # Keep the longest/most descriptive title
    best_title = max(findings_group, key=lambda f: len(f.get("title") or ""))
    base["title"] = best_title.get("title", base.get("title", ""))

    # Keep the longest/most descriptive remediation
    best_remediation = max(findings_group, key=lambda f: len(f.get("remediation") or ""))
    base["remediation"] = best_remediation.get("remediation", base.get("remediation", ""))

    # Merge extensions
    merged_extensions = base.get("extensions") or {}
    for f in findings_group:
        ext = f.get("extensions") or {}
        for key, value in ext.items():
            if key not in merged_extensions:
                merged_extensions[key] = value
    base["extensions"] = merged_extensions

    # Add union metadata
    base["union_meta"] = {
        "merged_count": len(findings_group),
        "source_findings": [f.get("finding_id") for f in findings_group],
    }

    # Generate a new stable finding_id that incorporates all source finding_ids
    # The finding_id for merged findings uses a hash of all source finding_ids
    import hashlib
    source_ids = sorted(f.get("finding_id", "") for f in findings_group)
    base["finding_id"] = "fnd_" + hashlib.sha256("\0".join(source_ids).encode()).hexdigest()[:20]

    return base


def union_merge(all_findings: list[dict[str, Any]]) -> list[dict[str, Any]]:
    """Merge findings from multiple engines using UNION strategy.

    Args:
        all_findings: list of FindingEnvelope dicts from all engines

    Returns:
        list of merged FindingEnvelope dicts, deduped by location

    The UNION strategy:
      1. Group findings by location_key (scenario_id + file + line)
      2. Within each group, merge into a single finding
      3. Each merged finding has `engines` field listing contributing engines
      4. Take highest verdict and highest evidence_level
      5. NO findings are deleted — only merged (Judge iron rule)
      6. Findings with no location get their own groups (no merge possible)
    """
    if not all_findings:
        return []

    # Group by location key
    groups: dict[str, list[dict[str, Any]]] = {}
    unmergeable: list[dict[str, Any]] = []

    for finding in all_findings:
        key = _location_key(finding)
        # If key contains finding_id (no location), can't merge
        if "finding_id=" in key:
            finding["engines"] = [_engine_name(finding)]
            unmergeable.append(finding)
        else:
            groups.setdefault(key, []).append(finding)

    # Merge each group
    merged: list[dict[str, Any]] = []
    for key, group in groups.items():
        merged_finding = _merge_findings(group)
        merged.append(merged_finding)

    # Add unmergeable findings
    merged.extend(unmergeable)

    # Verify: UNION result ≥ any single engine
    # (This is guaranteed by set union semantics — we never drop findings)
    return merged
