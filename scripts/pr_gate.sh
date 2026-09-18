#!/usr/bin/env bash
# PR 门禁（Step4 抽查制度化）—— 本地与 CI 共用的权威检查序列。
#
#   1. 全量测试（含 IT-16 pack↔doc 一致性必跑集 + 夹具 A 再生成守护）
#   2. IT-11 只读库 diff 断言（baseline commit range 相对 fork point）
#   3. R1 裸工具链路径 grep（DEC-032，范围含 baseline 源码与测试）
#   4. E2E-09 golden 字节比对（C4；golden 入库后自动启用）
#
# 用法：scripts/pr_gate.sh   （BASELINE_FORK_REF 可覆盖 fork 点）
set -euo pipefail
cd "$(dirname "$0")/.."

FORK_REF="${BASELINE_FORK_REF:-c178b8c8}"

echo "== [1/4] 全量测试（IT-16 / 夹具A守护 / 三条核心语义回归均在必跑集）=="
python3 -m pytest tests/ -q

echo "== [2/4] IT-11 只读库 diff 断言（fork: ${FORK_REF}）=="
if git rev-parse --verify "${FORK_REF}" >/dev/null 2>&1; then
  TOUCHED="$(git diff --name-only "${FORK_REF}"..HEAD -- \
    ampkit_static/flowdroid_adapter.py \
    ampkit_static/flutter \
    ampkit_static/pipeline.py \
    scenario-pack.json \
    ampkit_static/full_validation.py || true)"
  if [ -n "${TOUCHED}" ]; then
    echo "❌ baseline commit range 触碰只读文件（§2.1 入口独立+只读复用契约）："
    echo "${TOUCHED}"
    exit 1
  fi
  echo "ok: 只读文件零触碰"
else
  echo "⚠️ fork ref ${FORK_REF} 不在本仓库（浅克隆/新环境）——CI 必须 fetch-depth:0 后重跑本断言"
fi

echo "== [3/4] R1：无裸工具链路径（DEC-032）=="
if grep -rEn 'Library/Android/sdk|/usr/local/(bin|opt)/' \
    ampkit_static/baseline/ tests/test_baseline*.py scripts/gen_baseline_fixture_a.py 2>/dev/null; then
  echo "❌ 裸路径命中（finder 链之外的硬编码）"
  exit 1
fi
echo "ok: grep-clean"

echo "== [4/4] E2E-09 golden 字节比对（C4 主功能零变化）=="
if [ -f tests/fixtures/scan-golden-normalized.json ]; then
  python3 scripts/e2e09_golden.py --compare
else
  echo "⚠️ golden 未入库 —— 首次合并前必须在带 jadx+semgrep 的机器上生成："
  echo "     python3 scripts/e2e09_golden.py --bless   （详见 docs/RELEASE_CHECKLIST_baseline.md）"
fi

echo ""
echo "PR gate: PASS"
