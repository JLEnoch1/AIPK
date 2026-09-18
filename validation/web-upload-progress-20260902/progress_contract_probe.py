#!/usr/bin/env python3
"""Classify an AIPK upload UI fixture by its observable progress contract."""
from __future__ import annotations

import argparse
from pathlib import Path


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("html", type=Path)
    parser.add_argument("--expect", choices=("elapsed-only", "xhr-progress"), required=True)
    args = parser.parse_args()

    html = args.html.read_text(encoding="utf-8")
    checks = {
        "xhr": "new XMLHttpRequest()" in html,
        "progress_event": 'xhr.upload.addEventListener("progress"' in html,
        "visible_meter": 'id="upload-progress"' in html and 'role="progressbar"' in html,
        "metrics": all(
            marker in html
            for marker in (
                'id="upload-bytes"',
                'id="upload-speed"',
                'id="upload-eta"',
                'id="upload-elapsed"',
            )
        ),
        "cancel": 'id="upload-cancel"' in html and "activeUpload.abort()" in html,
        "failure_state": 'endUploadProgress(state, "failed"' in html,
        "visible_limit": 'id="upload-limit"' in html,
    }
    mode = "xhr-progress" if all(checks.values()) else "elapsed-only"
    summary = " ".join(f"{key}={str(value).lower()}" for key, value in checks.items())
    result = "PASS" if mode == args.expect else "FAIL"
    print(f"file={args.html} mode={mode} {summary} expected={args.expect} result={result}")
    return 0 if result == "PASS" else 1


if __name__ == "__main__":
    raise SystemExit(main())
