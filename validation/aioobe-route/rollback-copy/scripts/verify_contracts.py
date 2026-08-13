#!/usr/bin/env python3
from __future__ import annotations

import argparse
import hashlib
import json
from pathlib import Path


def load(path: Path):
    return json.loads(path.read_text(encoding="utf-8"))


def check_bundle(bundle: Path) -> list[str]:
    errors = []
    required = [
        "run.json",
        "facts.jsonl",
        "candidates.jsonl",
        "findings.json",
        "coverage.json",
        "evidence-index.json",
        "report.md",
    ]
    for name in required:
        if not (bundle / name).is_file():
            errors.append(f"{bundle}: missing {name}")
    if errors:
        return errors
    run = load(bundle / "run.json")
    coverage = load(bundle / "coverage.json")
    findings = load(bundle / "findings.json")
    index = load(bundle / "evidence-index.json")
    if run.get("schema_version") != "run/v1":
        errors.append(f"{bundle}: invalid run schema")
    if not run.get("scan_id") or len(run.get("artifact", {}).get("sha256", "")) != 64:
        errors.append(f"{bundle}: scan identity missing")
    if coverage.get("schema_version") != "coverage/v1":
        errors.append(f"{bundle}: invalid coverage schema")
    allowed = {
        "proven",
        "actionable_static",
        "needs_review",
        "heuristic_only",
        "not_seen",
        "suppressed",
        "inconclusive",
    }
    for finding in findings:
        if finding.get("schema_version") not in {"finding/v1", "finding/v2"}:
            errors.append(f"{bundle}: invalid finding schema")
        if finding.get("verdict") not in allowed:
            errors.append(f"{bundle}: forbidden verdict {finding.get('verdict')}")
        # Only the runtime verdict value is forbidden. Structured static fields
        # such as analysis_state.reachability="path_confirmed" and
        # machine_path_confirmed=true describe a replayable static witness.
        if finding.get("verdict") == "confirmed":
            errors.append(f"{bundle}: runtime confirmed leaked into static M0")
        # Verify scenario_id field presence
        if not finding.get("scenario_id"):
            errors.append(f"{bundle}: finding missing scenario_id field")
        # Verify extensions.intent_redirect presence only for intent-redirect findings
        if finding.get("scenario_id") == "android.intent-redirect":
            ext = finding.get("extensions", {}).get("intent_redirect")
            if not ext:
                errors.append(f"{bundle}: intent-redirect finding missing extensions.intent_redirect")
            else:
                required_ext_fields = ["entry_component_exported", "target_intent_control", "target_allowlist", "signature_permission"]
                for field in required_ext_fields:
                    if field not in ext:
                        errors.append(f"{bundle}: intent-redirect extensions missing {field}")
        elif finding.get("scenario_id") == "android.deeplink-webview":
            ext = finding.get("extensions", {})
            if ext and "intent_redirect" in ext:
                errors.append(f"{bundle}: deeplink-webview finding must NOT have extensions.intent_redirect")
    # Check facts.jsonl for scenario_id field
    with (bundle / "facts.jsonl").open("r", encoding="utf-8") as f:
        for line in f:
            fact = json.loads(line)
            if not fact.get("scenario_id"):
                errors.append(f"{bundle}: fact missing scenario_id field")
    for artifact in index.get("artifacts", []):
        path = bundle / artifact["path"]
        if not path.is_file():
            errors.append(f"{bundle}: indexed artifact missing: {artifact['path']}")
            continue
        digest = hashlib.sha256(path.read_bytes()).hexdigest()
        if digest != artifact["sha256"]:
            errors.append(f"{bundle}: hash mismatch: {artifact['path']}")
    return errors


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("bundles", nargs="+", type=Path)
    args = parser.parse_args()
    errors = []
    for bundle in args.bundles:
        errors.extend(check_bundle(bundle))
    if errors:
        print("\n".join(errors))
        return 1
    print(f"PASS: {len(args.bundles)} evidence bundles satisfy static contracts")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
