#!/usr/bin/env bash
# 大 blob 体积门（单一事实源 —— pr_gate.sh 与 ci.yml 共同调用本脚本）。
#
# 契约：**被跟踪文件不得 > 10 MiB**。依赖实体是「商品」，仓库只提交「账单」
# （requirements / pack.sh --fetch-tools / deploy.sh 在线拉取 / part4+part5 携带）。
#
# 为什么必须有这道门（2026-10-28「只提交账单不提交商品」审计轮）：
#   .git 现 1.4GB = 全仓 78%，其中 ~960MB 是历史混入的 >10MB 死 blob：292MB stderr
#   日志、~500MB AppShark、19 个 android.jar ~350MB、3×26MB semgrep 结果。
#   ed5c73c1「chore: stop tracking generated artifacts」只是**停止跟踪**，blob 仍
#   永久留在历史里 —— 入库一次即永久膨胀，事后只能 filter-repo 重写（代价：全部
#   commit hash 变更）。所以防线必须前移到「拒入」，而不是事后清。
#
# 阈值 10 MiB 零误伤：当前最大被跟踪文件 = tests/fixtures/synthetic/B1-flutter-clean.apk
#   6,539,046 B = 6.24 MiB（docs/porting-manifest.md §1 实测；
#   tests/test_gate_blob_size.py 每次复测并钉住这个事实）。
#
# ⚠️ 白名单刻意留空。B1 apk 是唯一的大二进制夹具，但它**在阈值之下**、不需要豁免；
#   把它列进白名单等于允许它将来无上限膨胀而门不响（与本项目「钉死 + 互指认」的
#   一贯做法相反）。夹具若真要变大，应走「外置 + 账单」路线（part4/part5 或下载
#   脚本 + sha256 pin），而不是放宽门。
#
# 扫描口径 = **索引里的被跟踪文件在工作区的实际字节数**（`git ls-files`，不是
#   `git ls-tree HEAD`）——这样 `git add` 了但还没 commit 的大文件也会被当场拦下，
#   防线在「入库前」而不是「入库后」。未跟踪文件不在索引里，天然不扫。
#
# 用法：bash scripts/gate_blob_size.sh
#   BLOB_SIZE_LIMIT_BYTES 可覆盖阈值（守护测试用它做反向注入：调到 1 字节必须变红，
#   以此证明本门非空转 —— 见 tests/test_gate_blob_size.py）。
set -euo pipefail
cd "$(dirname "$0")/.."

LIMIT_BYTES="${BLOB_SIZE_LIMIT_BYTES:-10485760}"   # 10 MiB = 10 * 1024 * 1024

# 白名单（相对仓库根的精确路径）。当前刻意留空，理由见头注。
ALLOWLIST=(
)

_is_allowed() {
  local p="$1" a
  # ${ALLOWLIST[@]+...} 形态：空数组在 bash 3.2（macOS 自带）+ set -u 下直接展开会报错
  for a in ${ALLOWLIST[@]+"${ALLOWLIST[@]}"}; do
    [ "$p" = "$a" ] && return 0
  done
  return 1
}

oversized=""
count=0
largest=0
largest_path="(none)"
skipped=0
n_over=0
MAX_LISTED=20          # 违规文件最多列前 20 个，其余只报数（防刷屏）

while IFS= read -r -d '' f; do
  if [ ! -f "$f" ]; then
    # 索引里有、工作区没有（他人未提交的删除，或本会话删过但没 git rm）——不计入
    skipped=$((skipped + 1))
    continue
  fi
  # 用 wc -c 而非 stat 取字节数：BSD/macOS 是 stat -f %z，GNU/Linux 是 stat -c %s，
  # wc -c 两边一致（本脚本要在 macOS dev 与 ubuntu CI 上都能跑）。
  sz=$(wc -c < "$f" | tr -d '[:space:]')
  count=$((count + 1))
  if [ "$sz" -gt "$largest" ]; then largest="$sz"; largest_path="$f"; fi
  if [ "$sz" -gt "$LIMIT_BYTES" ] && ! _is_allowed "$f"; then
    n_over=$((n_over + 1))
    if [ "$n_over" -le "$MAX_LISTED" ]; then
      oversized="${oversized}  ${sz} B  ${f}
"
    fi
  fi
done < <(git ls-files -z)

echo "被跟踪文件 ${count} 个（索引有而工作区缺 ${skipped} 个，已跳过）"
echo "阈值 ${LIMIT_BYTES} B；当前最大 = ${largest_path}（${largest} B）"

if [ "$n_over" -gt 0 ]; then
  shown=""
  if [ "$n_over" -gt "$MAX_LISTED" ]; then shown="（仅列前 ${MAX_LISTED} 个）"; fi
  echo "❌ 超阈值的「商品」不得入库：共 ${n_over} 个 ${shown}"
  printf '%s' "$oversized"
  echo ""
  echo "   处置（按类型选一）："
  echo "     ① 依赖/构建产物 → git rm --cached + 写进 .gitignore，改为「账单 + 一条命令下载」"
  echo "        （pip -r requirements*.txt / bash pack.sh --fetch-tools / bash deploy.sh）"
  echo "     ② 工具链二进制 → 外置 .tools/ 或打进 part4/part5（内网不可达件），不入库"
  echo "     ③ 测试夹具 → 外置 + 下载脚本 + sha256 pin（参照 .gitignore:50-55 对 B1 apk 的"
  echo "        白名单例外 + test_fixture_b 的字节守护写法）"
  echo "   ⚠️ git rm --cached 只停止跟踪，blob 仍永久留在历史里；清历史需 filter-repo"
  echo "      （方案见 work/git-history-rewrite-plan.md，会让全部 commit hash 变更）。"
  exit 1
fi

echo "ok: 无超阈值被跟踪文件（依赖实体不入库，只提交账单）"
