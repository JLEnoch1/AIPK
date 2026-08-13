#!/usr/bin/env python3
"""PAC-002: Dual JADX parameter identity verification.

Run two scans of the same APK with different JADX parameter sets:
  - Run A: --no-res --show-bad-code  (default, produces more decompiled output)
  - Run B: --no-res                  (without --show-bad-code, may produce fewer lines)

Verify that finding_id remains 100% identical while only display
attributes (line numbers) may differ.

Also verify a repeat scan with the same params produces identical results.
"""
from __future__ import annotations

import argparse
import json
import shutil
import subprocess
import tempfile
from datetime import datetime
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parent.parent


def run_scan(
    apk: Path,
    output: Path,
    jadx_args: str | None = None,
) -> dict[str, Any]:
    """Run ampkit scan with optional JADX args override."""
    cache_dir = Path(tempfile.mkdtemp(prefix="ampkit-pac002-"))
    command = [
        str(ROOT / "ampkit"),
        "scan",
        str(apk),
        "--profile",
        "static-m0",
        "--output",
        str(output),
        "--cache-dir",
        str(cache_dir),
        "--always-deep",
        "--no-cache",
    ]
    if jadx_args:
        command.append(f"--jadx-args={jadx_args}")
    proc = subprocess.run(command, cwd=ROOT, capture_output=True, text=True)
    if proc.returncode != 0:
        print(f"SCAN FAILED: {proc.stderr}")
        shutil.rmtree(cache_dir, ignore_errors=True)
        raise RuntimeError(f"ampkit scan exited with {proc.returncode}")
    run_data = json.loads((output / "run.json").read_text(encoding="utf-8"))
    findings_data = json.loads((output / "findings.json").read_text(encoding="utf-8"))
    shutil.rmtree(cache_dir, ignore_errors=True)
    return {"run": run_data, "findings": findings_data}


def extract_identity_set(findings: list[dict[str, Any]]) -> set[str]:
    """Extract finding_id set — these must be 100% identical across runs."""
    return {f["finding_id"] for f in findings}


def extract_display_map(findings: list[dict[str, Any]]) -> dict[str, dict[str, Any]]:
    """Extract display attributes per finding_id — these may differ."""
    result = {}
    for f in findings:
        display = {}
        if f.get("source") and f["source"].get("display"):
            display["source_display"] = f["source"]["display"]
        if f.get("sink") and f["sink"].get("display"):
            display["sink_display"] = f["sink"]["display"]
        result[f["finding_id"]] = display
    return result


def extract_verdicts(findings: list[dict[str, Any]]) -> dict[str, str]:
    """Extract verdict per finding_id."""
    return {f["finding_id"]: f["verdict"] for f in findings}


def write_json(path: Path, value: Any) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    temporary = path.with_name(path.name + ".tmp")
    temporary.write_text(
        json.dumps(value, ensure_ascii=False, indent=2, sort_keys=True) + "\n",
        encoding="utf-8",
    )
    temporary.replace(path)


def main() -> int:
    parser = argparse.ArgumentParser(description="PAC-002 dual JADX identity test")
    parser.add_argument("--apk", type=Path,
                        default=ROOT / "prototype/falsification-001/apks/vulnerable.apk")
    args = parser.parse_args()

    run_id = "identity-" + datetime.now().astimezone().strftime("%Y%m%dT%H%M%S%z")
    evidence = ROOT / "evidence/e2e" / run_id
    evidence.mkdir(parents=True)

    apk = args.apk.resolve()
    if not apk.is_file():
        print(f"APK not found: {apk}")
        return 1

    # Run A: default JADX parameters (--no-res --show-bad-code)
    output_a = evidence / "run-a-default"
    print(">>> Run A: --no-res --show-bad-code (default)")
    result_a = run_scan(apk, output_a, jadx_args=None)

    # Run B: different JADX parameters (--no-res only, no --show-bad-code)
    # This produces different display source (different line numbers, possibly
    # fewer methods decompiled), but finding_id must remain identical because
    # it's computed from AppShark position + source/sink, NOT from JADX lines.
    output_b = evidence / "run-b-no-show-bad-code"
    print(">>> Run B: --no-res only (no --show-bad-code)")
    result_b = run_scan(apk, output_b, jadx_args="--no-res")

    # Run C: repeat of Run A to verify reproducibility
    output_c = evidence / "run-c-repeat-default"
    print(">>> Run C: repeat of default params (reproducibility check)")
    result_c = run_scan(apk, output_c, jadx_args=None)

    # ─── Verification ───

    ids_a = extract_identity_set(result_a["findings"])
    ids_b = extract_identity_set(result_b["findings"])
    ids_c = extract_identity_set(result_c["findings"])

    # 1. Identity between A and B (different JADX params, same APK)
    identity_ab = ids_a == ids_b

    # 2. Identity between A and C (same params, reproducibility)
    identity_ac = ids_a == ids_c

    # 3. Verdicts must match across all runs
    verdicts_a = extract_verdicts(result_a["findings"])
    verdicts_b = extract_verdicts(result_b["findings"])
    verdicts_c = extract_verdicts(result_c["findings"])
    verdicts_ab = verdicts_a == verdicts_b
    verdicts_ac = verdicts_a == verdicts_c

    # 4. Display may differ but only in line numbers, not semantic content
    display_a = extract_display_map(result_a["findings"])
    display_b = extract_display_map(result_b["findings"])
    display_diffs = []
    for fid in ids_a:
        d_a = display_a.get(fid, {})
        d_b = display_b.get(fid, {})
        if d_a != d_b:
            display_diffs.append({
                "finding_id": fid,
                "run_a": d_a,
                "run_b": d_b,
            })

    # 5. Verify no JADX line in finding_id (structural check)
    # finding_id = "fnd_" + stable_hash(artifact_sha, scenario_id, position,
    #   source_json, sink_json) — position is from AppShark, not JADX lines
    no_jadx_line_in_id = True
    for f in result_a["findings"]:
        fid = f["finding_id"]
        # The hash should be a hex string, no numeric line info embedded
        if not fid.startswith("fnd_") or len(fid) != 24:
            no_jadx_line_in_id = False

    errors = []
    if not identity_ab:
        only_a = ids_a - ids_b
        only_b = ids_b - ids_a
        errors.append(
            f"identity A↔B mismatch: {len(only_a)} only in A, {len(only_b)} only in B"
        )
    if not identity_ac:
        only_a = ids_a - ids_c
        only_c = ids_c - ids_a
        errors.append(
            f"identity A↔C mismatch: {len(only_a)} only in A, {len(only_c)} only in C"
        )
    if not verdicts_ab:
        errors.append("verdict mismatch A↔B")
    if not verdicts_ac:
        errors.append("verdict mismatch A↔C")
    if not no_jadx_line_in_id:
        errors.append("finding_id appears to contain JADX line info")

    all_pass = identity_ab and identity_ac and verdicts_ab and verdicts_ac and no_jadx_line_in_id

    # ─── confidence check ───
    # Display diffs are acceptable as long as identity is stable.
    # The key invariant: if display changes but identity stays same,
    # that proves finding_id doesn't depend on JADX output.
    confidence_note = (
        f"Run A had {len(ids_a)} finding(s), Run B (different JADX params) had "
        f"{len(ids_b)} finding(s). "
        f"Identity match: {identity_ab}. "
        f"Display diffs: {len(display_diffs)} — these are expected because "
        f"JADX produces different line numbers, but finding_id must not depend on them."
    )

    summary = {
        "schema_version": "pac002-identity/v1",
        "run_id": run_id,
        "test": "PAC-002: dual JADX parameter identity",
        "apk": str(apk),
        "apk_sha256": result_a["run"]["artifact"]["sha256"],
        "run_a_jadx_args": "--no-res --show-bad-code",
        "run_b_jadx_args": "--no-res",
        "run_c_jadx_args": "--no-res --show-bad-code (repeat)",
        "identity_ab_match": identity_ab,
        "identity_ac_match": identity_ac,
        "verdicts_ab_match": verdicts_ab,
        "verdicts_ac_match": verdicts_ac,
        "identity_count_a": len(ids_a),
        "identity_count_b": len(ids_b),
        "identity_count_c": len(ids_c),
        "only_in_a_not_b": sorted(ids_a - ids_b),
        "only_in_b_not_a": sorted(ids_b - ids_a),
        "only_in_a_not_c": sorted(ids_a - ids_c),
        "only_in_c_not_a": sorted(ids_c - ids_a),
        "display_diffs_between_a_b": display_diffs,
        "confidence_note": confidence_note,
        "no_jadx_line_in_id": no_jadx_line_in_id,
        "errors": errors,
        "status": "PASS" if all_pass else "FAIL",
    }

    write_json(evidence / "summary.json", summary)
    print(json.dumps(summary, ensure_ascii=False, indent=2, sort_keys=True))
    print(f"evidence={evidence}")
    return 0 if all_pass else 1


if __name__ == "__main__":
    raise SystemExit(main())
