#!/usr/bin/env python3
"""Exercise real multipart upload boundaries against the project ASGI app."""

from __future__ import annotations

import argparse
import sys
import tempfile
import warnings
from pathlib import Path

warnings.filterwarnings("ignore", message="Using `httpx` with `starlette.testclient` is deprecated.*")
ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT))

from fastapi.testclient import TestClient  # noqa: E402

from ampkit_static.webapp import server  # noqa: E402


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--file-size", type=int, required=True)
    parser.add_argument("--max-mib", type=int, default=200)
    parser.add_argument("--expect-http", type=int, choices=(200, 413), required=True)
    args = parser.parse_args()

    def fake_run(self, job):
        job.status = "done"
        job.finish("done")

    server.AMPKIT_MAX_APK_MIB = args.max_mib
    server.ScanManager._run = fake_run

    with tempfile.TemporaryDirectory(prefix="aipk-boundary-") as tmp:
        root = Path(tmp)
        server.DATA_DIR = root / "data"
        fixture = root / "boundary.apk"
        with fixture.open("wb") as handle:
            handle.truncate(args.file_size)

        with fixture.open("rb") as handle:
            response = TestClient(server.app).post(
                "/api/scan",
                files={"file": (fixture.name, handle, "application/vnd.android.package-archive")},
                data={"llm": "false", "enable_ifds": "false", "use_cache": "true"},
            )

        uploads_dir = server.DATA_DIR / "uploads"
        uploads = list(uploads_dir.glob("*.apk")) if uploads_dir.exists() else []
        parts = list(uploads_dir.glob("*.part")) if uploads_dir.exists() else []
        stored_bytes = uploads[0].stat().st_size if len(uploads) == 1 else 0
        payload = response.json()
        result_code = "scan_created" if response.status_code == 200 else payload.get("code", "missing")
        print(
            f"max_mib={args.max_mib} input_bytes={args.file_size} "
            f"http_status={response.status_code} result_code={result_code} "
            f"stored_files={len(uploads)} stored_bytes={stored_bytes} part_files={len(parts)}"
        )

        if response.status_code != args.expect_http or parts:
            return 1
        if args.expect_http == 200:
            return 0 if len(uploads) == 1 and stored_bytes == args.file_size else 1
        return 0 if not uploads and result_code == "apk_too_large" else 1


if __name__ == "__main__":
    raise SystemExit(main())
