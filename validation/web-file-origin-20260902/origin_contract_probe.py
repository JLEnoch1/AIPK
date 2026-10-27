#!/usr/bin/env python3
"""Classify whether the upload UI handles direct file:// opening explicitly."""
from __future__ import annotations

import argparse
from pathlib import Path


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("html", type=Path)
    parser.add_argument("--expect", choices=("unguarded", "blocked-with-guidance"), required=True)
    args = parser.parse_args()

    html = args.html.read_text(encoding="utf-8")
    checks = {
        "file_origin_check": 'window.location.protocol !== "file:"' in html,
        "button_disabled": 'qs("#go").disabled = true' in html,
        "http_guidance": "lingji 平台生成的 HTTP 域名" in html and "http://127.0.0.1:8000/" in html,
        "upload_guard": "if (blockFileOrigin()) return;" in html,
        "startup_guard": "if (!blockFileOrigin()) {" in html,
    }
    mode = "blocked-with-guidance" if all(checks.values()) else "unguarded"
    result = "PASS" if mode == args.expect else "FAIL"
    fields = " ".join(f"{key}={str(value).lower()}" for key, value in checks.items())
    print(f"file={args.html} mode={mode} {fields} expected={args.expect} result={result}")
    return 0 if result == "PASS" else 1


if __name__ == "__main__":
    raise SystemExit(main())
