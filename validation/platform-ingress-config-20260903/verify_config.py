#!/usr/bin/env python3
from __future__ import annotations

import argparse
import re
from pathlib import Path


EXPECTED = {
    "client_max_body_size": "256m",
    "client_body_timeout": "600s",
    "proxy_send_timeout": "600s",
    "proxy_read_timeout": "600s",
    "send_timeout": "600s",
}


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("root", type=Path)
    parser.add_argument("--expect", choices=("absent", "target"), required=True)
    args = parser.parse_args()
    config = args.root / "platform-nginx.conf"
    if args.expect == "absent":
        passed = not config.exists()
        print(f"root={args.root} config_exists={config.exists()} expected=absent result={'PASS' if passed else 'FAIL'}")
        return 0 if passed else 1

    text = config.read_text(encoding="utf-8") if config.exists() else ""
    fields: dict[str, str] = {}
    for name in EXPECTED:
        match = re.search(rf"^\s*{name}\s+([^;]+);", text, re.MULTILINE)
        fields[name] = match.group(1).strip() if match else "MISSING"
    refs = {
        name: "platform-nginx.conf" in (args.root / name).read_text(encoding="utf-8")
        for name in ("pack.sh", "deploy.sh", "merge-deploy.sh", "docker-compose.yml", ".env.example")
    }
    passed = fields == EXPECTED and all(refs.values())
    field_text = " ".join(f"{name}={value}" for name, value in fields.items())
    ref_text = " ".join(f"ref_{name}={str(value).lower()}" for name, value in refs.items())
    print(f"root={args.root} {field_text} {ref_text} expected=target result={'PASS' if passed else 'FAIL'}")
    return 0 if passed else 1


if __name__ == "__main__":
    raise SystemExit(main())
