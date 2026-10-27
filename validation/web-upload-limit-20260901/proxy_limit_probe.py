#!/usr/bin/env python3
"""Exercise a multipart upload against a local request-body-limit gateway fixture."""

from __future__ import annotations

import argparse
import http.server
import re
import subprocess
import tempfile
import threading
from dataclasses import dataclass
from pathlib import Path


_SIZE_RE = re.compile(r"client_max_body_size\s+(\d+)\s*([kmgt]?)\s*;", re.I)
_MULTIPLIERS = {"": 1, "k": 1024, "m": 1024**2, "g": 1024**3, "t": 1024**4}


def read_limit(path: Path) -> int:
    match = _SIZE_RE.search(path.read_text(encoding="utf-8"))
    if not match:
        raise SystemExit(f"client_max_body_size not found in {path}")
    return int(match.group(1)) * _MULTIPLIERS[match.group(2).lower()]


@dataclass
class ProbeState:
    request_bytes: int = 0
    backend_received: int = 0
    gateway_status: int = 0


def make_handler(limit_bytes: int, state: ProbeState):
    class Handler(http.server.BaseHTTPRequestHandler):
        protocol_version = "HTTP/1.1"

        def log_message(self, _format: str, *_args: object) -> None:
            return

        def _content_length(self) -> int:
            return int(self.headers.get("Content-Length", "0"))

        def _send(self, status: int, body: bytes) -> None:
            self.send_response(status)
            self.send_header("Content-Type", "application/json")
            self.send_header("Content-Length", str(len(body)))
            self.send_header("Connection", "close")
            self.end_headers()
            self.wfile.write(body)
            self.close_connection = True

        def handle_expect_100(self) -> bool:
            length = self._content_length()
            state.request_bytes = length
            if length > limit_bytes:
                state.gateway_status = 413
                self._send(413, b'{"detail":"request body too large"}')
                return False
            self.send_response_only(100)
            self.end_headers()
            return True

        def do_POST(self) -> None:  # noqa: N802 - BaseHTTPRequestHandler API
            length = self._content_length()
            state.request_bytes = length
            if length > limit_bytes:
                state.gateway_status = 413
                self._send(413, b'{"detail":"request body too large"}')
                return

            remaining = length
            received = 0
            while remaining:
                chunk = self.rfile.read(min(1024 * 1024, remaining))
                if not chunk:
                    break
                received += len(chunk)
                remaining -= len(chunk)
            state.backend_received = received
            state.gateway_status = 200 if received == length else 400
            if state.gateway_status == 200:
                self._send(200, b'{"result":"accepted"}')
            else:
                self._send(400, b'{"detail":"incomplete body"}')

    return Handler


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--config", type=Path, required=True)
    parser.add_argument("--file-size", type=int, default=100 * 1024 * 1024)
    parser.add_argument("--expect-http", type=int, required=True)
    args = parser.parse_args()

    limit_bytes = read_limit(args.config)
    state = ProbeState()
    server = http.server.ThreadingHTTPServer(("127.0.0.1", 0), make_handler(limit_bytes, state))
    thread = threading.Thread(target=server.serve_forever, daemon=True)
    thread.start()

    try:
        with tempfile.TemporaryDirectory(prefix="aipk-upload-probe-") as tmp:
            fixture = Path(tmp) / "fixture-100MiB.apk"
            with fixture.open("wb") as handle:
                handle.truncate(args.file_size)
            response = Path(tmp) / "response.json"
            command = [
                "curl", "-sS", "-o", str(response), "-w", "%{http_code}",
                "-F", f"file=@{fixture};type=application/vnd.android.package-archive",
                "-F", "llm=false",
                "-F", "enable_ifds=false",
                "-F", "use_cache=true",
                f"http://127.0.0.1:{server.server_port}/api/scan",
            ]
            completed = subprocess.run(command, check=False, capture_output=True, text=True)
            http_status = int(completed.stdout.strip() or "0")
            body = response.read_text(encoding="utf-8") if response.exists() else ""
    finally:
        server.shutdown()
        server.server_close()
        thread.join(timeout=5)

    result = "ACCEPTED" if http_status == 200 else "BLOCKED"
    print(
        f"limit_bytes={limit_bytes} file_bytes={args.file_size} "
        f"request_bytes={state.request_bytes} http_status={http_status} "
        f"backend_received={state.backend_received} result={result} body={body}"
    )
    if completed.returncode != 0:
        print(f"curl_exit={completed.returncode} curl_stderr={completed.stderr.strip()}")
        return completed.returncode
    return 0 if http_status == args.expect_http else 1


if __name__ == "__main__":
    raise SystemExit(main())
