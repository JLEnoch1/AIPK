#!/bin/zsh
set -euo pipefail
ROOT="${0:A:h}"
TARGET="${1:?usage: ROLLBACK.sh <copy-to-restore>}"
cp "$ROOT/ORIGINAL_FILE" "$TARGET"
chmod +x "$TARGET"
cmp -s "$ROOT/ORIGINAL_FILE" "$TARGET"
print 'ROLLBACK_RESULT=restored baseline runner; cmp=identical; exit_status=0'
