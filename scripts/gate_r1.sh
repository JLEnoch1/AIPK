#!/usr/bin/env bash
# R1 裸工具链路径 grep（DEC-032；单一事实源 —— pr_gate.sh 与 ci.yml 共同调用）。
#
# 契约：工具链二进制解析必须走 find_*() 链（*_BIN env → 部署树 .tools/ →
# SDK roots → PATH → mac dev fallback），不得在 finder 链之外硬编码裸路径。
#
# 范围（2026-09-22 扩，2026-10-28 统一）：baseline 源码 + baseline 测试 +
# 夹具构建脚本（seed_fixture_b / build_synthetic_apk / gen_baseline_fixture_a）
# —— 夹具脚本也曾裸写 mac 路径，修后纳入 R1 防回退。
# （统一前 pr_gate.sh 与 ci.yml 的范围清单曾发生漂移：ci.yml 少列了两个
# 夹具脚本；本脚本是唯一出处。）
set -euo pipefail
cd "$(dirname "$0")/.."

if grep -rEn 'Library/Android/sdk|/usr/local/(bin|opt)/' \
    ampkit_static/baseline/ tests/test_baseline*.py \
    scripts/gen_baseline_fixture_a.py tests/fixtures/seed_fixture_b.py \
    tests/fixtures/build_synthetic_apk.sh 2>/dev/null; then
  echo "❌ 裸路径命中（finder 链之外的硬编码）"
  exit 1
fi
echo "ok: grep-clean"
