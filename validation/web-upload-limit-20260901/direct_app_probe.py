#!/usr/bin/env python3
"""Verify that the project ASGI application accepts and persists a large APK upload."""

from __future__ import annotations

import argparse
import sys
import tempfile
import warnings
from pathlib import Path

warnings.filterwarnings("ignore", message="Using `httpx` with `starlette.testclient` is deprecated.*")
sys.path.insert(0, str(Path(__file__).resolve().parents[2]))

from fastapi.testclient import TestClient  # noqa: E402

from ampkit_static.webapp import server  # noqa: E402


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--file-size", type=int, default=100 * 1024 * 1024)
    args = parser.parse_args()

    def fake_run(self, job):
        job.status = "done"
        job.finish("done")

    server.ScanManager._run = fake_run
    with tempfile.TemporaryDirectory(prefix="aipk-direct-app-") as tmp:
        data_dir = Path(tmp) / "data"
        fixture = Path(tmp) / "exact-100MiB.apk"
        with fixture.open("wb") as handle:
            handle.truncate(args.file_size)
        server.DATA_DIR = data_dir
        with fixture.open("rb") as handle:
            response = TestClient(server.app).post(
                "/api/scan",
                files={"file": (fixture.name, handle, "application/vnd.android.package-archive")},
                data={"llm": "false", "enable_ifds": "false", "use_cache": "true"},
            )
        stored = list((data_dir / "uploads").glob("*.apk"))
        stored_bytes = stored[0].stat().st_size if len(stored) == 1 else -1
        print(
            f"input_bytes={args.file_size} http_status={response.status_code} "
            f"stored_bytes={stored_bytes} stored_files={len(stored)}"
        )
        return 0 if response.status_code == 200 and stored_bytes == args.file_size else 1


if __name__ == "__main__":
    raise SystemExit(main())
