#!/usr/bin/env python3
"""Verify intent-redirect 5-fixture acceptance per SC-001..003.

Scans each of the five intent-redirect fixture APKs with --profile static-m1
and verifies verdict and guard.status match expected values.
"""
from __future__ import annotations

import argparse
import json
import subprocess
import sys
from datetime import datetime
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def load(path: Path):
    return json.loads(path.read_text(encoding="utf-8"))


def run_scan(apk: Path, output: Path, profile: str = "static-m1") -> None:
    command = [
        str(ROOT / "ampkit"),
        "scan",
        str(apk),
        "--profile",
        profile,
        "--output",
        str(output),
        "--no-cache",
    ]
    subprocess.run(command, cwd=ROOT, check=True)


def main() -> int:
    parser = argparse.ArgumentParser(description="Intent redirect 5-fixture acceptance verification")
    parser.add_argument("--profile", default="static-m1", choices=["static-m0", "static-m1"])
    parser.add_argument("--skip-scan", action="store_true", help="Skip scan, verify existing evidence dirs")
    args = parser.parse_args()

    run_id = f"intent-redirect-{args.profile}-" + datetime.now().astimezone().strftime("%Y%m%dT%H%M%S%z")
    evidence = ROOT / "evidence/ir-acceptance" / run_id

    fixtures_dir = ROOT / "prototype/intent-redirect/apks"
    fixture_specs = {
        "vulnerable": {
            "apk": fixtures_dir / "vulnerable.apk",
            "expected_verdict": "actionable_static",
            "expected_guard_status": "not_seen",
        },
        "safe": {
            "apk": fixtures_dir / "safe.apk",
            "expected_verdict": "suppressed",
            "expected_guard_status": "proven",
        },
        "guard-ignored": {
            "apk": fixtures_dir / "guard-ignored.apk",
            "expected_verdict": "needs_review",
            "expected_guard_status": "seen_not_proven",
        },
        "attacker-allowlist": {
            "apk": fixtures_dir / "attacker-allowlist.apk",
            "expected_verdict": "needs_review",
            "expected_guard_status": "seen_not_proven",
        },
        "wrong-branch": {
            "apk": fixtures_dir / "wrong-branch.apk",
            "expected_verdict": "needs_review",
            "expected_guard_status": "seen_not_proven",
        },
    }

    errors = []
    results = {}

    for name, spec in fixture_specs.items():
        apk = spec["apk"]
        if not apk.is_file():
            errors.append(f"{name}: APK file not found: {apk}")
            continue

        out_dir = evidence / name
        if not args.skip_scan:
            out_dir.mkdir(parents=True, exist_ok=True)
            run_scan(apk, out_dir, args.profile)

        if not (out_dir / "findings.json").is_file():
            errors.append(f"{name}: findings.json not found in {out_dir}")
            continue

        findings = load(out_dir / "findings.json")
        # Filter to intent-redirect findings only
        ir_findings = [f for f in findings if f.get("scenario_id") == "android.intent-redirect"]

        if not ir_findings:
            errors.append(f"{name}: no intent-redirect findings produced")
            results[name] = {"status": "MISSING", "expected": spec["expected_verdict"]}
            continue

        # Check verdict
        verdicts = [f["verdict"] for f in ir_findings]
        if spec["expected_verdict"] not in verdicts:
            errors.append(
                f"{name}: expected verdict {spec['expected_verdict']}, got {verdicts}"
            )

        # Check guard.status
        guard_statuses = [f.get("guard", {}).get("status") for f in ir_findings]
        if spec["expected_guard_status"] not in guard_statuses:
            errors.append(
                f"{name}: expected guard.status {spec['expected_guard_status']}, got {guard_statuses}"
            )

        # Check extensions.intent_redirect for intent-redirect findings
        for f in ir_findings:
            ext = f.get("extensions", {}).get("intent_redirect")
            if not ext:
                errors.append(f"{name}: intent-redirect finding missing extensions.intent_redirect")
            else:
                if "entry_component_exported" not in ext:
                    errors.append(f"{name}: extensions missing entry_component_exported")
                if "target_intent_control" not in ext:
                    errors.append(f"{name}: extensions missing target_intent_control")

        results[name] = {
            "verdict": verdicts,
            "guard_status": guard_statuses,
            "expected_verdict": spec["expected_verdict"],
            "expected_guard_status": spec["expected_guard_status"],
            "pass": (
                spec["expected_verdict"] in verdicts
                and spec["expected_guard_status"] in guard_statuses
            ),
        }

    summary = {
        "schema_version": "intent-redirect-acceptance/v1",
        "run_id": run_id,
        "profile": args.profile,
        "fixtures": results,
        "errors": errors,
        "status": "PASS" if not errors else "FAIL",
    }

    if not args.skip_scan:
        evidence.mkdir(parents=True, exist_ok=True)
        (evidence / "summary.json").write_text(
            json.dumps(summary, ensure_ascii=False, indent=2, sort_keys=True) + "\n",
            encoding="utf-8",
        )

    print(json.dumps(summary, ensure_ascii=False, indent=2, sort_keys=True))
    return 0 if not errors else 1


if __name__ == "__main__":
    raise SystemExit(main())
