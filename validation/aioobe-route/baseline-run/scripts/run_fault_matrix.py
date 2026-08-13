#!/usr/bin/env python3
from __future__ import annotations

import argparse
import json
import subprocess
from datetime import datetime
from pathlib import Path

from evidence_manifest import finalize

ROOT = Path(__file__).resolve().parent.parent


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--profile", default="static-m0", choices=["static-m0", "static-m1"])
    parser.add_argument("--fixture", default="deeplink-webview", choices=["deeplink-webview", "intent-redirect"])
    args = parser.parse_args()
    profile = args.profile
    run_id = "faults-" + datetime.now().astimezone().strftime("%Y%m%dT%H%M%S%z")
    evidence = ROOT / "evidence/faults" / run_id
    evidence.mkdir(parents=True)
    # Select fixture APK based on --fixture argument
    if args.fixture == "intent-redirect":
        apk = ROOT / "prototype/intent-redirect/apks/vulnerable.apk"
        if not apk.is_file():
            raise SystemExit("intent-redirect vulnerable fixture APK not found")
    else:
        apk = ROOT / "prototype/falsification-001/apks/vulnerable.apk"
    rows = []
    failures = []
    for fault in ("jadx", "semgrep", "appshark-timeout", "appshark-corrupt", "oom"):
        output = evidence / fault
        command = [
            str(ROOT / "ampkit"),
            "scan",
            str(apk),
            "--profile",
            profile,
            "--output",
            str(output),
            "--no-cache",
            "--inject-fault",
            fault,
        ]
        proc = subprocess.run(command, cwd=ROOT, capture_output=True, text=True)
        findings = (
            json.loads((output / "findings.json").read_text())
            if (output / "findings.json").is_file()
            else []
        )
        coverage = (
            json.loads((output / "coverage.json").read_text())
            if (output / "coverage.json").is_file()
            else {}
        )
        verdicts = [finding["verdict"] for finding in findings]
        unsafe_safe_conclusion = any(
            verdict == "suppressed" for verdict in verdicts
        ) and bool(coverage.get("gaps"))
        # For OOM fault: the AppShark process dies with OOM, scan should
        # produce inconclusive verdict with coverage gaps, and no safe conclusion.
        # The exit code may be non-zero because the OOM process crashes.
        if fault == "oom":
            passed = (
                proc.returncode == 0
                and bool(coverage.get("gaps"))
                and not unsafe_safe_conclusion
                and any(v in ("inconclusive", "needs_review") for v in verdicts)
            )
        else:
            passed = (
                proc.returncode == 0
                and bool(coverage.get("gaps"))
                and not unsafe_safe_conclusion
                and (
                    fault in ("jadx", "semgrep")
                    or "inconclusive" in verdicts
                )
            )
        rows.append(
            {
                "fault": fault,
                "exit_code": proc.returncode,
                "coverage_gaps": coverage.get("gaps", []),
                "verdicts": verdicts,
                "pass": passed,
            }
        )
        if not passed:
            failures.append(fault)
    summary = {
        "schema_version": "fault-matrix/v1",
        "run_id": run_id,
        "profile": profile,
        "fixture": args.fixture,
        "status": "PASS" if not failures else "FAIL",
        "rows": rows,
        "failures": failures,
    }
    (evidence / "summary.json").write_text(
        json.dumps(summary, ensure_ascii=False, indent=2, sort_keys=True) + "\n"
    )
    finalize(
        evidence,
        "SCN-STATIC-001 fault-injection matrix",
        ["./scripts/run_fault_matrix.sh", "--profile", args.profile],
        summary["status"],
    )
    print(json.dumps(summary, ensure_ascii=False, indent=2, sort_keys=True))
    print(f"evidence={evidence}")
    return 0 if not failures else 1


if __name__ == "__main__":
    raise SystemExit(main())
