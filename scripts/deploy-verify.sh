#!/bin/bash
# 部署后断言 — docs/runbook-lingji-deploy.md 步骤 6 的可执行化。
#
# 为什么存在：本次 2.1.0 事故的教训是「肉眼看起来成功了」不算成功 ——
# B1 验证对混合包零鉴别力已两次实证，而 merge-deploy.sh 在文件解开、
# 老进程未重启的情况下仍以退出码 0 结束（M2）。断言必须机器可判。
#
# 用法（在容器内，代码目录下）：
#   EXPECT_VERSION=2.1.9 EXPECT_PACK_REV=9 EXPECT_APKTOOL=3.0.2 bash deploy-verify.sh
#   bash deploy-verify.sh /workspace          # 显式指定工作目录
#
# 设计原则：**每条断言都同时打印原始证据与判定**。判定逻辑若有 bug，
# 证据仍在，可由人复核 —— 绝不只给一个 PASS 就完事。
#
# ✅ 2026-09-22 已在容器 f0bcb03e88e5 实跑验证（2.1.1 部署，6/6 PASS，
#    判定与证据人工复核一致）。

set -uo pipefail

WORKDIR="${1:-$(pwd)}"
EXPECT_VERSION="${EXPECT_VERSION:-2.1.12}"
EXPECT_PACK_REV="${EXPECT_PACK_REV:-9}"
EXPECT_APKTOOL="${EXPECT_APKTOOL:-3.0.2}"
WEB_URL="${WEB_URL:-http://127.0.0.1:8000}"

FAILS=0
verdict() {  # verdict <PASS|FAIL> <标签> <证据>
  if [ "$1" = PASS ]; then
    printf '  [PASS] %s\n         %s\n' "$2" "$3"
  else
    printf '  [FAIL] %s\n         %s\n' "$2" "$3"
    FAILS=$((FAILS + 1))
  fi
}

cd "$WORKDIR" || { echo "!! 进不去 $WORKDIR"; exit 2; }
echo "=== deploy-verify @ $(hostname) : $WORKDIR ==="
echo "    期望: VERSION=$EXPECT_VERSION  pack_rev=$EXPECT_PACK_REV  apktool=$EXPECT_APKTOOL"
echo

# ── A1 VERSION（代码轴：文件是否是目标版本）─────────────────────────
echo "-- A1 VERSION 文件 --"
V_FILE="$(cat VERSION 2>/dev/null || echo '')"
if [ "$V_FILE" = "$EXPECT_VERSION" ]; then
  verdict PASS "A1 VERSION" "VERSION=$V_FILE"
else
  verdict FAIL "A1 VERSION" "VERSION='${V_FILE:-<缺失>}' 期望 $EXPECT_VERSION"
fi

# ── A2 openapi 版本（进程轴：跑着的是不是新代码）────────────────────
# 关键：16c89389 之前 openapi 版本是硬编码字面量，脏包与干净包不可区分。
# 现在它从 __version__ 派生，才真正能证明「进程换了」而不只是「文件换了」。
# A1 PASS 而 A2 FAIL == M2 触发（文件新、进程旧）。
echo "-- A2 openapi 版本（进程鉴别器）--"
V_API="$(curl -sS --max-time 10 "$WEB_URL/openapi.json" 2>/dev/null \
  | python3 -c 'import sys,json;print(json.load(sys.stdin)["info"]["version"])' 2>/dev/null || echo '')"
if [ "$V_API" = "$EXPECT_VERSION" ]; then
  verdict PASS "A2 openapi" "info.version=$V_API"
else
  verdict FAIL "A2 openapi" "info.version='${V_API:-<取不到>}' 期望 $EXPECT_VERSION（服务未重启？端口不是 8000？）"
fi

# ── A3 baseline pack 口径（数据轴：rev6 与账本）────────────────────
echo "-- A3 baseline-pack 口径 --"
A3="$(python3 -c "
import json
d = json.load(open('baseline-pack.json'))
l = d['counts']['ground_truth_ledger']
r, v, o = d['pack_revision'], l['verdict_entries'], l['open_entries']
exp_r, exp_v, exp_o = $EXPECT_PACK_REV, 10, 2
ok = (r == exp_r and v == exp_v and o == exp_o)
print(('PASS' if ok else 'FAIL') + f'|pack_revision={r}(期望{exp_r}) verdict_entries={v}(期望{exp_v}) open_entries={o}(期望{exp_o})')
" 2>&1)"
verdict "${A3%%|*}" "A3 pack" "${A3#*|}"

# ── A4 apktool 实际解析版本（工具轴 0b / M3 的唯一权威判据）─────────
# 比 ls 更可信：ls 只说明目录存在，不说明被 find_apktool() 选中。
echo "-- A4 apktool 实际解析版本 --"
A4="$(python3 -c "
import json
from ampkit_static.baseline.find_tools import describe_toolchain
t = describe_toolchain()
a = t.get('apktool', {})
v, p = a.get('version', ''), a.get('path', '')
ok = '$EXPECT_APKTOOL' in v
print(('PASS' if ok else 'FAIL') + f'|resolved version={v!r} path={p}')
print('     全量: ' + json.dumps(t, ensure_ascii=False))
" 2>&1)"
verdict "$(printf '%s' "$A4" | head -1 | cut -d'|' -f1)" "A4 apktool 解析版本" \
        "$(printf '%s\n' "$A4" | sed '1s/^[^|]*|//')"

# ── A5 工具目录唯一性（M3 的触发条件）──────────────────────────────
echo "-- A5 .tools/apktool-* 目录唯一性 --"
N_AT="$(ls -d .tools/apktool-* 2>/dev/null | wc -l | tr -d ' ')"
AT_LIST="$(ls -d .tools/apktool-* 2>/dev/null | tr '\n' ' ')"
if [ "$N_AT" = "1" ]; then
  verdict PASS "A5 apktool 目录唯一" "$AT_LIST"
else
  verdict FAIL "A5 apktool 目录唯一" "共 ${N_AT} 个: ${AT_LIST:-<无>} —— 多于一个时 _deploy_tree() 字典序会取最低版本（M3），必须移走旧目录"
fi

# ── A6 进程启动时间晚于 VERSION 落盘时间（M2 的强判据）──────────────
# A2 依赖 HTTP 可达；A6 不依赖网络，直接在进程表上证明「重启过」。
echo "-- A6 进程新于代码 --"
PID="$(pgrep -f 'uvicorn.*ampkit' 2>/dev/null | head -1)"
if [ -z "${PID:-}" ]; then
  verdict FAIL "A6 进程新于代码" "找不到 uvicorn/ampkit 进程 —— 服务没在跑"
else
  M_VER="$(stat -c %Y VERSION 2>/dev/null || echo 0)"
  LSTART="$(ps -o lstart= -p "$PID" 2>/dev/null | sed 's/^ *//')"
  M_PROC="$(date -d "$LSTART" +%s 2>/dev/null || echo 0)"
  if [ "$M_PROC" -gt "$M_VER" ] 2>/dev/null; then
    verdict PASS "A6 进程新于代码" "pid=$PID 启动 '$LSTART' 晚于 VERSION mtime($M_VER)"
  else
    verdict FAIL "A6 进程新于代码" "pid=$PID 启动 '$LSTART'(epoch=$M_PROC) 不晚于 VERSION mtime=$M_VER —— 老进程仍在服务旧代码（M2）"
  fi
fi

echo
echo "=== 结果: $((6 - FAILS))/6 PASS, $FAILS FAIL ==="
if [ "$FAILS" -gt 0 ]; then
  echo "!! 有断言未过 —— 不要认为部署成功。逐条对照 runbook 步骤 2/4/5 的 M1/M3/M2 对策。"
  exit 1
fi
echo "OK: 部署一致性断言全过。"
echo "→ 下一步（runbook 步骤 7，必做）：真样本对账。断言全绿只证部署一致，不证产出正确。"
echo "   gpcclient 4.80.1 期望 covered 19｜未检测 10｜proxy 1｜NA 1｜floor 6  ← rev6+ 口径（rev7 数据卫生不改计数）"
echo "   （rev4/rev5 的旧祝圣值是 covered 20｜未检测 9，拿旧数判会把正确部署误判为失败）"
echo "   （唯一对 M3 有鉴别力的样本；11 个夹具全 assets_dex=0，测不出来）"
exit 0
