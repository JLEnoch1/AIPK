#!/usr/bin/env python3
"""Read the platform Nginx Expect/Content-Length boundary without sending a body."""

from __future__ import annotations

import argparse
import socket
import ssl


def status_for(host: str, content_length: int) -> str:
    context = ssl.create_default_context()
    with socket.create_connection((host, 443), timeout=5) as raw:
        with context.wrap_socket(raw, server_hostname=host) as conn:
            conn.settimeout(5)
            request = (
                "POST /api/scan HTTP/1.1\r\n"
                f"Host: {host}\r\n"
                "User-Agent: aipk-boundary-probe/1\r\n"
                "Content-Type: application/octet-stream\r\n"
                f"Content-Length: {content_length}\r\n"
                "Expect: 100-continue\r\n"
                "Connection: close\r\n\r\n"
            )
            conn.sendall(request.encode("ascii"))
            first_line = conn.recv(4096).split(b"\r\n", 1)[0].decode("ascii", "replace")
    return first_line


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--host", default="lingji.cai-inc.com")
    args = parser.parse_args()
    cases = (89 * 1024 * 1024, 100 * 1024 * 1024, 100 * 1024 * 1024 + 1)
    observed = []
    for value in cases:
        status = status_for(args.host, value)
        observed.append(status)
        print(f"content_length={value} first_response={status}")
    expected = (" 100 ", " 100 ", " 413 ")
    passed = all(marker in status for marker, status in zip(expected, observed))
    print(f"boundary_bytes={100 * 1024 * 1024} result={'PASS' if passed else 'FAIL'}")
    return 0 if passed else 1


if __name__ == "__main__":
    raise SystemExit(main())
