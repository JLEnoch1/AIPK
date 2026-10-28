#!/bin/bash
# AIPK Web — lingji 容器一键部署入口
# 用法: 把 dist/ 里的 aipk-<版本>-part*.tar.gz + 本脚本放到 /workspace 后执行: bash merge-deploy.sh
#   part1 = 代码 + 小工具链(必选)    part4 = android.jar android-30(必选)
#   FlowDroid 由 deploy.sh 从 Maven Central 拉取; AppShark 已彻底移除
# 可选项:
#   AMPKIT_WEB_TOKEN=你的口令 bash merge-deploy.sh   # 设置网页访问口令(推荐)
#   AMPKIT_DATA_DIR=/data                            # 扫描产物持久目录(默认 /data)
#   AMPKIT_MAX_APK_MIB=200                           # 应用层 APK 上传上限(默认 200 MiB)
set -euo pipefail
cd "$(dirname "$0")"
WORKDIR="$(pwd)"   # 脚本所在目录(代码解压位置);容器重建后 /workspace 可能被重置

DATA_DIR="${AMPKIT_DATA_DIR:-/data}"
WEB_TOKEN="${AMPKIT_WEB_TOKEN:-}"
MAX_APK_MIB="${AMPKIT_MAX_APK_MIB:-200}"
INGRESS_CONFIG="$WORKDIR/platform-nginx.conf"

# 分片命名 aipk-<VERSION>-partN-*（由 pack.sh 产出到 dist/）。
# M1 修复（2026-10-28 结构治理轮）：旧实现 `ls | head -1` 按字典序取**最旧**
# 版本（aipk-2.1.13-* 排在 aipk-2.1.14-* 前；2.1.9 类还会因逐字符比较乱序）
# ——/workspace 残留旧分片时静默部署旧代码，正是轴1「代码漂移→502」的温床。
# 改为按版本号数值排序取最高（awk 逐段零填充成定长键，POSIX sort 即可，
# 不依赖 GNU sort -V）；多候选时 stderr 告警提醒清理。
shard() {
  local n="$1" all count
  all="$(ls aipk-*-part"$n"-*.tar.gz 2>/dev/null | awk -F'-' '{
      split($2, p, "."); key = "";
      for (i = 1; i <= 3; i++) key = key sprintf("%06d", p[i] + 0) ".";
      print key "\t" $0
    }' | sort | cut -f2-)"
  if [ -z "$all" ]; then return 0; fi
  count="$(printf '%s\n' "$all" | wc -l | tr -d ' ')"
  if [ "$count" -gt 1 ]; then
    echo "    ⚠️ part$n 检测到 ${count} 个版本候选，取最高版本；请清理旧分片。全部候选: $(printf '%s\n' "$all" | tr '\n' ' ')" >&2
  fi
  printf '%s\n' "$all" | tail -1
}

echo "==> [0/6] 安装系统依赖 (JDK 17 + unzip) — 仅当缺失时"
if ! command -v java >/dev/null 2>&1; then
  echo "    java 缺失,尝试安装 java-17-openjdk-headless ..."
  if command -v dnf >/dev/null 2>&1; then
    dnf install -y java-17-openjdk-headless
  elif command -v yum >/dev/null 2>&1; then
    yum install -y java-17-openjdk-headless
  else
    echo "    !! 未找到 dnf/yum,请手动安装 JDK 17 后重跑"
    exit 1
  fi
fi
if ! command -v unzip >/dev/null 2>&1; then
  echo "    unzip 缺失,尝试安装 ..."
  dnf install -y unzip 2>/dev/null || yum install -y unzip 2>/dev/null || {
    echo "    !! 请手动安装 unzip 后重跑"; exit 1; }
fi

echo "==> [1/6] 检查分片包(part1/part4 必选)"
for i in 1 4; do
  f=$(shard "$i")
  if [ -z "$f" ]; then echo "!! 缺少必选分片 part$i"; exit 1; fi
  echo "    发现 $f"
done

echo "==> [2/6] 依次解压(相对路径会自动合并到正确位置)"
# 解包失败必须**指名道姓**地失败（M4：半截下载/损坏分片曾在 set -e 下无上下文
# 中止，排障只能靠猜是哪一片坏了）。
for i in 1 4; do
  f=$(shard "$i")
  if [ -z "$f" ]; then continue; fi
  echo "    解压 $f ..."
  tar xzf "$f" || { echo "!! 解压失败: $f（分片损坏或下载不完整——重新传输后重试）"; exit 1; }
done
# part5 = 合规轨工具片(aapt2/apksigner/apktool, DEC-034)。可选:缺失只影响
# ampkit baseline(相关面按三态降级 failed),主功能 ampkit scan 不受影响。
f5=$(shard 5)
if [ -n "$f5" ]; then
  echo "    解压 $f5 (合规轨工具片) ..."
  tar xzf "$f5" || { echo "!! 解压失败: $f5（分片损坏或下载不完整——重新传输后重试）"; exit 1; }
  chmod +x .tools/android-build-tools-*/aapt2 .tools/android-build-tools-*/apksigner .tools/apktool-*/apktool 2>/dev/null || \
    echo "    ⚠️ part5 工具 chmod 未命中预期布局(.tools/android-build-tools-*/ 或 .tools/apktool-*/)——请人工核对"
else
  echo "    ⚠️ 无 part5 分片 — ampkit baseline 的 aapt2/apksigner/apktool 面将降级(主功能不受影响)"
fi
if [ -f VERSION ]; then
  echo "    AIPK 版本: $(cat VERSION)"
fi

echo "==> [3/6] 部署 (pip 依赖 + semgrep + jadx + 工具链校验)"
AMPKIT_MAX_APK_MIB="$MAX_APK_MIB" bash deploy.sh

echo "==> [4/6] 准备持久目录 ($DATA_DIR)"
mkdir -p "$DATA_DIR"

echo "==> [5/6] 配置 Supervisor 自动启动 (断线/重启后自动拉起)"
# 把配置放到 /data 并软链,容器重建后仍可恢复
ENV_LINE="AMPKIT_DATA_DIR=\"$DATA_DIR\",AMPKIT_MAX_APK_MIB=\"$MAX_APK_MIB\""
if [ -n "$WEB_TOKEN" ]; then
  ENV_LINE="$ENV_LINE,AMPKIT_WEB_TOKEN=\"$WEB_TOKEN\""
fi
{
  echo "[program:aipk-web]"
  echo "command=bash $WORKDIR/start.sh"
  echo "directory=$WORKDIR"
  echo "autostart=true"
  echo "autorestart=true"
  echo "stdout_logfile=$DATA_DIR/aipk-web.log"
  echo "redirect_stderr=true"
  echo "environment=$ENV_LINE"
} > "$DATA_DIR/aipk-web.conf"
ln -sf "$DATA_DIR/aipk-web.conf" /etc/supervisor/conf.d/aipk-web.conf 2>/dev/null || \
  echo "    (无 /etc/supervisor,跳过软链 — 可手动 bash start.sh)"
supervisorctl reread 2>/dev/null || true
supervisorctl update 2>/dev/null || true
supervisorctl start aipk-web 2>/dev/null || \
  echo "    (supervisor 不可用,请手动 bash start.sh 启动)"

echo "==> [6/6] 完成"
if [ -n "$WEB_TOKEN" ]; then
  echo "    访问口令已设置。浏览器打开 https://<你的域名>.lingji.cai-inc.com"
  echo "    首次访问会提示「需要访问口令」,粘贴: $WEB_TOKEN"
else
  echo "    ⚠️ 未设置访问口令(AMPKIT_WEB_TOKEN 为空),任何能打开域名的人都能上传/扫描 APK。"
  echo "    建议重跑:  AMPKIT_WEB_TOKEN=你的口令 bash merge-deploy.sh"
fi
echo "    容器「连接方式」页请把 HTTP 端口设为 8000(服务监听 0.0.0.0:8000)。"
echo "    应用层 APK 上传上限: $MAX_APK_MIB MiB (AMPKIT_MAX_APK_MIB)。"
echo "    托管公网入口必须应用: $INGRESS_CONFIG"
sed 's/^/    /' "$INGRESS_CONFIG"
