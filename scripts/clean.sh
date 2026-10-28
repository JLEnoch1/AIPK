#!/bin/bash
# AIPK clean — remove runtime artifacts and caches, never source.
#
# The list of runtime artifact directories lives in scripts/artifacts.txt
# (single source of truth, kept in sync with .gitignore / .dockerignore).
#
#   bash scripts/clean.sh           # repo-local artifacts + Python caches
#   bash scripts/clean.sh --all     # also wipe external ~/.ampkit/out
#   bash scripts/clean.sh --cache   # also wipe the analysis cache root
#                                   # (.ampkit-cache or $AMPKIT_CACHE_ROOT —
#                                   #  regenerable but expensive; see
#                                   #  docs/cache-policy.md §4)
#   bash scripts/clean.sh --dist    # prune dist/ tarballs of non-current
#                                   #  VERSIONs (pack.sh regenerates)
set -euo pipefail
cd "$(dirname "$0")/.."   # repo root

say() { printf '==> %s\n' "$*"; }

WANT_ALL=0; WANT_CACHE=0; WANT_DIST=0
for arg in "$@"; do
  case "$arg" in
    --all)   WANT_ALL=1 ;;
    --cache) WANT_CACHE=1 ;;
    --dist)  WANT_DIST=1 ;;
    *) echo "unknown flag: $arg (available: --all --cache --dist)" >&2; exit 2 ;;
  esac
done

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

# 3) Root-level generated graph artifacts（由 scripts/graph-*.py 现场再生，
#    已 untrack + .gitignore）。
#    ⚠️ project-state.yaml 是 7 个 scripts/*.py 的**输入 SSOT**（跟踪文件），
#    clean 永不删除——2026-10-28 前本行曾把它一并 rm -f（治理 bug，已修）。
rm -f graph.html graph.svg graph-dag.html graph-dag.svg graph-force.html \
  2>/dev/null || true
say "removed generated graph artifacts (kept project-state.yaml — tracked input)"

# 4) External scan-output root — explicit opt-in only.
if [ "$WANT_ALL" = 1 ]; then
  rm -rf "${HOME}/.ampkit/out" 2>/dev/null || true
  say "removed ~/.ampkit/out (external scan output)"
else
  say "kept ~/.ampkit/out (run 'clean.sh --all' to wipe it too)"
fi

# 5) Analysis cache root — explicit opt-in only (docs/cache-policy.md §4).
#    纯可再生产物（未命中=重跑），但重建昂贵（jadx/semgrep 每 APK 分钟级），
#    默认 clean 不动。外置口 $AMPKIT_CACHE_ROOT 与 infra.cache_root() 同规则。
if [ "$WANT_CACHE" = 1 ]; then
  CACHE_DIR="${AMPKIT_CACHE_ROOT:-$(pwd)/.ampkit-cache}"
  if [ -n "$CACHE_DIR" ] && [ "$CACHE_DIR" != "/" ] && [ -d "$CACHE_DIR" ]; then
    rm -rf "$CACHE_DIR"
    say "removed cache root: $CACHE_DIR"
  else
    say "cache root absent, nothing to remove: $CACHE_DIR"
  fi
else
  say "kept analysis cache (run 'clean.sh --cache' to wipe it)"
fi

# 6) dist/ 旧版本分片 — explicit opt-in only。保留当前 VERSION 的分片与
#    tools-cache/；旧版本 pack.sh 可随时重打（docs/cache-policy.md §4）。
#    当前版本与 pack.sh 同源：ampkit_static.__version__（仓库根没有 VERSION
#    文件——它只存在于 part1 包内，merge-deploy 侧才可见）。
if [ "$WANT_DIST" = 1 ]; then
  if [ -d dist ]; then
    current="$(python3 -c 'from ampkit_static import __version__; print(__version__)' 2>/dev/null || true)"
    if [ -n "$current" ]; then
      pruned=0
      while IFS= read -r f; do
        rm -f "$f" && say "pruned stale dist tarball: $f" && pruned=$((pruned + 1))
      done < <(find dist -maxdepth 1 -name 'aipk-*-part*.tar.gz' ! -name "aipk-${current}-part*" 2>/dev/null)
      [ "$pruned" = 0 ] && say "dist/ has no stale tarballs (current VERSION=$current)"
    else
      say "kept dist/ (cannot resolve current version from ampkit_static.__version__)"
    fi
  else
    say "kept dist/ (directory absent)"
  fi
else
  say "kept dist/ (run 'clean.sh --dist' to prune non-current VERSION tarballs)"
fi

say "done"
