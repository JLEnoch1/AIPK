#!/usr/bin/env python3
"""Regenerate 夹具 A (tests/fixtures/baseline-ground-truth-A.json) from the pack.

A17: the ONLY legal generation path is baseline-pack.json's ground-truth
ledger — never back-fill from findings 裸观察. Usage:

    python3 scripts/gen_baseline_fixture_a.py [--pack path] [--out path]
"""
from __future__ import annotations

import argparse
import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent.parent))

from ampkit_static.baseline.ground_truth import build_fixture_a
from ampkit_static.baseline.pack import BaselinePack

DEFAULT_OUT = Path(__file__).resolve().parent.parent / "tests/fixtures/baseline-ground-truth-A.json"


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--pack", type=Path, default=None)
    parser.add_argument("--out", type=Path, default=DEFAULT_OUT)
    args = parser.parse_args()

    pack = BaselinePack.load(args.pack)
    fixture = build_fixture_a(pack)
    args.out.parent.mkdir(parents=True, exist_ok=True)
    args.out.write_text(
        json.dumps(fixture, ensure_ascii=False, indent=2) + "\n", encoding="utf-8"
    )
    counts = fixture["ledger_counts"]
    print(
        f"fixture A written: {args.out} "
        f"(pack rev {pack.revision}; {counts['total_entries']} entries = "
        f"{counts['verdict_entries']} verdict + {counts['open_entries']} open + "
        f"{counts['negative_assertion_entries']} negative_assertion + "
        f"{counts['methodology_reference_entries']} methodology_reference)"
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
