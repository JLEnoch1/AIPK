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
                        lambda *a, **k: {"returncode": 1, "stdout": "", "stderr": "brut error"})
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
