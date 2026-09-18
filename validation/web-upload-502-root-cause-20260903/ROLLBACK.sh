#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
TARGET="${1:?usage: ROLLBACK.sh TARGET_COPY}"
EXPECTED="d947081997a867df43bad8443867f6ad5e9b891a0de40b11051465e0b1ef406b"

cp "$ROOT/ORIGINAL_FILE" "$TARGET"
ACTUAL="$(shasum -a 256 "$TARGET" | awk '{print $1}')"
if [[ "$ACTUAL" != "$EXPECTED" ]]; then
    printf 'restored_file=%s expected_sha256=%s actual_sha256=%s result=FAIL\n' "$TARGET" "$EXPECTED" "$ACTUAL"
    exit 1
fi
printf 'restored_file=%s expected_sha256=%s actual_sha256=%s result=RESTORED\n' "$TARGET" "$EXPECTED" "$ACTUAL"
