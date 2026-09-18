#!/bin/sh
set -eu
TARGET=${1:?usage: ROLLBACK.sh TARGET [ORIGINAL]}
SCRIPT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
ORIGINAL=${2:-"$SCRIPT_DIR/ORIGINAL_FILE"}
cp "$ORIGINAL" "$TARGET"
cmp -s "$ORIGINAL" "$TARGET"
printf '%s\n' 'ROLLBACK_OK'
