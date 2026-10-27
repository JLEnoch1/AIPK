#!/usr/bin/env python3
"""Verify Spec-019 against two completed static-m2 evidence bundles."""
from __future__ import annotations

import argparse
import json
import math
from pathlib import Path


REQUIRED_FINDING_FIELDS = {
    "location",
    "evidence_type",
    "confidence",
    "verdict",
    "evidence_chain",
}


def load(path: Path):
    return json.loads(path.read_text(encoding="utf-8"))


def verify_bundle(bundle: Path) -> tuple[dict, list[str], set[str], set[str]]:
    errors: list[str] = []
    required = (
        "run.json",
        "findings.json",
        "coverage.json",
        "detection-matrix.json",
        "report.md",
    )
    for name in required:
        if not (bundle / name).is_file():
            errors.append(f"{bundle}: missing {name}")
    if errors:
        return {}, errors, set(), set()

    run = load(bundle / "run.json")
    findings = load(bundle / "findings.json")
    matrix = load(bundle / "detection-matrix.json")
    if run.get("profile") != "static-m2":
        errors.append(f"{bundle}: expected profile static-m2")
    if matrix.get("item_count") != 70:
        errors.append(f"{bundle}: expected 70 detection items")
    if matrix.get("resolved_count") != 70 or not matrix.get("pass"):
        errors.append(f"{bundle}: detection catalog is not fully resolved")
    if matrix.get("configured_detector_gaps"):
        errors.append(f"{bundle}: detector gaps present")
    if (
        "coverage_contract_pass" in matrix
        and not matrix.get("coverage_contract_pass")
    ):
        errors.append(
            f"{bundle}: evidence coverage contract did not pass "
            f"(taint gaps={matrix.get('configured_taint_engine_gaps') or []})"
        )

    finding_ids: set[str] = set()
    llm_ids: set[str] = set()
    for finding in findings:
        finding_id = finding.get("finding_id")
        if finding_id:
            finding_ids.add(finding_id)
        missing = REQUIRED_FINDING_FIELDS.difference(finding)
        if missing:
            errors.append(f"{bundle}: {finding_id} missing {sorted(missing)}")
        if not isinstance(finding.get("location"), dict):
            errors.append(f"{bundle}: {finding_id} location is not an object")
        if not isinstance(finding.get("evidence_chain"), list):
            errors.append(f"{bundle}: {finding_id} evidence_chain is not an array")
        if finding.get("verdict") == "confirmed":
            errors.append(f"{bundle}: forbidden confirmed verdict")
        engines = set(finding.get("engines") or [])
        if "llm" in engines or finding.get("evidence_type") in {
            "static_llm_analysis",
            "llm_gap_analysis",
        }:
            llm_ids.add(finding_id)

    result = {
        "bundle": str(bundle),
        "scan_id": run.get("scan_id"),
        "state": run.get("state"),
        "artifact_sha256": (run.get("artifact") or {}).get("sha256"),
        "item_count": matrix.get("item_count"),
        "resolved_count": matrix.get("resolved_count"),
        "result_counts": matrix.get("result_counts"),
        "catalog_pass": matrix.get("catalog_pass", matrix.get("pass")),
        "coverage_contract_pass": matrix.get("coverage_contract_pass"),
        "taint_evidence": matrix.get("taint_evidence"),
        "configured_taint_engine_gaps": matrix.get(
            "configured_taint_engine_gaps"
        ),
        "finding_count": len(findings),
        "llm_finding_count": len(llm_ids),
        "required_fields_complete": not any(
            "missing" in error or "not an" in error for error in errors
        ),
        "confirmed_count": sum(f.get("verdict") == "confirmed" for f in findings),
    }
    return result, errors, finding_ids, llm_ids


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("bundles", nargs=2, type=Path)
    parser.add_argument("--audit", required=True, type=Path)
    parser.add_argument("--output", required=True, type=Path)
    args = parser.parse_args()

    bundle_results = []
    errors: list[str] = []
    finding_ids: set[str] = set()
    llm_ids: set[str] = set()
    for bundle in args.bundles:
        result, bundle_errors, bundle_finding_ids, bundle_llm_ids = verify_bundle(bundle)
        bundle_results.append(result)
        errors.extend(bundle_errors)
        finding_ids.update(bundle_finding_ids)
        llm_ids.update(bundle_llm_ids)

    audit = load(args.audit)
    samples = audit.get("samples") or []
    audited_ids = {sample.get("finding_id") for sample in samples}
    unknown_ids = audited_ids.difference(finding_ids)
    if unknown_ids:
        errors.append(f"audit references unknown findings: {sorted(unknown_ids)}")
    labels = [sample.get("label") for sample in samples]
    if any(label not in {"true_positive", "false_positive"} for label in labels):
        errors.append("audit labels must be true_positive or false_positive")

    total_findings = sum(result.get("finding_count", 0) for result in bundle_results)
    sample_rate = len(samples) / total_findings if total_findings else 1.0
    false_positive_count = sum(label == "false_positive" for label in labels)
    false_positive_rate = false_positive_count / len(samples) if samples else 0.0
    if sample_rate < 0.20:
        errors.append(f"manual sample rate {sample_rate:.4f} is below 20%")
    if false_positive_rate > 0.20:
        errors.append(f"false-positive rate {false_positive_rate:.4f} exceeds 20%")

    llm_audited = len(audited_ids.intersection(llm_ids))
    llm_required = math.ceil(len(llm_ids) * 0.20)
    if llm_audited < llm_required:
        errors.append(
            f"LLM audit coverage {llm_audited}/{len(llm_ids)} is below 20%"
        )

    ground_truth = audit.get("ground_truth") or {}
    recall = float(ground_truth.get("recall", 0.0))
    if recall < 0.90:
        errors.append(f"ground-truth recall {recall:.4f} is below 90%")
    regressions = audit.get("regressions") or {}
    for name in ("unit", "m0", "m1", "m2"):
        if (regressions.get(name) or {}).get("status") != "PASS":
            errors.append(f"{name} regression did not pass")

    summary = {
        "schema_version": "spec-019-verification/v1",
        "status": "PASS" if not errors else "FAIL",
        "bundles": bundle_results,
        "coverage": {
            "resolved_items_per_apk": [
                result.get("resolved_count") for result in bundle_results
            ],
            "catalog_resolution_rate": (
                1.0
                if bundle_results
                and all(result.get("resolved_count") == 70 for result in bundle_results)
                else 0.0
            ),
            "evidence_contract_rate": (
                1.0
                if bundle_results
                and all(
                    result.get("coverage_contract_pass") is True
                    for result in bundle_results
                )
                else 0.0
            ),
        },
        "manual_audit": {
            "population": total_findings,
            "sample_count": len(samples),
            "sample_rate": round(sample_rate, 4),
            "false_positive_count": false_positive_count,
            "false_positive_rate": round(false_positive_rate, 4),
            "pass_threshold": 0.20,
        },
        "llm_audit": {
            "finding_count": len(llm_ids),
            "sample_count": llm_audited,
            "required_sample_count": llm_required,
            "status": "NOT_APPLICABLE" if not llm_ids else "PASS",
            "reason": (
                "No API credentials were configured; static findings were "
                "manually sampled instead."
                if not llm_ids else None
            ),
        },
        "ground_truth": ground_truth,
        "regressions": regressions,
        "verdict_policy": {
            "highest_allowed": "proven",
            "confirmed_forbidden": True,
            "confirmed_count": sum(
                result.get("confirmed_count", 0) for result in bundle_results
            ),
        },
        "errors": errors,
    }
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(
        json.dumps(summary, ensure_ascii=False, indent=2, sort_keys=True) + "\n",
        encoding="utf-8",
    )
    print(json.dumps(summary, ensure_ascii=False, indent=2, sort_keys=True))
    return 0 if not errors else 1


if __name__ == "__main__":
    raise SystemExit(main())
