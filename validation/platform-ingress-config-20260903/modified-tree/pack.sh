#!/bin/bash
# 重新打包 AIPK 部署分片 —— merge-deploy.sh 的输入。
#
# 痛点：改了代码 → 忘了重打 tar → 线上跑旧代码（上次的 09_coverage_taxonomy.md
# 缺失就是这类漂移）。本脚本把「一条命令出包」固化下来，并从代码读版本号，
# 产物命名带版本，杜绝「版本对不上」的漂移。
#
# 用法:
#   bash pack.sh             # 只重打 part1-code（代码片，改代码后必跑）
#   bash pack.sh --all       # 重打 part1 + part4（代码片 + android-30 平台）
#   bash pack.sh --verify    # 只检测「包内代码 vs 工作区」漂移，不重打（exit 1 = 有过时）
#
# 约定（与 merge-deploy.sh 对齐）:
#   * 输出到 dist/ 目录（gitignored），命名 aipk-<VERSION>-partN-*.tar.gz
#   * VERSION 取自 ampkit_static/__init__.py 的 __version__
#   * part1 包内写有 VERSION 文件，merge-deploy 部署时校验
#   * 顶层无 ./ 前缀，tar xzf 直接落盘到正确相对路径
#   * 重打前把旧包备份为 <name>.bak（保留上一次可回退）
#
# 分片边界（重要，别顺手多打）:
#   part1 = 代码 + 小工具链（tools/ 4 个文件）                              [必选]
#   part4 = android.jar（只留 android-30，生产政采云 targetSdk）            [必选]
#   AppShark 已彻底移除; FlowDroid 由 deploy.sh 从 Maven Central 拉取(不打包兜底片)。
#   android.jar 官方源 Google 在政采云内网被墙 → 只能打包进 part4, 不能 sdkmanager 拉。
set -euo pipefail
cd "$(dirname "$0")"

# 版本号唯一来源：ampkit_static/__init__.py 的 __version__。
VERSION="$(python3 - <<'PY'
import re
src = open("ampkit_static/__init__.py", encoding="utf-8").read()
m = re.search(r'__version__\s*=\s*"([^"]+)"', src)
print(m.group(1) if m else "unknown")
PY
)"
[ -n "$VERSION" ] && [ "$VERSION" != "unknown" ] || {
  echo "!! 无法从 ampkit_static/__init__.py 读取 __version__" >&2; exit 1; }

DIST_DIR="dist"
mkdir -p "$DIST_DIR"

PART1="$DIST_DIR/aipk-${VERSION}-part1-code.tar.gz"
PART4="$DIST_DIR/aipk-${VERSION}-part4-platforms-30.tar.gz"

# part1 里的根级文件（部署/运行时数据，含修复所需的分类矩阵源文件）。
# 注意 VERSION 不在此列——它是 pack_part1 里由 __version__ 生成后写入包内的。
PART1_ROOT_FILES=(
  .dockerignore .env.example Dockerfile docker-compose.yml deploy.sh run.sh
  platform-nginx.conf requirements-web.txt scenario-pack.json 09_coverage_taxonomy.md
)

MODE="${1:-pack}"
case "$MODE" in
  --all)    MODE=all ;;
  --verify) MODE=verify ;;
  --help|-h)
    sed -n '2,24p' "$0" | sed 's/^# \{0,1\}//'
    exit 0 ;;
esac

say() { printf '%s\n' "$*"; }

_strip_noise() {
  local dir="$1"
  find "$dir" -name '__pycache__' -type d -prune -exec rm -rf {} + 2>/dev/null || true
  find "$dir" -name '*.pyc' -delete 2>/dev/null || true
  find "$dir" -name '.DS_Store' -delete 2>/dev/null || true
}

# ── part1：代码片 ──────────────────────────────────────────────────────────
pack_part1() {
  say "==> 打包 $PART1 (version=$VERSION)"
  local tmp; tmp=$(mktemp -d)

  # 代码目录（全量，去噪音后进包）
  cp -R ampkit_static "$tmp/"
  cp -R rules         "$tmp/"

  # 单文件——精确裁剪，避免把 scripts/、tests/、tools/、.tools/ 里的其他文件带进包
  mkdir -p "$tmp/scripts" "$tmp/tests" "$tmp/tools"
  cp scripts/render_html_report.py "$tmp/scripts/"
  cp tests/test_manifest.py        "$tmp/tests/"
  cp tools/CallGraphExporter.java       "$tmp/tools/"
  cp tools/CallGraphExporter.class      "$tmp/tools/"
  cp "tools/CallGraphExporter\$Edge.class" "$tmp/tools/"
  cp tools/soot-patches.jar             "$tmp/tools/"

  # 部署/运行时文件（含 09_coverage_taxonomy.md —— full_validation.py 的运行时数据依赖）
  cp "${PART1_ROOT_FILES[@]}" "$tmp/"

  # 版本号写入包内，供 merge-deploy.sh 校验。
  printf '%s\n' "$VERSION" > "$tmp/VERSION"

  _strip_noise "$tmp"

  [ -f "$PART1" ] && cp -p "$PART1" "$PART1.bak"
  tar czf "$PART1" -C "$tmp" \
    "${PART1_ROOT_FILES[@]}" \
    VERSION \
    ampkit_static rules scripts tests tools
  rm -rf "$tmp"
  say "   -> $PART1 ($(wc -c < "$PART1") bytes)"
}

# ── part4：android.jar 平台片（几乎不变；换 targetSdk 时用 --all）────────
# 只打 android-30（生产政采云 targetSdk）。android-28 是自研 fixture 用的，
# 砍掉后扫 targetSdk=28 的 fixture 会降级用 android-30 stub(向后兼容, 未验证)。
# FlowDroid 由 deploy.sh 从 Maven Central 拉取, 不打包; AppShark 已彻底移除。
pack_engines() {
  say "==> 打包引擎分片 part4 (version=$VERSION)"

  local tmp; tmp=$(mktemp -d)

  # part4: android.jar（只留 android-30）
  mkdir -p "$tmp/.tools/appshark/config/tools/platforms/android-30"
  cp .tools/appshark/config/tools/platforms/android-30/android.jar \
     "$tmp/.tools/appshark/config/tools/platforms/android-30/android.jar"
  [ -f "$PART4" ] && cp -p "$PART4" "$PART4.bak"
  tar czf "$PART4" -C "$tmp" .tools
  say "   -> $PART4 ($(wc -c < "$PART4") bytes)"

  rm -rf "$tmp"
}

# ── 漂移检测：包内代码 vs 工作区 ───────────────────────────────────────────
verify() {
  say "==> 检测 $PART1 是否落后于工作区 (version=$VERSION)"
  [ -f "$PART1" ] || { say "   ✗ 未找到 $PART1，请先 bash pack.sh"; return 1; }
  local tmp; tmp=$(mktemp -d)
  tar xzf "$PART1" -C "$tmp"
  local dirty=0

  # 版本号一致
  local pkg_version; pkg_version="$(cat "$tmp/VERSION" 2>/dev/null || echo '')"
  if [ "$pkg_version" != "$VERSION" ]; then
    say "   [版本不一致] 包内=$pkg_version 当前=$VERSION"; dirty=1
  fi

  # 代码目录：包内每个文件都要与工作区一致（工作区删除的文件也会被标记）
  while IFS= read -r rel; do
    if [ ! -e "$rel" ]; then
      say "   [工作区已删除] $rel"; dirty=1; continue
    fi
    cmp -s "$tmp/$rel" "$rel" || { say "   [不一致] $rel"; dirty=1; }
  done < <(cd "$tmp" && find ampkit_static rules scripts tests -type f | sort)

  # 根级文件（VERSION 除外，它在工作区不落盘，仅包内存在）
  local f
  for f in "${PART1_ROOT_FILES[@]}"; do
    [ "$f" = "VERSION" ] && continue
    cmp -s "$tmp/$f" "$f" || { say "   [不一致] $f"; dirty=1; }
  done

  rm -rf "$tmp"
  if [ "$dirty" -eq 0 ]; then
    say "   ✅ 无漂移：$PART1 已是最新"
    return 0
  fi
  say "   ⚠️ 存在漂移，请运行: bash pack.sh"
  return 1
}

case "$MODE" in
  all)    pack_part1; pack_engines ;;
  verify) verify ;;
  *)      pack_part1 ;;
esac
