from __future__ import annotations

import hashlib
import json
import os
import platform
import re
import shutil
import signal
import struct
import subprocess
import sys
import tempfile
import time
import zipfile
from collections import Counter
from datetime import datetime
from pathlib import Path
from typing import Any, Iterable

ROOT = Path(__file__).resolve().parent.parent

# Re-export from stages.infra for backward compatibility
from ampkit_static.stages.infra import (
    ScanError,
    cache_root,
    now_iso,
    new_scan_id,
    sha256_file,
    stable_hash,
    write_json,
    write_jsonl,
    executable,
    run_process,
    tool_version,
    _log_progress,
)

# Default scenario pack loaded at module level; can be overridden per scan
_DEFAULT_PACK = None
SCHEMA_VERSIONS = {
    "run": "run/v1",
    "fact": "fact/v1",
    "candidate": "candidate/v1",
    "finding": "finding/v2",
    "coverage": "coverage/v1",
    "evidence_index": "evidence-index/v1",
}
APPSHARK_COMMIT = "60ab8911eabd6b93c0967dbcf634468d274402b0"


def load_scenario_pack() -> Any:
    """Load the default scenario pack (lazy, once)."""
    global _DEFAULT_PACK
    if _DEFAULT_PACK is None:
        from ampkit_static.scenario_pack import ScenarioPack
        _DEFAULT_PACK = ScenarioPack.load()
    return _DEFAULT_PACK


def inspect_dex_header(data: bytes) -> int | None:
    if len(data) < 0x70 or not data.startswith(b"dex\n"):
        return None
    return struct.unpack_from("<I", data, 0x58)[0]


def preflight(apk: Path) -> dict[str, Any]:
    if not apk.is_file():
        raise ScanError(f"APK not found: {apk}")
    if apk.suffix.lower() != ".apk":
        raise ScanError("input must use the .apk extension")
    size = apk.stat().st_size
    if size <= 0 or size > 2 * 1024 * 1024 * 1024:
        raise ScanError(f"APK size outside accepted range: {size}")
    try:
        with zipfile.ZipFile(apk) as archive:
            entries = archive.infolist()
            if len(entries) > 200_000:
                raise ScanError("APK contains too many ZIP entries")
            total = 0
            dex_profile = []
            native_count = 0
            for info in entries:
                normalized = Path(info.filename)
                if (
                    info.filename.startswith(("/", "\\"))
                    or ".." in normalized.parts
                    or "\x00" in info.filename
                ):
                    raise ScanError(f"unsafe ZIP entry: {info.filename!r}")
                total += info.file_size
                if total > 8 * 1024 * 1024 * 1024:
                    raise ScanError("APK uncompressed size exceeds safety limit")
                if info.compress_size and info.file_size / info.compress_size > 1000:
                    raise ScanError(f"suspicious ZIP ratio: {info.filename!r}")
                if re.fullmatch(r"classes(?:\d+)?\.dex", info.filename):
                    with archive.open(info) as handle:
                        header = handle.read(0x70)
                    dex_profile.append(
                        {
                            "name": info.filename,
                            "bytes": info.file_size,
                            "method_ids": inspect_dex_header(header),
                        }
                    )
                if info.filename.startswith("lib/") and info.filename.endswith(".so"):
                    native_count += 1
            if "AndroidManifest.xml" not in archive.namelist() or not dex_profile:
                raise ScanError("APK lacks AndroidManifest.xml or DEX")
    except zipfile.BadZipFile as exc:
        raise ScanError(f"invalid APK ZIP: {exc}") from exc
    return {
        "sha256": sha256_file(apk),
        "bytes": size,
        "zip_entries": len(entries),
        "uncompressed_bytes": total,
        "dex": dex_profile,
        "dex_count": len(dex_profile),
        "method_ids_total": sum(item["method_ids"] or 0 for item in dex_profile),
        "native_library_count": native_count,
    }


# Manifest stage — imported from stages/manifest.py
from ampkit_static.stages.manifest import find_aapt2, inspect_manifest



# JADX stage — imported from stages/jadx.py
from ampkit_static.stages.jadx import find_jadx, run_jadx



# Semgrep stage — imported from stages/semgrep.py
from ampkit_static.stages.semgrep import find_semgrep, derive_scenario_id, normalize_semgrep, run_semgrep



def select_deep(
    manifest: dict[str, Any],
    jadx: dict[str, Any],
    semgrep: dict[str, Any],
    facts: list[dict[str, Any]],
    always_deep: bool,
    scenario: Any | None = None,
) -> dict[str, Any]:
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    kinds = Counter(fact["kind"] for fact in facts)
    scenario_kinds = Counter(
        fact["kind"] for fact in facts if fact["scenario_id"] == scenario.scenario_id
    )
    manifest_facts = manifest.get("facts", {})
    # Check manifest requirements from scenario config (ALL must be true)
    exported = all(
        manifest_facts.get(req, False)
        for req in scenario.selector_manifest_required
    )
    # Check manifest_required_any (ANY one being true is sufficient)
    manifest_any = any(
        manifest_facts.get(req, False)
        for req in scenario.selector_manifest_required_any
    )
    # Check semgrep requirements — ONLY facts belonging to this scenario
    required_kinds = scenario.selector_semgrep_required_kinds
    semgrep_matched = (
        all(scenario_kinds[k] > 0 for k in required_kinds)
        if required_kinds
        else False
    )
    coverage_complete = (
        manifest.get("coverage") == "complete"
        and jadx.get("coverage") == "complete"
        and semgrep.get("coverage") == "complete"
    )
    # For heuristic-only scenarios: select if any fact matches, no deep analysis needed
    if scenario.skip_deep:
        heuristic_matched = semgrep_matched or manifest_any
        selected = always_deep or heuristic_matched
        reason = (
            "always_on_baseline" if always_deep
            else "heuristic_fact_match" if heuristic_matched
            else "no_heuristic_fact"
        )
        return {
            "stage": "selector",
            "status": "complete",
            "coverage": "complete",
            "elapsed_ms": 0,
            "selected": selected,
            "reason": reason,
            "rule_ids": [],  # no AppShark rules for heuristic-only scenarios
            "skip_deep": True,
            "fact_counts": dict(kinds),
            "coverage_complete": coverage_complete,
        }
    # For taint-path scenarios (existing logic)
    # manifest_required empty means no manifest gating needed (e.g., code-security)
    manifest_gated = (
        (not scenario.selector_manifest_required or exported)
        and (not scenario.selector_manifest_required_any or manifest_any)
    )
    if scenario.requires_taint_analysis and not scenario.candidate_gate_enabled:
        selected = True
        return {
            "stage": "selector",
            "status": "complete",
            "coverage": "complete",
            "elapsed_ms": 0,
            "selected": selected,
            "reason": (
                "always_on_baseline"
                if always_deep
                else "taint_model_full_scan"
                if manifest_gated
                else "taint_model_full_scan_manifest_context_negative"
            ),
            "rule_ids": [scenario.appshark_rule_name]
            if selected and scenario.has_appshark_rules
            else [],
            "skip_deep": False,
            "fact_counts": dict(kinds),
            "coverage_complete": coverage_complete,
            "semgrep_candidate_present": semgrep_matched,
        }
    matched = manifest_gated and semgrep_matched
    force_on_degraded = (
        scenario.selector_force_deep_on_degraded
        and not coverage_complete
        and manifest_gated
        and (scenario_kinds["source"] > 0 or scenario_kinds["sink"] > 0)
    )
    selected = always_deep or matched or force_on_degraded
    reason = (
        "always_on_baseline"
        if always_deep
        else "fast_gate_match"
        if matched
        else "coverage_degraded_force_deep"
        if force_on_degraded
        else "complete_coverage_no_candidate"
    )
    rule_ids = [scenario.appshark_rule_name] if selected else []
    return {
        "stage": "selector",
        "status": "complete",
        "coverage": "complete",
        "elapsed_ms": 0,
        "selected": selected,
        "reason": reason,
        "rule_ids": rule_ids,
        "skip_deep": False,
        "fact_counts": dict(kinds),
        "coverage_complete": coverage_complete,
    }


# IFDS/AppShark stage — imported from stages/ifds.py
from ampkit_static.stages.ifds import find_appshark, appshark_paths, appshark_rule_processed, run_appshark

def locate_source_for_path(sources: Path | None, path: dict[str, Any]) -> Path | None:
    if not sources:
        return None
    signature = str(path.get("position") or path.get("entry_method") or "")
    match = re.match(r"<([^:]+):", signature)
    if match:
        candidate = sources / (match.group(1).replace(".", "/") + ".java")
        if candidate.is_file():
            return candidate
    return None


def map_taint_path_to_source(
    taint_path: list[str],
    sources: Path | None,
    *,
    path_nodes: list[dict[str, Any]] | None = None,
) -> list[dict[str, Any]]:
    """Map taint path nodes to JADX decompiled source context.

    For each node in the taint path, extract the Jimple method signature,
    locate the corresponding JADX .java file, and find the method's line
    number in the decompiled source.

    Args:
        taint_path: List of target strings from AppShark/FlowDroid
                    (format: "<ClassName: RetType method(Args)>->$local_var" or just Jimple sig)
        sources: Root directory of JADX decompiled Java sources
        path_nodes: Optional structured PathElement data from FlowDroid
                    (each has statement, method, access_path)

    Returns:
        List of dicts with per-node source context:
        [
          {
            "node": "<ClassName: ...>->$var",
            "method_signature": "<ClassName: RetType method(Args)>",
            "class_name": "com.example.Class",
            "method_name": "onCreate",
            "source_file": "com/example/Class.java",
            "source_file_path": "/abs/path/to/Class.java",
            "line_number": 42,
            "statement": "virtualinvoke $r0.<...>()",
            "access_path": "$r0",
          },
          ...
        ]
    """
    from ampkit_static.source_mapper import map_path_nodes_to_jadx

    return map_path_nodes_to_jadx(
        taint_path,
        sources,
        path_nodes=path_nodes,
    )


def _heuristic_evidence_level(scenario: Any) -> str:
    """Map a non-taint scenario's analysis requirement to its evidence_level.

    `judge_heuristic` only runs for scenarios whose `analysis.requirement` is
    not `taint_required`.  The evidence_level reflects how the scenario's
    finding is evidenced: a structural capability (static_structural), a
    manifest configuration (static_manifest), or a semgrep pattern with
    optional LLM code review (static_pattern).
    """
    return {
        "structural": "static_structural",
        "manifest": "static_manifest",
        "pattern_or_configuration": "static_pattern",
        "absence": "static_absence",
    }.get(scenario.analysis_requirement, "static_heuristic")


def judge_heuristic(
    artifact_sha: str,
    package_name: str | None,
    manifest: dict[str, Any],
    facts: list[dict[str, Any]],
    scenario: Any | None = None,
) -> list[dict[str, Any]]:
    """Judge for heuristic-only scenarios: produce findings from Semgrep/Manifest
    facts directly, without AppShark taint paths."""
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    findings = []
    manifest_facts = manifest.get("facts", {})
    verdict_map = scenario.heuristic_verdict_map
    evidence_level = _heuristic_evidence_level(scenario)

    # ─── Semgrep fact-based findings ───
    scenario_facts = [f for f in facts if f["scenario_id"] == scenario.scenario_id]
    seen_kinds: set[str] = set()
    # Taint-shaped heuristic scenarios must not combine an arbitrary source in
    # one library with an arbitrary sink in another.  Require a co-located
    # source/sink pair and suppress the pair when a guard marker is present in
    # that same file.  This is still heuristic evidence, but it has a defensible
    # local data-flow boundary and avoids systematic cross-package false joins.
    paired_mode = "source" in verdict_map and "sink" in verdict_map
    paired_finding_count = 0
    if paired_mode:
        by_path: dict[str, dict[str, list[dict[str, Any]]]] = {}
        for fact in scenario_facts:
            path = str((fact.get("anchor") or {}).get("path") or "")
            if not path:
                continue
            by_path.setdefault(path, {}).setdefault(fact["kind"], []).append(fact)
        for path, kinds_by_path in sorted(by_path.items()):
            if (
                not kinds_by_path.get("source")
                or not kinds_by_path.get("sink")
                or kinds_by_path.get("guard")
            ):
                continue
            source_fact = kinds_by_path["source"][0]
            sink_fact = kinds_by_path["sink"][0]
            mapping = verdict_map["sink"]
            source_anchor = source_fact.get("anchor") or {}
            sink_anchor = sink_fact.get("anchor") or {}
            findings.append({
                "schema_version": SCHEMA_VERSIONS["finding"],
                "finding_id": "fnd_" + stable_hash(
                    artifact_sha, scenario.scenario_id, path, "source-to-sink",
                ),
                "scenario_id": scenario.scenario_id,
                "verdict": mapping.get("verdict", "needs_review"),
                "evidence_level": evidence_level,
                "evidence_type": EVIDENCE_TYPE_MAP.get(
                    evidence_level, evidence_level
                ),
                "confidence": "medium",
                "location": _location_from_anchor(source_anchor, "approximate"),
                "artifact_sha256": artifact_sha,
                "entry": {"package": package_name},
                "source": {"engine_anchor": None, "display": source_anchor},
                "sink": {
                    "method_signature": "",
                    "engine_anchor": None,
                    "display": sink_anchor,
                },
                "taint_path": [source_anchor, sink_anchor],
                "guard": {"status": "not_seen", "policy": scenario.scenario_id},
                "coverage_gaps": [],
                "evidence_refs": ["stage/semgrep/results.json"],
                "title": mapping.get(
                    "title", f"{scenario.scenario_id}: source-to-sink"
                ),
                "remediation": mapping.get("remediation", scenario.remediation),
                "kind": "source-to-sink",
            })
            # Preserve the existing one-finding-per-kind behavior and keep the
            # report manageable on SDK-heavy APKs.
            paired_finding_count += 1
            break
        # Only mark source/sink/guard as seen if paired_mode produced findings.
        # If no same-file pairs were found, fall back to per-kind findings so
        # that source and sink are still reported independently.
        if paired_finding_count > 0:
            seen_kinds.update({"source", "sink", "guard"})

    for fact in scenario_facts:
        kind = fact["kind"]
        # Purpose-split rules (weak-algorithm.md5-checksum vs .md5-password,
        # insecure-random.random-non-security) grade by `kind + "." + purpose`,
        # falling back to the parent kind's verdict when no purpose key exists.
        purpose = fact.get("purpose") or ""
        eff_kind = f"{kind}.{purpose}" if purpose else kind
        if eff_kind in seen_kinds:
            continue
        if eff_kind in verdict_map:
            mapping = verdict_map[eff_kind]
        elif kind in verdict_map:
            mapping = verdict_map[kind]
        else:
            continue
        seen_kinds.add(eff_kind)
        finding_id = "fnd_" + stable_hash(
            artifact_sha, scenario.scenario_id, eff_kind,
        )
        display = fact.get("anchor") or {}
        findings.append({
            "schema_version": SCHEMA_VERSIONS["finding"],
            "finding_id": finding_id,
            "scenario_id": scenario.scenario_id,
            "verdict": mapping.get("verdict", "needs_review"),
            "evidence_level": evidence_level,
            "evidence_type": EVIDENCE_TYPE_MAP.get(evidence_level, evidence_level),
            "confidence": "medium",
            "location": _location_from_anchor(display, "exact"),
            "artifact_sha256": artifact_sha,
            "entry": {"package": package_name},
            "source": {
                "engine_anchor": None,
                "display": display,
            },
            "sink": {
                "method_signature": "",
                "engine_anchor": None,
                "display": display,
            },
            "taint_path": None,
            "guard": {"status": "heuristic", "policy": scenario.scenario_id},
            "coverage_gaps": [],
            "evidence_refs": ["stage/semgrep/results.json"],
            "title": mapping.get("title", f"{scenario.scenario_id}: {kind}"),
            "remediation": mapping.get("remediation", scenario.remediation),
            "kind": eff_kind,
        })

    # ─── Manifest fact-based findings ───
    manifest_kinds_in_verdict_map = [
        k for k in verdict_map if k in manifest_facts and manifest_facts[k]
    ]
    for kind in manifest_kinds_in_verdict_map:
        if kind in seen_kinds:
            continue
        seen_kinds.add(kind)
        mapping = verdict_map[kind]
        finding_id = "fnd_" + stable_hash(
            artifact_sha, scenario.scenario_id, kind,
        )
        findings.append({
            "schema_version": SCHEMA_VERSIONS["finding"],
            "finding_id": finding_id,
            "scenario_id": scenario.scenario_id,
            "verdict": mapping.get("verdict", "actionable_static"),
            "evidence_level": "static_manifest",
            "evidence_type": "static_manifest",
            "confidence": "low",
            "location": {"file": None, "line": None, "method_signature": None, "precision": "approximate"},
            "artifact_sha256": artifact_sha,
            "entry": {"package": package_name},
            "source": {
                "engine_anchor": f"manifest:{kind}",
                "display": None,
            },
            "sink": {
                "method_signature": "",
                "engine_anchor": None,
                "display": None,
            },
            "taint_path": None,
            "guard": {"status": "heuristic", "policy": scenario.scenario_id},
            "coverage_gaps": [],
            "evidence_refs": ["stage/manifest/manifest_xmltree.txt"],
            "title": mapping.get("title", f"{scenario.scenario_id}: {kind}"),
            "remediation": mapping.get("remediation", scenario.remediation),
            "kind": kind,
        })

    return findings


def evaluate_guard(
    source_file: Path | None,
    scenario: Any | None = None,
    scenario_facts: list[dict[str, Any]] | None = None,
    llm_guard_assessment: dict[str, Any] | None = None,
) -> dict[str, Any]:
    """Evaluate guard evidence using the scenario-specific evaluator.

    Assessment method hierarchy (highest authority first):
      1. formal_evaluator: regex guard_evaluator (most precise for known patterns)
      2. llm_semantic: LLM semantic guard assessment (can handle complex guards)
      3. regex_heuristic: Semgrep guard anchor (lowest authority)

    When a formal_evaluator is available, it takes precedence. When only
    LLM assessment is available, its verdict is respected (including
    llm_proven status). When only heuristic evidence exists, the guard
    is seen_not_proven.
    """
    from ampkit_static.guard_evaluators import GuardEvaluator
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()

    # Priority 1: formal_evaluator (regex-based guard_evaluator)
    if GuardEvaluator.has_evaluator(scenario.scenario_id):
        evaluator = GuardEvaluator.for_scenario(scenario.scenario_id)
        result = evaluator.evaluate(source_file)
        result["assessment_method"] = "formal_evaluator"
        # If formal evaluator proven, that's authoritative
        if result.get("proven"):
            return result
        # If formal evaluator didn't prove, but LLM semantically assessed
        # all obligations as satisfied, record as supplementary evidence.
        # LLM's semantic opinion cannot override formal evaluator — the guard
        # remains seen_not_proven until the structural evaluator succeeds.
        if llm_guard_assessment and llm_guard_assessment.get("llm_semantic_proven"):
            result["llm_supplementary"] = {
                "assessment_method": "llm_semantic",
                "llm_semantic_proven": True,
                "status": llm_guard_assessment.get("status"),
                "description": llm_guard_assessment.get("description"),
                "obligation_evidence": llm_guard_assessment.get("obligation_evidence"),
            }
        return result

    # Priority 2: LLM semantic guard assessment
    if llm_guard_assessment:
        return {
            "policy": scenario.guard_policy or f"{scenario.scenario_id}/guard-review-v1",
            "status": llm_guard_assessment.get("status", "not_seen"),
            "proven": llm_guard_assessment.get("proven", False),
            "source_file": str(source_file) if source_file else None,
            "proof_obligations": llm_guard_assessment.get("proof_obligations", {}),
            "obligation_evidence": llm_guard_assessment.get("obligation_evidence", {}),
            "trace": [llm_guard_assessment.get("description", "LLM semantic assessment")],
            "assessment_method": "llm_semantic",
            "formal_evaluator_available": False,
        }

    # Priority 3: regex_heuristic (Semgrep guard anchors)
    guard_facts = [
        fact for fact in (scenario_facts or []) if fact.get("kind") == "guard"
    ]
    return {
        "policy": scenario.guard_policy or f"{scenario.scenario_id}/guard-review-v1",
        "status": "seen_not_proven" if guard_facts else "not_seen",
        "proven": False,
        "source_file": str(source_file) if source_file else None,
        "proof_obligations": {},
        "trace": [
            {
                "kind": "semgrep_guard_candidate",
                "rule_id": fact.get("rule_id"),
                "anchor": fact.get("anchor"),
            }
            for fact in guard_facts
        ] or ["No configured guard candidate was observed for this machine path"],
        "assessment_method": "regex_heuristic",
        "formal_evaluator_available": False,
    }


def first_fact(facts: list[dict[str, Any]], kind: str) -> dict[str, Any] | None:
    return next((fact for fact in facts if fact["kind"] == kind), None)


def co_located_source_sink(
    facts: list[dict[str, Any]],
) -> tuple[dict[str, Any], dict[str, Any]] | None:
    """Return a same-file source/sink pair with no same-file guard."""
    by_path: dict[str, dict[str, list[dict[str, Any]]]] = {}
    for fact in facts:
        path = str((fact.get("anchor") or {}).get("path") or "")
        if not path:
            continue
        by_path.setdefault(path, {}).setdefault(fact["kind"], []).append(fact)
    for path in sorted(by_path):
        kinds = by_path[path]
        if kinds.get("source") and kinds.get("sink") and not kinds.get("guard"):
            return kinds["source"][0], kinds["sink"][0]
    return None


def fact_for_path(
    facts: list[dict[str, Any]], kind: str, path: dict[str, Any]
) -> dict[str, Any] | None:
    signature = str(path.get("position") or path.get("entry_method") or "")
    class_match = re.match(r"<([^:]+):", signature)
    expected_path = (
        class_match.group(1).replace(".", "/") + ".java" if class_match else None
    )
    if expected_path:
        matched = next(
            (
                fact
                for fact in facts
                if fact["kind"] == kind
                and fact.get("anchor", {}).get("path") == expected_path
            ),
            None,
        )
        if matched:
            return matched
    return first_fact(facts, kind)


# ─── Spec-002: Report format enhancement helpers ───
# evidence_type maps evidence_level to a more descriptive enumeration
EVIDENCE_TYPE_MAP = {
    "static_taint_path": "static_taint_path",
    "static_heuristic": "static_heuristic_no_taint_path",
    "static_heuristic_no_taint_path": "static_heuristic_no_taint_path",
    "static_heuristic_no_taint_path_source_only": "static_heuristic_no_taint_path_source_only",
    "static_heuristic_no_taint_path_sink_only": "static_heuristic_no_taint_path_sink_only",
    "static_manifest": "static_manifest",
    "static_pattern": "static_pattern",
    "static_structural": "static_structural",
    "static_absence": "static_absence",
    "static_incomplete": "static_incomplete",
    "cha_reachable": "cha_reachable",
}

# confidence assignment based on evidence_type and verdict
CONFIDENCY_MAP = {
    "static_taint_path": "high",
    "static_heuristic_no_taint_path": "medium",
    "static_heuristic_no_taint_path_source_only": "medium",
    "static_heuristic_no_taint_path_sink_only": "medium",
    "static_manifest": "low",
    "static_incomplete": "low",
    "static_pattern": "medium",
    "static_structural": "medium",
    "static_absence": "low",
    "cha_reachable": "medium",
}


def _location_from_anchor(anchor: dict[str, Any] | None, precision: str = "exact") -> dict[str, Any] | None:
    """Build a location dict from a semgrep/manifest anchor.
    precision: 'exact' for semgrep matches, 'approximate' for heuristic matches."""
    if not anchor:
        return None
    path = anchor.get("path")
    line = anchor.get("line")
    method_sig = anchor.get("method_signature")
    # If anchor has no method_signature, try to construct one from the display
    if not method_sig and path and line:
        method_sig = None  # not derivable from semgrep anchor alone
    return {
        "file": path,
        "line": line,
        "method_signature": method_sig,
        "precision": precision,
    }


def _location_from_path(path: dict[str, Any], facts: list[dict[str, Any]]) -> dict[str, Any]:
    """Build a location dict for a taint-path finding from AppShark path data + semgrep facts."""
    position = str(path.get("position") or path.get("entry_method") or "")
    # Extract method_signature from position (which is a Jimple signature)
    method_signature = position if position else None
    # Try to get file:line from the source semgrep fact
    source_fact = fact_for_path(facts, "source", path)
    anchor = source_fact.get("anchor") if source_fact else {}
    file_path = anchor.get("path")
    line = anchor.get("line")
    if not file_path:
        # Derive file from Jimple method signature
        class_match = re.match(r"<([^:]+):", position)
        if class_match:
            file_path = class_match.group(1).replace(".", "/") + ".java"
    return {
        "file": file_path,
        "line": line,
        "method_signature": method_signature,
        "precision": "exact" if line else "approximate",
    }


def _engine_endpoint_signature(path: dict[str, Any], endpoint: str) -> str:
    raw = path.get(endpoint)
    if isinstance(raw, list):
        for value in raw:
            match = re.search(r"<[^>]+>", str(value))
            if match:
                return match.group(0)
    match = re.search(r"<[^>]+>", str(raw or ""))
    return match.group(0) if match else ""


def _configured_endpoint_signature(
    path: dict[str, Any], endpoint: str, configured: list[str]
) -> str:
    observed = _engine_endpoint_signature(path, endpoint)
    compact = lambda value: re.sub(r"\s+", "", value or "")
    if observed and any(compact(observed) == compact(value) for value in configured):
        return observed
    return next(iter(configured), observed)


def _mapped_display(node: dict[str, Any] | None) -> dict[str, Any] | None:
    if not node or not node.get("source_file"):
        return None
    return {
        "path": node.get("source_file"),
        "line": node.get("line_number"),
        "method_signature": node.get("method_signature"),
        "statement": node.get("statement"),
        "precision": node.get("precision", "unmapped"),
    }


def _display_from_signature(method_signature: str | None) -> dict[str, Any] | None:
    """Construct a minimal display dict from a Jimple method signature.

    Used as last-resort fallback when both source_mapper and Semgrep
    fail to provide a code anchor.  The path is derived from the class
    name (com.example.A → com/example/A.java), and precision is
    "signature_only" to signal that the file path is inferred, not
    confirmed by file-system lookup.
    """
    if not method_signature:
        return None
    class_match = re.match(r"<([^:]+):", method_signature)
    if not class_match:
        return None
    class_name = class_match.group(1)
    relative = class_name.replace(".", "/") + ".java"
    return {
        "path": relative,
        "line": None,
        "method_signature": method_signature,
        "precision": "signature_only",
    }


def _path_engine_name(path: dict[str, Any]) -> str:
    return "flowdroid" if str(path.get("engine", "")).lower() == "flowdroid" else "appshark"


def _path_api_sequence(path: dict[str, Any], scenario: Any) -> list[str]:
    sequence: list[str] = []
    for node in path.get("path_nodes") or []:
        matches = re.findall(r"<[^>]+>", str(node.get("statement") or ""))
        if matches:
            sequence.append(matches[-1])
    if not sequence:
        source = _configured_endpoint_signature(
            path, "source", scenario.flowdroid_source_signatures
        )
        sink = _configured_endpoint_signature(
            path, "sink", scenario.flowdroid_sink_signatures
        )
        sequence = [value for value in (source, sink) if value]
    return [re.sub(r"\s+", "", value) for value in sequence]


def _is_subsequence(shorter: list[str], longer: list[str]) -> bool:
    if not shorter or len(shorter) > len(longer):
        return False
    cursor = 0
    for value in longer:
        if value == shorter[cursor]:
            cursor += 1
            if cursor == len(shorter):
                return True
    return False


def canonicalize_taint_paths(
    paths: list[dict[str, Any]], scenario: Any
) -> list[dict[str, Any]]:
    """Collapse nested source definitions on the same propagation chain.

    FlowDroid can emit both ``getData→getQueryParameter→loadUrl`` and its
    suffix ``getQueryParameter→loadUrl`` when both APIs are configured as
    sources.  These are not two vulnerabilities. Keep the most complete path
    and retain every corroborating engine name.
    """
    compact = lambda value: re.sub(r"\s+", "", value or "")
    configured_sources = {
        compact(value) for value in scenario.flowdroid_source_signatures
    }

    def endpoints(path: dict[str, Any]) -> tuple[str, str]:
        return (
            compact(_configured_endpoint_signature(
                path, "source", scenario.flowdroid_source_signatures
            )),
            compact(_configured_endpoint_signature(
                path, "sink", scenario.flowdroid_sink_signatures
            )),
        )

    def rank(path: dict[str, Any]) -> tuple[int, int]:
        sequence = _path_api_sequence(path, scenario)
        # Prefer the witness that contains the largest number of configured
        # sources. It starts furthest upstream even when a shorter suffix has
        # extra sanitizer/branch nodes and is not a literal subsequence.
        return (
            sum(source in sequence for source in configured_sources),
            len(sequence),
        )

    ranked = sorted(paths, key=rank, reverse=True)
    kept: list[dict[str, Any]] = []
    kept_sequences: list[list[str]] = []
    kept_endpoints: list[tuple[str, str]] = []
    for path in ranked:
        sequence = _path_api_sequence(path, scenario)
        source_signature, sink_signature = endpoints(path)
        duplicate_index = next(
            (
                index
                for index, existing in enumerate(kept_sequences)
                if sequence
                and existing
                and sink_signature
                and sink_signature == kept_endpoints[index][1]
                and (
                    _is_subsequence(sequence, existing)
                    or (
                        source_signature
                        and source_signature != kept_endpoints[index][0]
                        and source_signature in existing
                    )
                )
            ),
            None,
        )
        engine = _path_engine_name(path)
        if duplicate_index is not None:
            engines = kept[duplicate_index].setdefault(
                "corroborating_engines",
                [_path_engine_name(kept[duplicate_index])],
            )
            if engine not in engines:
                engines.append(engine)
            continue
        path = dict(path)
        path["corroborating_engines"] = list(dict.fromkeys(
            (path.get("corroborating_engines") or []) + [engine]
        ))
        kept.append(path)
        kept_sequences.append(sequence)
        kept_endpoints.append((source_signature, sink_signature))
    return kept


def attach_llm_semantic_reviews(
    findings: list[dict[str, Any]],
    reviews: list[dict[str, Any]],
    *,
    callgraph_only: bool = False,
) -> list[dict[str, Any]]:
    """Attach LLM output as non-authoritative review, and promote unattached
    LLM findings as independent findings when no deterministic finding exists
    for the same scenario.

    When a deterministic finding exists for the same scenario, the LLM output
    is attached as a non-authoritative review (cannot change verdict or
    confidence). When no deterministic finding exists, the LLM finding is
    promoted as an independent finding with evidence_level=llm_semantic_analysis,
    confidence=low, verdict=needs_review.

    When callgraph_only=True, only findings with evidence_level="static_taint_path"
    count as "deterministic". Heuristic findings (static_heuristic_no_taint_path)
    will be demoted to info by DEC-028, so they should not prevent LLM findings
    from being promoted — the LLM finding is the best available taint evidence.

    Returns: list of new LLM-origin findings to add to all_findings.
    """
    new_llm_findings: list[dict[str, Any]] = []
    by_scenario: dict[str, list[dict[str, Any]]] = {}
    for review in reviews:
        by_scenario.setdefault(str(review.get("scenario_id") or ""), []).append(review)

    # Track which scenarios have deterministic findings
    # When callgraph_only=True, only static_taint_path counts as deterministic
    # because heuristic findings will be demoted to info by DEC-028.
    scenarios_with_findings: set[str] = set()
    for finding in findings:
        scenario_id = str(finding.get("scenario_id") or "")
        if not scenario_id:
            continue
        if callgraph_only:
            # Only machine-confirmed taint paths count as "deterministic"
            if finding.get("evidence_level") == "static_taint_path":
                scenarios_with_findings.add(scenario_id)
        else:
            scenarios_with_findings.add(scenario_id)

    for finding in findings:
        scenario_reviews = by_scenario.get(str(finding.get("scenario_id") or ""), [])
        if not scenario_reviews:
            continue
        finding.setdefault("extensions", {})["llm_semantic_review"] = {
            "role": "path_reviewer_or_no_path_triager",
            "authoritative": False,
            "can_change_verdict": False,
            "reviews": [
                {
                    "finding_id": review.get("finding_id"),
                    "description": review.get("description"),
                    "source": review.get("source"),
                    "sink": review.get("sink"),
                    "guard": review.get("guard"),
                    "taint_flow_description": review.get("taint_flow_description"),
                    "location_validation": (
                        (review.get("extensions") or {})
                        .get("llm_analysis", {})
                        .get("location_validation")
                    ),
                }
                for review in scenario_reviews
            ],
        }

    # ── Promote LLM findings for scenarios without deterministic findings ──
    # When FlowDroid/AppShark produce 0 taint paths for a scenario, the LLM's
    # finding is the only analysis available. Promote it as an independent
    # finding with evidence_level=llm_semantic_analysis, confidence=low.
    # The evidence_chain will grade it as needs_review.
    for scenario_id, llm_reviews in by_scenario.items():
        if scenario_id in scenarios_with_findings:
            continue  # Already attached as review
        for review in llm_reviews:
            # Only promote LLM findings that have a source/sink (not just a no-path triage)
            if not review.get("source") or not review.get("sink"):
                continue
            # Create independent finding from LLM review
            promoted = dict(review)
            promoted["evidence_level"] = "llm_semantic_analysis"
            promoted["evidence_type"] = "llm_semantic_analysis"
            promoted["confidence"] = "low"
            promoted["verdict"] = "needs_review"
            promoted["engines"] = ["llm"]
            promoted.setdefault("cross_validation", {
                "judgment": "unconfirmed",
                "reasoning": "LLM finding without tool-confirmed taint path",
                "advisory_only": True,
            })
            new_llm_findings.append(promoted)

    return new_llm_findings


def judge(
    artifact_sha: str,
    package_name: str | None,
    manifest: dict[str, Any],
    facts: list[dict[str, Any]],
    appshark: dict[str, Any],
    paths: list[dict[str, Any]],
    sources: Path | None,
    selected: bool,
    scenario: Any | None = None,
) -> tuple[list[dict[str, Any]], list[dict[str, Any]]]:
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    findings = []
    guard_traces = []
    scenario_facts = [f for f in facts if f["scenario_id"] == scenario.scenario_id]
    local_pair = co_located_source_sink(scenario_facts)
    source_fact = local_pair[0] if local_pair else first_fact(scenario_facts, "source")
    sink_fact = local_pair[1] if local_pair else first_fact(scenario_facts, "sink")
    has_semgrep_source = any(f["kind"] == "source" for f in scenario_facts)
    has_semgrep_sink = any(f["kind"] == "sink" for f in scenario_facts)
    has_semgrep_evidence = local_pair is not None
    # Partial evidence: source+sink in different files, or source-only, or sink-only.
    # Any semgrep fact matching the vulnerability pattern is partial evidence
    # that warrants a heuristic finding instead of "inconclusive".
    has_partial_evidence = (has_semgrep_source or has_semgrep_sink) and not has_semgrep_evidence
    if selected and appshark["status"] != "complete":
        # ─── Heuristic fallback: when AppShark fails but semgrep has source+sink ───
        # Produce "needs_review" findings instead of "inconclusive" when we have
        # semgrep evidence of the vulnerability pattern, even without taint paths.
        if has_semgrep_evidence or has_partial_evidence:
            if has_semgrep_evidence:
                evidence_level = "static_heuristic_no_taint_path"
            elif has_semgrep_source and has_semgrep_sink:
                evidence_level = "static_heuristic_no_taint_path"
            elif has_semgrep_source:
                evidence_level = "static_heuristic_no_taint_path_source_only"
            else:
                evidence_level = "static_heuristic_no_taint_path_sink_only"
            finding_id = "fnd_" + stable_hash(
                artifact_sha, scenario.scenario_id, "heuristic-fallback"
            )
            # ── Formal guard evaluation on the default (CHA) path ──
            # This branch previously hardcoded guard.status="heuristic", so a
            # provably guarded app and an unguarded app produced identical
            # evidence unless --enable-ifds was used (the only other
            # evaluate_guard caller).  Per evaluate_guard's hierarchy the
            # formal evaluator takes precedence when one is registered for
            # the scenario; run it here too when the JADX display source can
            # be resolved from the semgrep anchor.  Scenarios without a
            # registered evaluator, and unresolvable sources, keep the old
            # heuristic status so their scoring is unchanged.
            fallback_guard: dict[str, Any] = {
                "status": "heuristic", "policy": scenario.scenario_id
            }
            from ampkit_static.guard_evaluators import GuardEvaluator
            if sources is not None and GuardEvaluator.has_evaluator(scenario.scenario_id):
                fallback_source_file = None
                for _fact in (source_fact, sink_fact):
                    _rel = ((_fact or {}).get("anchor") or {}).get("path")
                    if _rel:
                        _candidate = sources / str(_rel).lstrip("./")
                        if _candidate.is_file():
                            fallback_source_file = _candidate
                            break
                if fallback_source_file is not None:
                    fallback_guard = evaluate_guard(
                        fallback_source_file, scenario, scenario_facts
                    )
                    guard_traces.append(
                        {
                            "path_identity": stable_hash(
                                "heuristic-fallback", scenario.scenario_id
                            ),
                            **fallback_guard,
                        }
                    )
            findings.append(
                {
                    "schema_version": SCHEMA_VERSIONS["finding"],
                    "finding_id": finding_id,
                    "scenario_id": scenario.scenario_id,
                    "verdict": "needs_review",
                    "evidence_level": evidence_level,
                    "evidence_type": EVIDENCE_TYPE_MAP.get(evidence_level, "static_heuristic_no_taint_path"),
                    "confidence": "medium",
                    "location": _location_from_anchor(
                        (source_fact["anchor"] if source_fact else None), "approximate"
                    ),
                    "artifact_sha256": artifact_sha,
                    "entry": {
                        "package": package_name,
                        "exported_browsable": manifest.get("facts", {}).get(
                            "exported_browsable"
                        ),
                    },
                    "source": {"engine_anchor": None, "display": source_fact["anchor"]} if source_fact else None,
                    "sink": {"method_signature": "", "engine_anchor": None, "display": sink_fact["anchor"]} if sink_fact else None,
                    "taint_path": None,
                    "guard": fallback_guard,
                    "coverage_gaps": appshark.get("errors") or ["AppShark incomplete"],
                    "evidence_refs": [
                        "stage/semgrep/results.json",
                        "stage/appshark/completion.json",
                    ],
                    "title": scenario.inconclusive_title.replace("未完成", "需人工审查").replace("incomplete", "needs review"),
                    "remediation": scenario.remediation,
                    "kind": "heuristic-fallback",
                }
            )
            return findings, guard_traces
        # ─── No heuristic evidence: fall back to inconclusive ───
        finding_id = "fnd_" + stable_hash(
            artifact_sha, scenario.scenario_id, "appshark-incomplete"
        )
        findings.append(
            {
                "schema_version": SCHEMA_VERSIONS["finding"],
                "finding_id": finding_id,
                "scenario_id": scenario.scenario_id,
                "verdict": "inconclusive",
                "evidence_level": "static_incomplete",
                "evidence_type": "static_incomplete",
                "confidence": "low",
                "location": _location_from_anchor(
                    (source_fact["anchor"] if source_fact else None), "approximate"
                ),
                "artifact_sha256": artifact_sha,
                "entry": {
                    "package": package_name,
                    "exported_browsable": manifest.get("facts", {}).get(
                        "exported_browsable"
                    ),
                },
                "source": {"engine_anchor": None, "display": source_fact["anchor"]} if source_fact else None,
                "sink": {"method_signature": "", "engine_anchor": None, "display": sink_fact["anchor"]} if sink_fact else None,
                "taint_path": None,
                "guard": {"status": "not_evaluated"},
                "coverage_gaps": appshark.get("errors") or ["AppShark incomplete"],
                "evidence_refs": ["stage/appshark/completion.json"],
                "title": scenario.inconclusive_title,
                "remediation": scenario.inconclusive_remediation,
                "kind": "inconclusive",
            }
        )
        return findings, guard_traces
    if selected and appshark["status"] == "complete" and not paths and (
        has_semgrep_evidence or (has_semgrep_source and has_semgrep_sink)
    ):
        evidence_level = "static_heuristic_no_taint_path"
        diagnostics = appshark.get("diagnostics") or {}
        findings.append({
            "schema_version": SCHEMA_VERSIONS["finding"],
            "finding_id": "fnd_" + stable_hash(
                artifact_sha, scenario.scenario_id, "analyzed-no-path"
            ),
            "scenario_id": scenario.scenario_id,
            "verdict": "needs_review",
            "evidence_level": evidence_level,
            "evidence_type": evidence_level,
            "confidence": "low",
            "location": _location_from_anchor(
                source_fact["anchor"] if source_fact else None,
                "exact",
            ),
            "artifact_sha256": artifact_sha,
            "entry": {"package": package_name},
            "source": {"display": source_fact["anchor"]} if source_fact else None,
            "sink": {
                "method_signature": scenario.sink_method_signature,
                "display": sink_fact["anchor"] if sink_fact else None,
            },
            "taint_path": None,
            "guard": {
                "status": "not_evaluated",
                "policy": scenario.guard_policy or scenario.scenario_id,
            },
            "analysis_state": {
                "reachability": "analyzed_no_path",
                "zero_path_reason": diagnostics.get("zero_path_reason")
                or "no_source_to_sink_flow_found",
                "machine_path_confirmed": False,
            },
            "coverage_gaps": [],
            "evidence_refs": [
                "stage/semgrep/results.json",
                f"stage/{scenario.scenario_id}/flowdroid/results.json",
            ],
            "title": f"{scenario.title}（候选：机器分析未发现可达路径）",
            "remediation": (
                f"{scenario.remediation} 当前 source/sink 仅为候选；"
                "请结合反编译误差、动态加载/反射范围决定是否人工复核。"
            ),
            "kind": "analyzed-no-path",
        })
        return findings, guard_traces

    for path in paths:
        path_source_fact = fact_for_path(scenario_facts, "source", path)
        path_sink_fact = fact_for_path(scenario_facts, "sink", path)
        source_file = locate_source_for_path(sources, path)
        guard = evaluate_guard(source_file, scenario, scenario_facts)
        guard_traces.append(
            {
                "path_identity": stable_hash(
                    str(path.get("position")), str(path.get("source")), str(path.get("sink"))
                ),
                **guard,
            }
        )
        verdict = scenario.verdict_for_guard(guard["status"])
        title = scenario.title_for_guard(guard["status"])
        position = str(path.get("position") or path.get("entry_method") or "")
        finding_id = "fnd_" + stable_hash(
            artifact_sha,
            scenario.scenario_id,
            position,
            json.dumps(path.get("source"), sort_keys=True),
            json.dumps(path.get("sink"), sort_keys=True),
        )
        # Build entry dict with backward-compatible fields
        entry_dict = {
            "package": package_name,
            "method": path.get("entry_method"),
            "exported_browsable": manifest.get("facts", {}).get(
                "exported_browsable"
            ),
        }
        # Add component-level export info for intent-redirect
        if scenario.scenario_id == "android.intent-redirect":
            entry_dict["component_exported"] = manifest.get("facts", {}).get(
                "exported_activity"
            )

        mapped_path = map_taint_path_to_source(
            path.get("target") or [],
            sources,
            path_nodes=path.get("path_nodes"),
        )
        mapped_source = next(
            (node for node in mapped_path if node.get("source_file")),
            None,
        )
        mapped_sink = next(
            (node for node in reversed(mapped_path) if node.get("source_file")),
            None,
        )
        mapped_source_display = _mapped_display(mapped_source)
        mapped_sink_display = _mapped_display(mapped_sink)
        # ── Source/sink display selection ──
        # Priority: mapped display (any precision with path) > Semgrep anchor >
        # signature-derived display (fallback when both fail).
        # Previous logic only used mapped_source_display when precision was
        # "statement", which meant method/class_only displays were discarded
        # when a Semgrep fact was missing — resulting in display=None and
        # zero code_locations in the report.
        source_display = (
            mapped_source_display
            if (mapped_source_display or {}).get("path")
            else path_source_fact["anchor"]
            if path_source_fact
            else _display_from_signature(
                _configured_endpoint_signature(
                    path, "source", scenario.flowdroid_source_signatures
                )
                or position
            )
        )
        sink_display = (
            mapped_sink_display
            if (mapped_sink_display or {}).get("path")
            else path_sink_fact["anchor"]
            if path_sink_fact
            else _display_from_signature(
                _configured_endpoint_signature(
                    path, "sink", scenario.flowdroid_sink_signatures
                )
                or scenario.sink_method_signature
            )
        )
        finding_dict = {
            "schema_version": SCHEMA_VERSIONS["finding"],
            "finding_id": finding_id,
            "scenario_id": scenario.scenario_id,
            "verdict": verdict,
            "evidence_level": "static_taint_path",
            "evidence_type": "static_taint_path",
            "confidence": CONFIDENCY_MAP.get("static_taint_path", "high"),
            "engines": path.get("corroborating_engines") or [
                _path_engine_name(path)
            ],
            "location": (
                {
                    "file": source_display.get("path"),
                    "line": source_display.get("line"),
                    "method_signature": source_display.get("method_signature") or position,
                    "precision": source_display.get("precision", "exact"),
                }
                if isinstance(source_display, dict)
                else _location_from_path(path, scenario_facts)
            ),
            "artifact_sha256": artifact_sha,
            "entry": entry_dict,
            "source": {
                "method_signature": _configured_endpoint_signature(
                    path, "source", scenario.flowdroid_source_signatures
                ),
                "engine_anchor": path.get("source"),
                "display": source_display,
            },
            "sink": {
                "method_signature": (
                    _configured_endpoint_signature(
                        path, "sink", scenario.flowdroid_sink_signatures
                    )
                    or scenario.sink_method_signature
                ),
                "engine_anchor": path.get("sink"),
                "display": sink_display,
            },
            "taint_path": path.get("target"),
            "path_nodes": path.get("path_nodes"),
            "taint_path_mapped": mapped_path,
            "analysis_state": {
                "reachability": "path_confirmed",
                "machine_path_confirmed": True,
                "path_node_count": len(mapped_path),
                "engines": path.get("corroborating_engines") or [
                    _path_engine_name(path)
                ],
            },
            "guard": {
                "status": guard["status"],
                "policy": guard["policy"],
                "evidence_ref": "stage/judge/guard-traces.json",
            },
            "coverage_gaps": [],
            "evidence_refs": (
                [
                    f"stage/{scenario.scenario_id}/flowdroid/results.json",
                    "stage/semgrep/results.json",
                    f"stage/{scenario.scenario_id}/judge/guard-traces.json",
                ]
                if str(path.get("engine", "")).lower() == "flowdroid"
                else [
                    f"stage/{scenario.scenario_id}/appshark/results.json",
                    f"stage/{scenario.scenario_id}/appshark/completion.json",
                    "stage/semgrep/results.json",
                    f"stage/{scenario.scenario_id}/judge/guard-traces.json",
                ]
            ),
            "title": title,
            "remediation": scenario.remediation,
            "kind": "source-to-sink",
        }

        # Add extensions.intent_redirect for intent-redirect findings
        if scenario.scenario_id == "android.intent-redirect":
            # Determine target_intent_control based on guard evaluation
            guard_semsource = guard.get("proof_obligations", {})
            guard_seen = guard_semsource.get("guard_seen", False)
            allowlist_not_attacker = guard_semsource.get("allowlist_not_attacker_controlled", False)

            # target_intent_control: tainted (no guard), constrained (guard seen), unresolved
            if guard["status"] == "not_seen":
                target_intent_control = "tainted"
            elif guard_seen:
                target_intent_control = "constrained"
            else:
                target_intent_control = "unresolved"

            # target_allowlist mirrors guard.status for Intent-target constraints
            target_allowlist = guard["status"]
            # Map: proven → proven, seen_not_proven → seen_not_proven, not_seen → not_proven
            if guard["status"] == "not_seen":
                target_allowlist = "not_proven"
            elif guard["status"] == "proven":
                target_allowlist = "proven"
            else:
                target_allowlist = "seen_not_proven"

            # signature_permission: check if permission check was found in source
            source_text = ""
            if source_file and source_file.is_file():
                source_text = source_file.read_text(encoding="utf-8", errors="replace")
            has_permission = bool(re.search(
                r"enforcePermission|checkPermission", source_text,
            ))
            signature_permission = "seen" if has_permission else "not_proven"
            if guard["status"] == "proven" and has_permission:
                signature_permission = "proven"

            finding_dict["extensions"] = {
                "intent_redirect": {
                    "entry_component_exported": manifest.get("facts", {}).get(
                        "exported_activity", False
                    ),
                    "target_intent_control": target_intent_control,
                    "target_allowlist": target_allowlist,
                    "signature_permission": signature_permission,
                }
            }

        findings.append(finding_dict)
    return findings, guard_traces


# Report + checkpoint — imported from stages/report.py
from ampkit_static.stages.report import (
    _jimple_to_display, _markdown_code_snippets, _markdown_mapped_dataflow,
    _render_finding_block, render_report, build_evidence_index,
    _stage_checkpoint_exists, _load_stage_checkpoint, _write_stage_checkpoint,
)

def scan_apk(
    *,
    apk: Path,
    output: Path,
    profile: str,
    cache_dir: Path | None,
    use_cache: bool,
    always_deep: bool,
    inject_fault: str | None,
    appshark_timeout_seconds: int,
    flowdroid_timeout_seconds: int = 1800,
    jadx_args_override: str | None = None,
    llm_enabled: bool = False,
    llm_model: str | None = None,
    llm_api: str | None = None,
    enable_ifds: bool = False,
    resume: bool = False,
    apk_name: str | None = None,
) -> dict[str, Any]:
    # LLM calls are opt-in at the CLI/API boundary. Environment variables may
    # configure a requested LLM, but must never silently enable network/model
    # work or override --no-llm.
    pack = load_scenario_pack()
    pack_id = pack.pack_id
    if not resume:
        if output.exists() and any(output.iterdir()):
            raise ScanError(f"output directory must be absent or empty: {output}")
    output.mkdir(parents=True, exist_ok=True)
    output = output.resolve()  # Ensure absolute path for subprocess calls
    # 缓存根可外置（$AMPKIT_CACHE_ROOT，见 stages/infra.cache_root）；默认仍是仓内 .ampkit-cache
    cache_dir = (cache_dir or cache_root()).resolve()
    cache_dir.mkdir(parents=True, exist_ok=True)
    apk = apk.resolve()
    resolved_apk_name = apk_name or apk.stem
    scan_id = new_scan_id()
    started_iso = now_iso()
    started = time.monotonic()
    artifact = preflight(apk)
    preflight_elapsed = round((time.monotonic() - started) * 1000)

    # ─── Shared stages: manifest, jadx, semgrep ───
    # Resume support: skip stages that already have checkpoint files
    manifest_checkpoint = _load_stage_checkpoint(output / "stage/manifest") if resume else None
    if manifest_checkpoint:
        _log_progress("stage: manifest — skipped (resume)")
        manifest = manifest_checkpoint
    else:
        _log_progress("stage: manifest — inspecting AndroidManifest.xml")
        manifest = inspect_manifest(apk, output / "stage/manifest", inject_fault)
        _write_stage_checkpoint(output / "stage/manifest", manifest)
        _log_progress(f"stage: manifest — done (coverage={manifest['coverage']})")

    jadx_checkpoint = _load_stage_checkpoint(output / "stage/jadx") if resume else None
    if jadx_checkpoint:
        _log_progress("stage: jadx — skipped (resume)")
        jadx = jadx_checkpoint
        # Re-derive the exact source tree from the checkpoint cache key. JADX
        # always materializes its output there, even when --no-cache requests a
        # fresh decompilation. Picking the first glob can attach another APK's
        # sources; requiring use_cache makes resume lose source evidence.
        cache_key = str((jadx.get("cache") or {}).get("key") or "")
        cache_candidate = cache_dir / "jadx" / cache_key / "sources"
        sources = cache_candidate if cache_key and cache_candidate.is_dir() else None
    else:
        _log_progress("stage: jadx — decompiling APK")
        jadx, sources = run_jadx(
            apk,
            artifact["sha256"],
            output / "stage/jadx",
            cache_dir,
            use_cache,
            inject_fault,
            jadx_args_override,
        )
        _write_stage_checkpoint(output / "stage/jadx", jadx)
        _log_progress(f"stage: jadx — done (coverage={jadx['coverage']}, source_files={jadx.get('source_files', 0)})")

    semgrep_checkpoint = _load_stage_checkpoint(output / "stage/semgrep") if resume else None
    if semgrep_checkpoint:
        _log_progress("stage: semgrep — skipped (resume)")
        semgrep = semgrep_checkpoint
        # Re-load facts from semgrep results
        semgrep_results_path = output / "stage/semgrep/results.json"
        if semgrep_results_path.is_file():
            raw = json.loads(semgrep_results_path.read_text(encoding="utf-8"))
            facts = normalize_semgrep(raw, artifact["sha256"])
        else:
            facts = []
    else:
        _log_progress("stage: semgrep — running pattern analysis")
        semgrep, facts = run_semgrep(
            sources,
            artifact["sha256"],
            output / "stage/semgrep",
            cache_dir,
            use_cache,
            inject_fault,
            scenario_pack=pack,
        )
        _write_stage_checkpoint(output / "stage/semgrep", semgrep)
        _log_progress(f"stage: semgrep — done (coverage={semgrep['coverage']}, fact_count={semgrep.get('fact_count', 0)})")
    partial_elapsed_ms = round((time.monotonic() - started) * 1000)

    # ─── Per-scenario stages: selector → appshark → judge ───
    all_findings: list[dict[str, Any]] = []
    all_guard_traces: list[dict[str, Any]] = []
    all_candidates: list[dict[str, Any]] = []
    all_coverage_gaps: list[dict[str, Any]] = []
    scenario_stages: list[dict[str, Any]] = []  # per-scenario stage summaries
    appshark_process_events: list[dict[str, Any]] = []
    coverage_stages_map: dict[str, str] = {
        "manifest": manifest["coverage"],
        "jadx": jadx["coverage"],
        "semgrep": semgrep["coverage"],
    }

    # ─── Phase 1: Selectors for all scenarios → collect selected rule names ───
    # DEC-034: The vulnerability scanner only covers security vulnerabilities.
    # Compliance and security_info scenarios are excluded from scanning and do
    # not appear in the vulnerability report.  (This comment previously cited
    # DEC-028, which is `callgraph_verified_llm` and unrelated; the exclusion
    # itself was never recorded in decision_log.md until DEC-034 ratified it.)
    # The 37-item compliance baseline is a SEPARATE track — `ampkit baseline` /
    # baseline-pack.json — and deliberately does not go through scenario-pack.
    # Do not reverse this filter to serve the baseline track.
    active_scenario_ids = [
        sid for sid in pack.scenario_ids_for_profile(profile)
        if pack.scenario(sid).is_security
    ]
    selected_rule_names: list[str] = []
    selected_taint_scenario_ids: list[str] = []
    selector_results: dict[str, dict[str, Any]] = {}
    for scenario_id in active_scenario_ids:
        sc = pack.scenario(scenario_id)
        selector = select_deep(manifest, jadx, semgrep, facts, always_deep, sc)
        selector_results[scenario_id] = selector
        if selector["selected"] and sc.requires_taint_analysis:
            selected_taint_scenario_ids.append(scenario_id)
            if sc.has_appshark_rules:
                selected_rule_names.append(sc.appshark_rule_name)

    # Deterministically turn application-defined Semgrep source anchors into
    # concrete Soot signatures.  This closes the custom-wrapper/callback gap
    # without asking an LLM to invent signatures.
    from ampkit_static.signature_discovery import discover_scenario_source_signatures
    discovered_source_models: dict[str, list[dict[str, Any]]] = {
        scenario_id: discover_scenario_source_signatures(sources, facts, scenario_id)
        for scenario_id in selected_taint_scenario_ids
    }
    write_json(
        output / "stage/dataflow-source-models.json",
        {
            "schema_version": "dataflow-source-models/v1",
            "scenarios": discovered_source_models,
        },
    )

    # ─── Phase 1.5: CHA Callgraph Export (default path, PLAN-001/008) ───
    # When IFDS is NOT enabled, the primary callgraph evidence comes from
    # cha_exporter, which builds a CHA callgraph and serializes edges to JSONL.
    # This is the default pipeline: CHA + LLM + verify.
    cha_export_result: dict[str, Any] = {}
    cha_edges_path: Path | None = None

    if not enable_ifds:
        from ampkit_static.cha_exporter import export as cha_export
        _log_progress("stage: cha-export — building CHA callgraph")
        cha_stage_dir = output / "stage/cha-export"
        cha_result = cha_export(
            apk,
            cha_stage_dir,
            timeout_seconds=flowdroid_timeout_seconds,
        )
        cha_export_result = cha_result.to_dict()
        if cha_result.is_complete():
            cha_edges_path = cha_result.path
            _log_progress(
                f"stage: cha-export — done (edges={cha_result.edge_count}, "
                f"elapsed={cha_result.elapsed_ms}ms)"
            )
        else:
            _log_progress(
                f"stage: cha-export — FAILED (status={cha_result.status}, "
                f"stderr={cha_result.stderr[:200]})"
            )
        write_json(
            cha_stage_dir / "result.json",
            {"schema_version": "cha-export/v1", **cha_export_result},
        )

    # ─── Graph integrity gate (PLAN-004, REQ-004) ───
    # Validate callgraph completeness before LLM analysis.
    # If the gate fails, scan status = incomplete, LLM is not run.
    graph_gate_result: dict[str, Any] = {}
    if cha_edges_path and not enable_ifds:
        from ampkit_static.graph_gate import check_graph_gate
        gate = check_graph_gate(
            cha_edges_path,
            manifest.get("facts"),
        )
        graph_gate_result = gate.to_dict()
        write_json(
            output / "stage/cha-export/gate.json",
            {"schema_version": "graph-gate/v1", **graph_gate_result},
        )
        if gate.passed:
            _log_progress(
                f"stage: graph-gate — PASSED "
                f"(edges={gate.metrics.get('edge_count')}, "
                f"coverage={gate.metrics.get('entry_coverage', 'N/A')})"
            )
        else:
            _log_progress(
                f"stage: graph-gate — FAILED: {'; '.join(gate.failures)}"
            )
            # Clear edges path to block downstream LLM analysis
            cha_edges_path = None

    # ── Scenario reachability check (default path: CHA edges) ──
    # When using cha_exporter (default path), we can still run scenario
    # reachability triage against the CHA edges for observability.
    _log_progress("stage: reachability — starting (loading CHA edges)")
    scenario_reachability_results: list[dict[str, Any]] = []
    scenario_solver_actions: dict[str, str] = {}
    if cha_edges_path and not enable_ifds and selected_taint_scenario_ids:
        try:
            _t_reach_start = time.monotonic()
            from ampkit_static.scenario_reachability import (
                check_scenario_reachability_from_file,
                solver_scenario_filter,
                summarize_reachability,
            )
            reachable_scenarios = [
                pack.scenario(sid) for sid in selected_taint_scenario_ids
            ]
            reachability = check_scenario_reachability_from_file(
                cha_edges_path, reachable_scenarios,
            )
            _t_reach_elapsed = time.monotonic() - _t_reach_start
            scenario_reachability_results = [r.to_dict() for r in reachability]
            scenario_solver_actions = solver_scenario_filter(
                reachability, selected_taint_scenario_ids,
            )
            summary = summarize_reachability(reachability)
            _log_progress(
                f"stage: reachability — "
                f"P0={summary['p0_count']}, P1={summary['p1_count']}, "
                f"P2={summary['p2_count']} "
                f"(solver candidates: {summary['solver_candidates']}) "
                f"[{ _t_reach_elapsed:.1f}s]"
            )
            # Persist reachability data for shadow comparison
            write_json(
                output / "stage/cha-export/reachability.json",
                {"schema_version": "reachability/v1", "results": scenario_reachability_results},
            )
        except Exception as e:
            _log_progress(f"stage: reachability — failed (non-fatal): {e}")

    # ─── Phase 2: Run AppShark ONCE for all selected scenarios ───
    # Per FR-013: "AppShark MUST continue to run one rule batch per APK per process"
    # We run AppShark once with all selected rule names, then each scenario
    # extracts its results from the combined output via appshark_paths().
    #
    # PLAN-008 (REQ-009): AppShark is ONLY run when --enable-ifds is set.
    # The default path uses CHA + LLM + verify instead.
    appshark_combined_result: dict[str, Any] = {}
    appshark_combined_paths: dict[str, list[dict[str, Any]]] = {}
    appshark_combined_raw: dict[str, Any] = {}
    appshark_primary_stage_dir: Path | None = None
    appshark_had_cache_hit = False
    appshark_actual_process_count = 0

    # AppShark and FlowDroid have different coverage.  Do not use AppShark rule
    # availability as the gate for FlowDroid.
    first_appshark_scenario: Any | None = next(
        (
            pack.scenario(scenario_id)
            for scenario_id in selected_taint_scenario_ids
            if pack.scenario(scenario_id).has_appshark_rules
        ),
        None,
    )
    first_taint_scenario: Any | None = (
        pack.scenario(selected_taint_scenario_ids[0])
        if selected_taint_scenario_ids
        else None
    )

    if enable_ifds and first_appshark_scenario and selected_rule_names:
        _log_progress(f"stage: appshark — running taint analysis ({len(selected_rule_names)} rules)")
        sc_dir_primary = output / "stage" / first_appshark_scenario.scenario_id
        appshark_primary_stage_dir = sc_dir_primary / "appshark"
        appshark, combined_paths = run_appshark(
            apk,
            artifact["sha256"],
            manifest.get("facts", {}).get("package"),
            appshark_primary_stage_dir,
            cache_dir,
            use_cache,
            True,  # always selected since we have selected scenarios
            appshark_timeout_seconds,
            inject_fault,
            first_appshark_scenario,
            selected_rule_names=selected_rule_names,
        )
        appshark_combined_result = appshark
        appshark_actual_process_count = appshark.get("process_start_count", 0)
        appshark_had_cache_hit = appshark.get("cache", {}).get("hit", False)
        _log_progress(f"stage: appshark — done (status={appshark.get('status')}, cache_hit={appshark_had_cache_hit})")
        # Read the combined raw results for path extraction per scenario
        raw_path = appshark_primary_stage_dir / "results.json"
        if raw_path.is_file():
            appshark_combined_raw = json.loads(raw_path.read_text(encoding="utf-8"))

        # Copy AppShark results to each selected scenario's stage directory
        for scenario_id in active_scenario_ids:
            sc = pack.scenario(scenario_id)
            selector = selector_results[scenario_id]
            if not selector["selected"]:
                continue
            sc_dir = output / "stage" / sc.scenario_id
            sc_appshark_dir = sc_dir / "appshark"
            sc_appshark_dir.mkdir(parents=True, exist_ok=True)
            # Only copy if different from primary
            if sc.scenario_id != first_appshark_scenario.scenario_id:
                for fname in ("results.json", "completion.json", "main.log", "stdout.txt", "stderr.txt"):
                    src = appshark_primary_stage_dir / fname
                    if src.is_file():
                        shutil.copy2(src, sc_appshark_dir / fname)

    # ─── Phase 2b: Run FlowDroid for taint analysis (DEC-020: primary engine) ───
    # FlowDroid runs as an independent subprocess, like AppShark.
    # Its results are UNION-merged with AppShark's taint paths per scenario.
    flowdroid_combined_result: dict[str, Any] = {}
    flowdroid_combined_paths: dict[str, list[dict[str, Any]]] = {}
    flowdroid_primary_stage_dir: Path | None = None
    flowdroid_actual_process_count = 0

    scenario_flowdroid_sources: dict[str, list[str]] = {}
    if enable_ifds and first_taint_scenario:
        from ampkit_static.flowdroid_adapter import (
            path_matches_source_sink_model,
            run_flowdroid as _run_flowdroid,
        )
        _log_progress(
            "stage: flowdroid — running taint analysis "
            f"({len(selected_taint_scenario_ids)} scenario models)"
        )
        # Use a single FlowDroid process, but retain the source/sink model for
        # every scenario so results can be routed by both endpoints.
        flowdroid_source_sigs: list[str] = []
        flowdroid_sink_sigs: list[str] = []
        for scenario_id in selected_taint_scenario_ids:
            sc = pack.scenario(scenario_id)
            discovered = [
                item["signature"]
                for item in discovered_source_models.get(scenario_id, [])
            ]
            scenario_sources = list(dict.fromkeys(
                sc.flowdroid_source_signatures + discovered
            ))
            scenario_flowdroid_sources[scenario_id] = scenario_sources
            flowdroid_source_sigs.extend(scenario_sources)
            flowdroid_sink_sigs.extend(sc.flowdroid_sink_signatures)
        flowdroid_source_sigs = list(dict.fromkeys(flowdroid_source_sigs))
        flowdroid_sink_sigs = list(dict.fromkeys(flowdroid_sink_sigs))

        sc_dir_flowdroid = output / "stage" / first_taint_scenario.scenario_id
        flowdroid_primary_stage_dir = sc_dir_flowdroid / "flowdroid"
        flowdroid_result, flowdroid_paths = _run_flowdroid(
            apk,
            artifact["sha256"],
            manifest.get("facts", {}).get("package"),
            flowdroid_primary_stage_dir,
            cache_dir,
            use_cache,
            True,  # selected
            flowdroid_timeout_seconds,
            inject_fault,
            scenario_sink_signatures=flowdroid_sink_sigs,
            scenario_source_signatures=flowdroid_source_sigs,
            scenario_id="shared-dataflow-models",
            callgraph_only=False,  # Full taint analysis; Jimple/Callgraph are still exported for LLM
        )
        flowdroid_combined_result = flowdroid_result
        _log_progress(f"stage: flowdroid — done (status={flowdroid_result.get('status')}, paths={len(flowdroid_paths)})")
        flowdroid_actual_process_count = 1 if flowdroid_result.get("status") not in ("skipped", "unavailable") else 0
        # Route by source AND sink. Several scenarios intentionally share
        # startActivity/rawQuery/File constructors, so sink-only routing would
        # misclassify one path into multiple vulnerability types.
        for scenario_id in selected_taint_scenario_ids:
            sc = pack.scenario(scenario_id)
            matching_paths = [
                path for path in flowdroid_paths
                if path_matches_source_sink_model(
                    path,
                    scenario_flowdroid_sources.get(scenario_id, []),
                    sc.flowdroid_sink_signatures,
                )
            ]
            if matching_paths:
                flowdroid_combined_paths[scenario_id] = matching_paths
        # Copy FlowDroid results to each selected scenario's stage directory
        for scenario_id in selected_taint_scenario_ids:
            sc = pack.scenario(scenario_id)
            selector = selector_results[scenario_id]
            if not selector["selected"]:
                continue
            sc_dir = output / "stage" / sc.scenario_id
            sc_flowdroid_dir = sc_dir / "flowdroid"
            sc_flowdroid_dir.mkdir(parents=True, exist_ok=True)
            if sc.scenario_id != first_taint_scenario.scenario_id and flowdroid_primary_stage_dir:
                for fname in ("results.json", "stdout.txt", "stderr.txt", "SourcesAndSinks.txt"):
                    src = flowdroid_primary_stage_dir / fname
                    if src.is_file():
                        shutil.copy2(src, sc_flowdroid_dir / fname)

        # ── Export CallGraph edges for LLM trace verification (DEC-028) ──
        # The CallGraph exporter runs as a separate Java program that uses
        # FlowDroid's SetupApplication API to build the callgraph and export
        # edges involving source/sink methods to JSON. This JSON is used by
        # callgraph_verifier.py to verify LLM's structured method signatures.
        if flowdroid_primary_stage_dir and flowdroid_result.get("status") not in ("skipped", "unavailable"):
            try:
                from ampkit_static.flowdroid_adapter import export_callgraph_edges
                ss_path = flowdroid_primary_stage_dir / "SourcesAndSinks.txt"
                cg_json_path = export_callgraph_edges(
                    apk,
                    flowdroid_primary_stage_dir,
                    source_sink_file=ss_path if ss_path.is_file() else None,
                )
                if cg_json_path:
                    _log_progress(f"stage: callgraph — exported edges to {cg_json_path}")
            except Exception as e:
                _log_progress(f"stage: callgraph — export failed (non-fatal): {e}")

        # ── Scenario reachability check (Plan B: callgraph-first architecture) ──
        # Check which scenarios have source→sink paths in the callgraph.  This
        # produces P0/P1/P2 triage that can drive solver budget allocation.
        # Currently observation-only (shadow mode) — does not change solver
        # behavior.  The data is used for Plan A/B comparison (Step 5).
        scenario_reachability_results: list[dict[str, Any]] = []
        scenario_solver_actions: dict[str, str] = {}
        if flowdroid_primary_stage_dir and flowdroid_result.get("status") not in ("skipped", "unavailable"):
            try:
                from ampkit_static.scenario_reachability import (
                    check_scenario_reachability_from_file,
                    solver_scenario_filter,
                    summarize_reachability,
                )
                cg_json = flowdroid_primary_stage_dir / "callgraph_edges.jsonl"
                if not cg_json.is_file():
                    cg_json = flowdroid_primary_stage_dir / "callgraph_edges.json"  # legacy
                if cg_json.is_file():
                    reachable_scenarios = [
                        pack.scenario(sid) for sid in selected_taint_scenario_ids
                    ]
                    reachability = check_scenario_reachability_from_file(
                        cg_json, reachable_scenarios,
                    )
                    scenario_reachability_results = [r.to_dict() for r in reachability]
                    scenario_solver_actions = solver_scenario_filter(
                        reachability, selected_taint_scenario_ids,
                    )
                    summary = summarize_reachability(reachability)
                    _log_progress(
                        f"stage: reachability — "
                        f"P0={summary['p0_count']}, P1={summary['p1_count']}, "
                        f"P2={summary['p2_count']} "
                        f"(solver candidates: {summary['solver_candidates']})"
                    )
                    # Persist reachability data for shadow comparison
                    write_json(
                        output / "stage/scenario-reachability.json",
                        {
                            "schema_version": "scenario-reachability/v1",
                            "summary": summary,
                            "scenarios": scenario_reachability_results,
                            "solver_actions": scenario_solver_actions,
                        },
                    )
            except Exception as e:
                _log_progress(f"stage: reachability — check failed (non-fatal): {e}")

    # ─── Phase 2c: Run the bounded LLM semantic reviewer (Spec-003) ───
    # This reviewer is independent operationally, but its output is not a
    # machine taint path and cannot substitute for FlowDroid/AppShark evidence.
    # Failures do not block the deterministic engines.
    _log_progress("stage: pre-llm — building intermediate contexts")
    _t_pre_llm = time.monotonic()
    llm_per_scenario: dict[str, dict[str, Any]] = {}
    llm_findings: list[dict[str, Any]] = []
    # Build taint_paths_per_scenario from FlowDroid + AppShark results for LLM context.
    # This gives the LLM concrete data-flow evidence to ground its guard analysis.
    taint_paths_per_scenario: dict[str, list[dict[str, Any]]] = {}
    llm_intermediate_contexts: dict[str, dict[str, Any]] = {}
    for scenario_id in active_scenario_ids:
        sc = pack.scenario(scenario_id)
        selector = selector_results[scenario_id]
        scenario_taint = list(flowdroid_combined_paths.get(scenario_id, []))
        # Add AppShark paths if available
        scenario_appshark_paths: list[dict[str, Any]] = []
        if appshark_combined_raw and sc.has_appshark_rules:
            scenario_appshark_paths = appshark_paths(appshark_combined_raw, sc)
            scenario_taint.extend(scenario_appshark_paths)
        if scenario_taint:
            taint_paths_per_scenario[scenario_id] = scenario_taint

        # LLM context remains useful when both taint engines return zero paths.
        # Keep only stable, bounded machine facts and explicit completion
        # diagnostics; do not present co-located source/sink facts as a path.
        scenario_facts = [
            {
                "fact_id": fact.get("fact_id"),
                "kind": fact.get("kind"),
                "rule_id": fact.get("rule_id"),
                "anchor": fact.get("anchor"),
                "evidence_ref": fact.get("evidence_ref"),
            }
            for fact in facts
            if fact.get("scenario_id") == scenario_id
        ]
        flowdroid_ran_for_scenario = bool(
            flowdroid_combined_result
            and scenario_id in selected_taint_scenario_ids
        )
        flowdroid_diagnostics = (
            flowdroid_combined_result.get("diagnostics") or {}
            if flowdroid_ran_for_scenario
            else {}
        )
        if flowdroid_combined_paths.get(scenario_id):
            scenario_zero_path_reason = None
        elif not flowdroid_ran_for_scenario:
            scenario_zero_path_reason = "not_run_for_scenario"
        elif flowdroid_combined_result.get("path_count", 0):
            scenario_zero_path_reason = "no_path_for_scenario_sink"
        else:
            scenario_zero_path_reason = (
                flowdroid_diagnostics.get("zero_path_reason")
                or "zero_path_reason_unavailable"
            )

        appshark_ran_for_scenario = bool(
            appshark_combined_result
            and selector.get("selected")
            and sc.has_appshark_rules
        )
        llm_intermediate_contexts[scenario_id] = {
            "analysis_requirement": sc.analysis_requirement,
            "taxonomy_items": sc.taxonomy_item_ids,
            "selector": {
                "selected": bool(selector.get("selected")),
                "reason": selector.get("reason"),
                "skip_deep": bool(selector.get("skip_deep") or sc.skip_deep),
                "coverage_complete": selector.get("coverage_complete"),
                "required_manifest_all": sc.selector_manifest_required,
                "required_manifest_any": sc.selector_manifest_required_any,
                "required_semgrep_kinds": sc.selector_semgrep_required_kinds,
            },
            "semgrep_facts": scenario_facts,
            "flowdroid": {
                "ran_for_scenario": flowdroid_ran_for_scenario,
                "status": (
                    flowdroid_combined_result.get("status")
                    if flowdroid_ran_for_scenario
                    else "not_run"
                ),
                "coverage": (
                    flowdroid_combined_result.get("coverage")
                    if flowdroid_ran_for_scenario
                    else "not_applicable"
                ),
                "configured_sources": scenario_flowdroid_sources.get(
                    scenario_id, sc.flowdroid_source_signatures
                ),
                "configured_sinks": sc.flowdroid_sink_signatures,
                "discovered_application_sources": discovered_source_models.get(
                    scenario_id, []
                ),
                "scenario_path_count": len(
                    flowdroid_combined_paths.get(scenario_id, [])
                ),
                "zero_path_reason": scenario_zero_path_reason,
                "diagnostics": {
                    key: flowdroid_diagnostics.get(key)
                    for key in (
                        "configured_source_count",
                        "configured_sink_count",
                        "runtime_source_count",
                        "runtime_sink_count",
                        "callgraph_edge_count",
                        "timed_out",
                        "oom",
                        "type_error",
                        "solver_exception",
                        "attempts",
                    )
                    if key in flowdroid_diagnostics
                },
            },
            "appshark": {
                "ran_for_scenario": appshark_ran_for_scenario,
                "status": (
                    appshark_combined_result.get("status")
                    if appshark_ran_for_scenario
                    else "not_run"
                ),
                "coverage": (
                    appshark_combined_result.get("coverage")
                    if appshark_ran_for_scenario
                    else "not_applicable"
                ),
                "rule": sc.appshark_rule_name or None,
                "rule_processed": (
                    appshark_rule_processed(appshark_combined_raw, sc)
                    if appshark_ran_for_scenario
                    else False
                ),
                "scenario_path_count": len(scenario_appshark_paths),
                "errors": (
                    appshark_combined_result.get("errors") or []
                    if appshark_ran_for_scenario
                    else []
                ),
            },
        }
    llm_review_scenario_ids = [
        scenario_id
        for scenario_id in active_scenario_ids
        if (
            pack.scenario(scenario_id).requires_taint_analysis
            and selector_results[scenario_id].get("selected")
            and (
                taint_paths_per_scenario.get(scenario_id)
                or llm_intermediate_contexts[scenario_id].get("semgrep_facts")
                or (
                    flowdroid_primary_stage_dir
                    and (flowdroid_primary_stage_dir / "jimple").is_dir()
                )
            )
        )
    ]
    if llm_enabled and llm_review_scenario_ids:
        _t_ctx_elapsed = time.monotonic() - _t_pre_llm
        _log_progress(f"stage: pre-llm — contexts built ({_t_ctx_elapsed:.1f}s, {len(llm_review_scenario_ids)} scenarios)")
        from ampkit_static.llm_adapter import LLMConfig, run_llm_multi_scenario
        llm_config = LLMConfig.from_env()
        llm_config.enabled = True
        if llm_model:
            llm_config.model = llm_model
        if llm_api:
            llm_config.api = llm_api
        _log_progress(
            "stage: llm — reviewing deterministic evidence for "
            f"{len(llm_review_scenario_ids)} taint scenarios"
        )
        llm_per_scenario, llm_findings = run_llm_multi_scenario(
            sources=sources,
            artifact_sha=artifact["sha256"],
            scenario_pack=pack,
            active_scenario_ids=llm_review_scenario_ids,
            manifest_facts=manifest.get("facts"),
            config=llm_config,
            stage_base_dir=output / "stage",
            taint_paths_per_scenario=taint_paths_per_scenario,
            intermediate_contexts=llm_intermediate_contexts,
            jimple_dir=flowdroid_primary_stage_dir / "jimple" if flowdroid_primary_stage_dir else None,
            callgraph_dir=flowdroid_primary_stage_dir / "callgraph" if flowdroid_primary_stage_dir else None,
            callgraph_edges_path=cha_edges_path,
            flowdroid_stderr_per_scenario=(
                {
                    scenario_id: (flowdroid_primary_stage_dir / "stderr.txt").read_text(encoding="utf-8", errors="replace")
                    for scenario_id in llm_review_scenario_ids
                }
                if flowdroid_primary_stage_dir and (flowdroid_primary_stage_dir / "stderr.txt").is_file()
                else None
            ),
        )
        for scenario_id in active_scenario_ids:
            if scenario_id not in llm_per_scenario:
                llm_per_scenario[scenario_id] = {
                    "stage": "llm",
                    "status": "not_applicable",
                    "coverage": "not_applicable",
                    "elapsed_ms": 0,
                    "errors": [],
                    "findings_count": 0,
                    "producer": {"name": "llm", "model": llm_config.model, "api": llm_config.api},
                    "reason": "no taint candidate requiring semantic review",
                }
    else:
        # Populate disabled LLM stage for all scenarios (for consistent coverage tracking)
        for scenario_id in active_scenario_ids:
            llm_per_scenario[scenario_id] = {
                "stage": "llm",
                "status": "disabled",
                "coverage": "not_applicable",
                "elapsed_ms": 0,
                "errors": [],
                "findings_count": 0,
                "producer": {"name": "llm", "model": "n/a", "api": "n/a"},
            }
    # LLM output is retained as semantic review material. It is attached to
    # deterministic findings after Judge and never enters the finding UNION as
    # an independent detector.
    _log_progress(f"stage: llm — done (review_items={len(llm_findings)})")
    # Track LLM stage in coverage
    for scenario_id, llm_stage in llm_per_scenario.items():
        coverage_stages_map[scenario_id + "/llm"] = llm_stage.get("coverage", "not_applicable")
        # Add LLM coverage gap if the stage degraded
        if llm_stage.get("coverage") in ("degraded",) and llm_stage.get("status") not in ("disabled",):
            all_coverage_gaps.append({
                "stage": scenario_id + "/llm",
                "errors": llm_stage.get("errors") or [],
            })
    # Track LLM process events
    for scenario_id, llm_stage in llm_per_scenario.items():
        appshark_process_events.append({
            "event": "llm_analysis",
            "engine": "llm",
            "scenario_id": scenario_id,
            "status": llm_stage.get("status", "unknown"),
            "findings_count": llm_stage.get("findings_count", 0),
            "elapsed_ms": llm_stage.get("elapsed_ms", 0),
        })

    # ─── LLM→FlowDroid feedback loop (superseded) ───
    # The LLM→FlowDroid rerun is superseded for the same reason as the LLM Gap
    # pass: it does not produce an independent signal. FlowDroid CHA's completed
    # zero-path result is terminal — CHA over-approximates the callgraph, so a
    # more precise graph cannot add reachability. Extending source/sink definitions
    # can only help when the definitions were incomplete (situation ②), but:
    #
    #   - CHA already over-approximates: if the callgraph reaches the new source
    #     and sink, the original run would have found the path
    #   - If the callgraph does NOT reach them, extending definitions won't help
    #   - The rerun cost is ~1/3 of the original FlowDroid run (still 200-600s)
    #   - The LLM findings already exist as llm_semantic_analysis evidence
    #
    # Instead, LLM-discovered sources/sinks are persisted as declarative
    # extensions (llm-discovered-signatures.json) so they can be included in
    # future scans' source/sink definitions. This is the correct approach:
    # the LLM finding is a semantic hypothesis, and tool confirmation should
    # happen in a fresh scan with the extended model, not a forced rerun
    # mid-pipeline that may not produce new paths.
    llm_discovered_sources: list[dict[str, Any]] = []
    llm_discovered_sinks: list[dict[str, Any]] = []
    if llm_enabled and llm_findings:
        from ampkit_static.llm_adapter import get_last_discovered_sources, get_last_discovered_sinks
        llm_discovered_sources = get_last_discovered_sources()
        llm_discovered_sinks = get_last_discovered_sinks()

    # Track as superseded (same pattern as llm_gap)
    appshark_process_events.append({
        "event": "flowdroid_rerun",
        "engine": "flowdroid",
        "status": "superseded",
        "reason": "CHA completed zero-path is terminal; rerun cannot add reachability. "
                  "LLM-discovered sources/sinks persisted as declarative extensions.",
        "discovered_sources_count": len(llm_discovered_sources),
        "discovered_sinks_count": len(llm_discovered_sinks),
        "elapsed_ms": 0,
    })

    # ─── Write LLM-discovered sources/sinks as declarative extensions ───
    # These are persisted for future scans and manual review. They are NOT
    # automatically promoted to tool-level findings — they remain as
    # llm_semantic_analysis evidence unless confirmed by a tool.
    if llm_discovered_sources or llm_discovered_sinks:
        discovered_path = output / "stage" / "llm-discovered-signatures.json"
        discovered_path.parent.mkdir(parents=True, exist_ok=True)
        write_json(discovered_path, {
            "sources": llm_discovered_sources,
            "sinks": llm_discovered_sinks,
            "note": "LLM-discovered source/sink signatures. These are semantic findings, "
                    "not tool-confirmed. Include in next scan's source/sink definitions "
                    "to get tool-level confirmation.",
        })

    # ─── Phase 3: Per-scenario judge using combined taint results ───
    _log_progress(f"stage: judge — evaluating {len(active_scenario_ids)} scenarios")
    for scenario_id in active_scenario_ids:
        sc = pack.scenario(scenario_id)
        selector = selector_results[scenario_id]
        sc_dir = output / "stage" / sc.scenario_id

        # ── Heuristic-only scenarios: skip AppShark, use judge_heuristic ──
        if selector.get("skip_deep") or sc.skip_deep:
            appshark_stage = {
                "stage": "appshark",
                "status": "skipped",
                "coverage": "not_applicable",
                "elapsed_ms": 0,
                "process_start_count": 0,
                "errors": [],
            }
            heuristic_findings = judge_heuristic(
                artifact["sha256"],
                manifest.get("facts", {}).get("package"),
                manifest,
                facts,
                sc,
            )
            all_findings.extend(heuristic_findings)
            all_candidates.append({
                "schema_version": SCHEMA_VERSIONS["candidate"],
                "candidate_id": "cand_" + stable_hash(artifact["sha256"], sc.scenario_id),
                "scenario_id": sc.scenario_id,
                "facts": [f["fact_id"] for f in facts if f["scenario_id"] == sc.scenario_id],
                "coverage": {
                    "manifest": manifest["coverage"],
                    "jadx": jadx["coverage"],
                    "semgrep": semgrep["coverage"],
                },
                "deep_rule_ids": [],
                "selected": selector["selected"],
                "selection_reason": selector["reason"],
            })
            coverage_stages_map[sc.scenario_id + "/appshark"] = "not_applicable"
            scenario_stages.append({
                "scenario_id": sc.scenario_id,
                "selector": selector,
                "appshark": appshark_stage,
                "flowdroid": {
                    "stage": "flowdroid", "status": "skipped", "coverage": "not_applicable",
                    "elapsed_ms": 0, "path_count": 0, "errors": [],
                },
                "llm": llm_per_scenario.get(sc.scenario_id, {
                    "stage": "llm", "status": "disabled", "coverage": "not_applicable",
                    "elapsed_ms": 0, "findings_count": 0, "errors": [],
                }),
            })
            appshark_process_events.append({
                "event": "process_skipped",
                "engine": "AppShark",
                "count": 0,
                "rule_ids": [],
                "cache_hit": False,
                "scenario_id": sc.scenario_id,
                "reason": "heuristic_only_skip_deep",
            })
            # Write judge output for heuristic findings
            sc_judge_dir = sc_dir / "judge"
            sc_judge_dir.mkdir(parents=True, exist_ok=True)
            write_json(sc_judge_dir / "heuristic-findings.json", heuristic_findings)
            continue

        # ── Taint-path scenarios: use AppShark + FlowDroid (UNION) + judge ──
        if selector["selected"] and sc.requires_taint_analysis:
            # AppShark is an optional secondary engine. FlowDroid coverage must
            # not depend on whether an AppShark JSON rule exists.
            paths = (
                appshark_paths(appshark_combined_raw, sc)
                if sc.has_appshark_rules and appshark_combined_raw
                else []
            )
            # ─── UNION: merge FlowDroid taint paths with AppShark ───
            # FlowDroid paths are added to the set of taint paths for this scenario.
            # Dedup by (entry_method, source, sink) to avoid double-counting.
            flowdroid_paths = flowdroid_combined_paths.get(sc.scenario_id, [])
            if flowdroid_paths:
                existing_keys = set()
                for p in paths:
                    key = (str(p.get("position") or p.get("entry_method")),
                           json.dumps(p.get("source"), sort_keys=True),
                           json.dumps(p.get("sink"), sort_keys=True))
                    existing_keys.add(key)
                for fp in flowdroid_paths:
                    fkey = (str(fp.get("position") or fp.get("entry_method")),
                            json.dumps(fp.get("source"), sort_keys=True),
                            json.dumps(fp.get("sink"), sort_keys=True))
                    if fkey not in existing_keys:
                        paths.append(fp)
                        existing_keys.add(fkey)
            paths = canonicalize_taint_paths(paths, sc)
            # ─── Per-scenario status: not just the overall batch result ───
            # When AppShark batch fails (exit 249) and per-rule fallback recovers
            # some rules (e.g. DeepLinkWebView) but not others (IntentRedirect,
            # ExportedProvider), the overall status may be "complete" even though
            # THIS scenario's rule produced no SecurityInfo/paths. Without this
            # correction, judge() skips heuristic fallback → silent zero findings.
            #
            # The ExitTrap SecurityManager prevents JVM termination but the
            # coroutine handling the rule gets cancelled → analyzers: 0, empty
            # SecurityInfo, no errors. So we cannot rely on errors alone.
            #
            # Key distinction: if the scenario's category EXISTS in SecurityInfo
            # (even with 0 vulners), AppShark successfully processed the rule
            # and found no taint paths — that's a legitimate "no finding".
            # If the category is MISSING, AppShark never completed the rule —
            # that's a coverage gap requiring heuristic fallback.
            flowdroid_ran = sc.scenario_id in selected_taint_scenario_ids
            flowdroid_complete = (
                flowdroid_ran
                and flowdroid_combined_result.get("status") == "complete"
            )
            appshark_processed = bool(
                sc.has_appshark_rules
                and appshark_rule_processed(appshark_combined_raw, sc)
            )
            appshark_complete = bool(
                appshark_processed
                and appshark_combined_result.get("status") == "complete"
            )
            dataflow_complete = flowdroid_complete or appshark_complete
            appshark_status = "complete" if dataflow_complete else "inconclusive"
            appshark_coverage = "complete" if dataflow_complete else "incomplete"
            dataflow_errors = list(flowdroid_combined_result.get("errors") or [])
            if sc.has_appshark_rules:
                dataflow_errors.extend(appshark_combined_result.get("errors") or [])
            if not dataflow_errors and not dataflow_complete:
                dataflow_errors.append("No taint engine completed this scenario model")
            # Build the appshark stage dict for this scenario
            appshark_stage = {
                "stage": "appshark",
                "status": appshark_status,
                "coverage": appshark_coverage,
                "elapsed_ms": appshark_combined_result.get("elapsed_ms", 0),
                "peak_rss_kb": appshark_combined_result.get("peak_rss_kb"),
                "process_start_count": 0,  # not this scenario's process — shared
                "cache": appshark_combined_result.get("cache"),
                "rule_ids": selected_rule_names,
                "path_count": len(paths),
                "diagnostics": flowdroid_combined_result.get("diagnostics") or {},
                "errors": list(dict.fromkeys(dataflow_errors)),
                "producer": {
                    "name": "dataflow_union",
                    "engines": [
                        name for name, present in (
                            ("FlowDroid", flowdroid_ran),
                            ("AppShark", sc.has_appshark_rules),
                        ) if present
                    ],
                },
            }
            # For the primary scenario, record the actual process count
            if first_appshark_scenario and sc.scenario_id == first_appshark_scenario.scenario_id:
                appshark_stage["process_start_count"] = appshark_actual_process_count
        else:
            appshark_stage = {
                "stage": "appshark",
                "status": "skipped",
                "coverage": "not_applicable",
                "elapsed_ms": 0,
                "process_start_count": 0,
                "errors": [],
            }
            paths = []

        findings, guard_traces = judge(
            artifact["sha256"],
            manifest.get("facts", {}).get("package"),
            manifest,
            facts,
            appshark_stage,
            paths,
            sources,
            selector["selected"],
            sc,
        )
        # Copy guard source files into evidence
        guard_source_dir = sc_dir / "judge/source"
        for trace in guard_traces:
            source_path_text = trace.get("source_file")
            if not source_path_text:
                continue
            source_path = Path(source_path_text)
            if not source_path.is_file():
                continue
            evidence_name = f"{trace['path_identity']}-{source_path.name}"
            guard_source_dir.mkdir(parents=True, exist_ok=True)
            shutil.copy2(source_path, guard_source_dir / evidence_name)
            trace["source_evidence_ref"] = f"stage/{sc.scenario_id}/judge/source/{evidence_name}"
        write_json(sc_dir / "judge/guard-traces.json", guard_traces)

        all_findings.extend(findings)
        all_guard_traces.extend(guard_traces)
        all_candidates.append({
            "schema_version": SCHEMA_VERSIONS["candidate"],
            "candidate_id": "cand_" + stable_hash(artifact["sha256"], sc.scenario_id),
            "scenario_id": sc.scenario_id,
            "facts": [fact["fact_id"] for fact in facts],
            "coverage": {
                "manifest": manifest["coverage"],
                "jadx": jadx["coverage"],
                "semgrep": semgrep["coverage"],
            },
            "deep_rule_ids": selector["rule_ids"],
            "selected": selector["selected"],
            "selection_reason": selector["reason"],
        })
        coverage_stages_map[sc.scenario_id + "/appshark"] = appshark_stage["coverage"]
        # FlowDroid coverage (if available)
        flowdroid_stage = (
            flowdroid_combined_result
            if sc.scenario_id in selected_taint_scenario_ids
            else {
            "stage": "flowdroid", "status": "unavailable", "coverage": "not_applicable",
            "elapsed_ms": 0, "path_count": 0, "errors": [],
            }
        )
        coverage_stages_map[sc.scenario_id + "/flowdroid"] = flowdroid_stage.get("coverage", "not_applicable")
        # Only add coverage gap if heuristic fallback didn't produce actionable results.
        # When AppShark fails but heuristic fallback succeeds (needs_review findings),
        # the coverage is effectively handled at a lower evidence level.
        heuristic_fallback_succeeded = any(
            f["scenario_id"] == sc.scenario_id
            and f["evidence_level"].startswith("static_heuristic_no_taint_path")
            for f in findings
        )
        if appshark_stage["coverage"] in ("degraded", "incomplete") and not heuristic_fallback_succeeded:
            all_coverage_gaps.append({
                "stage": sc.scenario_id + "/appshark",
                "errors": appshark_stage.get("errors") or [],
            })
        elif heuristic_fallback_succeeded and appshark_stage["coverage"] == "incomplete":
            # Document the AppShark failure but don't count it as a gap since
            # heuristic fallback provides substitute analysis
            coverage_stages_map[sc.scenario_id + "/appshark"] = "degraded"
        scenario_stages.append({
            "scenario_id": sc.scenario_id,
            "selector": selector,
            "appshark": appshark_stage,
            "flowdroid": flowdroid_combined_result if (
                selector["selected"] and flowdroid_combined_result
            ) else {
                "stage": "flowdroid", "status": "unavailable", "coverage": "incomplete",
                "elapsed_ms": 0, "path_count": 0, "errors": [],
            },
            "llm": llm_per_scenario.get(sc.scenario_id, {
                "stage": "llm", "status": "disabled", "coverage": "not_applicable",
                "elapsed_ms": 0, "findings_count": 0, "errors": [],
            }),
        })
        appshark_process_events.append({
            "event": "process_start",
            "engine": "AppShark",
            "count": (appshark_stage or {}).get("process_start_count", 0),
            "rule_ids": (appshark_stage or {}).get("rule_ids", []),
            "cache_hit": ((appshark_stage or {}).get("cache") or {}).get("hit", False),
            "scenario_id": sc.scenario_id,
        })

    # Also add coverage gaps from shared stages
    for stage in (manifest, jadx, semgrep):
        if stage["coverage"] in ("degraded", "incomplete"):
            all_coverage_gaps.append({
                "stage": stage["stage"],
                "errors": stage.get("errors") or [],
            })

    # ─── Aggregated output ───
    # Compute callgraph_only flag early — needed by attach_llm_semantic_reviews
    # and by the DEC-028 demotion logic below.
    flowdroid_was_callgraph_only = bool(
        flowdroid_combined_result
        and flowdroid_combined_result.get("diagnostics", {}).get("callgraph_only")
    )
    llm_promoted_findings = attach_llm_semantic_reviews(
        all_findings, llm_findings,
        callgraph_only=flowdroid_was_callgraph_only,
    )
    # Add LLM-origin findings for scenarios without deterministic findings
    if llm_promoted_findings:
        all_findings.extend(llm_promoted_findings)
    # Spec-004: UNION merge — dedup findings from multiple engines
    from ampkit_static.union_aggregator import union_merge
    merged_findings = union_merge(all_findings)

    # ─── Callgraph verification of LLM traces (DEC-028) ───
    # After the UNION merge, verify LLM findings' method signature chains
    # against the exported CallGraph. Verified findings get evidence_level
    # "callgraph_verified_llm" which scores dataflow=1 (not 0) and
    # verdict=needs_review, breaking the "untrusted" ceiling while preserving
    # the "LLM cannot produce proven" rule.
    # Resolve the callgraph edge path for LLM trace verification.
    # Default path (enable_ifds=False): cha_edges_path from cha_exporter (JSONL).
    # IFDS path (enable_ifds=True): flowdroid_primary_stage_dir (JSON or JSONL).
    cg_edge_path: Path | None = cha_edges_path
    if not cg_edge_path and flowdroid_primary_stage_dir:
        # IFDS path: check JSONL first, then legacy JSON
        cg_jsonl = flowdroid_primary_stage_dir / "callgraph_edges.jsonl"
        cg_json = flowdroid_primary_stage_dir / "callgraph_edges.json"
        cg_edge_path = cg_jsonl if cg_jsonl.is_file() else cg_json if cg_json.is_file() else None

    if llm_findings and cg_edge_path:
        try:
            from ampkit_static.callgraph_verifier import verify_llm_trace, load_callgraph_edges
            callgraph_edges = load_callgraph_edges(cg_edge_path)
            if callgraph_edges:
                    verified_count = 0
                    for finding in merged_findings:
                        if finding.get("evidence_level") != "llm_semantic_analysis":
                            continue
                        llm_trace = finding.get("llm_trace") or {}
                        if not llm_trace.get("source_method_signature"):
                            continue
                        # Resolve scenario sink signatures for this finding's scenario
                        scenario_id = str(finding.get("scenario_id") or "")
                        finding_sink_sigs: list[str] = []
                        if scenario_id in pack._scenarios:
                            finding_sink_sigs = pack.scenario(scenario_id).flowdroid_sink_signatures
                        verification = verify_llm_trace(
                            llm_trace, callgraph_edges,
                            scenario_sink_sigs=finding_sink_sigs,
                        )
                        finding["callgraph_verification"] = verification
                        if verification["verification_level"] in ("callgraph_verified", "partial"):
                            finding["evidence_level"] = "callgraph_verified_llm"
                            finding["evidence_type"] = "callgraph_verified_llm"
                            verified_count += 1
                    if verified_count:
                        _log_progress(f"stage: callgraph-verify — {verified_count} LLM findings verified")
        except Exception as e:
            _log_progress(f"stage: callgraph-verify — verification failed (non-fatal): {e}")

    # ─── Propagate FlowDroid solver diagnostics into findings ───
    # When the FlowDroid solver crashed (AIOOBE, OOM, timeout), the
    # diagnostics already record this in the stage result, but the
    # individual findings don't carry this information. Propagate
    # solver_exception, zero_path_reason, and partial_results into
    # each finding's coverage_gaps so that score_completeness() in
    # evidence_chain.py can correctly grade the analysis as incomplete
    # or degraded instead of complete.
    flowdroid_diagnostics = (
        flowdroid_combined_result.get("diagnostics") or {}
        if flowdroid_combined_result
        else {}
    )
    flowdroid_solver_exception = bool(flowdroid_diagnostics.get("solver_exception"))
    flowdroid_oom = bool(flowdroid_diagnostics.get("oom"))
    flowdroid_timed_out = bool(flowdroid_diagnostics.get("timed_out"))
    flowdroid_zero_path_reason = flowdroid_diagnostics.get("zero_path_reason")
    flowdroid_partial_results = bool(flowdroid_diagnostics.get("partial_results"))
    flowdroid_termination_state = flowdroid_diagnostics.get("termination_state")
    flowdroid_process_exit_code = flowdroid_diagnostics.get("exit_code")
    flowdroid_process_signal = flowdroid_diagnostics.get("signal")
    flowdroid_process_failed = bool(
        (isinstance(flowdroid_process_exit_code, int) and flowdroid_process_exit_code != 0)
        or flowdroid_process_signal
    )

    if flowdroid_solver_exception or flowdroid_oom or flowdroid_timed_out or flowdroid_process_failed:
        for finding in merged_findings:
            scenario_id = str(finding.get("scenario_id") or "")
            # Only propagate to findings for scenarios that FlowDroid was
            # supposed to analyze (not skipped or unavailable scenarios)
            if scenario_id not in selected_taint_scenario_ids:
                continue
            gaps = finding.setdefault("coverage_gaps", [])
            if flowdroid_solver_exception and "FlowDroid solver exception" not in gaps:
                gaps.append("FlowDroid solver exception")
            if flowdroid_oom and "FlowDroid OOM" not in gaps:
                gaps.append("FlowDroid OOM")
            if flowdroid_timed_out and "FlowDroid timeout" not in gaps:
                gaps.append("FlowDroid timeout")
            # Propagate zero_path_reason for score_completeness()
            if flowdroid_zero_path_reason and not finding.get("zero_path_reason"):
                finding["zero_path_reason"] = flowdroid_zero_path_reason
            # Propagate partial_results flag for degraded scoring
            if flowdroid_partial_results:
                finding["partial_results"] = True
            # Propagate termination_state for downstream diagnostics
            if flowdroid_termination_state:
                finding["termination_state"] = flowdroid_termination_state
            finding["process_exit_code"] = flowdroid_process_exit_code
            finding["process_signal"] = flowdroid_process_signal
            finding["process_failed"] = flowdroid_process_failed

    # ── P0 reachability upgrade ──
    # When scenario_reachability reports P0 (source→sink path confirmed in CHA
    # callgraph), upgrade heuristic findings to evidence_level="cha_reachable".
    # This gives them dataflow=1 and verdict=needs_review, symmetric with
    # callgraph_verified_llm which proves the same type of evidence.
    p0_scenario_ids: set[str] = set()
    for r in scenario_reachability_results:
        if r.get("priority") == "P0" and r.get("reachable"):
            p0_scenario_ids.add(str(r.get("scenario_id") or ""))
    if p0_scenario_ids:
        _log_progress(
            f"stage: reachability — P0 upgrade for {len(p0_scenario_ids)} scenario(s): "
            f"{', '.join(sorted(p0_scenario_ids))}"
        )
        for finding in merged_findings:
            sid = str(finding.get("scenario_id") or "")
            if sid not in p0_scenario_ids:
                continue
            el = str(finding.get("evidence_level") or "")
            # Only upgrade heuristic findings — taint_path and LLM findings
            # already have their own evidence level.
            if el.startswith("static_heuristic"):
                finding["evidence_level"] = "cha_reachable"
                finding["evidence_type"] = "cha_reachable"
                # Inject BFS-confirmed signatures into source/sink so that
                # api_trace_for() and code_locations_for() can extract them.
                # Heuristic findings may have source/sink as bare Semgrep
                # anchors (no method_signature); the BFS reachability
                # provides the Jimple method signatures confirmed by CHA.
                reach_data = next(
                    (r for r in scenario_reachability_results
                     if r.get("scenario_id") == sid and r.get("priority") == "P0"),
                    {},
                )
                reachable_sources = reach_data.get("reachable_sources", [])
                reachable_sinks = reach_data.get("reachable_sinks", [])
                path_hints = reach_data.get("path_hints", [])

                # Upgrade source: add method_signature from BFS if missing
                source = finding.get("source") or {}
                if not source.get("method_signature") and reachable_sources:
                    display = source.get("display") if isinstance(source.get("display"), dict) else source
                    source = {
                        "method_signature": reachable_sources[0],
                        "engine_anchor": source.get("engine_anchor"),
                        "display": display,
                    }
                    finding["source"] = source

                # Upgrade sink: add method_signature from BFS if missing
                sink = finding.get("sink") or {}
                if not sink.get("method_signature") and reachable_sinks:
                    display = sink.get("display") if isinstance(sink.get("display"), dict) else sink
                    sink = {
                        "method_signature": reachable_sinks[0],
                        "engine_anchor": sink.get("engine_anchor"),
                        "display": display,
                    }
                    finding["sink"] = sink

                finding["cha_reachability"] = {
                    "priority": "P0",
                    "source": "scenario_reachability",
                    "reachable_sources": reachable_sources,
                    "reachable_sinks": reachable_sinks,
                    "path_hints": path_hints,
                }
                _log_progress(
                    f"stage: reachability — upgraded {sid} finding "
                    f"{finding.get('finding_id', '?')} to cha_reachable"
                )

    # ─── Domain-aware filtering ───
    # DEC-028: taint_required scenarios without a real taint path are not security
    # vulnerabilities.  A Semgrep source+sink pair is a prioritization signal,
    # not a reachability witness.  Findings whose evidence_level is not
    # "static_taint_path" in taint_required scenarios are demoted to verdict
    # "info" and excluded from the vulnerability section of the report.  They
    # remain in findings-raw.json for evidence replay.
    #
    # Key insight: the demotion discriminator must be evidence_level, NOT
    # taint_path presence.  Heuristic paired source+sink findings set
    # taint_path=[source_anchor, sink_anchor] (a truthy list), but this is
    # NOT a machine-confirmed taint path — it is just two anchors.  Only
    # evidence_level == "static_taint_path" indicates a real AppShark/FlowDroid
    # taint path.
    #
    # DEC-028 amendment: when FlowDroid ran in callgraph_only mode, the taint
    # solver was NOT executed. "No taint path" in this case means "taint
    # analysis was not performed", not "taint engine found no path". LLM
    # semantic findings (evidence_level=llm_semantic_analysis) should NOT be
    # demoted — they are the only taint evidence available when the solver
    # didn't run. The heuristic (Semgrep source+sink pair) findings are still
    # demoted because they lack any data-flow reasoning.
    report_findings: list[dict[str, Any]] = []
    for finding in merged_findings:
        scenario_id = str(finding.get("scenario_id") or "")
        if scenario_id in pack._scenarios:
            sc = pack.scenario(scenario_id)
            if sc.requires_taint_analysis and finding.get("evidence_level") != "static_taint_path":
                # DEC-028 amendment: preserve findings with structural evidence
                # of method reachability. These have confirmed source→sink
                # reachability via the CHA callgraph and should not be demoted.
                # - cha_reachable: scenario source/sink confirmed by BFS
                # - callgraph_verified_llm: LLM trace verified by CHA
                # - llm_semantic_analysis: LLM semantic (only when solver didn't run)
                if finding.get("evidence_level") == "cha_reachable":
                    pass  # CHA reachability is structural evidence, never demote
                elif (
                    flowdroid_was_callgraph_only
                    and finding.get("evidence_level") in ("llm_semantic_analysis", "callgraph_verified_llm")
                ):
                    pass  # Preserve LLM findings when solver didn't run
                else:
                    # Demote: no real taint path → not a confirmed vulnerability
                    original_verdict = finding.get("verdict", "unknown")
                    finding["verdict"] = "info"
                    finding["verdict_demotion"] = {
                        "original_verdict": finding.get("verdict_grading", {}).get("original_verdict", original_verdict),
                        "reason": "taint_required scenario without real taint path (evidence_level={!r}) — not a confirmed vulnerability".format(
                            finding.get("evidence_level", "unknown")
                        ),
                    }
        report_findings.append(finding)

    # The former "LLM Gap" pass read the same source a second time with half the
    # budget and therefore did not add an independent signal.  Tool blind spots
    # are now handled before FlowDroid through deterministic source-signature
    # discovery; the single bounded reviewer consumes path/no-path diagnostics.
    gap_per_scenario: dict[str, dict[str, Any]] = {}
    gap_findings: list[dict[str, Any]] = []
    for scenario_id in active_scenario_ids:
        gap_per_scenario[scenario_id] = {
            "stage": "llm_gap",
            "status": "superseded",
            "coverage": "not_applicable",
            "elapsed_ms": 0,
            "errors": [],
            "findings_count": 0,
            "producer": {"name": "llm_gap", "model": "n/a", "api": "n/a"},
            "reason": "bounded reviewer already consumed deterministic path/no-path evidence",
        }
    # Merge Gap findings into the UNION result (re-merge after adding gaps)
    if gap_findings:
        merged_findings = union_merge(merged_findings + gap_findings)
    # Track Gap stage in coverage
    for scenario_id, gap_stage in gap_per_scenario.items():
        coverage_stages_map[scenario_id + "/llm_gap"] = gap_stage.get("coverage", "not_applicable")
        if gap_stage.get("coverage") in ("degraded",) and gap_stage.get("status") not in ("disabled",):
            all_coverage_gaps.append({
                "stage": scenario_id + "/llm_gap",
                "errors": gap_stage.get("errors") or [],
            })
        appshark_process_events.append({
            "event": "llm_gap_analysis", "engine": "llm_gap",
            "scenario_id": scenario_id,
            "status": gap_stage.get("status", "unknown"),
            "findings_count": gap_stage.get("findings_count", 0),
            "elapsed_ms": gap_stage.get("elapsed_ms", 0),
        })

    # The bounded LLM reviewer above already consumes the deterministic
    # evidence bundle.  A second LLM call labelled "cross-validation" is not
    # an independent signal and wastes context/tokens.  Instead, implement
    # proper cross-validation using different-modalities:
    #
    #   - Tool ↔ Tool: AppShark and FlowDroid both report the same finding
    #     → cross_validation.judgment = "corroborated"
    #   - LLM → Tool: LLM finding has a tool-confirmed taint path
    #     → cross_validation.judgment = "tool_confirmed"
    #   - Tool findings: NOT validated by LLM (LLM is less precise than tools)
    #   - LLM findings without tool confirmation: judgment = "unconfirmed"
    for finding in merged_findings:
        engines = finding.get("engines") or []
        evidence_level = finding.get("evidence_level", "")
        # Determine cross-validation judgment based on modality agreement
        if "appshark" in engines and "flowdroid" in engines:
            # Both taint engines agree → strongest cross-validation
            cv_judgment = "corroborated"
            cv_reasoning = "AppShark and FlowDroid both report this finding (tool↔tool agreement)"
        elif "llm" in engines and evidence_level == "static_taint_path":
            # LLM finding confirmed by tool taint path
            cv_judgment = "tool_confirmed"
            cv_reasoning = "LLM finding confirmed by tool-confirmed taint path"
        elif "llm" in engines and evidence_level != "static_taint_path":
            # LLM finding without tool confirmation
            cv_judgment = "unconfirmed"
            cv_reasoning = "LLM finding without tool-confirmed taint path — needs tool validation"
        elif len(engines) >= 2 and all(e in ("appshark", "flowdroid", "semgrep", "heuristic", "manifest") for e in engines):
            # Multiple deterministic tools agree
            cv_judgment = "corroborated"
            cv_reasoning = f"Multiple deterministic engines agree: {', '.join(engines)}"
        elif len(engines) == 1:
            # Single engine — no cross-validation possible
            cv_judgment = "single_engine"
            cv_reasoning = f"Only one engine ({engines[0]}) reports this finding — no cross-validation possible"
        else:
            cv_judgment = "not_validated"
            cv_reasoning = "Cross-validation not applicable"
        finding["cross_validation"] = {
            "judgment": cv_judgment,
            "reasoning": cv_reasoning,
            "advisory_only": True,
            "engines_agreeing": engines,
            "model_used": "n/a",  # No LLM used for cross-validation
        }
    cv_stage_result: dict[str, Any] = {
        "stage": "cross_validation",
        "status": "complete",
        "coverage": "complete",
        "elapsed_ms": 0,
        "errors": [],
        "validated_count": sum(
            1 for f in merged_findings
            if f.get("cross_validation", {}).get("judgment") in ("corroborated", "tool_confirmed")
        ),
        "producer": {"name": "cross_validation", "model": "n/a", "api": "n/a"},
        "reason": "tool↔tool and LLM→tool cross-validation (no LLM validating LLM)",
    }
    coverage_stages_map["cross_validation"] = cv_stage_result.get("coverage", "not_applicable")
    appshark_process_events.append({
        "event": "cross_validation", "engine": "cross_validation",
        "status": cv_stage_result.get("status", "unknown"),
        "validated_count": cv_stage_result.get("validated_count", 0),
        "elapsed_ms": cv_stage_result.get("elapsed_ms", 0),
    })

    # ─── LLM semantic guard assessment (advisory layer) ───
    # For findings where the formal regex evaluator could not prove the guard,
    # run LLM semantic guard assessment as an advisory supplement. This provides
    # semantic understanding of guard effectiveness (contains() bypass, custom
    # validator logic, etc.) that regex cannot capture.
    # The LLM assessment is advisory_only and never overrides tool-level guard proofs.
    if llm_enabled and llm_config and llm_config.enabled:
        from ampkit_static.guard_evaluators import llm_guard_assessment as _llm_guard_assessment
        _log_progress("stage: llm-guard-assessment — assessing guard semantics")
        for finding in merged_findings:
            guard = finding.get("guard") or {}
            # Only assess findings where guard is not proven by formal evaluator
            if guard.get("proven") or guard.get("assessment_method") == "formal_evaluator" and guard.get("proven"):
                continue
            # Only assess findings with a source file
            source_file_path = None
            for loc_key in ("source", "location"):
                loc = finding.get(loc_key) or {}
                if isinstance(loc, dict):
                    display = loc.get("display") or {}
                    if isinstance(display, dict) and display.get("path"):
                        source_file_path = sources / str(display["path"]).lstrip("./")
                        if source_file_path.is_file():
                            break
            if not source_file_path:
                continue
            scenario_id = finding.get("scenario_id", "")
            if scenario_id not in pack._scenarios:
                continue
            sc = pack.scenario(scenario_id)
            try:
                llm_assessment = _llm_guard_assessment(
                    source_file_path,
                    scenario_id,
                    sc.guard_config,
                    llm_config=llm_config,
                    timeout_seconds=30,
                )
                finding.setdefault("extensions", {})["llm_guard_assessment"] = llm_assessment
            except Exception:
                pass  # LLM guard assessment is advisory; failure is non-fatal

    # ─── Spec-007: Evidence chain + Verdict grading ───
    # Build evidence chains and grade verdicts for all findings.
    # Verdict levels: proven / suppressed / needs_review / heuristic_only / not_seen
    # No confirmed — proven is highest (static taint path confirmed).
    _log_progress("stage: evidence-chain — grading verdicts")
    try:
        from ampkit_static.evidence_chain import apply_evidence_chain_and_verdict
        merged_findings = apply_evidence_chain_and_verdict(
            merged_findings,
            manifest_facts=manifest.get("facts"),
            artifact_sha=artifact["sha256"],
        )
    except Exception as exc:
        _log_progress(f"stage: evidence-chain — FAILED ({exc}), continuing with ungraded findings")
    # The five-level Spec-007 grading is a static-m2 contract.  M0/M1 retain
    # their frozen legacy verdicts so the regression suites remain meaningful.
    if profile != "static-m2":
        for finding in merged_findings:
            original = (finding.get("verdict_grading") or {}).get("original_verdict")
            if original:
                finding["verdict"] = original
    for finding in merged_findings:
        if (
            finding.get("scenario_id") == "android.intent-redirect"
            and not (finding.get("extensions") or {}).get("intent_redirect")
        ):
            guard_status = (finding.get("guard") or {}).get("status", "not_evaluated")
            finding.setdefault("extensions", {})["intent_redirect"] = {
                "entry_component_exported": bool(
                    manifest.get("facts", {}).get("exported_activity")
                ),
                "target_intent_control": (
                    "tainted" if guard_status == "not_seen" else "unresolved"
                ),
                "target_allowlist": (
                    "proven" if guard_status == "proven"
                    else "seen_not_proven" if guard_status == "seen_not_proven"
                    else "not_proven"
                ),
                "signature_permission": "not_proven",
            }
        if not isinstance(finding.get("location"), dict):
            finding["location"] = {
                "file": None,
                "line": None,
                "method_signature": None,
                "precision": "approximate",
            }

    detection_matrix: dict[str, Any] | None = None
    if profile == "static-m2":
        try:
            from ampkit_static.full_validation import build_detection_matrix
            detection_matrix = build_detection_matrix(
                artifact_sha=artifact["sha256"],
                manifest_stage=manifest,
                semgrep_stage=semgrep,
                facts=facts,
                findings=merged_findings,
                stage_coverage=coverage_stages_map,
            )
        except Exception as exc:
            _log_progress(f"stage: detection-matrix — FAILED ({exc}), continuing without matrix")
    # Materialize the shared per-finding report contract before writing JSON or
    # rendering Markdown/HTML.  This keeps every report surface aligned on the
    # same severity, OWASP mapping, impact, remediation steps, and CVSS score.
    try:
        from ampkit_static.report_fields import enrich_findings_for_report
        enrich_findings_for_report(
            merged_findings,
            (detection_matrix or {}).get("items") or [],
        )
    except Exception as exc:
        _log_progress(f"stage: report-fields — FAILED ({exc}), continuing with unenriched findings")

    coverage = {
        "schema_version": SCHEMA_VERSIONS["coverage"],
        "scenario_ids": pack.all_scenario_ids(),
        "stages": coverage_stages_map,
        "gaps": all_coverage_gaps,
        "scope": "; ".join(
            f"{sc.scenario_id}: {sc.raw.get('title', sc.scenario_id)}"
            for sc in (pack.scenario(sid) for sid in pack.all_scenario_ids())
        ),
    }
    if detection_matrix is not None:
        coverage["detection_items"] = {
            key: value for key, value in detection_matrix.items() if key != "items"
        }
    write_jsonl(output / "facts.jsonl", facts)
    write_jsonl(output / "candidates.jsonl", all_candidates)
    write_json(output / "findings.json", merged_findings)
    write_json(output / "findings-raw.json", all_findings)  # pre-union for evidence/replay
    if detection_matrix is not None:
        write_json(output / "detection-matrix.json", detection_matrix)
    write_json(output / "coverage.json", coverage)
    total_elapsed_ms = round((time.monotonic() - started) * 1000)
    state = (
        "COMPLETED_PARTIAL"
        if any(finding["verdict"] == "inconclusive" for finding in merged_findings)
        or all_coverage_gaps
        else "COMPLETED"
    )
    stages = [
        {
            "stage": "preflight",
            "status": "complete",
            "coverage": "complete",
            "elapsed_ms": preflight_elapsed,
        },
        manifest,
        jadx,
        semgrep,
    ]
    for sc_entry in scenario_stages:
        stages.extend([
            sc_entry["selector"],
            sc_entry["appshark"],
            sc_entry["flowdroid"],
            sc_entry["llm"],
            {
                "stage": f"judge/{sc_entry['scenario_id']}",
                "status": "complete",
                "coverage": "complete",
                "elapsed_ms": 0,
            },
        ])
    stages.append(cv_stage_result)
    run = {
        "schema_version": SCHEMA_VERSIONS["run"],
        "scan_id": scan_id,
        "started_at": started_iso,
        "finished_at": now_iso(),
        "state": state,
        "profile": profile,
        "scenario_pack": pack_id,
        "artifact": {"name": resolved_apk_name, "path": str(apk), **artifact},
        "tool_lock": {
            "ampkit": "0.1.0",
            "appshark_commit": APPSHARK_COMMIT,
            "scenario_pack": pack_id,
        },
        "host": {
            "platform": platform.platform(),
            "machine": platform.machine(),
            "cpu_count": os.cpu_count(),
            "python": platform.python_version(),
        },
        "timing": {
            "partial_elapsed_ms": partial_elapsed_ms,
            "total_elapsed_ms": total_elapsed_ms,
        },
        "stages": stages,
        "process_events": appshark_process_events,
        "fault_injection": inject_fault,
        "jadx_args_override": jadx_args_override,
    }
    write_json(output / "run.json", run)
    _log_progress("stage: report — generating report")
    # Use first scenario for report header (all findings included)
    primary_scenario = pack.first_scenario()
    report = render_report(
        scan_id, state, artifact, report_findings, coverage,
        primary_scenario, active_scenario_ids=active_scenario_ids,
        source_root=sources,
    )
    (output / "report.md").write_text(report, encoding="utf-8")

    # ── HTML report ──
    # Generate an interactive HTML report from the same findings.json data.
    # The HTML report includes filtering, severity badges, and CVSS scores.
    try:
        from scripts.render_html_report import render_html_report as _render_html
        html_report = _render_html(output, source_root=sources)
        (output / "report.html").write_text(html_report, encoding="utf-8")
        _log_progress("stage: report — HTML report written")
    except Exception as exc:
        _log_progress(f"stage: report — HTML report FAILED ({exc}), continuing with Markdown only")
    manifest_files = []
    for evidence_file in sorted(output.rglob("*")):
        if evidence_file.is_file() and evidence_file.name not in (
            "manifest.json",
            "evidence-index.json",
        ):
            manifest_files.append(
                {
                    "path": str(evidence_file.relative_to(output)),
                    "sha256": sha256_file(evidence_file),
                    "bytes": evidence_file.stat().st_size,
                }
            )
    write_json(
        output / "manifest.json",
        {
            "schema_version": "evidence-manifest/v1",
            "run_id": scan_id,
            "observed_at": now_iso(),
            "purpose": "SCN-STATIC-001 scan evidence bundle",
            "host": run["host"],
            "input_sha256": artifact["sha256"],
            "tool_lock": run["tool_lock"],
            "command": [
                "./ampkit",
                "scan",
                str(apk),
                "--profile",
                profile,
                "--output",
                str(output),
            ]
            + (["--always-deep"] if always_deep else [])
            + (["--inject-fault", inject_fault] if inject_fault else []),
            "exit_code": 0,
            "files": manifest_files,
        },
    )
    write_json(output / "evidence-index.json", build_evidence_index(output))
    verdict_counts = Counter(finding["verdict"] for finding in merged_findings)
    actionable_count = (
        verdict_counts.get("actionable_static", 0)
        + verdict_counts.get("proven", 0)
    )
    _log_progress(f"scan complete — {dict(verdict_counts)}")
    return {
        "scan_id": scan_id,
        "state": state,
        "verdict_counts": dict(verdict_counts),
        "actionable_count": actionable_count,
        "report": str((output / "report.md").resolve()),
    }
