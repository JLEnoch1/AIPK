"""Pipeline infrastructure: shared utilities, I/O, process management.

Extracted from pipeline.py (PLAN-011). These functions are used by all
stage modules and by the pipeline orchestrator itself.
"""
from __future__ import annotations

import hashlib
import json
import os
import shutil
import signal
import subprocess
import sys
import time
from pathlib import Path
from typing import Any, Callable, Iterable

ROOT = Path(__file__).resolve().parent.parent.parent  # ampkit_static/stages/ → project root

SCHEMA_VERSIONS = {
    "run": "run/v1",
    "fact": "fact/v1",
    "candidate": "candidate/v1",
    "finding": "finding/v2",
    "coverage": "coverage/v1",
    "evidence_index": "evidence-index/v1",
}


class ScanError(RuntimeError):
    pass


def now_iso() -> str:
    from datetime import datetime
    return datetime.now().astimezone().isoformat(timespec="seconds")


def new_scan_id() -> str:
    from datetime import datetime
    return "scan-" + datetime.now().astimezone().strftime("%Y%m%dT%H%M%S%z")


def sha256_file(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as handle:
        for chunk in iter(lambda: handle.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def stable_hash(*parts: str, length: int = 20) -> str:
    return hashlib.sha256("\0".join(parts).encode()).hexdigest()[:length]


def write_json(path: Path, value: Any) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    temporary = path.with_name(path.name + ".tmp")
    temporary.write_text(
        json.dumps(value, ensure_ascii=False, indent=2, sort_keys=True) + "\n",
        encoding="utf-8",
    )
    temporary.replace(path)


def write_jsonl(path: Path, values: Iterable[dict[str, Any]]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    temporary = path.with_name(path.name + ".tmp")
    with temporary.open("w", encoding="utf-8") as handle:
        for value in values:
            handle.write(json.dumps(value, ensure_ascii=False, sort_keys=True) + "\n")
    temporary.replace(path)


def executable(candidates: Iterable[str | Path]) -> Path | None:
    for candidate in candidates:
        if not candidate:
            continue
        text = str(candidate)
        if "/" in text:
            path = Path(text).expanduser()
            if path.is_file() and os.access(path, os.X_OK):
                return path.resolve()
        else:
            found = shutil.which(text)
            if found:
                return Path(found).resolve()
    return None


def run_process(
    command: list[str],
    *,
    cwd: Path | None = None,
    timeout_seconds: int = 300,
    env: dict[str, str] | None = None,
) -> dict[str, Any]:
    started = time.monotonic()
    proc = subprocess.Popen(
        command,
        cwd=str(cwd) if cwd else None,
        env=env,
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
        text=True,
        errors="replace",
        start_new_session=True,
    )
    peak_rss_kb = 0
    timed_out = False
    while True:
        try:
            stdout, stderr = proc.communicate(timeout=0.2)
            break
        except subprocess.TimeoutExpired:
            try:
                ps = subprocess.run(
                    ["ps", "-o", "rss=", "-p", str(proc.pid)],
                    capture_output=True,
                    text=True,
                    timeout=2,
                    check=False,
                )
                peak_rss_kb = max(peak_rss_kb, int((ps.stdout or "0").strip() or "0"))
            except (ValueError, subprocess.SubprocessError):
                pass
            if time.monotonic() - started >= timeout_seconds:
                timed_out = True
                os.killpg(proc.pid, signal.SIGTERM)
                try:
                    stdout, stderr = proc.communicate(timeout=5)
                except subprocess.TimeoutExpired:
                    try:
                        os.killpg(proc.pid, signal.SIGKILL)
                    except PermissionError:
                        os.kill(proc.pid, signal.SIGKILL)
                    stdout, stderr = proc.communicate()
                break
    return_code = proc.returncode
    process_signal = -return_code if return_code is not None and return_code < 0 else None
    return {
        "command": command,
        "exit_code": return_code,
        "signal": process_signal,
        "signal_name": (
            signal.Signals(process_signal).name if process_signal else None
        ),
        "timed_out": timed_out,
        "elapsed_ms": round((time.monotonic() - started) * 1000),
        "peak_rss_kb": peak_rss_kb or None,
        "stdout": stdout,
        "stderr": stderr,
    }


def tool_version(command: list[str]) -> str:
    try:
        result = subprocess.run(
            command, capture_output=True, text=True, timeout=15, check=False
        )
        text = (result.stdout or result.stderr).strip().splitlines()
        return text[0] if text else "unknown"
    except (OSError, subprocess.SubprocessError):
        return "unavailable"


# A single optional sink for structured progress events. The CLI path leaves
# this None so _log_progress stays a plain stderr writer; the web layer injects
# a callback to forward each message to a per-scan event broker.
#
# Note: this is a module-global, not a contextvar. That is safe today because
# the web layer serializes scans (concurrency = 1). If concurrent in-process
# scans are ever introduced, migrate this to a contextvar keyed by scan.
_progress_hook: Callable[[str], None] | None = None


def set_progress_hook(fn: Callable[[str], None] | None) -> None:
    """Install (or clear) the progress event sink. None restores stderr-only."""
    global _progress_hook
    _progress_hook = fn


def _log_progress(message: str) -> None:
    """Print a progress message to stderr and forward it to any installed hook."""
    print(f"[ampkit] {message}", file=sys.stderr, flush=True)
    if _progress_hook is not None:
        _progress_hook(message)


# Also export ROOT for other stage modules
# (their code references ROOT for tool paths like .tools/semgrep-venv)
