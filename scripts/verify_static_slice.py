#!/usr/bin/env python3
from __future__ import annotations

import argparse
import json
import subprocess
from datetime import datetime
from pathlib import Path

from evidence_manifest import finalize

ROOT = Path(__file__).resolve().parent.parent


def load(path: Path):
    return json.loads(path.read_text(encoding="utf-8"))


def verdicts(bundle: Path) -> list[str]:
    return [item["verdict"] for item in load(bundle / "findings.json")]


def findings_by_scenario(bundle: Path) -> dict[str, list[dict]]:
    findings = load(bundle / "findings.json")
    result: dict[str, list[dict]] = {}
    for item in findings:
        sid = item.get("scenario_id", "unknown")
        result.setdefault(sid, []).append(item)
    return result


def path_ids(bundle: Path, scenario_id: str | None = None) -> set[str]:
    # Try per-scenario subdirectory first, then shared stage/appshark/
    result = {}
    if scenario_id:
        scenario_dir = bundle / "stage" / scenario_id / "appshark"
        if scenario_dir.is_dir() and (scenario_dir / "results.json").is_file():
            result = load(scenario_dir / "results.json")
    if not result:
        shared = bundle / "stage/appshark/results.json"
        if shared.is_file():
            result = load(shared)
    if not result:
        # Try all scenario subdirectories
        for sd in (bundle / "stage").glob("*/appshark"):
            if sd.is_dir() and (sd / "results.json").is_file():
                result = load(sd / "results.json")
                break
    vulners = (
        result.get("SecurityInfo", {})
        .get("WebViewRisk", {})
        .get("DeepLinkWebView", {})
        .get("vulners", [])
        or []
    )
    # Also check IntentRisk category for intent-redirect
    ir_vulners = (
        result.get("SecurityInfo", {})
        .get("IntentRisk", {})
        .get("IntentRedirect", {})
        .get("vulners", [])
        or []
    )
    all_vulners = vulners + ir_vulners
    return {
        "|".join(
            [
                str((item.get("details") or {}).get("position")),
                json.dumps((item.get("details") or {}).get("Source"), sort_keys=True),
                json.dumps((item.get("details") or {}).get("Sink"), sort_keys=True),
            ]
        )
        for item in all_vulners
    }


def process_count(bundle: Path) -> int:
    run = load(bundle / "run.json")
    return sum(
        event.get("count", 0)
        for event in run.get("process_events", [])
        if event.get("engine") == "AppShark"
    )


def run_scan(apk: Path, output: Path, always: bool, profile: str = "static-m0") -> None:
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
    if always:
        command.append("--always-deep")
    subprocess.run(command, cwd=ROOT, check=True)


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("vulnerable_bundle", type=Path)
    parser.add_argument("safe_bundle", type=Path)
    parser.add_argument("--profile", default="static-m0", choices=["static-m0", "static-m1"])
    args = parser.parse_args()
    profile = args.profile
    run_id = f"static-slice-{profile}-" + datetime.now().astimezone().strftime("%Y%m%dT%H%M%S%z")
    evidence = ROOT / "evidence/e2e" / run_id
    evidence.mkdir(parents=True)
    fixtures = {
        "vulnerable": ROOT / "prototype/falsification-001/apks/vulnerable.apk",
        "safe": ROOT / "prototype/falsification-001/apks/safe.apk",
        "guard_ignored": ROOT / "prototype/falsification-001/apks/guard-ignored.apk",
        "guard_wrong_branch": ROOT
        / "prototype/falsification-001/apks/guard-wrong-branch.apk",
    }
    gated = {
        "vulnerable": args.vulnerable_bundle.resolve(),
        "safe": args.safe_bundle.resolve(),
    }
    for name in ("guard_ignored", "guard_wrong_branch"):
        gated[name] = evidence / "gated" / name
        run_scan(fixtures[name], gated[name], False, profile)
    always = {}
    for name, apk in fixtures.items():
        always[name] = evidence / "always-on" / name
        run_scan(apk, always[name], True, profile)
    expected = {
        "vulnerable": "actionable_static",
        "safe": "suppressed",
        "guard_ignored": "needs_review",
        "guard_wrong_branch": "needs_review",
    }
    guard_checks = {}
    errors = []
    for name, expected_verdict in expected.items():
        actual = verdicts(gated[name])
        guard_checks[name] = {
            "expected": expected_verdict,
            "actual": actual,
            "pass": expected_verdict in actual,
        }
        if expected_verdict not in actual:
            errors.append(f"{name}: expected {expected_verdict}, got {actual}")
        if process_count(gated[name]) != 1:
            errors.append(f"{name}: gated run did not start exactly one AppShark process")
    # For static-m1, verify deeplink-webview findings are unchanged
    if profile == "static-m1":
        for name in fixtures:
            findings_sc = findings_by_scenario(gated[name])
            dw_findings = findings_sc.get("android.deeplink-webview", [])
            if dw_findings:
                dw_verdicts = [f["verdict"] for f in dw_findings]
                if expected.get(name) not in dw_verdicts:
                    errors.append(
                        f"{name}/deeplink-webview: expected {expected.get(name)}, got {dw_verdicts}"
                    )
    valid_always = set()
    valid_gated = set()
    per_fixture = {}
    for name in fixtures:
        baseline = path_ids(always[name])
        observed = path_ids(gated[name])
        valid_always.update(f"{name}:{identity}" for identity in baseline)
        valid_gated.update(f"{name}:{identity}" for identity in observed)
        per_fixture[name] = {
            "always_on_paths": len(baseline),
            "gated_paths": len(observed),
            "recalled": len(baseline & observed),
        }
    recalled = len(valid_always & valid_gated)
    recall = recalled / len(valid_always) if valid_always else 1.0
    if recall != 1.0:
        errors.append(f"gate recall is {recall:.4f}, expected 1.0")
    summary = {
        "schema_version": "static-slice-verification/v1",
        "run_id": run_id,
        "profile": profile,
        "gate_recall": {
            "baseline": "always-on AppShark",
            "valid_paths": len(valid_always),
            "recalled_paths": recalled,
            "recall": recall,
            "pass_condition": 1.0,
            "pass": recall == 1.0,
            "per_fixture": per_fixture,
        },
        "guard_pruning": guard_checks,
        "one_process_per_apk_batch": {
            "pass": all(process_count(gated[name]) == 1 for name in fixtures)
        },
        "errors": errors,
        "status": "PASS" if not errors else "FAIL",
    }
    (evidence / "summary.json").write_text(
        json.dumps(summary, ensure_ascii=False, indent=2, sort_keys=True) + "\n",
        encoding="utf-8",
    )
    finalize(
        evidence,
        "SCN-STATIC-001 fast-gate recall and guard-pruning verification",
        [
            "./scripts/verify_static_slice.sh",
            str(args.vulnerable_bundle),
            str(args.safe_bundle),
        ],
        summary["status"],
    )
    print(json.dumps(summary, ensure_ascii=False, indent=2, sort_keys=True))
    print(f"evidence={evidence}")
    return 0 if not errors else 1


if __name__ == "__main__":
    raise SystemExit(main())
