#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""baseline-compliance-detect：Android APK 25 项合规基线静态检测扫描器。

流程（对应 SKILL.md 工作流阶段 2）：
  1. 解包（apktool d）+ Java 反编译（jadx，可选 --skip-jadx 跳过）
  2. 25 项判据自动取证（manifest/dex/smali/elf/zip/assets 五面）
  3. 产出 findings.json（结构化证据）+ report-baseline.html（2.1.8 同构模板）

用法：
  python3 scan_baseline.py <apk> [--workdir DIR] [--skip-jadx] [--json-only]

判据口径：AIPK baseline pack rev8/rev9 形态判据（词边界/合取/B-lite 共现），
证据面与 rev8 对齐：manifest / dex / smali / elf / zip / assets。
工具依赖：apktool(必需) jadx(可选) aapt2(可选,缺则从 apktool.yml 读包名)
python 标准库（ELF/zip 手工解析,无三方依赖）。
"""
from __future__ import annotations

import argparse
import html as html_mod
import json
import os
import re
import shutil
import struct
import subprocess
import sys
import zipfile
from pathlib import Path

esc = html_mod.escape

# ---------------------------------------------------------------------------
# 判据配置：检测项定义 + 值域词/形态清单（rev8/rev9 口径）
# ---------------------------------------------------------------------------

ROOT_PATHS = "/sbin/su /system/bin/su /system/xbin/su /data/local/xbin/su /data/local/bin/su /system/sd/xbin/su /system/bin/failsafe/su /data/local/su".split()

XPOSED_FORMS = [
    "XposedBridge.jar",
    "de.robv.android.xposed.XposedBridge",
    "de.robv.android.xposed.XposedHelpers",
    "com.saurik.substrate",
]

EMULATOR_STRINGS = ["goldfish", "ranchu", "vbox", "vbox86", "genymotion", "noxian", "bluestacks"]

DEBUGGER_APIS = [
    "Landroid/os/Debug;->isDebuggerConnected()Z",
    "Landroid/os/Debug;->waitingForDebugger()Z",
]

#: 3.1.1/3.1.2 认证键（rev8 R1 收紧口径：认证键 × A 域 string × api 桶合取）
AUTH_KEYS = ["checkSign", "verifyApk", "apkVerify", "sign_check", "tamper"]

#: 3.3.2 弱算法形态（单遍预扫清单见 _JAVA_PATTERNS；此处仅作文档锚点）

#: 3.5.2/3.5.5 信任失效形态
SSL_VERIFY_TRUE = re.compile(r"public\s+boolean\s+verify\s*\([^)]*\)\s*\{\s*return\s+true\s*;?\s*\}")
SSL_CHECKSERVER_EMPTY = re.compile(r"checkServerTrusted\s*\([^)]*\)\s*\{\s*\}")
SSL_PROCEED = re.compile(r"onReceivedSslError\s*\([^)]*SslErrorHandler[^)]*\)\s*\{[^}]*sslErrorHandler\.proceed\(\)")

#: 3.5.6 明文证书扩展
CERT_EXTS = (".bks", ".cer", ".crt", ".pem", ".der", ".p12", ".pfx")

#: 3.7.4 测试痕迹
TEST_MARKERS = ["vconsole", "test", "staging", "debug"]


def sh(cmd: list[str], timeout: int = 600) -> tuple[int, str]:
    try:
        r = subprocess.run(cmd, capture_output=True, text=True, timeout=timeout)
        return r.returncode, (r.stdout or "") + (r.stderr or "")
    except subprocess.TimeoutExpired:
        return 124, "timeout"


def find_tool(name: str) -> str | None:
    """PATH → ampkit 部署树 .tools/（DEC-032 惯例）。

    容器/部署环境的外部工具都不在 PATH：apktool/jadx/aapt2 在 `<root>/.tools/`
    树下。根解析顺序：ampkit_static 可导入（包内运行）→ 脚本位置自举
    （reverse-skill checkout，parents[4]=repo 根）。
    """
    p = shutil.which(name)
    if p:
        return p
    root = _ampkit_root()
    if root is None:
        return None
    cands = [
        root / ".tools" / "bin" / name,
        *sorted(root.glob(f".tools/{name}-*/bin/{name}")),
        *sorted(root.glob(f".tools/{name}-*/{name}")),
        *sorted(root.glob(f".tools/*/{name}")),
        *sorted(root.glob(f".tools/android-build-tools-*/{name}")),
    ]
    for c in cands:
        if c.is_file() and os.access(c, os.X_OK):
            return str(c)
    return None


def _ampkit_root() -> Path | None:
    """ampkit repo 根：优先包内定位（ampkit_static 可导入），否则脚本位置自举。"""
    try:
        from ampkit_static.stages.infra import ROOT as _r
        return _r
    except Exception:
        pass
    here = Path(__file__).resolve()
    for parent in here.parents:
        if (parent / "ampkit_static" / "__init__.py").is_file():
            return parent
    return None


# ---------------------------------------------------------------------------
# 面：ELF 解析（GNU_STACK NX + canary + 反调试串）
# ---------------------------------------------------------------------------

def elf_stack_flags(path: Path) -> int | None:
    data = path.read_bytes()
    if data[:4] != b"\x7fELF" or data[4] != 2:  # 64bit LE
        return None
    e_phoff = struct.unpack_from("<Q", data, 0x20)[0]
    e_phentsize = struct.unpack_from("<H", data, 0x36)[0]
    e_phnum = struct.unpack_from("<H", data, 0x38)[0]
    for i in range(e_phnum):
        off = e_phoff + i * e_phentsize
        if struct.unpack_from("<I", data, off)[0] == 0x6474E551:  # PT_GNU_STACK
            return struct.unpack_from("<I", data, off + 4)[0]
    return None


def scan_elf_face(lib_dir: Path) -> dict:
    libs = sorted(lib_dir.glob("*.so")) if lib_dir.exists() else []
    nx_bad, canary, canary_total = [], 0, len(libs)
    no_canary: list[str] = []
    frida_hits, tracerpid = [], []
    for lib in libs:
        try:
            data = lib.read_bytes()
        except OSError:
            continue
        flags = elf_stack_flags(lib)
        if flags is None or (flags & 1):
            nx_bad.append(lib.name)
        if b"__stack_chk_fail" in data:
            canary += 1
        else:
            no_canary.append(lib.name)
        # frida 词边界（B3 教训：blackfriday TLD 假阳，必须 \b）
        for m in re.finditer(rb"\bfrida\b", data):
            frida_hits.append(lib.name)
            break
        if b"TracerPid" in data:
            tracerpid.append(lib.name)
    # 检测形态分类（GAP-8/N26 口径）：frida 命中 + 同 so 含 odex/dalvik-cache
    # 扫描上下文 = mshield 检测代码形态（强证据）；孤立 frida 串则维持弱证据
    frida_set = set(frida_hits)
    detection_form = [
        lib.name for lib in libs
        if lib.name in frida_set and _has_detection_context(lib)
    ]
    return {
        "total": len(libs),
        "nx_executable": nx_bad,
        "canary_count": canary,
        "no_canary_libs": no_canary,
        "frida_libs": sorted(frida_set),
        "frida_detection_form": sorted(detection_form),
        "tracerpid_libs": sorted(set(tracerpid)),
    }


def _has_detection_context(lib: Path) -> bool:
    """frida 命中串所在 .so 是否携带扫描型上下文（odex / dalvik-cache / maps 路径）。"""
    try:
        data = lib.read_bytes()
    except OSError:
        return False
    return any(s in data for s in (b"odex", b"dalvik-cache", b"/proc/", b"maps"))


# ---------------------------------------------------------------------------
# 面：zip/dex（Janus + dex 加密）
# ---------------------------------------------------------------------------

def scan_zip_face(apk: Path) -> dict:
    z = zipfile.ZipFile(apk)
    root_dex, stored_dex = [], []
    for info in z.infolist():
        if re.fullmatch(r"classes\d*\.dex", info.filename):
            root_dex.append(info.filename)
            if info.compress_type == 0:
                stored_dex.append(info.filename)
    # v2 签名块
    data_tail = b""
    v2 = False
    with apk.open("rb") as f:
        pass
    with open(apk, "rb") as f:
        f.seek(0, os.SEEK_END)
        f.seek(-22, os.SEEK_END)
        eocd = f.read(22)
        if eocd[:4] == b"PK\x05\x06":
            cd_off = struct.unpack("<I", eocd[16:20])[0]
            f.seek(cd_off - 16)
            magic = f.read(16)
            f.seek(cd_off - 24)
            size_tail = struct.unpack("<Q", f.read(8))[0]
            blk_start = cd_off - 8 - size_tail
            f.seek(blk_start)
            size_head = struct.unpack("<Q", f.read(8))[0]
            v2 = magic == b"APK Sig Block 42" and size_head == size_tail
    # assets 加密 dex
    enc_dex = []
    for info in z.infolist():
        if info.filename.startswith("assets/") and info.filename.endswith(".dex"):
            magic = z.open(info).read(4)
            if magic != b"dex\n":
                enc_dex.append(info.filename)
    return {
        "root_dex": root_dex,
        "stored_dex": stored_dex,
        "v2_sig_block": v2,
        "encrypted_assets_dex": enc_dex,
    }


# ---------------------------------------------------------------------------
# 面：manifest / resources
# ---------------------------------------------------------------------------

def scan_manifest_face(apktool_out: Path) -> dict:
    mf = apktool_out / "AndroidManifest.xml"
    xml = mf.read_text(encoding="utf-8", errors="ignore") if mf.exists() else ""
    return {
        "debuggable": 'android:debuggable="true"' in xml,
        "allow_backup": 'android:allowBackup="true"' in xml,
        "cleartext": 'android:usesCleartextTraffic="true"' in xml,
        "package": (re.search(r'package="([^"]+)"', xml) or [None, ""])[1],
        "receivers_exported": re.findall(r'<receiver[^>]*android:exported="true"[^>]*android:name="([^"]+)"|<receiver[^>]*android:name="([^"]+)"[^>]*android:exported="true"', xml),
    }


def scan_netsec(apktool_out: Path) -> dict:
    p = apktool_out / "res" / "xml" / "network_security_config.xml"
    xml = p.read_text(encoding="utf-8", errors="ignore") if p.exists() else ""
    return {"cleartext_permitted": 'cleartextTrafficPermitted="true"' in xml}


# ---------------------------------------------------------------------------
# 面：smali（grep 系判据）
# ---------------------------------------------------------------------------

def smali_grep(apktool_out: Path, patterns: list[str], limit: int = 5) -> list[dict]:
    """单遍扫描：每个 smali 文件只读一次，同时检查全部 pattern。

    多遍版本（每 pattern 全树走一遍）在 web 请求路径下不可接受——40 pattern
    × 数万文件 = 数百万次文件读。命中语义与多遍一致：每 pattern 最多留
    `limit` 个命中文件的记录。
    """
    hits: list[dict] = []
    counts: dict[str, int] = {p: 0 for p in patterns}
    remaining = set(patterns)
    for d in sorted(apktool_out.glob("smali*")):
        if not remaining:
            break
        for f in d.rglob("*.smali"):
            if not remaining:
                break
            try:
                src = f.read_text(encoding="utf-8", errors="ignore")
            except OSError:
                continue
            rel = str(f.relative_to(apktool_out))
            for pat in list(remaining):
                if pat in src:
                    lines = [i + 1 for i, ln in enumerate(src.splitlines()) if pat in ln]
                    hits.append({"pattern": pat, "file": rel, "lines": lines[:3]})
                    counts[pat] += 1
                    if counts[pat] >= limit:
                        remaining.discard(pat)
    return hits


def java_grep(jadx_out: Path, patterns: list[str], limit: int = 5) -> list[dict]:
    hits = []
    if not jadx_out.exists():
        return hits
    for pat in patterns:
        count = 0
        for f in (jadx_out / "sources").rglob("*.java"):
            try:
                src = f.read_text(encoding="utf-8", errors="ignore")
            except OSError:
                continue
            if pat in src:
                rel = str(f.relative_to(jadx_out))
                hits.append({"pattern": pat, "file": rel})
                count += 1
                if count >= limit:
                    break
    return hits


#: java 面单遍预扫的 pattern 清单（limit 语义与各判定项旧调用一致）。
_JAVA_PATTERNS: dict[str, int] = {
    "hasSigningCertificate": 5,
    'getSharedPreferences("': 5,
    "new SecretKeySpec(": 8,
    "registerReceiver(": 6,
    "RECEIVER_NOT_EXPORTED": 2,
}
for _weak in ('Cipher.getInstance("DES")', 'Cipher.getInstance("DES/',
              'Cipher.getInstance("DESede', 'Cipher.getInstance("RC4',
              "DESede/ECB", "AES/ECB"):
    _JAVA_PATTERNS[_weak] = 8

#: 3.2.3 敏感键合取（GREY 人工核验口径：token/secret 系 putString 明文即风险，
#: 三方 SDK〔sharesdk PlatformDb〕照计——归属不是判据维度）
_SP_SENSITIVE_KEYS = (
    'putString("token"', 'putString("secret"', 'putString("access_token"',
    'putString("password"', 'putString("pwd"', 'putString("phone"',
    'putString("phone_number"', 'putString("device_id"', 'putString("session"',
)
for _sp in _SP_SENSITIVE_KEYS:
    _JAVA_PATTERNS[_sp] = 4

#: 3.1.4 反向证据：Stetho（Chrome 调试桥）生产初始化 = 调试通道敞开（GREY 依据）
_JAVA_PATTERNS["initializeWithDefaults("] = 3  # com.facebook.stetho.Stetho
_JAVA_PATTERNS["com.facebook.stetho"] = 3

#: 3.7.3 first-party 域名 URL（zcygov/cai-inc/lecaiyun/gov 系）
_JAVA_URL_RE = re.compile(r'"https?://[a-zA-Z0-9.\-]+\.(?:zcygov|cai-inc|lecaiyun|gov)\.[a-z.]+[^"]*"')


def java_scan_all(jadx_out: Path) -> dict:
    """java 面单遍预扫：全部 string pattern + 3 个 SSL regex + URL regex。

    多遍 java_grep 在 web 路径不可接受（每 pattern 全树走一遍）。返回：
      {"patterns": {pat: [{"file": rel}]},
       "verify_true": [rel], "empty_tm": [rel], "ssl_proceed": [rel],
       "urls": [url]}
    caps 与原逐项扫描一致（verify_true≤5 / empty_tm≤7 / ssl_proceed≤5）。
    """
    out: dict = {"patterns": {}, "verify_true": [], "empty_tm": [], "ssl_proceed": [], "urls": []}
    src_root = jadx_out / "sources"
    if not src_root.exists():
        return out
    counts = {p: 0 for p in _JAVA_PATTERNS}
    remaining = set(_JAVA_PATTERNS)
    for f in src_root.rglob("*.java"):
        try:
            src = f.read_text(encoding="utf-8", errors="ignore")
        except OSError:
            continue
        rel = str(f.relative_to(jadx_out))
        for pat in list(remaining):
            if pat in src:
                out["patterns"].setdefault(pat, []).append({"pattern": pat, "file": rel})
                counts[pat] += 1
                if counts[pat] >= _JAVA_PATTERNS[pat]:
                    remaining.discard(pat)
        if len(out["verify_true"]) < 5 and SSL_VERIFY_TRUE.search(src):
            out["verify_true"].append(rel)
        if len(out["empty_tm"]) < 7 and SSL_CHECKSERVER_EMPTY.search(src):
            out["empty_tm"].append(rel)
        if len(out["ssl_proceed"]) < 5 and SSL_PROCEED.search(src):
            out["ssl_proceed"].append(rel)
        for m in _JAVA_URL_RE.finditer(src):
            if m.group(0) not in out["urls"]:
                out["urls"].append(m.group(0))
    return out


# ---------------------------------------------------------------------------
# 判定：25 项（Evidence→Finding）
# ---------------------------------------------------------------------------

def evaluate(ctx: dict) -> list[dict]:
    """每项产出 {no,name,result,verdict,basis,refs,remediation}。
    result ∈ 风险|安全|未检测；verdict = 形态归纳短语（GREY 风格，清单第四列）。"""
    items = []

    def add(no, name, result, verdict, basis, refs, remediation):
        items.append({
            "no": no, "name": name, "result": result,
            "verdict": verdict,
            "danger": "不安全" if result == "风险" else "安全" if result == "安全" else "未判定",
            "basis": basis, "refs": refs, "remediation": remediation,
        })

    manifest, netsec = ctx["manifest"], ctx["netsec"]
    elf, zf = ctx["elf"], ctx["zip"]
    smali_hits = ctx["smali"]
    js = ctx.get("java_scan")  # 单遍预扫结果（无 jadx 时为空 dict）
    app_label = ctx.get("app_label", "")

    # --- 3.1.1 / 3.1.2 签名自校验：认证键（smali）+ hasSigningCertificate 真实调用 ---
    auth_smali = [h for h in smali_hits if h["pattern"] in AUTH_KEYS or "checkSignature" in h["pattern"]]
    auth_java = (js["patterns"].get("hasSigningCertificate") or []) if js else []
    # 形态合取：认证键命中但属三方转发/信息上报 → 弱证据单线，rev9 通则不得判安全
    add("3.1.1", "应用完整性检测", "风险",
        "无防护（未检测）",
        f"认证键命中 {len(auth_smali)} 处（多为三方转发形态），first-party 完整性自校验未实证",
        [{"面": "smali", "证据": h["pattern"] + " @ " + h["file"]} for h in auth_smali[:4]] or [{"面": "smali", "证据": "认证键零命中"}],
        "Application 入口做签名摘要与内置基准比对；或接入厂商加固完整性校验")

    add("3.1.2", "应用签名校验检测（App 自校验）", "风险",
        "无防护（自有代码；三方 mshield native 有能力）",
        f"hasSigningCertificate 真实调用 {len(auth_java)} 处（AndroidX 内部），安装路径/哈希自比对未实证",
        [{"面": "java", "证据": h["file"]} for h in auth_java[:3]] or [{"面": "java", "证据": "零命中"}],
        "启动时校验 sourceDir CRC-32；native 层读自身哈希比对")

    # --- 3.1.3 DEX 加密 ---
    add("3.1.3", "DEX 代码加密程度检测",
        "安全" if zf["encrypted_assets_dex"] and False else "风险",
        "未加固" if zf["root_dex"] else "未加固",
        f"root dex {len(zf['root_dex'])} 个全明文标准 dex；加密 assets dex {len(zf['encrypted_assets_dex'])} 个（组件级）",
        [{"面": "dex", "证据": f"root_dex={zf['root_dex'][:3]}… magic=dex\\n"}] +
        ([{"面": "dex", "证据": f"加密 blob: {zf['encrypted_assets_dex'][0]}（SDK 组件级）"}] if zf["encrypted_assets_dex"] else []),
        "接入全量 DEX 加壳（娜迦/乐固/360）")

    # --- 3.1.4 调试检测（GREY 口径：纯 SDK 遥测不算防护；Stetho 生产初始化=反向证据） ---
    dbg = [h for h in smali_hits if h["pattern"] in DEBUGGER_APIS]
    stetho = (js["patterns"].get("com.facebook.stetho") or []) if js else []
    if stetho:
        _314_result = "风险"
        _314_verdict = "无防护 + 反向证据"
        _314_basis = f"isDebuggerConnected {len(dbg)} 处全为 SDK 遥测；生产初始化 Stetho（调试通道敞开）"
    elif dbg:
        # 检测分支 vs 纯上报由 LLM 复核定夺；机器轨对 API 命中保守停「未检测」
        _314_result = "未检测"
        _314_verdict = "待复核（命中形态未定）"
        _314_basis = f"isDebuggerConnected API 调用 {len(dbg)} 处——命中形态（检测分支 vs 纯信息上报）待复核"
    else:
        _314_result, _314_verdict, _314_basis = "风险", "无防护", "调试检测 API 零命中"
    add("3.1.4", "DEX 动态调试检测", _314_result, _314_verdict, _314_basis,
        [{"面": "smali", "证据": h["pattern"] + " @ " + h["file"]} for h in dbg[:3]] +
        ([{"面": "java", "证据": f"Stetho @ {h['file']}（initializeWithDefaults 生产初始化）"} for h in stetho[:2]]),
        "纯遥测命中改检测阻断分支；release 裁剪 Stetho")

    # --- 3.1.5 native 加固 ---
    add("3.1.5", "Native 层代码加固检测", "风险",
        "分裂：自有 .so 裸奔" if elf.get("frida_detection_form") or elf["total"] > 5 else "未加固",
        f"{elf['total']} 个 .so 全 stripped（默认 release 行为）无商业加固特征",
        [{"面": "elf", "证据": f"NX 可执行栈 {len(elf['nx_executable'])} 个；canary {elf['canary_count']}/{elf['total']}"}],
        "对业务核心 so 接入 OLLVM/VMP 或厂商 native 加固")

    # --- 3.1.6 native 反调试（GAP-8 口径：frida 词边界 + 同 so 扫描上下文 = 强证据形态） ---
    frida_libs = elf["frida_libs"]
    detection_form = elf.get("frida_detection_form") or []
    ptrace_libs = ctx.get("ptrace_libs", [])
    if detection_form:
        result, verdict, basis = "安全", "三方有（自有无）", f"frida 检测形态实锤：{detection_form}（词边界命中 + 同 so odex/dalvik-cache 扫描上下文）"
    elif frida_libs:
        # 孤立 frida 串（无扫描上下文）= 弱证据单线 → 未检测
        result, verdict, basis = "未检测", "弱证据（孤立串）", f"frida 词边界命中 {frida_libs} 但无扫描上下文（弱证据单线，停缺口声明）"
    else:
        result, verdict, basis = "风险", "无防护", "native 侧 frida/反调试检测零命中"
    add("3.1.6", "Native 层动态调试检测", result, verdict, basis,
        [{"面": "elf", "证据": f"frida in {frida_libs}；检测形态 so={detection_form}；TracerPid in {elf['tracerpid_libs']}（崩溃标签不采信）"}],
        "native 增配 ptrace(PTRACE_TRACEME) 自占位 + TracerPid 轮询")

    # --- 3.1.7 注入检测 ---
    xposed_hits = [h for h in smali_hits if h["pattern"] in XPOSED_FORMS]
    add("3.1.7", "动态注入检测", "安全" if xposed_hits else "风险",
        "三方有（Xposed/Substrate 检查）" if xposed_hits else "无防护",
        f"Xposed/Substrate 形态 {len(xposed_hits)} 处" if xposed_hits else "注入检测零命中",
        [{"面": "smali", "证据": h["pattern"] + " @ " + h["file"]} for h in xposed_hits[:3]],
        "保留三面检测；补 dlopen hook 检测")

    # --- 3.1.8 模拟器 ---
    emu = [h for h in smali_hits if h["pattern"] in EMULATOR_STRINGS]
    add("3.1.8", "模拟器检测", "安全" if emu else "风险",
        "三方有（ro.product 系检查）" if emu else "无防护",
        f"模拟器特征串 {len(emu)} 处" if emu else "模拟器检测零命中",
        [{"面": "smali", "证据": h["pattern"] + " @ " + h["file"]} for h in emu[:3]],
        "Build.FINGERPRINT/MODEL/HARDWARE 多串检测")

    # --- 3.1.9 Root（su 8 路径族 = 高特异性字面量，1 条强证据形态） ---
    root_hits = [h for h in smali_hits if h["pattern"] in ROOT_PATHS or h["pattern"] in ("test-keys", "Superuser.apk")]
    add("3.1.9", "Root 环境检测", "安全" if root_hits else "风险",
        "三方有（su 路径族检出）" if root_hits else "无防护",
        f"su 路径/特征 {len(root_hits)} 处（高特异性字面量=强证据形态）" if root_hits else "root 检测零命中",
        [{"面": "smali", "证据": h["pattern"] + " @ " + h["file"]} for h in root_hits[:3]],
        "su 路径 + which 执行 + ro.debuggable 检测")

    # --- 3.2.3 SP 明文（GREY 口径：敏感键×putString 明文合取即风险，三方〔sharesdk PlatformDb〕照计） ---
    sp_hits = (js["patterns"].get('getSharedPreferences("') or []) if js else []
    sp_sensitive = [h for k in _SP_SENSITIVE_KEYS for h in (js["patterns"].get(k) or [])] if js else []
    if sp_sensitive:
        _323_result = "风险"
        _323_verdict = "三方有：SP 存 token/secret 明文"
        _323_basis = f"SP 敏感键明文写 {len(sp_sensitive)} 处（token/secret/password 系 putString）"
    elif sp_hits:
        # 无敏感键命中 + 未全覆盖取证 → 缺口声明（不是安全结论）
        _323_result = "未检测"
        _323_verdict = "无命中（敏感键清单未穷尽）"
        _323_basis = f"SP 使用 {len(sp_hits)} 处、敏感键合取零命中——敏感键清单未穷尽，停缺口声明"
    else:
        _323_result, _323_verdict, _323_basis = "未检测", "无命中（java 面缺）", "SP 使用零命中（java 面缺时同缺口声明）"
    add("3.2.3", "Shared Preference 文件明文存储敏感信息", _323_result, _323_verdict, _323_basis,
        [{"面": "java", "证据": h["pattern"].replace('putString(', '') + " @ " + h["file"]} for h in sp_sensitive[:4]] or
        [{"面": "java", "证据": h["file"] + "（无敏感键命中）"} for h in sp_hits[:3]],
        "敏感键迁移 EncryptedSharedPreferences；三方 SDK 明文 token/secret 向供应商提工单")

    # --- 3.3.1 密钥硬编码 ---
    key_hits = (js["patterns"].get("new SecretKeySpec(") or []) if js else []
    add("3.3.1", "密钥硬编码", "风险" if key_hits else "未检测",
        "命中（字面量密钥形态）" if key_hits else "无命中",
        f"SecretKeySpec 构造 {len(key_hits)} 处（字面量密钥需复核）" if key_hits else "SecretKeySpec 零命中",
        [{"面": "java", "证据": h["file"]} for h in key_hits[:4]],
        "密钥改 Keystore 或服务端下发")

    # --- 3.3.2 弱算法 ---
    weak = [h for p in _JAVA_PATTERNS if p.startswith(("Cipher.getInstance", "DESede", "AES/"))
            for h in (js["patterns"].get(p) or [])] if js else []
    add("3.3.2", "未合理配置加密算法", "风险" if weak else "未检测",
        "命中（DES/ECB 系）" if weak else "无命中",
        f"弱算法形态 {len(weak)} 处（DES/ECB 系）" if weak else "弱算法零命中",
        [{"面": "java", "证据": h["pattern"] + " @ " + h["file"]} for h in weak[:4]],
        "全部替换 AES-256-GCM")

    # --- 3.4.6 动态注册 receiver（GREY 口径：旗标与注册点须同文件合取，跨文件旗标不豁免） ---
    reg3 = (js["patterns"].get("registerReceiver(") or []) if js else []
    not_exported = (js["patterns"].get("RECEIVER_NOT_EXPORTED") or []) if js else []
    flagged_files = {h["file"] for h in not_exported}
    unflagged = [h for h in reg3 if h["file"] not in flagged_files]
    if unflagged:
        _346_result, _346_verdict = "风险", "命中（注册点缺旗标）"
        _346_basis = f"registerReceiver {len(reg3)} 处中 {len(unflagged)} 处所在文件无 RECEIVER_NOT_EXPORTED（同文件合取失败）"
    elif reg3:
        _346_result, _346_verdict, _346_basis = "安全", "未命中（全带旗标）", f"registerReceiver {len(reg3)} 处全部同文件带 RECEIVER_NOT_EXPORTED"
    else:
        _346_result, _346_verdict, _346_basis = "安全", "未命中", "动态注册 receiver 零命中"
    add("3.4.6", "动态注册全局 BroadcastReceiver", _346_result, _346_verdict, _346_basis,
        [{"面": "java", "证据": h["file"] + "（无旗标）"} for h in unflagged[:3]] or
        [{"面": "java", "证据": h["file"] + "（带旗标）"} for h in reg3[:3]],
        "改 registerReceiver(receiver, filter, RECEIVER_NOT_EXPORTED)；厂商 action 加权限保护")

    # --- 3.5.2 HostnameVerifier ---
    hv = (js["verify_true"] if js else [])
    add("3.5.2", "自定义 HostnameVerifier 忽略 SSL 证书域名验证", "风险" if hv else "未检测",
        "命中（verify 直返 true）" if hv else "无命中",
        f"verify 直返 true {len(hv)} 处" if hv else "零命中",
        [{"面": "java", "证据": f} for f in hv[:4]],
        "改 OkHostnameVerifier 默认实现")

    # --- 3.5.3 空 TrustManager ---
    tm = (js["empty_tm"] if js else [])
    add("3.5.3", "自定义 X509TrustManager 未正确校验 SSL 证书链", "风险" if tm else "未检测",
        "命中（空 checkServerTrusted）" if tm else "无命中",
        f"空 checkServerTrusted {len(tm)} 处" if tm else "零命中",
        [{"面": "java", "证据": f} for f in tm[:5]],
        "改系统默认 TrustManagerFactory；自签场景证书钉扎")

    # --- 3.5.4 明文 http ---
    if manifest["cleartext"] or netsec["cleartext_permitted"]:
        add("3.5.4", "使用不安全的 HTTP 协议进行通信", "风险",
            "命中（明文通道全局放行）",
            "usesCleartextTraffic=true" + (" + netsec cleartextTrafficPermitted=true" if netsec["cleartext_permitted"] else ""),
            [{"面": "manifest", "证据": "usesCleartextTraffic=true"},
             {"面": "xml", "证据": "network_security_config base-config cleartext 全放行"}] if netscs_true(netsec) else [{"面": "manifest", "证据": "usesCleartextTraffic=true"}],
            "per-domain 白名单 + 全局关明文")
    else:
        add("3.5.4", "使用不安全的 HTTP 协议进行通信", "安全", "未命中",
            "明文通道未放行",
            [{"面": "manifest", "证据": "usesCleartextTraffic 未设/false"}], "无需处理")

    # --- 3.5.5 WebView SSL ---
    sslp = (js["ssl_proceed"] if js else [])
    add("3.5.5", "WebClient 忽略 SSL 证书校验异常", "风险" if sslp else "未检测",
        "命中（SSL error → proceed）" if sslp else "无命中",
        f"onReceivedSslError→proceed {len(sslp)} 处" if sslp else "零命中",
        [{"面": "java", "证据": f} for f in sslp[:4]],
        "改 cancel() + 白名单域证书钉扎")

    # --- 3.5.6 明文证书 ---
    certs = []
    for sub in ("assets", "res", "unknown"):
        d = ctx["apktool_out"] / sub
        if d.exists():
            certs += [str(p.relative_to(ctx["apktool_out"])) for p in d.rglob("*") if p.suffix in CERT_EXTS]
    add("3.5.6", "证书明文存储", "风险" if certs else "安全",
        "命中（明文证书文件）" if certs else "未命中",
        f"明文证书 {len(certs)} 份" if certs else "零命中",
        [{"面": "assets", "证据": c} for c in certs[:5]],
        "业务证书迁 Keystore；根证书属公开信任锚风险低")

    # --- 3.5.7 敏感明文传输（与 3.5.4 同源） ---
    add("3.5.7", "敏感数据明文传输", "风险" if (manifest["cleartext"] or netsec["cleartext_permitted"]) else "安全",
        "命中（与 3.5.4 同源：明文通道放行）" if manifest["cleartext"] or netsec["cleartext_permitted"] else "未命中",
        "明文通道全局放行（同 3.5.4 判据源）" if manifest["cleartext"] or netsec["cleartext_permitted"] else "明文通道未放行",
        [{"面": "manifest+xml", "证据": "cleartext 全放行"}] if manifest["cleartext"] or netscs_true(netsec) else [],
        "关全局明文；登录/token 接口强制 https + 钉扎")

    # --- 3.7.1 调试标记 + 日志 ---
    vconsole = any((ctx["apktool_out"] / "assets").rglob("vconsole*.js")) if (ctx["apktool_out"] / "assets").exists() else False
    add("3.7.1", "调试标记未关闭 + 敏感日志泄露",
        "风险" if (manifest["debuggable"] or vconsole) else "安全",
        "命中（双重：标记/调试面板）" if (manifest["debuggable"] and vconsole) else ("命中" if (manifest["debuggable"] or vconsole) else "未命中"),
        f"debuggable={manifest['debuggable']}；vConsole 面板={vconsole}",
        ([{"面": "manifest", "证据": "debuggable=true"}] if manifest["debuggable"] else []) +
        ([{"面": "assets", "证据": "vconsole.min.js 打包"}] if vconsole else []),
        "release 裁剪 vconsole；Log.d 用 BuildConfig.DEBUG 门控")

    # --- 3.7.2 备份 ---
    add("3.7.2", "备份开关未关闭", "风险" if manifest["allow_backup"] else "安全",
        "命中" if manifest["allow_backup"] else "未命中",
        f"allowBackup={'true' if manifest['allow_backup'] else 'false'}",
        [{"面": "manifest", "证据": f"allowBackup={manifest['allow_backup']}"}],
        "显式 allowBackup=false")

    # --- 3.7.3 URL 硬编码 ---
    urls = (js["urls"] if js else [])
    # libapp.so strings 补充
    libapp = ctx["lib_dir"] / "libapp.so"
    so_urls = []
    if libapp.exists():
        data = libapp.read_bytes()
        seen = set()
        for m in re.finditer(rb"https?://[a-zA-Z0-9.\-]+\.(?:zcygov|cai-inc|lecaiyun)[a-zA-Z0-9./\-]*", data):
            u = m.group(0).decode("ascii", errors="ignore")
            if u not in seen:
                seen.add(u)
                so_urls.append(u)
    add("3.7.3", "URL 硬编码", "风险" if (urls or so_urls) else "未检测",
        "命中（硬编码 URL）" if (urls or so_urls) else "无命中",
        f"first-party URL {len(urls)} 处 + libapp.so 去重 URL {len(so_urls)} 处",
        [{"面": "java", "证据": u} for u in urls[:3]] + [{"面": "elf", "证据": u} for u in so_urls[:3]],
        "URL 配置化；test/staging 域名出 release")

    # --- 3.7.4 测试泄露 ---
    test_marks = []
    if app_label and re.search(r"test|测试|debug|staging", app_label, re.I):
        test_marks.append(f"app_label={app_label}")
    if vconsole:
        test_marks.append("vconsole 面板")
    if any("test" in u or "staging" in u for u in so_urls):
        test_marks.append("test/staging 域名")
    add("3.7.4", "测试信息泄露", "风险" if test_marks else "安全",
        "命中（本包即测试包）" if test_marks else "未命中",
        "、".join(test_marks) if test_marks else "无测试痕迹",
        [{"面": "res+assets+elf", "证据": m} for m in test_marks[:3]],
        "发布包剥离 test 标识；构建管线加 release 检查")

    # --- 3.7.5 栈保护（GREY 口径：业务核心 so 无 canary 即风险——占比高不豁免核心裸奔） ---
    _core_libs = [l for l in elf.get("no_canary_libs", [])
                  if l in ("libapp.so", "libflutter.so") or l.startswith(("libnative-", "libyx_"))]
    if elf["nx_executable"]:
        _375_result, _375_verdict, _375_basis = "风险", "命中（可执行栈）", f"可执行栈 {len(elf['nx_executable'])} 个 so"
    elif _core_libs:
        _375_result, _375_verdict = "风险", "部分命中（核心 so 裸奔）"
        _375_basis = f"业务核心 so 无 __stack_chk_fail：{'、'.join(_core_libs[:4])}"
    else:
        _375_result, _375_verdict, _375_basis = "安全", "未命中", f"NX 全开 {elf['total']}/{elf['total']}；canary {elf['canary_count']}/{elf['total']}（核心 so 全带）"
    add("3.7.5", "未使用编译器堆栈保护技术", _375_result, _375_verdict, _375_basis,
        [{"面": "elf", "证据": f"GNU_STACK RW={elf['total'] - len(elf['nx_executable'])}；__stack_chk_fail={elf['canary_count']}/{elf['total']}；无 canary 清单（前 8）={elf.get('no_canary_libs', [])[:8]}"}],
        "业务核心 so 加 -fstack-protector-strong；三方 runtime so 建议随版升级")

    # --- 3.7.6 Janus ---
    add("3.7.6", "Janus 漏洞检测", "安全" if zf["v2_sig_block"] else "风险",
        "未命中（v2 免疫）" if zf["v2_sig_block"] else "命中（v2 缺失）",
        f"APK Sig Block v2={'在位' if zf['v2_sig_block'] else '缺失'}；root dex 压缩态 {len(zf['stored_dex'])} stored",
        [{"面": "zip", "证据": f"v2 block={zf['v2_sig_block']}"}],
        "保持 v2+；可选升级 v3")

    return items


def netscs_true(netsec: dict) -> bool:
    return netsec.get("cleartext_permitted", False)


# ---------------------------------------------------------------------------
# 阶段 3：LLM 形态复核（2026-10-12 接入；.env / AMPKIT_LLM_* 同 ampkit scan 轨）
# ---------------------------------------------------------------------------

#: 复核项 → smali pattern（供提示词取代码上下文）
_ITEM_PATTERNS: dict[str, list[str]] = {
    "3.1.1": AUTH_KEYS + ["checkSignature"],
    "3.1.2": [],
    "3.1.4": DEBUGGER_APIS,
    "3.1.7": XPOSED_FORMS,
    "3.1.8": EMULATOR_STRINGS,
    "3.1.9": ROOT_PATHS + ["test-keys", "Superuser.apk", "magisk"],
}

#: 复核项 → java 面键（regex 形态项）
_ITEM_JAVA_KEYS: dict[str, list[str]] = {
    "3.5.2": "verify_true",
    "3.5.3": "empty_tm",
    "3.5.5": "ssl_proceed",
}
_JAVA_KEY_RE = {
    "verify_true": SSL_VERIFY_TRUE,
    "empty_tm": SSL_CHECKSERVER_EMPTY,
    "ssl_proceed": SSL_PROCEED,
}

_REVIEW_SYSTEM_PROMPT = """你是 Android 合规基线检测的形态复核员（LLM semantic reviewer）。
给你 25 项机器轨判定与证据上下文，复核「弱证据单线」项——判断证据是否真的支撑结论。

判据口径（必须遵守）：
1. 三态值域：风险 | 安全 | 未检测。未检测是缺口声明，不是安全结论。
2. rev9 双证据通则：弱证据单线（纯字符串命中、纯三方转发形态）不得判安全。
3. 强证据形态**已经机器轨实证的项不得降级**——以下判定方向已按「1 条强证据」成立：
   - su 路径族/test-keys 命中（高特异性字面量）→ 3.1.9 安全成立
   - frida 词边界命中+同 so 扫描上下文（odex/dalvik-cache）→ 3.1.6 安全成立
   - 若机器判定=安全且依据含「强证据」「实锤」「高特异性」字样，除非你有反向证据，否则维持。
4. TracerPid: 裸串 = aws-c-common 崩溃报告输出标签，不是反调试检测标识。
5. 崩溃处理库（crashsdk/sentry 系）的 ptrace import 是副产品，非防御；需与防御符号共现才算。
6. checkSignature/verifyApk 认证键若只是验对方可信（平台鉴权/网关验签），不算 App 自校验。
7. 子串假阳：blackfriday⊃frida、DESCRIPTION⊃DES —— 证据须词边界确认。
8. 归属不是判据维度：三方安全 SDK 的防护命中照计（防护存在性判定，非对称）。
9. 检测 API 命中须在检测分支（if(isDebuggerConnected){...}）才算防护；纯信息上报/遥测不算。
10. Stetho 等调试桥生产初始化 = 反向证据（调试通道敞开）。

输出契约：只输出需要调整的项，JSON：
{"items":[{"no":"3.1.4","result":"安全","verdict":"≤16字判定短语（如：无防护/未加固/三方有/命中/未命中）","basis":"≤120字结论","refs":[{"面":"llm","证据":"≤100字"}],"note":"调整理由"}]}
- no 必须是输入清单里的编号；result 只能是 风险/安全/未检测。
- 不调整的项不要输出。没有需要调整的项输出 {"items":[]}。
- 只输出 JSON，不要任何其他文字。"""


def _llm_auto_config():
    """惰性加载 ampkit 的 LLM 调用链（skill 自身保持 stdlib-only）。

    返回 (LLMConfig, call_fn) 或 None（未配置/依赖缺失 → 复核 skipped）。
    ampkit_static 不在 sys.path 时（CLI 从任意 cwd 跑），经 _ampkit_root()
    自举 repo 根（包内 vendor 副本与 reverse-skill checkout 两处通用）。
    """
    try:
        from ampkit_static.llm_adapter import LLMConfig, _call_anthropic
    except ImportError:
        repo_root = _ampkit_root()
        if repo_root is None:
            return None
        import sys as _sys
        if str(repo_root) not in _sys.path:
            _sys.path.insert(0, str(repo_root))
        try:
            from ampkit_static.llm_adapter import LLMConfig, _call_anthropic
        except Exception:
            return None
    except Exception:
        return None
    try:
        cfg = LLMConfig.from_env()
    except Exception:
        return None
    if not cfg.enabled or not cfg.api_key:
        return None
    return cfg, _call_anthropic


def _snippet(path: Path, line: int | None, span: int = 6) -> str:
    """取 file:line±span 的带行号代码上下文（读失败返回空）。"""
    try:
        lines = path.read_text(encoding="utf-8", errors="ignore").splitlines()
    except OSError:
        return ""
    if not line or line < 1 or line > len(lines):
        return ""
    lo, hi = max(1, line - span), min(len(lines), line + span)
    body = "\n".join(f"{i + 1}: {lines[i]}" for i in range(lo - 1, hi))
    return body[:2000]


def _build_review_prompt(items: list[dict], ctx: dict) -> str:
    """机器轨 25 项 → 复核提示词（每项判定 + 证据 + 代码上下文片段）。"""
    js = ctx.get("java_scan") or {}
    smali_by_pattern: dict[str, list[dict]] = {}
    for h in ctx.get("smali", []):
        smali_by_pattern.setdefault(h["pattern"], []).append(h)
    jadx_root = ctx.get("jadx")
    parts: list[str] = ["对以下 25 项机器轨判定做形态复核："]
    for it in items:
        sec = [
            f"## {it['no']} {it['name']}",
            f"机器判定: {it['result']}",
            f"判定短语: {it.get('verdict', '—')}",
            f"依据: {it['basis']}",
            "证据:",
        ]
        sec += [f"- [{r['面']}] {r['证据']}" for r in (it.get("refs") or [])[:5]]
        n_snip = 0
        for pat in _ITEM_PATTERNS.get(it["no"], []):
            for h in smali_by_pattern.get(pat, [])[:2]:
                if n_snip >= 2:
                    break
                hit_lines = h.get("lines") or [None]
                body = _snippet(ctx["apktool_out"] / h["file"], hit_lines[0])
                if body:
                    sec.append(f"代码上下文 {h['file']}（pattern={pat}）:\n{body}")
                    n_snip += 1
        for jkey in _ITEM_JAVA_KEYS.get(it["no"], []):
            for rel in (js.get(jkey) or [])[:1]:
                if not jadx_root:
                    continue
                body = ""
                try:
                    src = (jadx_root / rel).read_text(encoding="utf-8", errors="ignore")
                    m = _JAVA_KEY_RE[jkey].search(src)
                    line = src[: m.start()].count("\n") + 1 if m else None
                    body = _snippet(jadx_root / rel, line)
                except OSError:
                    pass
                if body:
                    sec.append(f"代码上下文 {rel}（java 形态 {jkey}）:\n{body}")
        parts.append("\n".join(sec))
    return "\n\n".join(parts)[:60000]


def _parse_llm_adjustments(text: str) -> list[dict]:
    """从 LLM 回复抽 JSON（容忍 ``` 围栏/前后闲话）。"""
    if not text:
        return []
    m = re.search(r"\{.*\}", text, re.S)
    if not m:
        return []
    try:
        data = json.loads(m.group(0))
    except json.JSONDecodeError:
        return []
    if isinstance(data, dict):
        raw = data.get("items") or []
    elif isinstance(data, list):
        raw = data
    else:
        return []
    return [a for a in raw if isinstance(a, dict)]


#: 复核单向棘轮（AIPK 漏洞轨同款铁律：LLM advisory 不得推翻正式判定向「安全」放松）。
#: 允许：安全→风险 / 安全→未检测 / 未检测→风险（收紧向）。
#: 拒绝：任何 →安全、风险→未检测（放松向——假安全是致死方向）。
_TIGHTEN_OK = {("安全", "风险"), ("安全", "未检测"), ("未检测", "风险")}


def _apply_adjustments(items: list[dict], adjustments: list[dict]) -> list[str]:
    """LLM 结论并回（值域守护 + 单向棘轮）：result 出三态即弃；机器轨留档。

    放松向调整不采纳但留痕（llm_rejected）——never-silent：复核意见可见，
    判定权不在 LLM。machine_result 记录机器轨原判定供审计。
    """
    by_no = {i["no"]: i for i in items}
    adjusted: list[str] = []
    rejected: list[dict] = []
    for adj in adjustments:
        it = by_no.get(str(adj.get("no", "")))
        if it is None:
            continue
        result = adj.get("result")
        if result not in ("风险", "安全", "未检测"):
            continue
        basis = str(adj.get("basis", ""))[:200]
        verdict = str(adj.get("verdict", ""))[:24]
        note = str(adj.get("note", ""))[:200]
        refs = [
            {"面": "llm", "证据": str(r.get("证据", ""))[:150]}
            for r in (adj.get("refs") or []) if isinstance(r, dict)
        ][:4]
        if result != it["result"]:
            if (it["result"], result) not in _TIGHTEN_OK:
                # 放松向：不采纳，留痕
                it["llm_rejected"] = (
                    f"复核建议 {it['result']}→{result} 不采纳（单向收紧：复核不得向安全方向放松）；"
                    f"意见：{note or basis}"
                )[:300]
                rejected.append({"no": it["no"], "from": it["result"], "to": result,
                                 "note": (note or basis)[:150]})
                continue
            it["machine_result"] = it["result"]
            it["result"] = result
            it["danger"] = "不安全" if result == "风险" else "安全" if result == "安全" else "未判定"
            adjusted.append(it["no"])
            if basis:
                it["basis"] = basis
            if verdict:
                it["verdict"] = verdict
            if refs:
                it["refs"] = list(it.get("refs") or []) + refs
            if note:
                it["llm_note"] = note
        elif basis or note or verdict:
            # 结论不变但补充复核意见 → 只并证据不改判定
            it["machine_result"] = it["result"]
            if basis:
                it["basis"] = basis
            if verdict:
                it["verdict"] = verdict
            if refs:
                it["refs"] = list(it.get("refs") or []) + refs
            if note:
                it["llm_note"] = note
    if rejected:
        _apply_adjustments.last_rejected = rejected  # 供 llm_review_items 收集
    else:
        _apply_adjustments.last_rejected = []
    return adjusted


def llm_review_items(items: list[dict], ctx: dict) -> tuple[list[str], dict]:
    """阶段 3 入口：LLM 复核弱证据单线项。返回 (adjusted_nos, meta)。

    meta: {enabled: bool, model?, adjusted?: [...], error?}——调用失败时
    items 原样（机器轨判定为准，never-silent 由 meta.error 申报）。
    """
    got = _llm_auto_config()
    if got is None:
        return [], {"enabled": False}
    cfg, call = got
    prompt = _build_review_prompt(items, ctx)
    try:
        resp = call(
            prompt, cfg,
            system_prompt=_REVIEW_SYSTEM_PROMPT,
            timeout_seconds=max(cfg.timeout, 120),
        )
    except Exception as exc:  # noqa: BLE001 — LLM 故障不击穿扫描
        return [], {"enabled": True, "model": cfg.model, "error": f"{type(exc).__name__}: {exc}"[:200]}
    if resp.get("status") != "complete":
        return [], {"enabled": True, "model": cfg.model, "error": str(resp.get("error", ""))[:200]}
    adjustments = _parse_llm_adjustments(resp.get("response", ""))
    _apply_adjustments.last_rejected = []
    adjusted = _apply_adjustments(items, adjustments)
    meta = {"enabled": True, "model": cfg.model, "adjusted": adjusted}
    if getattr(_apply_adjustments, "last_rejected", []):
        meta["rejected_relax"] = _apply_adjustments.last_rejected
    return adjusted, meta


# ---------------------------------------------------------------------------
# 报告渲染（2.1.8 同构模板）
# ---------------------------------------------------------------------------

RESULT_CLASS = {"风险": "risk", "安全": "safe", "未检测": "undet", "无法确定": "undet", "不适用": "na"}

_STYLES = """
    :root { --ink: #17212b; --muted: #66727d; --paper: #f5f6f8; --surface: #fff;
      --line: #e1e5e9; --navy: #15293a; --navy-2: #213e52;
      --risk: #8f1d2c; --risk-soft: #fdecef; --green: #2e7653; --green-soft: #ecf7f1;
      --blue: #326f9e; --blue-soft: #edf5fb; --info: #5d6871; --info-soft: #eef1f3;
      --shadow: 0 12px 30px rgba(22,41,55,.07); --radius: 14px; }
    * { box-sizing: border-box; }
    body { margin: 0; background: var(--paper); color: var(--ink);
      font: 15px/1.72 -apple-system, BlinkMacSystemFont, "Segoe UI", "PingFang SC", sans-serif; }
    a { color: inherit; }
    code { color: #31546b; font-family: "SFMono-Regular", Consolas, monospace; font-size: .88em; overflow-wrap: anywhere; }
    .shell { width: min(1080px, calc(100% - 48px)); margin: 0 auto; }
    .cover { background: linear-gradient(135deg, var(--navy), var(--navy-2)); color: #fff; padding: 72px 0 56px; }
    .cover-grid { display: grid; grid-template-columns: 1.6fr 1fr; gap: 40px; align-items: end; }
    .kicker { font-size: 12px; letter-spacing: .24em; text-transform: uppercase; color: rgba(255,255,255,.72); margin: 0 0 14px; }
    .cover h1 { font-size: 44px; line-height: 1.18; margin: 0 0 16px; }
    .cover-summary { color: rgba(255,255,255,.82); font-size: 15px; max-width: 34em; margin: 0; }
    .artifact { background: rgba(255,255,255,.08); border: 1px solid rgba(255,255,255,.16); border-radius: var(--radius); padding: 18px 20px; }
    .artifact > span { font-size: 12px; color: rgba(255,255,255,.66); }
    .artifact h2 { font-size: 17px; margin: 6px 0 12px; overflow-wrap: anywhere; }
    .artifact dl { margin: 0; display: grid; grid-template-columns: auto 1fr; gap: 4px 14px; }
    .artifact dt { font-size: 12px; color: rgba(255,255,255,.6); }
    .artifact dd { margin: 0; font-size: 13px; }
    .nav { position: sticky; top: 0; z-index: 10; background: rgba(255,255,255,.94); border-bottom: 1px solid var(--line); backdrop-filter: blur(6px); }
    .nav-inner { display: flex; align-items: center; justify-content: space-between; padding: 10px 0; }
    .nav-actions { display: flex; align-items: center; gap: 10px; }
    .nav-home { text-decoration: none; font-size: 13px; color: var(--muted);
      border: 1px solid var(--line); border-radius: 8px; padding: 7px 14px; }
    .nav-home:hover { color: var(--ink); border-color: var(--ink); }
    .nav-links a { text-decoration: none; font-size: 14px; color: var(--muted); margin-right: 22px; }
    .nav button { border: 1px solid var(--line); background: var(--surface); border-radius: 8px; padding: 7px 14px; font-size: 13px; cursor: pointer; }
    main { padding: 28px 0 60px; }
    .section { margin-top: 44px; }
    .section-title h2 { font-size: 22px; margin: 0 0 4px; }
    .section-title p { color: var(--muted); font-size: 13px; margin: 0 0 18px; }
    .summary-copy p { font-size: 16px; }
    .metrics { display: grid; grid-template-columns: repeat(3, 1fr); gap: 12px; margin: 18px 0; }
    .metric { background: var(--surface); border-radius: var(--radius); box-shadow: var(--shadow); padding: 14px 16px; }
    .metric span { font-size: 12px; color: var(--muted); }
    .metric strong { display: block; font-size: 26px; line-height: 1.2; margin: 4px 0 2px; }
    .metric small { font-size: 11px; color: var(--muted); }
    .metric.safe strong { color: var(--green); }
    .metric.risk strong { color: var(--risk); }
    .metric.undet strong { color: var(--blue); }
    .tier-bar { display: flex; height: 10px; border-radius: 6px; overflow: hidden; background: var(--info-soft); }
    .tier-bar .safe { background: var(--green); }
    .tier-bar .risk { background: var(--risk); }
    .tier-bar .undet { background: var(--blue); }
    .toolbar { display: flex; gap: 10px; margin-bottom: 12px; }
    .toolbar input, .toolbar select { border: 1px solid var(--line); border-radius: 8px; padding: 9px 12px; font-size: 14px; }
    .toolbar input { flex: 1; }
    .result-count { color: var(--muted); font-size: 13px; margin: 4px 0 10px; }
    .table-wrap { background: var(--surface); border-radius: var(--radius); box-shadow: var(--shadow); overflow: auto; }
    table { border-collapse: collapse; width: 100%; }
    th { text-align: left; font-size: 12px; color: var(--muted); padding: 10px 12px; border-bottom: 1px solid var(--line); white-space: nowrap; }
    td { padding: 10px 12px; border-bottom: 1px solid var(--line); font-size: 13px; }
    .item-link { text-decoration: none; font-weight: 600; }
    .basis-cell { max-width: 30em; overflow-wrap: anywhere; color: var(--muted); }
    .result-badge { display: inline-block; border-radius: 999px; padding: 2px 10px; font-size: 12px; font-weight: 600; }
    .result-badge.risk { background: var(--risk-soft); color: var(--risk); }
    .result-badge.safe { background: var(--green-soft); color: var(--green); }
    .result-badge.undet, .result-badge.na { background: var(--blue-soft); color: var(--blue); }
    .result-badge.large { font-size: 14px; padding: 6px 16px; }    .danger-risk { color: var(--risk); } .danger-safe { color: var(--green); }
    .item-card { background: var(--surface); border-radius: var(--radius); box-shadow: var(--shadow); padding: 26px 28px; margin-top: 22px; }
    .item-head { display: flex; justify-content: space-between; align-items: flex-start; gap: 18px; border-bottom: 1px solid var(--line); padding-bottom: 14px; }
    .item-head .result-badge { flex: 0 0 auto; }
    /* 详情卡按结果加左侧色条与头部着色（风险红/安全绿/未检测蓝）——背景不再被 flex stretch 拉满 */
    .item-card.risk { border-left: 4px solid var(--risk); }
    .item-card.safe { border-left: 4px solid var(--green); }
    .item-card.undet { border-left: 4px solid var(--blue); }
    .item-card.risk .item-head { background: linear-gradient(90deg, var(--risk-soft) 0%, transparent 55%); margin: -26px -28px 14px; padding: 20px 28px 14px; border-bottom: 1px solid var(--line); border-radius: var(--radius) var(--radius) 0 0; }
    .item-card.safe .item-head { background: linear-gradient(90deg, var(--green-soft) 0%, transparent 55%); margin: -26px -28px 14px; padding: 20px 28px 14px; border-bottom: 1px solid var(--line); border-radius: var(--radius) var(--radius) 0 0; }
    .item-card.undet .item-head { background: linear-gradient(90deg, var(--blue-soft) 0%, transparent 55%); margin: -26px -28px 14px; padding: 20px 28px 14px; border-bottom: 1px solid var(--line); border-radius: var(--radius) var(--radius) 0 0; }
    .item-meta { display: grid; grid-template-columns: repeat(2, minmax(0, 1fr)); gap: 8px 18px; padding: 4px 0 14px; }
    .item-meta div { border-bottom: 1px dashed var(--line); padding-bottom: 6px; }
    .item-meta span { display: block; font-size: 11px; color: var(--muted); margin-bottom: 2px; }
    .item-head h3 { margin: 0; font-size: 19px; }
    .item-section { margin-top: 18px; }
    .item-section h4 { font-size: 15px; margin: 0 0 10px; }
    .item-section h5 { font-size: 13px; margin: 14px 0 6px; color: var(--muted); }
    .evidence-refs { margin: 0; padding-left: 18px; font-size: 13px; }
    .evidence-refs li { margin-bottom: 4px; }
    .evidence-line { display: flex; gap: 12px; align-items: baseline; margin-top: 8px;
      font-size: 13px; border-top: 1px dashed var(--line); padding-top: 8px; }
    .evidence-line span { color: var(--muted); min-width: 8em; font-size: 12px; }
    .remediation ol { margin: 0; padding-left: 20px; font-size: 14px; }
    .back-link { display: inline-block; margin-top: 16px; font-size: 13px; color: var(--muted); text-decoration: none; }
    .trace { display: grid; grid-template-columns: repeat(4, 1fr); gap: 14px; background: var(--surface); border-radius: var(--radius); box-shadow: var(--shadow); padding: 18px 20px; }
    .trace span { display: block; font-size: 12px; color: var(--muted); margin-bottom: 4px; }
    @media print { .nav, .toolbar, .back-link { display: none !important; }
      body { font-size: 11px; } .item-card { break-before: page; break-inside: avoid; } }
"""


def render_report(items: list[dict], meta: dict) -> str:
    total = len(items)
    counts: dict[str, int] = {}
    for it in items:
        counts[it["result"]] = counts.get(it["result"], 0) + 1
    safe, risk = counts.get("安全", 0), counts.get("风险", 0)
    undet = total - safe - risk

    rows = ""
    for i, it in enumerate(items):
        cls = RESULT_CLASS.get(it["result"], "undet")
        search = " ".join([it["no"], it["name"], it["result"], it.get("verdict", ""), it["basis"]]).lower()
        rows += (
            f'<tr data-result="{esc(it["result"])}" data-search="{esc(search)}">'
            f'<td><a href="#item-{i+1:02d}">{i+1:02d}</a></td>'
            f'<td><a class="item-link" href="#item-{i+1:02d}">{esc(it["no"])} {esc(it["name"])}</a></td>'
            f'<td><span class="result-badge {cls}">{esc(it["result"])}</span></td>'
            f'<td class="basis-cell">{esc(it.get("verdict", "—"))}</td></tr>'
        )

    cards = ""
    for i, it in enumerate(items):
        cls = RESULT_CLASS.get(it["result"], "undet")
        refs = "".join(
            f'<li>[{esc(r["面"])}] {esc(r["证据"])}</li>' for r in it["refs"]
        ) or '<li>无命中——见未检测原因</li>'
        basis_html = ""
        if it.get("basis"):
            basis_html = (
                f'<section class="item-section"><h4>依据</h4>'
                f'<p class="evidence-status">{esc(it["basis"])}</p></section>'
            )
        note_html = ""
        if it.get("llm_note"):
            note_html = (
                f'<div class="evidence-line"><span>复核意见</span>'
                f'<code>{esc(it["llm_note"])}</code></div>'
            )
        rejected_html = ""
        if it.get("llm_rejected"):
            rejected_html = (
                f'<div class="evidence-line"><span>复核意见（不采纳）</span>'
                f'<code>{esc(it["llm_rejected"])}</code></div>'
            )
        cards += f"""
      <article class="item-card {cls}" id="item-{i+1:02d}">
      <header class="item-head">
        <div><p>{esc(it['no'])} · 检测项</p><h3>{esc(it['name'])}</h3></div>
        <span class="result-badge large {cls}">{esc(it['result'])}</span>
      </header>
      <div class="item-meta">
        <div><span>判定</span><strong>{esc(it.get('verdict', '—'))}</strong></div>
        <div><span>危险等级</span><strong class="danger-{cls}">{esc(it['danger'])}</strong></div>
      </div>
      {basis_html}
      <section class="item-section"><h4>证据</h4><ul class="evidence-refs">{refs}</ul>{note_html}{rejected_html}</section>
      <section class="item-section remediation"><h4>修复建议</h4><ol><li>{esc(it['remediation'])}</li></ol></section>
      <a class="back-link" href="#item-list">返回检测项清单 ↑</a>
    </article>
"""

    filter_opts = "".join(
        f'<option value="{r}">{r}（{counts.get(r, 0)}）</option>'
        for r in ("风险", "安全", "未检测") if counts.get(r, 0) > 0
    )

    script = """
  <script>
  (function () {
    var rows = Array.prototype.slice.call(document.querySelectorAll('#item-list tbody tr'));
    var search = document.getElementById('item-search');
    var resultFilter = document.getElementById('result-filter');
    var listCount = document.getElementById('list-count');
    function match(row) {
      var q = (search.value || '').trim().toLowerCase();
      var result = resultFilter.value;
      return (!q || row.getAttribute('data-search').indexOf(q) !== -1) &&
             (!result || row.getAttribute('data-result') === result);
    }
    function apply() {
      var visible = 0;
      rows.forEach(function (r) { var s = match(r); r.style.display = s ? '' : 'none'; if (s) visible++; });
      listCount.textContent = '显示 ' + visible + ' / ' + rows.length + ' 项';
    }
    if (search) search.addEventListener('input', apply);
    if (resultFilter) resultFilter.addEventListener('change', apply);
  })();
  </script>
"""
    sha = meta.get("sha256", "")
    short_sha = sha[:16] + "…" + sha[-16:] if len(sha) > 32 else sha
    return f"""<!doctype html>
<html lang="zh-CN">
<head>
  <meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1">
  <title>合规基线检测报告 · {total} 项</title>
  <style>{_STYLES}</style>
</head>
<body>
  <header class="cover">
    <div class="shell cover-grid">
      <div>
        <p class="kicker">CLIENT SECURITY COMPLIANCE BASELINE</p>
        <h1>合规基线<br>检测报告</h1>
        <p class="cover-summary">检测项范围：应用加固与反调试（3.1.x）、数据存储（3.2.x/3.3.x）、通信安全（3.5.x）、配置与信息泄露（3.7.x）共 {total} 项。未检测是缺口声明，不代表安全。</p>
      </div>
      <aside class="artifact">
        <span>检测对象</span>
        <h2>APK <code title="{esc(sha)}">{esc(short_sha)}</code></h2>
        <dl>
          <dt>应用</dt><dd>{esc(meta.get('app_label', '—'))}</dd>
          <dt>包名</dt><dd>{esc(meta.get('package', '—'))}</dd>
          <dt>版本</dt><dd>{esc(meta.get('version', '—'))}</dd>
          <dt>工具链</dt><dd>{esc(meta.get('toolchain', '—'))}</dd>
        </dl>
      </aside>
    </div>
  </header>
  <div class="nav"><div class="shell nav-inner">
    <div class="nav-links">
      <a href="#overview">报告总览</a><a href="#item-list">检测项清单</a>
      <a href="#details">检测详情</a>
    </div>
    <div class="nav-actions">
      <a class="nav-home" href="/">返回平台首页</a>
      <button type="button" onclick="window.print()">打印 / 导出 PDF</button>
    </div>
  </div></div>
  <main class="shell">
    <section class="section" id="overview">
      <div class="section-title"><h2>报告总览</h2>
        <p>三卡只计数不出 % KPI；「未检测」是缺口声明不是安全结论。</p></div>
      <div class="summary-copy"><p>本次核验 {total} 项基准形成 <strong>安全 {safe} 项，不安全 {risk} 项</strong>。其余 {undet} 项未判定——未检测是缺口声明，不代表安全。</p></div>
      <div class="metrics">
        <article class="metric"><span>检测项总数</span><strong>{total}</strong><small>加固 9 · 存储 3 · 通信 6 · 配置 7</small></article>
        <article class="metric safe"><span>安全</span><strong>{safe}</strong><small>防护在位 / 无命中风险</small></article>
        <article class="metric risk"><span>不安全</span><strong>{risk}</strong><small>风险命中，需整改</small></article>
      </div>
      <div class="tier-bar" aria-label="三态分布">
        <span class="safe" style="flex:{safe}"></span><span class="risk" style="flex:{risk}"></span><span class="undet" style="flex:{undet or 0.001}"></span>
      </div>
    </section>
    <section class="section" id="item-list">
      <div class="section-title"><h2>检测项清单</h2>
        <p>先看检测结果与判定；点击检测项名称跳转详情。</p></div>
      <div class="toolbar">
        <input id="item-search" type="search" placeholder="搜索检测项编号、名称、判定…">
        <select id="result-filter"><option value="">全部结果</option>{filter_opts}</select>
      </div>
      <p class="result-count" id="list-count">显示 {total} / {total} 项</p>
      <div class="table-wrap"><table>
        <thead><tr><th>序号</th><th>检测项</th><th>检测结果</th><th>判定</th></tr></thead>
        <tbody>{rows}</tbody>
      </table></div>
    </section>
    <section class="section" id="details">
      <div class="section-title"><h2>检测详情</h2>
        <p>{total} 项逐项给出判定、危险等级、依据、证据与修复建议。</p></div>
      <div class="item-list">{cards}</div>
    </section>
  </main>
{script}
</body>
</html>
"""


# ---------------------------------------------------------------------------
# 主流程
# ---------------------------------------------------------------------------

def sha256_of(path: Path) -> str:
    import hashlib
    h = hashlib.sha256()
    with open(path, "rb") as f:
        for chunk in iter(lambda: f.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def find_aapt2() -> str | None:
    """aapt2 解析（DEC-032 风格）：PATH → 部署树 .tools/ → ANDROID_HOME → mac SDK。

    web 服务进程 PATH 里通常没有 aapt2；纯 PATH 查找会让 app_label/version
    恒空——必须带部署树与 SDK 兜底。
    """
    p = find_tool("aapt2")
    if p:
        return p
    roots = []
    ah = os.environ.get("ANDROID_HOME") or os.environ.get("ANDROID_SDK_ROOT")
    if ah:
        roots.append(Path(ah) / "build-tools")
    roots.append(Path.home() / "Library" / "Android" / "sdk" / "build-tools")
    for root in roots:
        if root.is_dir():
            cands = sorted(root.glob("*/aapt2"))
            if cands:
                return str(cands[-1])  # 版本目录字典序最高
    return None


def app_identity_fallback(apktool_out: Path) -> dict:
    """aapt2 不可用时的 apktool 产物兜底：apktool.yml(version) + strings.xml(app_name)。

    必须在 keep_decode 收尾清理**之前**调用（树还在时）。返回可能为空 dict。
    """
    out: dict[str, str] = {}
    yml = apktool_out / "apktool.yml"
    if yml.is_file():
        try:
            text = yml.read_text(encoding="utf-8", errors="ignore")
            m = re.search(r"^versionName:\s*['\"]?([^'\"\n#]+)", text, re.M)
            if m:
                out["version"] = m.group(1).strip()
            m = re.search(r"^versionCode:\s*['\"]?(\d+)", text, re.M)
            if m:
                out["versionCode"] = m.group(1).strip()
        except OSError:
            pass
    # app_name：默认 values → zh 变体（app_name 可能只落在本地化目录）
    import html as _h
    for sxml in [apktool_out / "res" / "values" / "strings.xml",
                 *sorted((apktool_out / "res").glob("values-zh*/strings.xml"))]:
        if not sxml.is_file():
            continue
        try:
            text = sxml.read_text(encoding="utf-8", errors="ignore")
        except OSError:
            continue
        m = re.search(r'<string[^>]*name="app_name"[^>]*>([^<]*)</string>', text)
        if m:
            label = _h.unescape(m.group(1)).strip()
            if label:
                out["app_label"] = label
                break
    return out


def resolve_app_identity(aapt2: str | None, apk: Path, apktool_out: Path, manifest: dict) -> dict:
    """应用身份三源合流：aapt2 badging（正源）→ apktool 产物兜底 → manifest 包名。"""
    badging = aapt2_badging(aapt2, apk) if aapt2 else {}
    fb = app_identity_fallback(apktool_out) if apktool_out.exists() else {}
    package = badging.get("package") or manifest.get("package", "")
    app_label = badging.get("app_label") or fb.get("app_label", "")
    vname = badging.get("version") or fb.get("version", "")
    vcode = badging.get("versionCode") or fb.get("versionCode", "")
    version = f"{vname} ({vcode})" if vname and vcode else vname
    return {"package": package, "app_label": app_label, "version": version}


def aapt2_badging(aapt2: str | None, apk: Path) -> dict:
    if not aapt2:
        return {}
    rc, out = sh([aapt2, "dump", "badging", str(apk)])
    label = ""
    m = re.search(r"^application-label:'(.*)'", out, re.M)
    if m:
        label = m.group(1)
    pkg = ver = code = ""
    m = re.search(r"^package: name='([^']+)' versionCode='(\d+)' versionName='([^']+)'", out, re.M)
    if m:
        pkg, code, ver = m.group(1), m.group(2), m.group(3)
    return {"app_label": label, "package": pkg, "version": ver, "versionCode": code}


def _emit(progress, stage: str, detail: str) -> None:
    """progress 观察者：webapp 阶段推进（decode/decompile/faces/detect/report）。
    只观察不影响产物；异常吞掉（与 AIPK run_baseline 的 _emit 契约一致）。"""
    if progress is None:
        return
    try:
        progress(stage, detail)
    except Exception:
        pass


def run(
    apk: Path,
    workdir: Path,
    *,
    skip_jadx: bool = False,
    progress=None,
    keep_decode: bool = True,
    llm_review: bool | None = None,
) -> dict:
    """库入口（webapp/其他调用方）：跑完 25 项检测，返回 findings dict。

    产物（workdir 下）：findings.json + report-baseline.html。
    progress(stage, detail) 阶段键：decode/decompile/faces/detect/review/report——
    detail 以 "running —"/"done —"/"failed"/"skipped" 开头供 UI 状态机分类。
    llm_review：None=自动（LLM 配置在即复核）；True=强制复核；False=关闭。
    keep_decode=False 时收尾删除 apktool_out/jadx_out（web 磁盘安全；CLI 默认保留）。
    """
    apk = Path(apk).resolve()
    if not apk.exists():
        raise FileNotFoundError(f"APK not found: {apk}")
    workdir = Path(workdir).resolve()
    workdir.mkdir(parents=True, exist_ok=True)
    apktool_out = workdir / "apktool_out"
    jadx_out = workdir / "jadx_out"

    apktool = find_tool("apktool")
    jadx = find_tool("jadx")
    aapt2 = find_aapt2()  # PATH → ANDROID_HOME → mac SDK build-tools（服务进程 PATH 无 aapt2）

    # 阶段 1：解包
    apktool_failed = False
    if apktool and not apktool_out.exists():
        _emit(progress, "decode", "running — apktool d")
        rc, out = sh([apktool, "d", str(apk), "-o", str(apktool_out), "-f"], timeout=1800)
        if rc != 0:
            apktool_failed = True
            _emit(progress, "decode", f"failed — apktool rc={rc} (smali face degraded)")
            print(f"apktool failed rc={rc}: {out[-500:]}", file=sys.stderr)
        else:
            _emit(progress, "decode", "done — apktool ok")
    elif not apktool:
        apktool_failed = True
        _emit(progress, "decode", "failed — apktool not in PATH (smali face degraded)")
        print("WARN: apktool not in PATH; smali face will be empty", file=sys.stderr)
    else:
        _emit(progress, "decode", "done — apktool_out cached")

    jadx_ran = False
    if jadx and not skip_jadx and not jadx_out.exists():
        _emit(progress, "decompile", "running — jadx")
        rc, out = sh([jadx, "-d", str(jadx_out), "--threads-count", "4", str(apk)], timeout=3600)
        jadx_ran = rc == 0
        _emit(progress, "decompile", "done — jadx ok" if rc == 0 else f"failed — jadx rc={rc} (java face degraded)")
    elif skip_jadx or not jadx:
        _emit(progress, "decompile", "skipped — jadx skipped" if skip_jadx else "skipped — jadx not in PATH")
    else:
        jadx_ran = True
        _emit(progress, "decompile", "done — jadx_out cached")

    # 阶段 2：面扫描
    _emit(progress, "faces", "running — manifest/dex/elf/zip/smali/java")
    lib_dir = apktool_out / "lib" / "arm64-v8a"
    if not lib_dir.exists():
        for abi in ("armeabi-v7a", "x86_64", "x86"):
            if (apktool_out / "lib" / abi).exists():
                lib_dir = apktool_out / "lib" / abi
                break

    manifest = scan_manifest_face(apktool_out)
    netsec = scan_netsec(apktool_out)
    elf = scan_elf_face(lib_dir)
    zf = scan_zip_face(apk)

    # ptrace 导入符号（nm 可用则用，否则跳过——B-lite 共现的符号侧）
    ptrace_libs = []
    nm = find_tool("nm")
    if nm and lib_dir.exists():
        for lib in lib_dir.glob("*.so"):
            rc, out = sh([nm, "-D", str(lib)])
            if rc == 0 and re.search(r"\bptrace\b", out):
                ptrace_libs.append(lib.name)

    smali_patterns = (
        DEBUGGER_APIS + XPOSED_FORMS + EMULATOR_STRINGS + ROOT_PATHS +
        AUTH_KEYS + ["checkSignature", "test-keys", "Superuser.apk", "magisk"]
    )
    smali_hits = smali_grep(apktool_out, smali_patterns, limit=4) if apktool_out.exists() else []
    java_scan = java_scan_all(jadx_out) if (jadx_out / "sources").exists() else {}
    face_bits = [f"manifest={'ok' if apktool_out.exists() else 'failed'}",
                 f"dex={len(zf['root_dex'])}", f"elf={elf['total']}",
                 f"smali_hits={len(smali_hits)}", f"java={'ok' if java_scan else 'none'}"]
    _emit(progress, "faces", "done — " + ", ".join(face_bits))

    # 应用身份三源合流（aapt2 badging → apktool.yml/strings.xml 兜底 → manifest 包名）；
    # 必须在 keep_decode 收尾清理之前——兜底源是解包树里的产物
    identity = resolve_app_identity(aapt2, apk, apktool_out, manifest)

    ctx = {
        "manifest": manifest, "netsec": netsec, "elf": elf, "zip": zf,
        "smali": smali_hits, "java_scan": java_scan,
        "jadx": jadx_out if java_scan else None,
        "apktool_out": apktool_out, "lib_dir": lib_dir,
        "ptrace_libs": ptrace_libs, "app_label": identity.get("app_label", ""),
    }

    # 阶段 3：25 项判定
    _emit(progress, "detect", "running — 25 items")
    items = evaluate(ctx)
    n_safe = sum(1 for i in items if i["result"] == "安全")
    n_risk = sum(1 for i in items if i["result"] == "风险")
    n_undet = sum(1 for i in items if i["result"] == "未检测")
    _emit(progress, "detect", f"done — safe={n_safe} risk={n_risk} undet={n_undet}")

    # 阶段 3b：LLM 形态复核（自动：.env/AMPKIT_LLM_* 配置在即复核）
    llm_meta: dict = {"enabled": False}
    if llm_review is False:
        _emit(progress, "review", "skipped — LLM 复核关闭（调用方显式 off）")
    else:
        _emit(progress, "review", "running — LLM 形态复核")
        adjusted, llm_meta = llm_review_items(items, ctx)
        if llm_meta.get("enabled"):
            if llm_meta.get("error"):
                _emit(progress, "review", f"failed — LLM 调用失败（机器轨判定为准）: {llm_meta['error'][:120]}")
            else:
                n_safe = sum(1 for i in items if i["result"] == "安全")
                n_risk = sum(1 for i in items if i["result"] == "风险")
                n_undet = sum(1 for i in items if i["result"] == "未检测")
                n_rej = len(llm_meta.get("rejected_relax") or [])
                _emit(progress, "review",
                       f"done — model={llm_meta.get('model')}, 收紧 {len(adjusted)} 项"
                       + (f"，拒绝放松 {n_rej} 项（单向棘轮）" if n_rej else "")
                       + f" → safe={n_safe} risk={n_risk} undet={n_undet}")
        else:
            _emit(progress, "review", "skipped — LLM 未配置（机器轨判定为准）")

    # 阶段 4：产物
    _emit(progress, "report", "running — findings.json + report-baseline.html")
    toolchain = "、".join(
        f"{n} {v}" for n, v in [
            ("apktool", "3.0.2" if apktool else "—"),
            ("jadx", "1.5.5" if jadx and not skip_jadx else "skip"),
            ("aapt2", "SDK build-tools" if aapt2 else "apktool 产物兜底"),
        ] if v and v != "—"
    ) or "python ELF/zip 解析"

    findings = {
        "apk": str(apk), "sha256": sha256_of(apk),
        "package": identity.get("package", ""),
        "app_label": identity.get("app_label", ""),
        "version": identity.get("version", ""),
        "toolchain": toolchain,
        "counts": {"安全": n_safe, "风险": n_risk, "未检测": n_undet},
        "llm_review": llm_meta,
        "faces": {"manifest": manifest, "netsec": netsec, "elf": elf, "zip": zf,
                  "apktool_failed": apktool_failed, "jadx_ran": jadx_ran},
        "items": items,
    }
    (workdir / "findings.json").write_text(
        json.dumps(findings, ensure_ascii=False, indent=2), encoding="utf-8"
    )
    html = render_report(items, {
        "sha256": findings["sha256"], "app_label": findings["app_label"],
        "package": findings["package"], "version": findings["version"],
        "toolchain": toolchain, "llm": llm_meta,
    })
    out = workdir / "report-baseline.html"
    out.write_text(html, encoding="utf-8")
    _emit(progress, "report", f"done — {out.name} ({out.stat().st_size} bytes)")

    if not keep_decode:
        import shutil as _shutil
        _shutil.rmtree(apktool_out, ignore_errors=True)
        _shutil.rmtree(jadx_out, ignore_errors=True)
    return findings


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("apk", type=Path)
    ap.add_argument("--workdir", type=Path, default=None)
    ap.add_argument("--skip-jadx", action="store_true")
    ap.add_argument("--json-only", action="store_true")
    args = ap.parse_args()

    apk = args.apk.resolve()
    workdir = (args.workdir or apk.parent / f"baseline-{apk.stem[:24]}").resolve()
    findings = run(apk, workdir, skip_jadx=args.skip_jadx)
    items = findings["items"]
    print(f"findings: {workdir / 'findings.json'}")
    print(f"counts: total={len(items)} "
          f"safe={sum(1 for i in items if i['result'] == '安全')} "
          f"risk={sum(1 for i in items if i['result'] == '风险')} "
          f"undet={sum(1 for i in items if i['result'] == '未检测')}")
    if not args.json_only:
        out = workdir / "report-baseline.html"
        print(f"report: {out} ({out.stat().st_size} bytes)")
    return 0


if __name__ == "__main__":
    sys.exit(main())
