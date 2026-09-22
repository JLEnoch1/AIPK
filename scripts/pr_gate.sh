#!/usr/bin/env bash
# PR 门禁（Step4 抽查制度化）—— 本地与 CI 共用的权威检查序列。
#
#   1. 全量测试（含 IT-16 pack↔doc 一致性必跑集 + 夹具 A 再生成守护）
#   2. IT-11 只读库 diff 断言（baseline commit range 相对 fork point）
#   3. R1 裸工具链路径 grep（DEC-032，范围含 baseline 源码 + 测试 + 夹具脚本）
#   4. E2E-09 golden 字节比对（C4；golden 入库 + 工具齐即硬 fail）
#   5. C3 来源断言（单样本过拟合兜底，detector/surface 不得写死包名/hash）
#
# 用法：scripts/pr_gate.sh   （BASELINE_FORK_REF 可覆盖 fork 点）
set -euo pipefail
cd "$(dirname "$0")/.."

FORK_REF="${BASELINE_FORK_REF:-c178b8c8}"

echo "== [1/5] 全量测试（IT-16 / 夹具A守护 / 三条核心语义回归均在必跑集）=="
python3 -m pytest tests/ -q

echo "== [2/5] IT-11 只读库 diff 断言（fork: ${FORK_REF}）=="
if git rev-parse --verify "${FORK_REF}" >/dev/null 2>&1; then
  # 限定豁免（2026-09-20，commit 07fe0556）：orchestrate.py 为 T4 冒烟抓出的
  # **主功能轨缺陷修复**（recover_dependency_source 单包含器化），非 baseline
  # 对只读库的服役性改动——IT-11 契约防的是后者。证据：67 flutter/pub 测试绿
  # + E2E-09 golden 字节级复证（C4）+ 用户批准入库。豁免仅此文件；新增豁免
  # 须同标准审查（主功能轨改动 + golden 复证 + 拍板）。
  TOUCHED="$(git diff --name-only "${FORK_REF}"..HEAD -- \
    ampkit_static/flowdroid_adapter.py \
    ampkit_static/flutter \
    ampkit_static/pipeline.py \
    scenario-pack.json \
    ampkit_static/full_validation.py \
    ':(exclude)ampkit_static/flutter/orchestrate.py' || true)"
  if [ -n "${TOUCHED}" ]; then
    echo "❌ baseline commit range 触碰只读文件（§2.1 入口独立+只读复用契约）："
    echo "${TOUCHED}"
    exit 1
  fi
  echo "ok: 只读文件零触碰"
else
  echo "⚠️ fork ref ${FORK_REF} 不在本仓库（浅克隆/新环境）——CI 必须 fetch-depth:0 后重跑本断言"
fi

echo "== [3/5] R1：无裸工具链路径（DEC-032）=="
# 范围（2026-09-22 扩）：baseline 源码 + 测试 + 夹具构建脚本（seed_fixture_b /
# build_synthetic_apk / gen_baseline_fixture_a）—— 夹具脚本也曾裸写 mac 路径，
# 修后纳入 R1 防回退。
if grep -rEn 'Library/Android/sdk|/usr/local/(bin|opt)/' \
    ampkit_static/baseline/ tests/test_baseline*.py \
    scripts/gen_baseline_fixture_a.py tests/fixtures/seed_fixture_b.py \
    tests/fixtures/build_synthetic_apk.sh 2>/dev/null; then
  echo "❌ 裸路径命中（finder 链之外的硬编码）"
  exit 1
fi
echo "ok: grep-clean"

echo "== [4/5] E2E-09 golden 字节比对（C4 主功能零变化，硬 fail）=="
# golden 已入库（tests/fixtures/scan-golden-normalized.json）。本机工具不全时
# 由 e2e09_golden.py 自身报错退出（jadx→unavailable / aapt2→None 均会产生与
# golden 不一致的产出 → 退出码 1）。不再 warn-skip。
python3 scripts/e2e09_golden.py --compare

echo "== [5/5] C3 来源断言（单样本过拟合兜底）=="
# detector/surface 不得把政采云系样本特征（包名/版本/sha256）写死进可执行字符串，
# 不得读 ctx.apk.stem/.name 作 verdict 输入（身份只走 ctx.apk_sha256）。
# 守的是代码层独立性与作者纪律（docs/findings/_truth-authoring-protocol.md §5）的人侧兜底。
python3 -m pytest tests/test_baseline_provenance_assertion.py -q

echo ""
echo "PR gate: PASS"
