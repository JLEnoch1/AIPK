"""UT-04：smali_ownership 面（动作2 归属 + 动作3 死代码 + 字面量匹配机制）。

树分析用手工 smali 微夹具（无需 apktool，slice1 模式）；exec 层测工具缺失
与反编译失败（W1/G2 双源信号）；detector 层测 presence 清单求值（UT-04e）。
"""
from __future__ import annotations

import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline.context import SampleContext, ScanCacheProbe, Toolchain
from ampkit_static.baseline.detectors import collect_literals, collect_scan_specs, detect
from ampkit_static.baseline.pack import BaselinePack
from ampkit_static.baseline.surfaces import SUCCESS, SurfaceResult
from ampkit_static.baseline.surfaces import smali_ownership
from ampkit_static.flutter.flutter_detect import FlutterTarget

APP = "cn.gov.zcy.app"

MANIFEST = f"""<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android" package="{APP}">
  <application android:label="x">
    <activity android:name=".MainActivity"/>
    <receiver android:name="com.netease.nis.push.PushReceiver"/>
  </application>
</manifest>
"""

MAIN_SMALI = f""".class public L{APP.replace('.', '/')}/MainActivity;
.super Landroid/app/Activity;
.method onCreate()V
    const-string v0, "/system/bin/su"
    new-instance v1, L{APP.replace('.', '/')}/Helper;
    invoke-direct {{v1}}, L{APP.replace('.', '/')}/Helper;-><init>()V
.end method
"""

HELPER_SMALI = f""".class public L{APP.replace('.', '/')}/Helper;
.super Ljava/lang/Object;
"""

DEAD_INNER_SMALI = f""".class public L{APP.replace('.', '/')}/ZcyWebView$a;
.super Landroid/webkit/WebViewClient;
.method public onReceivedSslError()V
    invoke-virtual {{p2}}, Landroid/webkit/SslErrorHandler;->proceed()V
.end method
"""

DBG_SMALI = f""".class public L{APP.replace('.', '/')}/Dbg;
.super Ljava/lang/Object;
.method check()Z
    sget-object v0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;
    invoke-static {{}}, Landroid/os/Debug;->isDebuggerConnected()Z
    move-result v1
    return v1
.end method
"""

THIRD_PARTY_SMALI = """.class public Lcom/netease/nis/wrap/a;
.super Ljava/lang/Object;
.method enc()V
    const-string v0, "DES"
    const-string v1, "test-keys"
.end method
"""


@pytest.fixture()
def tree(tmp_path: Path) -> Path:
    root = tmp_path / "smali-tree"
    app_dir = root / "smali" / APP.replace(".", "/")
    app_dir.mkdir(parents=True)
    (root / "AndroidManifest.xml").write_text(MANIFEST, encoding="utf-8")
    (app_dir / "MainActivity.smali").write_text(MAIN_SMALI, encoding="utf-8")
    (app_dir / "Helper.smali").write_text(HELPER_SMALI, encoding="utf-8")
    (app_dir / "ZcyWebView$a.smali").write_text(DEAD_INNER_SMALI, encoding="utf-8")
    (app_dir / "Dbg.smali").write_text(DBG_SMALI, encoding="utf-8")
    tp_dir = root / "smali_classes2" / "com" / "netease" / "nis" / "wrap"
    tp_dir.mkdir(parents=True)
    (tp_dir / "a.smali").write_text(THIRD_PARTY_SMALI, encoding="utf-8")
    return root


@pytest.fixture(scope="module")
def pack() -> BaselinePack:
    return BaselinePack.load()


LITERALS = {
    "/system/bin/su", "android.os.Debug.isDebuggerConnected",
    "Build.FINGERPRINT", "DES", "test-keys",
}


# ── analyze_tree（纯函数，手工树）────────────────────────────────────────────

def test_literal_matches_both_domains(tree: Path):
    facts = smali_ownership.analyze_tree(tree, LITERALS)
    matches = facts["literal_matches"]
    # A 域：const-string 内容
    su = matches["/system/bin/su"]
    assert su and su[0]["ownership"] == "first_party" and su[0]["domain"] == "string"
    # B 域：点号字面量 → smali 引用形态
    dbg = matches["android.os.Debug.isDebuggerConnected"]
    assert dbg and dbg[0]["domain"] == "ref" and "Dbg.smali" in dbg[0]["loc"]
    fp = matches["Build.FINGERPRINT"]
    assert fp and fp[0]["domain"] == "ref"
    # 行号出现在 ref 域 loc
    assert ":4" in dbg[0]["loc"] or ":" in dbg[0]["loc"]


def test_ownership_annotation_not_filtering(tree: Path):
    """UT-04a：三方 SDK 内的 DES 命中保留并标注归属，绝不被丢弃（§6.6，
    默安 3.3.2 假阳性成因的反面：标注了才不会把「全在三方」吃成「安全」）。"""
    facts = smali_ownership.analyze_tree(tree, LITERALS)
    des = facts["literal_matches"]["DES"]
    assert des, "DES 命中不得被归属过滤丢弃"
    assert des[0]["ownership"] == "third_party:com.netease"
    census = facts["ownership_census"]
    assert census["first_party"] == 4
    assert census["third_party"] == {"com.netease": 1}


def test_dead_class_graph(tree: Path):
    """UT-04b：ZcyWebView$a（无 new-instance 引用）死；Helper（被 new-instance）
    与 MainActivity（manifest 组件，框架实例化）活。"""
    facts = smali_ownership.analyze_tree(tree, LITERALS)
    dead = facts["dead_classes"]
    assert f"{APP.replace('.', '/')}/ZcyWebView$a" in dead
    assert f"{APP.replace('.', '/')}/Helper" not in dead
    assert f"{APP.replace('.', '/')}/MainActivity" not in dead
    # 相对名 .MainActivity 经 manifest 解析进活集
    assert facts["package"] == APP


def test_short_token_not_matched_in_code_domain(tree: Path):
    """「DES」只在 const-string 内容域匹配 —— 若误入全文域，会命中
    `Ljavax/crypto/Cipher;->…DES…` 之外的描述性文本；两域分离是 hit_is_safe
    假「安全」的防线（模块 docstring）。"""
    facts = smali_ownership.analyze_tree(tree, {"DES"})
    assert all(m["domain"] == "string" for m in facts["literal_matches"]["DES"])


# ── 归属分类（THIRD_PARTY_PREFIXES 只读复用，UT-04c）─────────────────────────

def test_classify_path_ownership_uses_shared_prefixes():
    assert smali_ownership.classify_path_ownership("com.netease.nis.a.B", APP) == "third_party:com.netease"
    assert smali_ownership.classify_path_ownership(f"{APP}.MainActivity", APP) == "first_party"
    assert smali_ownership.classify_path_ownership("org.unknown.lib.X", APP) == "unknown"


def test_third_party_prefixes_imported_not_copied():
    """UT-04c：清单从 report_admission import，不复制。"""
    from ampkit_static import report_admission
    assert smali_ownership.THIRD_PARTY_PREFIXES is report_admission.THIRD_PARTY_PREFIXES


# ── literal_match_forms（形态生成机制）───────────────────────────────────────

def test_literal_forms():
    a, b = smali_ownership.literal_match_forms("android.os.Debug.isDebuggerConnected")
    assert a == ["android.os.Debug.isDebuggerConnected"]
    assert "Debug;->isDebuggerConnected" in b
    assert "android/os/Debug;->isDebuggerConnected" in b
    a, b = smali_ownership.literal_match_forms("/system/bin/su")
    assert a == ["/system/bin/su"] and b == []     # 路径不生成引用形态
    a, b = smali_ownership.literal_match_forms("Build.FINGERPRINT")
    assert "Build;->FINGERPRINT" in b


# ── exec 层 ──────────────────────────────────────────────────────────────────

def make_ctx(apk: Path, tmp_path: Path, tools: dict | None = None,
             specs: dict | None = None) -> SampleContext:
    return SampleContext(
        apk=apk, apk_sha256="ab" * 32,
        tools=Toolchain(paths=tools or {}, versions={}),
        flutter=FlutterTarget(is_flutter=False, snapshot_flags={}),
        scan_cache=ScanCacheProbe.missing(), workdir=tmp_path / "stage",
        scan_specs=specs or {},
    )


@pytest.fixture()
def apk(tmp_path: Path) -> Path:
    path = tmp_path / "mini.apk"
    with zipfile.ZipFile(path, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
    return path


def test_missing_apktool_is_failed(apk: Path, tmp_path: Path):
    ctx = make_ctx(apk, tmp_path, tools={"apktool": None})
    result = smali_ownership.scan_smali(ctx)
    assert result.state == "failed"
    assert "DEC-032" in result.errors[0]


def test_decode_failure_sets_decompile_ok_false(apk: Path, tmp_path: Path,
                                                monkeypatch: pytest.MonkeyPatch):
    """UT-04d：apktool 反编译失败 → decompile_ok=False（W1 false + G2 双源），
    面 failed 不静默。"""
    fake_tool = tmp_path / "fake-apktool"
    fake_tool.write_text("#!/bin/sh\n", encoding="utf-8")
    ctx = make_ctx(apk, tmp_path, tools={"apktool": fake_tool})
    ctx.workdir.mkdir(parents=True, exist_ok=True)
    monkeypatch.setattr(smali_ownership, "run_process",
                        lambda *a, **k: {"exit_code": 1, "stdout": "", "stderr": "brut error"})
    result = smali_ownership.scan_smali(ctx)
    assert result.state == "failed"
    assert result.facts["decompile_ok"] is False


def test_cached_tree_skips_apktool(tree: Path, apk: Path, tmp_path: Path,
                                   monkeypatch: pytest.MonkeyPatch):
    """marker 缓存：二次跑不重调 apktool（可重放 + IT 层预构建缓存的前提）。"""
    fake_tool = tmp_path / "fake-apktool"
    fake_tool.write_text("#!/bin/sh\n", encoding="utf-8")
    ctx = make_ctx(apk, tmp_path, tools={"apktool": fake_tool},
                   specs={"smali": frozenset(LITERALS)})
    # 预置缓存树（模拟首次成功反编译）
    cached = ctx.workdir / f"smali-{ctx.apk_sha256[:12]}"
    cached.parent.mkdir(parents=True, exist_ok=True)
    import shutil
    shutil.copytree(tree, cached)
    (cached / ".decompile-ok").write_text("ok\n", encoding="utf-8")

    def _boom(*a, **k):
        raise AssertionError("apktool must not run on cache hit")

    monkeypatch.setattr(smali_ownership, "run_process", _boom)
    result = smali_ownership.scan_smali(ctx)
    assert result.state == SUCCESS
    assert result.scope["apktool_decode"] == "cached"
    assert result.facts["decompile_ok"] is True
    assert "/system/bin/su" in result.facts["literal_matches"]


# ── detector 层：presence 清单求值（UT-04e）──────────────────────────────────

def test_presence_evaluator_consumes_literal_matches(pack: BaselinePack, apk: Path, tmp_path: Path):
    """pack 清单命中 → Hit（含归属透传）；detector 不做 R10④ 降级（那是 matrix 的门）。"""
    ctx = make_ctx(apk, tmp_path)
    record = pack.record("3.1.9")
    smali_result = SurfaceResult(
        surface_id="smali", state=SUCCESS,
        facts={"decompile_ok": True, "literal_matches": {
            "/system/bin/su": [{"loc": "smali/cn/gov/zcy/app/Root.smali:12",
                                "ownership": "first_party", "domain": "string"}],
        }},
        scope={"truncated_classes": []},
    )
    outcome = detect(record, {"smali": smali_result}, ctx)
    hits = outcome.live_hits
    assert any(h.kind == "presence_literal" and h.ownership == "first_party" for h in hits)
    # 命中字面量确实来自 pack 清单（判据零硬编码，IT-04 的单元级形态）
    assert any("/system/bin/su" in h.evidence_ref for h in hits)


def test_presence_zero_hits_is_empty_not_risk(pack: BaselinePack, apk: Path, tmp_path: Path):
    """R10④ 前提：0 命中 → detector 只交空观察；「降未检测而非风险」由 matrix 判。"""
    ctx = make_ctx(apk, tmp_path)
    record = pack.record("3.1.9")
    smali_result = SurfaceResult(surface_id="smali", state=SUCCESS,
                                 facts={"decompile_ok": True, "literal_matches": {}},
                                 scope={"truncated_classes": []})
    assert detect(record, {"smali": smali_result}, ctx).live_hits == []


# ── scan_specs 收集（判据注入）───────────────────────────────────────────────

def test_collect_scan_specs_is_pack_driven_and_phase_gated(pack: BaselinePack):
    specs = collect_scan_specs(pack, 1)
    assert "/system/bin/su" in specs["smali"]              # 3.1.9 清单进注入集
    assert "TracerPid" in specs["smali"]                   # 3.1.4 native_side
    # 期2/3 记录的字面量不混入当期注入集（taint/semantic 记录声明面不在扫描面表）
    assert len(specs["smali"]) > 50


def test_collect_literals_skips_rule_scalars(pack: BaselinePack):
    """标量值是规则描述（如 combination_rule），不进匹配清单。"""
    literals = collect_literals(pack.record("3.1.6").detectors)
    assert "ptrace" in literals
    assert all(isinstance(x, str) for x in literals)
    # 规则描述文本（含空格的长句）不是清单字面量 —— 来自 list 的才收
    assert not any(" " in lit and len(lit) > 60 for lit in literals)


# ── detector 层：pattern（3.3.2 归属标注 / 3.5.5 死代码合取）+ absence（3.2.3）──

def _smali_result(literal_matches: dict, dead: list[str]) -> SurfaceResult:
    return SurfaceResult(
        surface_id="smali", state=SUCCESS,
        facts={"decompile_ok": True, "literal_matches": literal_matches,
               "dead_classes": dead},
        scope={"truncated_classes": []},
    )


def test_pattern_332_annotates_third_party_not_filters(pack: BaselinePack, apk: Path, tmp_path: Path):
    """UT-04a 全链：DES 命中全在三方 SDK → Hit 保留 + ownership 标注（默安
    3.3.2 假阳性成因：命中被归属吃掉判「安全」是本项目要防的沉默错误）。"""
    ctx = make_ctx(apk, tmp_path)
    smali = _smali_result({
        "DES": [
            {"loc": "smali_classes3/com/netease/nis/sdk/ru4.smali:88",
             "ownership": "third_party:com.netease", "domain": "string"},
            {"loc": "smali_classes2/com/google/zxing/common/Enc.smali:12",
             "ownership": "third_party:com.google.", "domain": "string"},
        ],
    }, dead=[])
    outcome = detect(pack.record("3.3.2"), {"smali": smali}, ctx)
    hits = outcome.live_hits
    assert len(hits) == 2
    assert all(h.ownership.startswith("third_party:") for h in hits)
    assert any("ru4.smali" in h.location for h in hits)   # findings U5 一手形态


def test_pattern_355_dead_live_conjunction(pack: BaselinePack, apk: Path, tmp_path: Path):
    """UT-04b 全链：ZcyWebView$a（死，标注）vs HXWebViewClient（活，定案）。
    文件级合取：同文件 onReceivedSslError ∧ SslErrorHandler;->proceed。"""
    ctx = make_ctx(apk, tmp_path)
    smali = _smali_result({
        "onReceivedSslError": [
            {"loc": "smali/cn/gov/zcy/app/ZcyWebView$a.smali:20",
             "ownership": "first_party", "domain": "ref"},
            {"loc": "smali_classes4/com/hx/wv/HXWebViewClient.smali:31",
             "ownership": "third_party:com.hx", "domain": "ref"},
        ],
        "SslErrorHandler;->proceed": [
            {"loc": "smali/cn/gov/zcy/app/ZcyWebView$a.smali:22",
             "ownership": "first_party", "domain": "ref"},
            {"loc": "smali_classes4/com/hx/wv/HXWebViewClient.smali:33",
             "ownership": "third_party:com.hx", "domain": "ref"},
        ],
    }, dead=["cn/gov/zcy/app/ZcyWebView$a"])
    outcome = detect(pack.record("3.5.5"), {"smali": smali}, ctx)
    by_dead = {h.dead_code: h for h in outcome.all_hits}
    assert by_dead[True].location.endswith("ZcyWebView$a.smali")     # 死代码仅标注
    assert by_dead[False].location.endswith("HXWebViewClient.smali")  # 活代码定案
    assert outcome.live_hits == [by_dead[False]]                     # gpcclient 真值 = 风险
    assert by_dead[False].ownership.startswith("third_party:")       # §6.6 标注


def test_pattern_355_single_literal_no_hit(pack: BaselinePack, apk: Path, tmp_path: Path):
    """只 override 不 proceed → 合取不成立，不产 Hit。"""
    ctx = make_ctx(apk, tmp_path)
    smali = _smali_result({
        "onReceivedSslError": [
            {"loc": "smali/com/x/Safe.smali:10", "ownership": "first_party", "domain": "ref"},
        ],
    }, dead=[])
    assert detect(pack.record("3.5.5"), {"smali": smali}, ctx).live_hits == []


def test_absence_323_conjunction(pack: BaselinePack, apk: Path, tmp_path: Path):
    """3.2.3 三条件合取：risk_apis ∧ sensitive_keys（同文件联结）∧ safe_apis
    0 命中 → Hit；保护 API 出现或两条件分居不同文件 → 无 Hit。"""
    ctx = make_ctx(apk, tmp_path)
    risky = _smali_result({
        "getSharedPreferences(": [
            {"loc": "smali/cn/gov/zcy/app/Prefs.smali:9",
             "ownership": "first_party", "domain": "ref"},
        ],
        "token": [
            {"loc": "smali/cn/gov/zcy/app/Prefs.smali:12",
             "ownership": "first_party", "domain": "string"},
        ],
    }, dead=[])
    hits = detect(pack.record("3.2.3"), {"smali": risky}, ctx).live_hits
    assert hits and hits[0].kind == "unprotected_sensitive_storage"
    assert hits[0].location.endswith("Prefs.smali")
    # 跨文件不联结：risk_api 在 A 文件、敏感键在 B 文件 → 不命中（精度下限）
    split = _smali_result({
        "getSharedPreferences(": [
            {"loc": "smali/cn/gov/zcy/app/Prefs.smali:9",
             "ownership": "first_party", "domain": "ref"},
        ],
        "token": [
            {"loc": "smali/cn/gov/zcy/app/Other.smali:3",
             "ownership": "first_party", "domain": "string"},
        ],
    }, dead=[])
    assert detect(pack.record("3.2.3"), {"smali": split}, ctx).live_hits == []
    protected = _smali_result({
        "getSharedPreferences(": [
            {"loc": "smali/cn/gov/zcy/app/Prefs.smali:9",
             "ownership": "first_party", "domain": "ref"},
        ],
        "token": [
            {"loc": "smali/cn/gov/zcy/app/Prefs.smali:12",
             "ownership": "first_party", "domain": "string"},
        ],
        "EncryptedSharedPreferences": [
            {"loc": "smali/cn/gov/zcy/app/Secure.smali:4",
             "ownership": "first_party", "domain": "ref"},
        ],
    }, dead=[])
    assert detect(pack.record("3.2.3"), {"smali": protected}, ctx).live_hits == []


def test_mechanism_literals_injected_for_355(pack: BaselinePack):
    """机制字面量（API 名，格式事实）随 scan_specs 注入，pack 无需携带。"""
    from ampkit_static.baseline.detectors import MECHANISM_LITERALS, collect_scan_specs
    specs = collect_scan_specs(pack, 1)
    assert MECHANISM_LITERALS["smali"] <= specs["smali"]


# ── F1/F2 回归守护：归档内非 root 的异形 *.dex 不得击穿本面 ──────────────────
#
# 真样本 gpcclient 4.80.1（sha256 8ee2a0bc…）：MSA OAID SDK 在
# `assets/A3AEECD8.dex` 放了一个魔数 `cf77 4cc7` 的加密 blob（配对的
# `libA3AEECD8.so` 自身被娜迦保护，内含 com/bun/miitmdid，故长得像壳）。
# apktool 会枚举归档内**任意** `*.dex` 去解码，撞上即 rc=1 整体 abort →
# smali 面 failed → 12/37 项失去负面结论能力（同一样本 covered 20 → 8，
# 账本 15 条里 5 条回归）。
#
# 为什么此前没被测到（**当时**状态）：CI 那时钉 apktool 2.9.3（会解码任意 `*.dex`）
# 但只跑夹具；09-18 的 A 路径账本跑真样本却用 dev 机的 3.0.2。11 个夹具 APK
# 全部 assets_dex=0 —— 两条门禁各覆盖一个轴，唯一会炸的交集无人测。
# ⚠️ 轴2 修复后 ci.yml:60 与 pack.sh:62 均已钉 **3.0.2**（与 dev 同行为，不解码
# 非 root `*.dex`）——本段是历史归因，不代表当前 CI/部署版本。

#: 与真样本逐字节一致（`unzip -p <apk> assets/A3AEECD8.dex | head -c 8 | xxd`）
OAID_BLOB_MAGIC = bytes.fromhex("cf774cc79b2101cd")

_B1 = Path(__file__).parent / "fixtures" / "synthetic" / "B1-flutter-clean.apk"


@pytest.fixture()
def blob_apk(tmp_path: Path) -> Path:
    """B1（入库，真 classes.dex 可解）+ 注入 assets 下的非 DEX 魔数 blob。"""
    if not _B1.is_file():
        pytest.skip(f"B1 fixture missing: {_B1.name}")
    path = tmp_path / "blob.apk"
    with zipfile.ZipFile(_B1) as src, zipfile.ZipFile(path, "w") as dst:
        for info in src.infolist():
            dst.writestr(info, src.read(info.filename))
        dst.writestr("assets/A3AEECD8.dex", OAID_BLOB_MAGIC + b"\x00" * 64)
    return path


def test_root_dex_entries_ignores_assets_blob(blob_apk: Path):
    assert smali_ownership._root_dex_entries(blob_apk) == ["classes.dex"]


def test_decode_scope_names_the_skipped_blob(blob_apk: Path):
    """W6 语义：跳过了什么必须列名（apk_zip.py:25 Never truncate silently 同一纪律）。"""
    scope = smali_ownership._dex_decode_scope(blob_apk)
    assert scope["root_dex_count"] == 1
    assert scope["non_root_dex_skipped"] == ["assets/A3AEECD8.dex"]
    assert scope["non_root_dex_skipped_truncated"] is False


def test_dex_only_rebuild_carries_no_blob(blob_apk: Path, tmp_path: Path):
    """版本无关的不变式：apktool 根本看不到 assets 下的 blob。

    这条断言不依赖 apktool 版本 —— 2.9.3 解码任意 `*.dex`、3.0.2 不解，但只要
    喂进去的归档里没有它，两者都不可能因它 abort。修复的正确性锚在这里，而不是
    锚在某个版本的行为上。
    """
    entries = smali_ownership._root_dex_entries(blob_apk)
    dest = tmp_path / "rebuilt.apk"
    smali_ownership._build_dex_only_apk(blob_apk, dest, entries)
    with zipfile.ZipFile(dest) as zf:
        names = set(zf.namelist())
    assert "classes.dex" in names
    assert not any(n.endswith(".dex") and n not in entries for n in names)
    assert "AndroidManifest.xml" in names      # analyze_tree 从这里读 package
    assert dest.stat().st_size < blob_apk.stat().st_size   # lib/*.so 未参与重建


def test_root_dex_bad_magic_is_shell_signal_with_entry_name(tmp_path: Path):
    """对照组：root DEX 自身魔数非法才是壳信号，且错误串必须带**条目名**。

    apktool 的 NotADexFile 只带魔数不带路径（`Not a valid dex magic value:
    cf 77 4c c7 9b`），运维拿到报告无法定位是哪个文件；精确归因由本面的
    `_bad_magic_entries` 承担（F5）。
    """
    apk = tmp_path / "packed.apk"
    with zipfile.ZipFile(apk, "w") as zf:
        zf.writestr("classes.dex", OAID_BLOB_MAGIC + b"\x00" * 64)
    ctx = make_ctx(apk, tmp_path, tools={"apktool": tmp_path / "unused-apktool"})
    tree, error, cached = smali_ownership._decode(ctx, tmp_path / "unused-apktool")
    assert tree is None and cached is False
    assert "classes.dex" in error            # 条目名（apktool 给不了）
    assert "cf 77 4c c7" in error            # 魔数
    assert "壳形态" in error                  # 与 assets blob 明确分流


def test_apktool_is_never_handed_the_original_apk(blob_apk: Path, tmp_path: Path,
                                                  monkeypatch: pytest.MonkeyPatch):
    """版本无关的行为守护：apktool 收到的是重建后的 dex-only APK，**不是原包**。

    为什么需要这一条：apktool 3.0.2 对含异形 blob 的整包实测 rc=0（它不解码
    非 root 的 `*.dex`），所以下面那条端到端测试**不具鉴别力** —— 旧代码也会通过。
    轴2 修复后 ci.yml:60 / pack.sh:62 也已钉 3.0.2，dev 与 CI 同行为，即端到端那条
    在哪儿都恒过；只有会解码任意 `*.dex` 的旧版（如 2.9.3）才咬人。本条断言 argv，
    任何 apktool 版本下都能挡住「又把原包直接喂回去」的回归 —— 它是这组里唯一
    有鉴别力的守护。
    """
    seen: list[list[str]] = []

    def _capture(argv, **kwargs):
        seen.append([str(a) for a in argv])
        return {"exit_code": 0, "stdout": "", "stderr": ""}

    monkeypatch.setattr(smali_ownership, "run_process", _capture)
    ctx = make_ctx(blob_apk, tmp_path, tools={"apktool": tmp_path / "fake-apktool"})
    smali_ownership.scan_smali(ctx)

    assert len(seen) == 1, f"apktool 应只被调用一次，实际 {len(seen)}"
    argv = seen[0]
    assert str(blob_apk) not in argv, "原包被直接喂给 apktool —— assets 下的 blob 会击穿本面"
    assert any(a.endswith("-dexonly.apk") for a in argv), argv


def test_scan_smali_survives_assets_blob(blob_apk: Path, tmp_path: Path):
    """端到端（**真 apktool**）：assets 下的良性 blob 不得让面 failed。

    ⚠️ 鉴别力取决于 apktool 版本：3.0.2 对整包 rc=0，本条恒过（挡不住回归）。
    钉版现状 = dev 与 CI/部署 part5 **都是 3.0.2**（ci.yml:60 / pack.sh:62，轴2 已修），
    故本条现在是「防 abort 的冒烟」而非鉴别性守护；只有降级到会解码任意 `*.dex`
    的旧版（如 2.9.3）它才咬人。版本无关的真守护见
    `test_apktool_is_never_handed_the_original_apk` 与
    `test_dex_only_rebuild_carries_no_blob`。
    """
    from ampkit_static.baseline.find_tools import find_apktool

    apktool = find_apktool()
    if apktool is None:
        pytest.skip("apktool unavailable — CI installs 3.0.2 (ci.yml:60)")
    ctx = make_ctx(blob_apk, tmp_path, tools={"apktool": apktool},
                   specs={"smali": frozenset(LITERALS)})
    result = smali_ownership.scan_smali(ctx)
    assert result.state == SUCCESS, result.errors
    assert result.facts["decompile_ok"] is True
    assert result.facts["smali_file_count"] > 0
    assert result.scope["non_root_dex_skipped"] == ["assets/A3AEECD8.dex"]
    # 重建用的临时 dex-only APK 不得残留（可重放 + 不占盘）
    leftover = ctx.workdir / f".smali-{ctx.apk_sha256[:12]}-dexonly.apk"
    assert not leftover.exists()


# ── 2.1.5 W1~W3：A 域标识符 token 词边界（test-plan-2.1.5-b3-word-boundary.md）──

NOISE_SMALI = """.class public Lcom/example/Noise;
.super Ljava/lang/Object;
.method a()V
    const-string v0, "android.media.metadata.DESCRIPTION"
    const-string v1, "assign design signature"
    const-string v2, "length engine"
    const-string v3, "DES/CBC/PKCS5Padding"
    const-string v4, "sign"
    const-string v5, "/system/bin/su_backup"
.end method
"""


@pytest.fixture()
def noise_tree(tmp_path: Path) -> Path:
    root = tmp_path / "noise-tree"
    d = root / "smali" / "com" / "example"
    d.mkdir(parents=True)
    (root / "AndroidManifest.xml").write_text(
        MANIFEST.replace(APP, "com.example"), encoding="utf-8")
    (d / "Noise.smali").write_text(NOISE_SMALI, encoding="utf-8")
    return root


def test_a_domain_identifier_tokens_use_word_boundary(noise_tree: Path):
    """W1（修复前必须红——旧语义命中数 DES=2/sign=4/eng=2，已直证）：
    DESCRIPTION 不得产 DES、design/assign/signature 不得产 sign、
    length/engine 不得产 eng —— 子串噪音出清（B3 普查实锤形态）。
    string 域 loc 是文件级，无法区分命中的是哪条 const-string → 用计数断言：
    Noise.smali 里 DES 的合法来源仅 v3（cipher spec）、sign 仅 v4（整值）。"""
    facts = smali_ownership.analyze_tree(noise_tree, {"DES", "sign", "eng"})
    matches = facts["literal_matches"]
    assert len(matches.get("DES", [])) == 1, \
        f"DES 应恰 1 命中（DES/CBC/PKCS5Padding），子串噪音会 >1：{matches.get('DES')}"
    assert len(matches.get("sign", [])) == 1, \
        f"sign 应恰 1 命中（整值 'sign'），子串噪音会 >1：{matches.get('sign')}"
    assert matches.get("eng", []) == [], "eng 不得命中 length/engine 子串"


def test_a_domain_exact_and_cipher_forms_still_match(tmp_path: Path):
    """W2（正对照，防空洞化，修复前后都绿）：词边界不得过杀——cipher spec
    （'/' 是边界）必须保持命中；整值形态由既有 tree 夹具（THIRD_PARTY_SMALI
    的 const-string "DES"）在既有用例里钉死。"""
    root = tmp_path / "cipher-tree"
    d = root / "smali" / "com" / "example"
    d.mkdir(parents=True)
    (root / "AndroidManifest.xml").write_text(
        MANIFEST.replace(APP, "com.example"), encoding="utf-8")
    (d / "C.smali").write_text(
        '.class public Lcom/example/C;\n.method a()V\n'
        '    const-string v0, "DES/CBC/PKCS5Padding"\n.end method\n',
        encoding="utf-8")
    facts = smali_ownership.analyze_tree(root, {"DES"})
    assert len(facts["literal_matches"].get("DES", [])) == 1


def test_a_domain_punctuation_tokens_keep_substring(noise_tree: Path):
    """W3（不回归对照）：含标点/路径 token 保持子串语义——'/system/bin/su'
    在 su_backup 里是合法命中（路径形态）。修复前后都绿。"""
    facts = smali_ownership.analyze_tree(noise_tree, {"/system/bin/su"})
    su = facts["literal_matches"].get("/system/bin/su", [])
    assert len(su) == 1 and su[0]["domain"] == "string"
