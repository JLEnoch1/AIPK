#!/bin/bash
# AIPK Web 部署脚本 — 在 Anolis OS 容器内运行(已装 JDK 17 + python3.11)
# 用法: bash deploy.sh   (在解压后的 workspace 目录下)
set -euo pipefail

WORKDIR="$(cd "$(dirname "$0")" && pwd)"
echo "==> 部署目录: $WORKDIR"

echo "==> [1/5] 安装 Python 依赖 (fastapi/uvicorn/multipart)"
python3 -m pip install --no-cache-dir -r requirements-web.txt

echo "==> [2/5] 安装 Semgrep (Linux 版,替换 macOS venv)"
python3 -m pip install --no-cache-dir semgrep
SEMGREP_PATH="$(command -v semgrep || echo '')"
if [ -z "$SEMGREP_PATH" ]; then
  # pip 用户级安装可能不在 PATH;再找一下
  SEMGREP_PATH="$(python3 -c 'import shutil;print(shutil.which("semgrep") or "")')"
fi
echo "    semgrep -> ${SEMGREP_PATH:-NOT-FOUND}"

echo "==> [3/5] 下载 JADX (Linux) — 若环境可访问 github 或已有 JADX_BIN 则跳过"
if [ -n "${JADX_BIN:-}" ]; then
  echo "    已提供 JADX_BIN=$JADX_BIN,跳过下载"
else
  JADX_URL="https://github.com/skylot/jadx/releases/download/v1.5.0/jadx-1.5.0.zip"
  echo "    尝试下载 $JADX_URL ..."
  if command -v curl >/dev/null 2>&1; then
    curl -L -o /tmp/jadx.zip "$JADX_URL" \
      && unzip -oq /tmp/jadx.zip -d "$WORKDIR/.tools/" \
      && export JADX_BIN="$WORKDIR/.tools/jadx-1.5.0/bin/jadx" \
      && echo "    JADX_BIN=$JADX_BIN"
  else
    echo "    !! 无 curl,跳过 JADX 下载。请手动放置并设置 JADX_BIN"
  fi
fi

echo "==> [4/5] 准备 aapt2 (Linux) — 无 Android SDK 时用 androguard 兜底"
if [ -n "${AAPT2:-}" ]; then
  echo "    已提供 AAPT2=$AAPT2"
elif [ -n "${ANDROID_SDK_ROOT:-}" ]; then
  echo "    使用 ANDROID_SDK_ROOT=$ANDROID_SDK_ROOT 下的 aapt2"
else
  echo "    未提供 AAPT2。manifest 阶段自动降级到 androguard(已在 requirements-web.txt 安装)。"
fi

echo "==> [5/5] 校验工具链"
JAVA="$(command -v java || echo '')"
echo "    java   : ${JAVA:-MISSING} $("$JAVA" -version 2>&1 | head -1 || true)"

# 保险:确保 .class 的 mtime 新于 .java,让 cha_exporter 跳过 javac 编译
# (headless JRE 无 javac;上传/解压可能重置 mtime)
if [ -f "$WORKDIR/tools/CallGraphExporter.java" ]; then
  touch "$WORKDIR/tools/CallGraphExporter.class" "$WORKDIR/tools/CallGraphExporter\$Edge.class" 2>/dev/null || true
  echo "    ok     CallGraphExporter.class 已 touch(跳过 javac 编译)"
fi

for f in \
  ".tools/flowdroid/soot-infoflow-cmd-jar-with-dependencies.jar" \
  ".tools/appshark/build/libs/AppShark-0.1.2-all.jar" \
  ".tools/appshark-patch/appshark-exit-trap.jar" \
  "tools/soot-patches.jar" \
  "tools/CallGraphExporter.java" ; do
  if [ -e "$WORKDIR/$f" ]; then echo "    ok     $f"; else echo "    MISS   $f"; fi
done

cat > "$WORKDIR/start.sh" <<'EOF'
#!/bin/bash
# 启动 AIPK Web 服务(前台)
set -euo pipefail
WORKDIR="$(cd "$(dirname "$0")" && pwd)"
cd "$WORKDIR"
export JADX_BIN="${JADX_BIN:-}"
export SEMGREP_BIN="${SEMGREP_BIN:-}"
export AAPT2="${AAPT2:-}"
export ANDROID_SDK_ROOT="${ANDROID_SDK_ROOT:-}"
export AMPKIT_WEB_TOKEN="${AMPKIT_WEB_TOKEN:-}"
exec python3 -m uvicorn ampkit_static.webapp:app --host 0.0.0.0 --port 8000
EOF
chmod +x "$WORKDIR/start.sh"

echo ""
echo "==> 完成。启动方式:"
echo "    AMPKIT_WEB_TOKEN=你的口令 bash start.sh"
echo "    然后浏览器访问 http://<容器IP>:8000"
