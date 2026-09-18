#!/usr/bin/env python3
"""Verify the launcher, live progress, console UI, and report redirect contract."""
from __future__ import annotations

import argparse
import os
from pathlib import Path


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("root", type=Path)
    parser.add_argument("--expect", choices=("baseline", "modern-console"), required=True)
    args = parser.parse_args()

    root = args.root
    html_path = root / "ampkit_static/webapp/static/index.html"
    html = html_path.read_text(encoding="utf-8")
    pack = (root / "pack.sh").read_text(encoding="utf-8")
    deploy = (root / "deploy.sh").read_text(encoding="utf-8")
    launcher = root / "run.sh"
    checks = {
        "bash_launcher": launcher.is_file() and os.access(launcher, os.X_OK),
        "gradient_progress": "linear-gradient(90deg,#5874ff 0%,#548fff 48%,#37d8ca 100%)" in html,
        "terminal_panel": 'class="terminal-bar"' in html,
        "live_stage_progress": "renderOverallProgress();" in html and 'id="stage-count"' in html,
        "report_redirect": "scheduleReportRedirect(snap)" in html and "window.location.assign(tokenUrl(snap.report_url))" in html,
        "responsive_console": 'class="topbar"' in html and "@media (max-width: 800px)" in html,
        "packaged_launcher": "deploy.sh run.sh" in pack,
        "deploy_uses_launcher": 'exec bash "$WORKDIR/run.sh" --serve' in deploy,
    }
    modern = all(checks.values())
    mode = "modern-console" if modern else "baseline"
    result = "PASS" if mode == args.expect else "FAIL"
    summary = " ".join(f"{key}={str(value).lower()}" for key, value in checks.items())
    print(f"root={root} mode={mode} {summary} expected={args.expect} result={result}")
    return 0 if result == "PASS" else 1


if __name__ == "__main__":
    raise SystemExit(main())
