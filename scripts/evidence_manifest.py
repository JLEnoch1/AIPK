#!/usr/bin/env python3
from __future__ import annotations

import argparse
import hashlib
import json
import platform
from datetime import datetime
from pathlib import Path


def sha256_file(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as handle:
        for chunk in iter(lambda: handle.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def finalize(directory: Path, purpose: str, command: list[str], status: str) -> Path:
    directory = directory.resolve()
    files = []
    for path in sorted(directory.rglob("*")):
        if path.is_file() and path.name != "manifest.json":
            files.append(
                {
                    "path": str(path.relative_to(directory)),
                    "sha256": sha256_file(path),
                    "bytes": path.stat().st_size,
                }
            )
    manifest = {
        "schema_version": "evidence-manifest/v1",
        "run_id": directory.name,
        "observed_at": datetime.now().astimezone().isoformat(timespec="seconds"),
        "purpose": purpose,
        "status": status,
        "host": {
            "platform": platform.platform(),
            "machine": platform.machine(),
            "python": platform.python_version(),
        },
        "command": command,
        "exit_code": 0 if status == "PASS" else 1,
        "files": files,
    }
    target = directory / "manifest.json"
    target.write_text(
        json.dumps(manifest, ensure_ascii=False, indent=2, sort_keys=True) + "\n",
        encoding="utf-8",
    )
    return target


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("directory", type=Path)
    parser.add_argument("--purpose", required=True)
    parser.add_argument("--status", required=True)
    parser.add_argument("--command", nargs="+", required=True)
    args = parser.parse_args()
    print(finalize(args.directory, args.purpose, args.command, args.status))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
