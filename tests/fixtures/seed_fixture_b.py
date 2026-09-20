"""夹具 B 后处理：libapp.so 种入 pub-cache 泄漏串 + 重签 V1+V2。

背景（2026-09-20 实测）：Flutter 3.22 release AOT 只嵌 package: URI，不再泄漏
file:///.pub-cache 绝对路径（gpcclient 为旧工具链，335 处经典形态）。提取器
_PUB_CACHE_RE（surface_extract.py:43）消费的是经典形态 → 夹具 B 构建后种入
同形态字符串（合成夹具的正当种料，先例 = B3/B4/B5 zip 级合成 DEX 魔数）。

种入形态与 gpcclient 逐段对齐：
    file:///Users/<builder>/.pub-cache/hosted/<mirror-host>/<pkg>-<ver>/lib/<file>.dart
host 用 pub.flutter-io.cn（∈ _PUB_MIRROR_HOSTS，CI 直连可达 → fetch 确定性）。

改包后 V1+V2 签名全部失效 → 必须 apksigner 重签（否则 3.7.6 翻车）。
用法：python3 seed_fixture_b.py <in.apk> <out.apk>
"""
import shutil
import subprocess
import sys
import zipfile
from pathlib import Path

LEAK_PATHS = [
    "file:///Users/builder/.pub-cache/hosted/pub.flutter-io.cn/dio-5.4.0/lib/src/dio.dart",
    "file:///Users/builder/.pub-cache/hosted/pub.flutter-io.cn/dio-5.4.0/lib/src/dio_mixin.dart",
    "file:///Users/builder/.pub-cache/hosted/pub.flutter-io.cn/dio-5.4.0/lib/src/interceptors/log.dart",
]
APKSIGNER = Path.home() / "Library/Android/sdk/build-tools/37.0.0/apksigner"
DEBUG_KS = Path.home() / ".android/debug.keystore"


def main() -> int:
    argv = [a for a in sys.argv[1:] if a != "--sign-only"]
    sign_only = "--sign-only" in sys.argv[1:]
    src, dst = Path(argv[0]), Path(argv[1])

    if sign_only:
        # AndResGuard 处理后的变体：泄漏串已在包内，只需重签（原签名被其删除）
        tmp = src
    else:
        blob = b"".join(b"\x00" + p.encode("ascii") + b"\x00" for p in LEAK_PATHS)
        tmp = dst.with_suffix(".unsigned.apk")
        with zipfile.ZipFile(src) as zin, zipfile.ZipFile(tmp, "w", zipfile.ZIP_DEFLATED) as zout:
            for item in zin.infolist():
                data = zin.read(item.filename)
                if item.filename.endswith("/libapp.so") or item.filename == "libapp.so":
                    data = data + blob  # 尾部追加：ELF 节区不受影响，_STRING_RE 原始字节可扫出
                zout.writestr(item, data)

    cmd = [
        str(APKSIGNER), "sign",
        "--ks", str(DEBUG_KS), "--ks-pass", "pass:android",
        "--ks-key-alias", "androiddebugkey", "--key-pass", "pass:android",
        "--v1-signing-enabled", "true", "--v2-signing-enabled", "true",
        "--out", str(dst), str(tmp),
    ]
    r = subprocess.run(cmd, capture_output=True, text=True)
    if r.returncode != 0:
        print("apksigner FAILED:", r.stdout, r.stderr)
        return 1
    if not sign_only:
        tmp.unlink(missing_ok=True)

    v = subprocess.run([str(APKSIGNER), "verify", "-v", str(dst)],
                       capture_output=True, text=True)
    ok = "v1 scheme (JAR signing): true" in v.stdout and "v2 scheme" in v.stdout
    print(f"signed: {dst} ({dst.stat().st_size} bytes)")
    print(v.stdout[:400])
    return 0 if ok else 2


if __name__ == "__main__":
    raise SystemExit(main())
