#!/bin/bash
# AIPK clean — remove runtime artifacts and caches, never source.
#
# The list of runtime artifact directories lives in scripts/artifacts.txt
# (single source of truth, kept in sync with .gitignore / .dockerignore).
#
#   bash scripts/clean.sh          # repo-local artifacts + Python caches
#   bash scripts/clean.sh --all    # also wipe external ~/.ampkit/out
set -euo pipefail
cd "$(dirname "$0")/.."   # repo root

say() { printf '==> %s\n' "$*"; }

# 1) Python caches (skip the big toolchain/cache trees for speed).
find . -type d -name '__pycache__' \
  -not -path './.git/*' -not -path './.tools/*' -not -path './.ampkit-cache/*' \
  -prune -exec rm -rf {} + 2>/dev/null || true
find . -type f \( -name '*.pyc' -o -name '*.pyo' \) \
  -not -path './.git/*' -not -path './.tools/*' -not -path './.ampkit-cache/*' \
  -delete 2>/dev/null || true
rm -rf .pytest_cache .ruff_cache .mypy_cache 2>/dev/null || true
say "removed Python caches"

# 2) Runtime artifact directories — from scripts/artifacts.txt.
#    Only removed when present AND not git-tracked (safety guard).
while IFS= read -r d; do
  case "$d" in ''|\#*) continue ;; esac   # skip blank / comment lines
  d="${d%/}"                               # strip trailing slash
  if [ -d "$d" ] && ! git ls-files --error-unmatch "$d" >/dev/null 2>&1; then
    rm -rf "$d"
    say "removed $d/"
  fi
done < scripts/artifacts.txt

# 3) Root-level generated graph / state artifacts.
rm -f graph.html graph.svg graph-dag.html graph-dag.svg graph-force.html \
      project-state.yaml 2>/dev/null || true
say "removed graph / project-state artifacts"

# 4) External scan-output root — explicit opt-in only.
if [ "${1:-}" = "--all" ]; then
  rm -rf "${HOME}/.ampkit/out" 2>/dev/null || true
  say "removed ~/.ampkit/out (external scan output)"
else
  say "kept ~/.ampkit/out (run 'clean.sh --all' to wipe it too)"
fi

say "done"
