#!/usr/bin/env python3
"""Recover a crashed scan by re-running only the post-gap stages.

Reads existing stage data from the output directory, reconstructs the
pipeline state, then runs UNION merge, cross-validation, evidence-chain,
detection-matrix, report-fields, and final output generation.

Usage:
    PYTHONPATH=/Users/zcy/Documents/AIPK python3 scripts/recover_scan.py \
        /Users/zcy/Documents/AIPK/tmp/business-m2-full-20260731-retry3 \
        --profile static-m2 --llm --llm-api anthropic
"""
from __future__ import annotations

import hashlib
import json
import os
import sys
import time
from collections import Counter
from pathlib import Path
from typing import Any

# Add project root to path
ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))

from ampkit_static.pipeline import (
    SCHEMA_VERSIONS,
    _log_progress,
    build_evidence_index,
    new_scan_id,
    now_iso,
    normalize_semgrep,
    render_report,
    sha256_file,
    stable_hash,
    write_json,
    write_jsonl,
)
from ampkit_static.scenario_pack import ScenarioPack
from ampkit_static.stages.infra import cache_root


def _stable_hash(*parts: str, length: int = 20) -> str:
    return hashlib.sha256("\0".join(parts).encode()).hexdigest()[:length]


def recover_scan(output_dir: Path, *, profile: str, llm_enabled: bool, llm_model: str | None, llm_api: str | None) -> dict[str, Any]:
    """Recover a crashed scan by re-running post-gap stages."""
    stage_dir = output_dir / "stage"
    if not stage_dir.is_dir():
        raise RuntimeError(f"No stage directory found: {stage_dir}")

    pack = ScenarioPack.load()
    active_scenario_ids = pack.scenario_ids_for_profile(profile)
    _log_progress(f"Recovering scan from {output_dir}")
    _log_progress(f"Profile: {profile}, Scenarios: {len(active_scenario_ids)}")

    # ─── Reconstruct artifact info ───
    # We need the APK SHA256 - try to find it from the jadx cache
    artifact_sha = None
    for cache_dir in (cache_root() / "jadx").glob("*"):
        meta = cache_dir / "ampkit-cache.json"
        if meta.is_file():
            artifact_sha = cache_dir.name
            break
    if not artifact_sha:
        artifact_sha = "unknown-recovered"
    _log_progress(f"Artifact SHA: {artifact_sha[:16]}...")

    # ─── Reconstruct manifest ───
    manifest_facts: dict[str, Any] = {}
    manifest_xmltree = stage_dir / "manifest" / "manifest_xmltree.txt"
    if manifest_xmltree.is_file():
        import re
        text = manifest_xmltree.read_text(encoding="utf-8")
        pkg_match = re.search(r'^\s*A: package="([^"]+)"', text, re.M)
        manifest_facts["package"] = pkg_match.group(1) if pkg_match else None
        manifest_facts["exported_activity"] = bool(re.search(r'android:exported.*=.*"true"', text, re.I))
        manifest_facts["exported_browsable"] = bool(
            re.search(r'android:exported.*=.*"true"', text, re.I) and
            "android.intent.category.BROWSABLE" in text
        )
    manifest = {"stage": "manifest", "status": "complete", "coverage": "complete", "facts": manifest_facts}

    # ─── Reconstruct facts from semgrep ───
    facts: list[dict[str, Any]] = []
    semgrep_results = stage_dir / "semgrep" / "results.json"
    if semgrep_results.is_file():
        raw = json.loads(semgrep_results.read_text(encoding="utf-8"))
        facts = normalize_semgrep(raw, artifact_sha)
    _log_progress(f"Reconstructed {len(facts)} semgrep facts")

    # ─── Collect all findings from stage files ───
    all_findings: list[dict[str, Any]] = []

    for scenario_id in active_scenario_ids:
        sc = pack.scenario(scenario_id)
        sc_stage = stage_dir / scenario_id

        # Heuristic findings
        heuristic_file = sc_stage / "judge" / "heuristic-findings.json"
        if heuristic_file.is_file():
            data = json.loads(heuristic_file.read_text(encoding="utf-8"))
            all_findings.extend(data)

        # LLM findings
        llm_file = sc_stage / "llm" / "llm-findings.json"
        if llm_file.is_file():
            data = json.loads(llm_file.read_text(encoding="utf-8"))
            all_findings.extend(data)

        # Gap findings
        gap_file = sc_stage / "llm-gap" / "gap-findings.json"
        if gap_file.is_file():
            data = json.loads(gap_file.read_text(encoding="utf-8"))
            all_findings.extend(data)

    _log_progress(f"Collected {len(all_findings)} total findings from stage files")

    # ─── UNION merge ───
    _log_progress("stage: UNION merge — deduplicating findings")
    from ampkit_static.union_aggregator import union_merge
    merged_findings = union_merge(all_findings)
    _log_progress(f"stage: UNION merge — done ({len(merged_findings)} unique findings)")

    # ─── Cross-validation ───
    cv_stage_result: dict[str, Any] = {}
    from ampkit_static.cross_validation import CrossValidationConfig, run_cross_validation
    try:
        if llm_enabled:
            cv_config = CrossValidationConfig.from_env()
            cv_config.enabled = True
            if llm_model:
                cv_config.model = llm_model
            if llm_api:
                cv_config.api = llm_api
            _log_progress(f"stage: cross-validation — reviewing {len(merged_findings)} findings")
            cv_stage_result, merged_findings = run_cross_validation(
                findings=merged_findings,
                sources=None,  # No source tree available for recovery
                artifact_sha=artifact_sha,
                config=cv_config,
                stage_dir=output_dir / "stage/cross_validation",
            )
            _log_progress(f"stage: cross-validation — done (validated={cv_stage_result.get('validated_count', 0)})")
        else:
            cv_config = CrossValidationConfig(enabled=False)
            cv_stage_result, merged_findings = run_cross_validation(
                findings=merged_findings,
                sources=None,
                artifact_sha=artifact_sha,
                config=cv_config,
            )
    except Exception as exc:
        _log_progress(f"stage: cross-validation — FAILED ({exc}), continuing with degraded results")
        cv_stage_result = {
            "stage": "cross_validation", "status": "error", "coverage": "degraded",
            "elapsed_ms": 0, "errors": [str(exc)], "validated_count": 0,
            "producer": {"name": "cross_validation", "model": "n/a", "api": "n/a"},
        }
        for f in merged_findings:
            f.setdefault("cross_validation", {"judgment": "error", "reasoning": f"Cross-validation failed: {exc}", "confidence": "n/a"})

    # ─── Evidence chain + Verdict grading ───
    _log_progress("stage: evidence-chain — grading verdicts")
    try:
        from ampkit_static.evidence_chain import apply_evidence_chain_and_verdict
        merged_findings = apply_evidence_chain_and_verdict(
            merged_findings,
            manifest_facts=manifest_facts,
            artifact_sha=artifact_sha,
        )
    except Exception as exc:
        _log_progress(f"stage: evidence-chain — FAILED ({exc}), continuing with ungraded findings")

    # Profile-specific verdict override
    if profile != "static-m2":
        for finding in merged_findings:
            original = (finding.get("verdict_grading") or {}).get("original_verdict")
            if original:
                finding["verdict"] = original

    # ─── Intent-redirect extension ───
    for finding in merged_findings:
        if (
            finding.get("scenario_id") == "android.intent-redirect"
            and not (finding.get("extensions") or {}).get("intent_redirect")
        ):
            guard_status = (finding.get("guard") or {}).get("status", "not_evaluated")
            finding.setdefault("extensions", {})["intent_redirect"] = {
                "entry_component_exported": bool(manifest_facts.get("exported_activity")),
                "target_intent_control": "tainted" if guard_status == "not_seen" else "unresolved",
                "target_allowlist": "not_proven",
                "signature_permission": "not_proven",
            }
        if not isinstance(finding.get("location"), dict):
            finding["location"] = {"file": None, "line": None, "method_signature": None, "precision": "approximate"}

    # ─── Detection matrix ───
    detection_matrix: dict[str, Any] | None = None
    if profile == "static-m2":
        try:
            from ampkit_static.full_validation import build_detection_matrix
            detection_matrix = build_detection_matrix(
                artifact_sha=artifact_sha,
                manifest_stage=manifest,
                semgrep_stage={"coverage": "complete"},
                facts=facts,
                findings=merged_findings,
                stage_coverage={},
            )
        except Exception as exc:
            _log_progress(f"stage: detection-matrix — FAILED ({exc}), continuing without matrix")

    # ─── Report fields enrichment ───
    try:
        from ampkit_static.report_fields import enrich_findings_for_report
        enrich_findings_for_report(
            merged_findings,
            (detection_matrix or {}).get("items") or [],
        )
    except Exception as exc:
        _log_progress(f"stage: report-fields — FAILED ({exc}), continuing with unenriched findings")

    # ─── Write output files ───
    _log_progress("stage: write — saving output files")
    scan_id = new_scan_id()

    coverage = {
        "schema_version": SCHEMA_VERSIONS["coverage"],
        "scenario_ids": pack.all_scenario_ids(),
        "stages": {},
        "gaps": [],
        "scope": "; ".join(
            f"{sc.scenario_id}: {sc.raw.get('title', sc.scenario_id)}"
            for sc in (pack.scenario(sid) for sid in pack.all_scenario_ids())
        ),
    }
    if detection_matrix is not None:
        coverage["detection_items"] = {
            key: value for key, value in detection_matrix.items() if key != "items"
        }

    write_jsonl(output_dir / "facts.jsonl", facts)
    write_jsonl(output_dir / "candidates.jsonl", [])
    write_json(output_dir / "findings.json", merged_findings)
    write_json(output_dir / "findings-raw.json", all_findings)
    if detection_matrix is not None:
        write_json(output_dir / "detection-matrix.json", detection_matrix)
    write_json(output_dir / "coverage.json", coverage)

    # ─── Run metadata ───
    import platform
    state = "COMPLETED_PARTIAL" if any(f.get("verdict") == "inconclusive" for f in merged_findings) else "COMPLETED"
    run = {
        "schema_version": SCHEMA_VERSIONS["run"],
        "scan_id": scan_id,
        "started_at": now_iso(),
        "finished_at": now_iso(),
        "state": state,
        "profile": profile,
        "scenario_pack": pack.pack_id,
        "artifact": {"sha256": artifact_sha, "bytes": 0},
        "recovered_from": str(output_dir),
        "host": {
            "platform": platform.platform(),
            "machine": platform.machine(),
            "cpu_count": os.cpu_count(),
            "python": platform.python_version(),
        },
        "stages": [cv_stage_result],
    }
    write_json(output_dir / "run.json", run)

    # ─── Report ───
    _log_progress("stage: report — generating report")
    primary_scenario = pack.first_scenario()
    report = render_report(
        scan_id, state, {"sha256": artifact_sha, "bytes": 0},
        merged_findings, coverage, primary_scenario,
        active_scenario_ids=active_scenario_ids,
    )
    (output_dir / "report.md").write_text(report, encoding="utf-8")

    # ─── Evidence index ───
    manifest_files = []
    for evidence_file in sorted(output_dir.rglob("*")):
        if evidence_file.is_file() and evidence_file.name not in ("manifest.json", "evidence-index.json"):
            manifest_files.append({
                "path": str(evidence_file.relative_to(output_dir)),
                "sha256": sha256_file(evidence_file),
                "bytes": evidence_file.stat().st_size,
            })
    write_json(output_dir / "manifest.json", {
        "schema_version": "evidence-manifest/v1",
        "run_id": scan_id,
        "observed_at": now_iso(),
        "purpose": "SCN-STATIC-001 scan evidence bundle (recovered)",
        "input_sha256": artifact_sha,
        "files": manifest_files,
    })
    write_json(output_dir / "evidence-index.json", build_evidence_index(output_dir))

    verdict_counts = Counter(finding["verdict"] for finding in merged_findings)
    _log_progress(f"scan complete — {dict(verdict_counts)}")

    return {
        "scan_id": scan_id,
        "state": state,
        "verdict_counts": dict(verdict_counts),
        "report": str((output_dir / "report.md").resolve()),
    }


def main() -> int:
    import argparse
    parser = argparse.ArgumentParser(description="Recover a crashed scan")
    parser.add_argument("output_dir", type=Path, help="Output directory with existing stage data")
    parser.add_argument("--profile", default="static-m2", choices=["static-m0", "static-m1", "static-m2"])
    parser.add_argument("--llm", action="store_true", help="Enable LLM cross-validation")
    parser.add_argument("--llm-model", type=str, default=None)
    parser.add_argument("--llm-api", type=str, default=None, choices=["anthropic", "openai", "openai-compatible"])
    args = parser.parse_args()

    try:
        summary = recover_scan(
            args.output_dir,
            profile=args.profile,
            llm_enabled=args.llm,
            llm_model=args.llm_model,
            llm_api=args.llm_api,
        )
    except Exception as exc:
        print(f"Recovery failed: {exc}", file=sys.stderr)
        return 1

    print(
        f"scan_id={summary['scan_id']} state={summary['state']} "
        f"verdicts={summary['verdict_counts']} "
        f"report={summary['report']}"
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
