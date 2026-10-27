#!/usr/bin/env python3
"""Validate the size/timeout contract of an Nginx ingress fixture."""

from __future__ import annotations

import argparse
import re
from pathlib import Path


MULTIPLIER = {"": 1, "k": 1024, "m": 1024**2, "g": 1024**3}


def size_value(text: str, field: str) -> int:
    match = re.search(rf"\b{re.escape(field)}\s+(\d+)\s*([kmg]?)\s*;", text, re.I)
    if not match:
        raise SystemExit(f"missing field: {field}")
    return int(match.group(1)) * MULTIPLIER[match.group(2).lower()]


def seconds_value(text: str, field: str) -> int:
    match = re.search(rf"\b{re.escape(field)}\s+(\d+)s\s*;", text, re.I)
    if not match:
        raise SystemExit(f"missing field: {field}")
    return int(match.group(1))


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("config", type=Path)
    parser.add_argument("--expect", choices=("baseline", "target"), required=True)
    parser.add_argument("--file-bytes", type=int, default=89 * 1024 * 1024)
    parser.add_argument("--multipart-overhead", type=int, default=559)
    parser.add_argument("--idle-gap-seconds", type=int, default=75)
    parser.add_argument("--upstream-wait-seconds", type=int, default=75)
    args = parser.parse_args()

    text = args.config.read_text(encoding="utf-8")
    body_limit = size_value(text, "client_max_body_size")
    timeouts = {
        field: seconds_value(text, field)
        for field in (
            "client_body_timeout",
            "proxy_send_timeout",
            "proxy_read_timeout",
            "send_timeout",
        )
    }
    request_bytes = args.file_bytes + args.multipart_overhead
    size_gate = request_bytes <= body_limit
    client_idle_gate = args.idle_gap_seconds <= timeouts["client_body_timeout"]
    upstream_gate = args.upstream_wait_seconds <= timeouts["proxy_read_timeout"]
    target_contract = body_limit >= 256 * 1024 * 1024 and all(value >= 600 for value in timeouts.values())
    observed_mode = "target" if target_contract else "baseline"
    result = "PASS" if observed_mode == args.expect else "FAIL"
    print(
        f"mode={observed_mode} file_bytes={args.file_bytes} request_bytes={request_bytes} "
        f"limit_bytes={body_limit} size_gate={'PASS' if size_gate else 'FAIL'} "
        f"idle_gap_seconds={args.idle_gap_seconds} client_body_timeout={timeouts['client_body_timeout']} "
        f"client_idle_gate={'PASS' if client_idle_gate else 'FAIL'} "
        f"upstream_wait_seconds={args.upstream_wait_seconds} proxy_read_timeout={timeouts['proxy_read_timeout']} "
        f"upstream_gate={'PASS' if upstream_gate else 'FAIL'} "
        f"proxy_send_timeout={timeouts['proxy_send_timeout']} send_timeout={timeouts['send_timeout']} "
        f"expected={args.expect} result={result}"
    )
    return 0 if result == "PASS" else 1


if __name__ == "__main__":
    raise SystemExit(main())
