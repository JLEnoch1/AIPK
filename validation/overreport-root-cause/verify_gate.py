#!/usr/bin/env python3
"""Minimal reproduction for the actionable_static report-admission branch."""
from __future__ import annotations

import argparse
import copy
import importlib.machinery
import importlib.util
import json
from pathlib import Path


def load_module(path: Path):
    loader = importlib.machinery.SourceFileLoader("report_admission_under_test", str(path))
    spec = importlib.util.spec_from_loader(loader.name, loader)
    if spec is None:
        raise RuntimeError(f"cannot load {path}")
    module = importlib.util.module_from_spec(spec)
    loader.exec_module(module)
    return module


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--module", required=True, type=Path)
    parser.add_argument("--findings", required=True, type=Path)
    parser.add_argument("--finding-id", required=True)
    parser.add_argument("--inject-validation", action="store_true")
    args = parser.parse_args()

    findings = json.loads(args.findings.read_text(encoding="utf-8"))
    finding = next((item for item in findings if item.get("finding_id") == args.finding_id), None)
    if finding is None:
        raise SystemExit(f"finding not found: {args.finding_id}")
    finding = copy.deepcopy(finding)
    if args.inject_validation:
        finding["validation"] = {
            "reachable": True,
            "controllable": True,
            "impactful": True,
            "artifacts": ["repro/trust-all-certs.txt"],
        }

    module = load_module(args.module)
    admitted, reason = module.admission_decision(finding)
    result = {
        "finding_id": finding.get("finding_id"),
        "verdict": finding.get("verdict"),
        "evidence_level": finding.get("evidence_level"),
        "confidence": finding.get("confidence"),
        "taint_path_nodes": len(finding.get("taint_path") or []),
        "api_trace_nodes": len((((finding.get("report") or {}).get("evidence") or {}).get("api_trace") or [])),
        "validation_injected": args.inject_validation,
        "admitted": admitted,
        "reason": reason,
    }
    print(json.dumps(result, ensure_ascii=False, sort_keys=True))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
