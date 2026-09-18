#!/usr/bin/env bash
# 夹具 B：合成 APK 构建脚本（测试计划 §2 夹具治理：构建可重现，脚本入库）。
#
# 变体清单（需求 §10.2 B1~B5）：
#   B1 正常 Flutter AOT（未混淆）      —— 需 Flutter SDK（见下）
#   B2 Dart 混淆开启（G1 退化触发）    —— 需 Flutter SDK --obfuscate
#   B3 非 Flutter 纯 Java APK         —— 本脚本 zip 级合成（无需 SDK）
#   B4 加壳 APK（非法 DEX 魔数+壳 .so）—— 本脚本 zip 级合成（dex_pack 双源判定）
#   B5 私钥材料 + 仅公钥证书各一        —— 本脚本 zip 级合成（§6.1 两类区分）
#
# ⚠️ AndResGuard 步骤（E10 方案 a，**不得删**）：B1/B2 构建必须过 AndResGuard
# 资源名混淆（networkSecurityConfig → 随机名 res/NN.xml），否则 CI 常绿路径对
# W5_nsc_resolved 零覆盖，R2 回归只剩 A+APK 路径。
#
# 用法：
#   tests/fixtures/build_synthetic_apk.sh            # 合成 B3/B4/B5（任何机器）
#   FLUTTER_PROJECT=<dart工程> tests/fixtures/build_synthetic_apk.sh --flutter
#                                                    # B1/B2（需 Flutter SDK + AndResGuard.jar）
set -euo pipefail
OUT="$(cd "$(dirname "$0")" && pwd)/synthetic"
mkdir -p "$OUT"

python3 - "$OUT" <<'PYEOF'
import json, sys, zipfile
from pathlib import Path

out = Path(sys.argv[1])

DEX_OK = b"dex\n035\x00" + b"\x00" * 120
DEX_BAD = b"\xcf\x77\x4c\xc7" + b"\x00" * 124          # findings R3 实证魔数形态
MANIFEST = b'<manifest xmlns:android="http://schemas.android.com/apk/res/android" package="dev.ampkit.baseline.fixture"/>'
PRIVKEY_PEM = b"-----BEGIN PRIVATE KEY-----\nMIIEvQIBADANfake\n-----END PRIVATE KEY-----\n"
CERT_PEM = b"-----BEGIN CERTIFICATE-----\nMIIBfakeCA\n-----END CERTIFICATE-----\n"

def build(name: str, entries: dict):
    path = out / name
    with zipfile.ZipFile(path, "w", zipfile.ZIP_DEFLATED) as z:
        for arcname, blob in entries.items():
            z.writestr(arcname, blob)
    print(f"built {path}")

# B3：非 Flutter 纯 Java（dart/pub 面 → not_applicable；3.7.5 G3 翻转 covered）
build("B3-java-only.apk", {
    "AndroidManifest.xml": MANIFEST,
    "classes.dex": DEX_OK,
    "assets/config.json": json.dumps({"apiEndpoint": "https://api.example.com"}).encode(),
})

# B4：加壳形态（非法 DEX 魔数 + 壳 .so 名，dex_pack 双源判定 → 3.1.3 安全(hit_is_safe)，
#     G2 退化：DEX 面记录全部未检测；apk_zip 面正面命中不受阻 → E2E-13）
build("B4-packed.apk", {
    "AndroidManifest.xml": MANIFEST,
    "classes.dex": DEX_BAD,
    "lib/arm64-v8a/libDexHelper.so": b"\x7fELF" + b"\x00" * 200,
    "assets/client.p12": b"\x30\x82\x00\x04fake-pkcs12",   # 私钥材料：G2 下仍须报风险
    "assets/normal.cer": CERT_PEM,
})

# B5：私钥材料 + 仅公钥证书（§6.1 两类区分：private_key=风险命中，certificate=safe artifact）
build("B5-key-material.apk", {
    "AndroidManifest.xml": MANIFEST,
    "classes.dex": DEX_OK,
    "assets/keys/leaked.pem": PRIVKEY_PEM,     # 含 PRIVATE KEY 段 → private_key
    "assets/certs/pinning.cer": CERT_PEM,      # 公钥证书 → 只记 artifact 不触发风险
})
PYEOF

if [ "${1:-}" = "--flutter" ]; then
  if [ -z "${FLUTTER_PROJECT:-}" ]; then
    echo "--flutter 需要 FLUTTER_PROJECT=<dart 工程路径>"; exit 2
  fi
  echo "== B1: flutter build apk --release（未混淆）=="
  (cd "$FLUTTER_PROJECT" && flutter build apk --release)
  cp "$FLUTTER_PROJECT/build/app/outputs/flutter-apk/app-release.apk" "$OUT/B1-flutter-clean.apk"
  echo "== B2: flutter build apk --release --obfuscate --split-debug-info（G1 触发）=="
  (cd "$FLUTTER_PROJECT" && flutter build apk --release --obfuscate --split-debug-info=/tmp/b2-symbols)
  cp "$FLUTTER_PROJECT/build/app/outputs/flutter-apk/app-release.apk" "$OUT/B2-flutter-obfuscated.apk"
  echo "== AndResGuard（E10 方案 a，不得删）：对 B1/B2 做资源名混淆 =="
  if [ -n "${ANDRESGUARD_JAR:-}" ]; then
    for f in B1-flutter-clean B2-flutter-obfuscated; do
      java -jar "$ANDRESGUARD_JAR" "$OUT/$f.apk" -config "$(dirname "$0")/andresguard-config.xml" -out "$OUT/$f-guarded"
      mv "$OUT/$f-guarded/$f.apk" "$OUT/$f.apk"
    done
  else
    echo "⚠️ ANDRESGUARD_JAR 未设置：B1/B2 未过资源名混淆 —— W5/R2 在本路径零覆盖，"
    echo "   该夹具只能用于 G1/非混淆路径测试；发布前须按 checklist 用 guarded 版本重建"
  fi
fi

echo "done → $OUT"
