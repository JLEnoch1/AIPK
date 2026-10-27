#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
TARGET="${1:?usage: ROLLBACK.sh TARGET_TREE}"
for file in deploy.sh merge-deploy.sh docker-compose.yml .env.example pack.sh decision_log.md; do
    mkdir -p "$TARGET/$(dirname "$file")"
    cp "$ROOT/original-tree/$file" "$TARGET/$file"
done
for file in platform-nginx.conf tests/test_platform_ingress_config.py; do
    if [[ -e "$TARGET/$file" ]]; then
        unlink "$TARGET/$file"
    fi
done
printf 'restored_tree=%s config_status=ABSENT test_status=ABSENT result=RESTORED\n' "$TARGET"
