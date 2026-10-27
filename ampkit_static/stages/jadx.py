"""JADX decompilation stage — APK to Java source tree.

Extracted from pipeline.py (PLAN-011).
"""
from __future__ import annotations

import json
import os
import re
import shutil
import tempfile
import time
from pathlib import Path
from typing import Any

from ampkit_static.stages.infra import (
    ROOT,
    ScanError,
    executable,
    run_process,
    stable_hash,
    tool_version,
    write_json,
    _log_progress,
)

def find_jadx() -> Path | None:
    # Mirrors find_semgrep(): prefer an explicit JADX_BIN, then the deploy tree
    # (.tools/bin/jadx, or a versioned .tools/jadx-*/bin/jadx unpacked by
    # deploy.sh), then PATH, then the macOS dev fallback. The bare
    # /opt/homebrew path was a local-dev assumption that broke Linux deploys.
    candidates: list[str | Path] = [os.environ.get("JADX_BIN", "")]
    candidates.append(ROOT / ".tools/bin/jadx")
    candidates.extend(sorted(ROOT.glob(".tools/jadx-*/bin/jadx")))
    candidates.extend(["jadx", "/opt/homebrew/bin/jadx"])
    return executable(candidates)


def run_jadx(
    apk: Path,
    artifact_sha: str,
    stage_dir: Path,
    cache_dir: Path,
    use_cache: bool,
    inject_fault: str | None,
    jadx_args_override: str | None = None,
) -> tuple[dict[str, Any], Path | None]:
    jadx = find_jadx()
    version = tool_version([str(jadx), "--version"]) if jadx else "unavailable"
    if not jadx:
        return (
            {
                "stage": "jadx",
                "status": "unavailable",
                "coverage": "degraded",
                "elapsed_ms": 0,
                "errors": ["jadx unavailable"],
                "producer": {"name": "jadx", "version": version},
            },
            None,
        )
    args_key = jadx_args_override if jadx_args_override else "--no-res --show-bad-code"
    cache_key = stable_hash(artifact_sha, version, args_key)
    cached = cache_dir / "jadx" / cache_key
    metadata_path = cached / "ampkit-cache.json"
    if use_cache and metadata_path.is_file() and (cached / "sources").is_dir():
        metadata = json.loads(metadata_path.read_text(encoding="utf-8"))
        return (
            {
                "stage": "jadx",
                "status": metadata["status"],
                "coverage": metadata["coverage"],
                "elapsed_ms": 0,
                "peak_rss_kb": None,
                "cache": {"hit": True, "key": cache_key},
                "producer": {"name": "jadx", "version": version},
                "source_files": metadata["source_files"],
                "errors": metadata["errors"],
            },
            cached / "sources",
        )
    cache_parent = cached.parent
    cache_parent.mkdir(parents=True, exist_ok=True)
    work = Path(tempfile.mkdtemp(prefix=cache_key + ".", dir=cache_parent))
    target = work / "out"
    effective_args = args_key.split() if jadx_args_override else ["--no-res", "--show-bad-code"]
    command = [
        str(jadx),
        *effective_args,
        "--threads-count",
        str(max(1, min(4, os.cpu_count() or 1))),
        "--output-dir",
        str(target),
        str(apk),
    ]
    if inject_fault == "jadx":
        command = [str(jadx), "--definitely-invalid-option", str(apk)]
    result = run_process(command, timeout_seconds=180)
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "stdout.txt").write_text(result["stdout"], encoding="utf-8")
    (stage_dir / "stderr.txt").write_text(result["stderr"], encoding="utf-8")
    source_files = (
        len(list((target / "sources").rglob("*.java")))
        if (target / "sources").is_dir()
        else 0
    )
    warning_count = len(
        re.findall(r"\b(?:WARN|ERROR|JADX ERROR)\b", result["stderr"], re.I)
    )
    status = (
        "complete"
        if result["exit_code"] == 0 and source_files > 0
        else "degraded"
    )
    # Coverage is "complete" if jadx produced a viable source tree, even with
    # some decompilation warnings on complex APKs.  A handful of `??` tokens
    # on obfuscated code doesn't compromise overall analysis coverage.
    # jadx returns exit_code 3 when some classes fail to decompile; this is
    # normal and expected for complex/obfuscated APKs when --show-bad-code is used.
    viable_source_tree = result["exit_code"] == 0 and source_files > 0
    partial_source_tree = result["exit_code"] == 3 and source_files > 0
    coverage = (
        "complete"
        if viable_source_tree
        or (partial_source_tree and warning_count < max(1, source_files * 0.05))
        else "degraded"
    )
    errors = []
    if status != "complete":
        errors.append((result["stderr"] or result["stdout"])[-2000:])
    metadata = {
        "status": status,
        "coverage": coverage,
        "source_files": source_files,
        "errors": errors,
    }
    if target.is_dir():
        write_json(target / "ampkit-cache.json", metadata)
        if cached.exists():
            if use_cache:
                shutil.rmtree(work)
            else:
                shutil.rmtree(cached)
                target.replace(cached)
                shutil.rmtree(work, ignore_errors=True)
        else:
            target.replace(cached)
            shutil.rmtree(work, ignore_errors=True)
    else:
        shutil.rmtree(work, ignore_errors=True)
    return (
        {
            "stage": "jadx",
            "status": status,
            "coverage": coverage,
            "elapsed_ms": result["elapsed_ms"],
            "peak_rss_kb": result["peak_rss_kb"],
            "cache": {"hit": False, "key": cache_key},
            "producer": {"name": "jadx", "version": version},
            "source_files": source_files,
            "warning_count": warning_count,
            "errors": errors,
        },
        (cached / "sources") if (cached / "sources").is_dir() else None,
    )
