#!/bin/bash
# AIPK 工具链冒烟验证 —— 部署后（deploy.sh 跑完）执行，确认二进制落盘正确。
#
# 验证目标：
#   1) android-30 android.jar 落盘路径正确 + 是有效 zip + 类数非零（part4 解压产物）
#   2) 裸 platforms/android.jar 是否仍在（历史遗留，Soot 实际读 android-*/ 子目录）
#   3) FlowDroid jar 是否落盘（Maven Central 在线拉取）
#   4) AppShark 已彻底移除（不应存在）
#
# 用法:  bash scripts/smoke-toolchain.sh    （在解压后的 workspace 目录下）
# 退出码: 0 = 必选项全部就绪; 1 = 有必选项缺失或损坏
set -euo pipefail

WORKDIR="$(cd "$(dirname "$0")/.." && pwd)"
PLATFORMS="$WORKDIR/.tools/appshark/config/tools/platforms"
FAIL=0

say() { printf '%s\n' "$*"; }
check_zip() { # $1=路径  $2=说明
  if [ ! -s "$1" ]; then
    say "  MISS   $2 ($1)"; FAIL=1; return
  fi
  # 有效 zip + 条目数非零
  local n
  n="$(unzip -Z1 "$1" 2>/dev/null | wc -l | tr -d ' ')"
  if [ "${n:-0}" -gt 0 ]; then
    say "  ok     $2 — $n 个条目"
  else
    say "  BAD    $2 — 非有效 zip 或 0 条目 ($1)"; FAIL=1
  fi
}

say "==> AIPK 工具链冒烟验证 (workspace=$WORKDIR)"

say "--- [1/4] android.jar (必选: Soot 的 framework 类库, part4 解压产物) ---"
check_zip "$PLATFORMS/android-30/android.jar" "android-30/android.jar"

say "--- [2/4] 裸 platforms/android.jar (历史遗留, 非必选) ---"
if [ -s "$PLATFORMS/android.jar" ]; then
  say "  存在   platforms/android.jar — 历史遗留, 可删(part4 只含 android-30)"
else
  say "  无      platforms/android.jar — 符合预期(Soot 读 android-*/ 子目录)"
fi

say "--- [3/4] FlowDroid jar (必选: 默认 CHA 路径需要, Maven 在线拉取) ---"
check_zip "$WORKDIR/.tools/flowdroid/soot-infoflow-cmd-jar-with-dependencies.jar" "FlowDroid"

say "--- [4/4] AppShark (已彻底移除, 不应存在) ---"
APPSHARK_JAR="$WORKDIR/.tools/appshark/build/libs/AppShark-0.1.2-all.jar"
if [ -s "$APPSHARK_JAR" ]; then
  say "  遗留   AppShark jar 仍存在 — 已废弃可删除 (--enable-ifds 不再使用 AppShark)"
else
  say "  已移除 AppShark — 符合预期(--enable-ifds 仅走 FlowDroid)"
fi

say ""
if [ "$FAIL" -eq 0 ]; then
  say "✅ 必选工具链全部就绪。默认 CHA 路径可正常扫描。"
  exit 0
else
  say "❌ 存在缺失/损坏的必选项, 请先重跑 deploy.sh 或检查网络。"
  exit 1
fi
