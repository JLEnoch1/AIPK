#!/bin/sh
set -eu
export LC_ALL=C

HERE=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
TARGET=${1:?"usage: ROLLBACK.sh TARGET_COPY"}
cp "$HERE/ORIGINAL_FILE" "$TARGET"
EXPECTED=$(shasum -a 256 "$HERE/ORIGINAL_FILE" | awk '{print $1}')
ACTUAL=$(shasum -a 256 "$TARGET" | awk '{print $1}')
printf 'restored_file=%s expected_sha256=%s actual_sha256=%s result=%s\n' \
  "$TARGET" "$EXPECTED" "$ACTUAL" "$( [ "$EXPECTED" = "$ACTUAL" ] && printf RESTORED || printf MISMATCH )"
test "$EXPECTED" = "$ACTUAL"
