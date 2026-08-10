#!/usr/bin/env bash
set -euo pipefail

SCRIPT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
cd "$SCRIPT_DIR"

node "$SCRIPT_DIR/render.mjs" "$@"
node "$SCRIPT_DIR/validate.mjs"
