#!/bin/bash
# AIPK Web 部署脚本 — 在 Anolis OS 容器内运行(已装 JDK 17 + python3.11)
# 用法: bash deploy.sh   (在解压后的 workspace 目录下)
set -euo pipefail

WORKDIR="$(cd "$(dirname "$0")" && pwd)"
INGRESS_CONFIG="$WORKDIR/platform-nginx.conf"
echo "==> 部署目录: $WORKDIR"

echo "==> [1/7] 安装 Python 依赖 (fastapi/uvicorn/multipart)"
python3 -m pip install --no-cache-dir -r requirements-web.txt

# ⚠️ 版本钉死，与另外三处互指认：ci.yml:53 / scripts/bootstrap_static_m0.sh:17 /
#    scripts/verify_sbom.py:83（+ golden fixture 的 producer.version）。
#    守护 = tests/test_toolchain_pin_sync.py（结构断言，不写死版本号）。
#    为什么不能裸装：semgrep 是**扫描器本身**，换版即改检测语义；E2E-09 golden 按
#    1.171.0 bless（ci.yml:35「漂移 = C4 破坏，须在此同步或重 bless」），裸装会让容器
#    跑在与 golden 不同的版本上。同类事故已发生两次：apktool 2.9.3 令 12/37 项失去
#    负面结论能力（轴2）、starlette 1.8 令 pr-gate 红 3 周（详见 requirements-web.txt）。
#    改版本必须同时改那四处并重 bless golden。
echo "==> [2/7] 安装 Semgrep 1.171.0 (Linux 版,替换 macOS venv)"
python3 -m pip install --no-cache-dir semgrep==1.171.0
SEMGREP_PATH="$(command -v semgrep || echo '')"
if [ -z "$SEMGREP_PATH" ]; then
  # pip 用户级安装可能不在 PATH;再找一下
  SEMGREP_PATH="$(python3 -c 'import shutil;print(shutil.which("semgrep") or "")')"
fi
echo "    semgrep -> ${SEMGREP_PATH:-NOT-FOUND}"

echo "==> [3/7] 下载 JADX 1.5.5 (Linux) — 若环境可访问 github 或已有 JADX_BIN 则跳过"
# ⚠️ 版本钉死，与 ci.yml:44-58 / golden fixture（run.json stages[jadx]
#    producer.version）互指认；守护 = tests/test_toolchain_pin_sync.py §6。
#    此前这里是 1.5.0 而 CI/golden 是 1.5.5 —— apktool 2.9.3 同款的轴2 漂移：
#    jadx 是反编译器，换版即改 semgrep 锚点看到的内容。改版本必须三处同步
#    并重 bless golden（C4 纪律）。
if [ -n "${JADX_BIN:-}" ]; then
  echo "    已提供 JADX_BIN=$JADX_BIN,跳过下载"
else
  JADX_URL="https://github.com/skylot/jadx/releases/download/v1.5.5/jadx-1.5.5.zip"
  echo "    尝试下载 $JADX_URL ..."
  # 解包布局对齐 ci.yml（release zip 是平铺 bin/lib，须解进带版本号的目录；
  # chmod +x = CI 首跑实证 exit 126 的教训）。此前 `unzip -d .tools/` + 期望
  # .tools/jadx-1.5.0/bin/jadx 的组合导出的是**死指针** JADX_BIN，实际靠
  # find_jadx() 的 .tools/bin/jadx 平铺兜底偶然命中——现在按设计命中
  # .tools/jadx-*/bin/jadx glob（DEC-032 链第二级）。
  if command -v curl >/dev/null 2>&1; then
    curl -L -o /tmp/jadx.zip "$JADX_URL" \
      && unzip -oq /tmp/jadx.zip -d "$WORKDIR/.tools/jadx-1.5.5" \
      && chmod +x "$WORKDIR/.tools/jadx-1.5.5/bin/jadx" \
      && export JADX_BIN="$WORKDIR/.tools/jadx-1.5.5/bin/jadx" \
      && echo "    JADX_BIN=$JADX_BIN"
  else
    echo "    !! 无 curl,跳过 JADX 下载。请手动放置并设置 JADX_BIN"
  fi
fi

echo "==> [4/7] 准备 aapt2 (Linux) — 无 Android SDK 时用 androguard 兜底"
if [ -n "${AAPT2:-}" ]; then
  echo "    已提供 AAPT2=$AAPT2"
elif [ -n "${ANDROID_SDK_ROOT:-}" ]; then
  echo "    使用 ANDROID_SDK_ROOT=$ANDROID_SDK_ROOT 下的 aapt2"
else
  echo "    未提供 AAPT2。manifest 阶段自动降级到 androguard(已在 requirements-web.txt 安装)。"
fi

echo "==> [5/7] 获取 FlowDroid jar — 从 Maven Central 拉取"
FLOWDROID_JAR="$WORKDIR/.tools/flowdroid/soot-infoflow-cmd-jar-with-dependencies.jar"
# 版本与 flowdroid_adapter 的 JDK 17 要求一致
FLOWDROID_VERSION="2.15.1"
FLOWDROID_URL="https://repo1.maven.org/maven2/de/fraunhofer/sit/sse/flowdroid/soot-infoflow-cmd/${FLOWDROID_VERSION}/soot-infoflow-cmd-${FLOWDROID_VERSION}-jar-with-dependencies.jar"
if [ -s "$FLOWDROID_JAR" ]; then
  echo "    已存在 $FLOWDROID_JAR,跳过"
else
  if command -v curl >/dev/null 2>&1; then
    echo "    尝试从 Maven Central 下载 soot-infoflow-cmd ${FLOWDROID_VERSION} ..."
    mkdir -p "$(dirname "$FLOWDROID_JAR")"
    if curl -fsSL --max-time 300 -o "$FLOWDROID_JAR" "$FLOWDROID_URL"; then
      echo "    ok     FlowDroid -> $FLOWDROID_JAR"
    else
      echo "    !! Maven 下载失败(网络不可达), FlowDroid 将不可用"
    fi
  else
    echo "    !! 无 curl, FlowDroid 将不可用"
  fi
fi

echo "==> [6/7] 校验 android.jar — part4 已解压 android-30（Google 被墙, 无法 sdkmanager 拉）"
# android.jar 是 Soot 的 framework 类库，默认 CHA 路径与 IFDS 路径都需要。
# 官方源 Google 在政采云内网被墙，改为打包进 part4 后由 merge-deploy.sh 解压，
# 落盘到代码期望的 .tools/appshark/config/tools/platforms/android-30/android.jar。
# 本步只做存在性校验，不再尝试在线拉取。
SDK_ROOT="$WORKDIR/.tools/appshark/config/tools"
if [ -s "$SDK_ROOT/platforms/android-30/android.jar" ]; then
  echo "    ok     android-30/android.jar"
else
  echo "    MISS   android-30/android.jar — Soot 不可用(请确认 part4 已解压)"
fi

echo "==> [7/7] 校验工具链"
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
  ".tools/appshark/config/tools/platforms/android-30/android.jar" \
  "tools/soot-patches.jar" \
  "tools/CallGraphExporter.java" ; do
  if [ -e "$WORKDIR/$f" ]; then echo "    ok     $f"; else echo "    MISS   $f"; fi
done

echo "==> [7/7] 校验合规轨工具片 (part5, DEC-034) — 缺失仅降级 ampkit baseline"
for pat in ".tools/android-build-tools-*/aapt2" ".tools/android-build-tools-*/apksigner" ".tools/apktool-*/apktool"; do
  found=$(ls $WORKDIR/$pat 2>/dev/null | head -1)
  if [ -n "$found" ]; then
    chmod +x "$found" 2>/dev/null || true
    echo "    ok     ${found#$WORKDIR/}"
  else
    echo "    MISS   $pat — baseline 对应面将 failed(三态降级,不静默)"
  fi
done

cat > "$WORKDIR/start.sh" <<'EOF'
#!/bin/bash
# 启动 AIPK Web 服务(前台)
set -euo pipefail
WORKDIR="$(cd "$(dirname "$0")" && pwd)"
INGRESS_CONFIG="$WORKDIR/platform-nginx.conf"
cd "$WORKDIR"
export JADX_BIN="${JADX_BIN:-}"
export SEMGREP_BIN="${SEMGREP_BIN:-}"
export AAPT2="${AAPT2:-}"
export ANDROID_SDK_ROOT="${ANDROID_SDK_ROOT:-}"
export AMPKIT_WEB_TOKEN="${AMPKIT_WEB_TOKEN:-}"
export AMPKIT_MAX_APK_MIB="${AMPKIT_MAX_APK_MIB:-200}"
echo "==> AIPK Web 应用层 APK 上传上限: ${AMPKIT_MAX_APK_MIB} MiB"
echo "==> 托管公网入口必须应用: $INGRESS_CONFIG"
sed 's/^/    /' "$INGRESS_CONFIG"
exec bash "$WORKDIR/run.sh" --serve
EOF
chmod +x "$WORKDIR/start.sh"

echo ""
echo "==> 完成。启动方式:"
echo "    AMPKIT_MAX_APK_MIB=${AMPKIT_MAX_APK_MIB:-200} AMPKIT_WEB_TOKEN=你的口令 bash start.sh"
echo "    然后浏览器访问 http://<容器IP>:8000"
echo "    托管公网入口必须应用: $INGRESS_CONFIG"
sed 's/^/    /' "$INGRESS_CONFIG"
