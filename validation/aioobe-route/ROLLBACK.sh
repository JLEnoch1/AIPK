#!/bin/sh
set -eu
ROOT=$(CDPATH= cd -- "$(dirname -- "$0")/../.." && pwd)
BASE="$ROOT/validation/aioobe-route/baseline"
restore() {
  rel=$1
  src="$BASE/$rel"
  dst="$ROOT/$rel"
  mkdir -p "$(dirname "$dst")"
  if [ -s "$src" ]; then
    cp "$src" "$dst"
  else
    unlink "$dst" 2>/dev/null || true
  fi
}
restore ampkit_static/flowdroid_adapter.py
restore ampkit_static/pipeline.py
restore ampkit_static/evidence_chain.py
restore tests/test_llm_guard_and_flowdroid.py
restore tests/test_gap_crossval_evidence_report.py
restore tools/measure_simplelocaldefs_corpus.py
printf '%s\n' 'ROLLBACK_OK branch=failure_phase field=diagnostics.failure_phase restored=baseline'
