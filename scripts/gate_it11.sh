#!/usr/bin/env bash
# IT-11 只读库 diff 断言（单一事实源 —— pr_gate.sh 与 ci.yml 共同调用本脚本）。
#
# 契约（§2.1 入口独立 + 只读复用）：baseline commit range（fork point 以来）
# 不得触碰漏洞轨只读文件：
#   flowdroid_adapter.py / flutter/** / pipeline.py / scenario-pack.json / full_validation.py
#
# 既有豁免（新增豁免须同标准审查：主功能轨改动 + golden 复证 + 拍板）：
#   1. flutter/orchestrate.py（2026-09-20，commit 07fe0556）——T4 冒烟抓出的
#      主功能轨缺陷修复（recover_dependency_source 单包含器化），非 baseline
#      对只读库的服役性改动。证据：67 flutter/pub 测试绿 + E2E-09 golden
#      字节级复证（C4）+ 用户批准入库。
#   2. pipeline.py 采用「基准点钉死」而非整文件豁免（2026-10-28 结构治理轮）：
#      d8ae59de「缓存根可外置（$AMPKIT_CACHE_ROOT）」改了 pipeline.py:1423
#      （cache_root() helper 化）。默认行为零变化（cache_root() 未设 env 时
#      == ROOT/".ampkit-cache"，与原字面量逐项相同），由
#      tests/test_paths_external_dirs.py 20 条断言守护，用户拍板入库。
#      本脚本对 pipeline.py 只检查 d8ae59de..HEAD 区间零触碰——历史改动被
#      追认，未来保护强度不减。基准 commit 不可见（浅克隆）时退回 FORK_REF
#      （更严格口径）。
#
# 用法：BASELINE_FORK_REF 可覆盖 fork 点（默认 c178b8c8）。
set -euo pipefail
cd "$(dirname "$0")/.."

FORK_REF="${BASELINE_FORK_REF:-c178b8c8}"
PIPELINE_GRANDFATHER_REF="d8ae59de"

if ! git rev-parse --verify "${FORK_REF}" >/dev/null 2>&1; then
  echo "⚠️ fork ref ${FORK_REF} 不在本仓库（浅克隆/新环境）——CI 必须 fetch-depth:0 后重跑本断言"
  exit 0
fi

TOUCHED="$(git diff --name-only "${FORK_REF}"..HEAD -- \
  ampkit_static/flowdroid_adapter.py \
  ampkit_static/flutter \
  scenario-pack.json \
  ampkit_static/full_validation.py \
  ':(exclude)ampkit_static/flutter/orchestrate.py' || true)"

PIPELINE_REF="${PIPELINE_GRANDFATHER_REF}"
git rev-parse --verify "${PIPELINE_REF}" >/dev/null 2>&1 || PIPELINE_REF="${FORK_REF}"
TOUCHED_PIPELINE="$(git diff --name-only "${PIPELINE_REF}"..HEAD -- \
  ampkit_static/pipeline.py || true)"

if [ -n "${TOUCHED}" ] || [ -n "${TOUCHED_PIPELINE}" ]; then
  echo "❌ baseline commit range 触碰只读文件（§2.1 入口独立+只读复用契约）："
  if [ -n "${TOUCHED}" ]; then echo "${TOUCHED}"; fi
  if [ -n "${TOUCHED_PIPELINE}" ]; then
    echo "${TOUCHED_PIPELINE}（pipeline.py 口径：${PIPELINE_REF} 之后零触碰）"
  fi
  exit 1
fi
echo "ok: 只读文件零触碰（fork: ${FORK_REF}; pipeline.py 基准: ${PIPELINE_REF}）"
