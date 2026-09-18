#!/bin/sh
set -eu
export LC_ALL=C

HERE=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
TARGET=${1:?"usage: ROLLBACK.sh TARGET_TREE"}
TMP=$(mktemp -d)
trap 'rm -rf "$TMP"' EXIT HUP INT TERM
tar xzf "$HERE/ORIGINAL_FILE" -C "$TMP"

mkdir -p "$TARGET/ampkit_static/webapp/static" "$TARGET/tests"
cp "$TMP/ampkit_static/webapp/static/index.html" "$TARGET/ampkit_static/webapp/static/index.html"
cp "$TMP/tests/test_webapp.py" "$TARGET/tests/test_webapp.py"
cp "$TMP/pack.sh" "$TARGET/pack.sh"
cp "$TMP/deploy.sh" "$TARGET/deploy.sh"
rm -f "$TARGET/run.sh"

EXPECTED=$(shasum -a 256 "$TMP/ampkit_static/webapp/static/index.html" | awk '{print $1}')
ACTUAL=$(shasum -a 256 "$TARGET/ampkit_static/webapp/static/index.html" | awk '{print $1}')
RESULT=MISMATCH
if [ "$EXPECTED" = "$ACTUAL" ] && [ ! -e "$TARGET/run.sh" ]; then RESULT=RESTORED; fi
printf 'restored_tree=%s expected_index_sha256=%s actual_index_sha256=%s run_sh=%s result=%s\n' \
  "$TARGET" "$EXPECTED" "$ACTUAL" "$(if [ -e "$TARGET/run.sh" ]; then echo present; else echo absent; fi)" "$RESULT"
test "$RESULT" = RESTORED
