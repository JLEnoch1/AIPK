"""UT-02 / UT-03：aapt2_nsc + apksigner 面（exec/parse 分离，golden 文本单测）。

本机无 aapt2/apksigner（部署树有）→ 解析层用 golden 文本全测，exec 层测
「工具缺失 → failed」（错误即数据）；真工具集成由 E2E-12（部署树 runner）兜底。
detector 层（3.5.4 三口径 / 3.7.2 / 3.4.3 / 3.7.6 Janus）用合成 SurfaceResult
喂真 pack 记录 —— 不依赖任何外部工具。
"""
from __future__ import annotations

import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline.context import SampleContext, ScanCacheProbe, Toolchain
from ampkit_static.baseline.detectors import detect
from ampkit_static.baseline.matrix import (
    RESULT_RISK, RESULT_SAFE, TIER_COVERED, evaluate_all,
)
from ampkit_static.baseline.pack import BaselinePack
from ampkit_static.baseline.surfaces import SUCCESS, SurfaceResult
from ampkit_static.baseline.surfaces import aapt2_nsc, apksigner
from ampkit_static.flutter.flutter_detect import FlutterTarget

# ── golden 文本（aapt2/apksigner 真实输出形态）───────────────────────────────

BADGING = """package: name='com.example.app' versionCode='100' versionName='1.0.0' platformBuildVersionName='11' platformBuildVersionCode='30'
sdkVersion:'21'
targetSdkVersion:'30'
uses-permission: name='android.permission.INTERNET'
application-label:'Example'
"""

MANIFEST_XMLTREE = """N: android=http://schemas.android.com/apk/res/android
E: manifest (line=2)
  A: package="com.example.app" (Raw: "com.example.app")
  A: android:compileSdkVersion(0x01010573)=(type 0x10)0x1e
  E: uses-sdk (line=5)
    A: android:minSdkVersion(0x0101020c)=(type 0x10)0x15
    A: android:targetSdkVersion(0x01010270)=(type 0x10)0x1e
  E: application (line=8)
    A: android:debuggable(0x0101000f)=(type 0x12)0x0
    A: android:allowBackup(0x01010280)=(type 0x12)0x0
    A: android:networkSecurityConfig(0x01010527)=@0x7f150008
    E: provider (line=12)
      A: android:name(0x01010003)="com.example.FileProvider" (Raw: "com.example.FileProvider")
      A: android:exported(0x01010010)=(type 0x12)0xffffffff
      A: android:authorities(0x01010018)="com.example.provider" (Raw: "com.example.provider")
    E: provider (line=15)
      A: android:name(0x01010003)="com.example.ProtectedProvider" (Raw: "com.example.ProtectedProvider")
      A: android:exported(0x01010010)=(type 0x12)0xffffffff
      A: android:permission(0x01010006)="com.example.permission.READ" (Raw: "com.example.permission.READ")
    E: receiver (line=18)
      A: android:name(0x01010003)="com.example.BootReceiver" (Raw: "com.example.BootReceiver")
      E: intent-filter (line=20)
        E: action (line=21)
          A: android:name(0x01010003)="android.intent.action.BOOT_COMPLETED" (Raw: "android.intent.action.BOOT_COMPLETED")
"""

RESOURCES_DUMP = """Package Group 0 id=0x7f packageCount=1 name=com.example.app
  Package 0 id=0x7f name=com.example.app
    type 0x15 xml count=3
      resource 0x7f150000 com.example.app:xml/4a
        config (default):
          value: t=0x01 (file) res/4a.xml
      resource 0x7f150008 com.example.app:xml/4u
        config (default):
          value: t=0x01 (file) res/4u.xml
      resource 0x7f150010 com.example.app:xml/network_security_config
        config (default):
          value: t=0x01 (file) res/xml/network_security_config.xml
"""

NSC_XMLTREE = """N: android=http://schemas.android.com/apk/res/android
E: network-security-config (line=2)
  E: base-config (line=3)
    A: android:cleartextTrafficPermitted(0x01010528)=(type 0x12)0xffffffff
"""

APKSIGNER_V1V2 = """Verifies
Verified using v1 scheme (JAR signing): true
Verified using v2 scheme (APK Signature Scheme v2): true
Verified using v3 scheme (APK Signature Scheme v3): false
Number of signers: 1
Signer #1 certificate DN: CN=Example, OU=Dev, O=Example Inc, C=CN
"""

APKSIGNER_V1_ONLY = """Verifies
Verified using v1 scheme (JAR signing): true
Verified using v2 scheme (APK Signature Scheme v2): false
Verified using v3 scheme (APK Signature Scheme v3): false
Number of signers: 1
Signer #1 certificate DN: CN=Legacy, O=Legacy Inc, C=CN
"""


# ── helpers ──────────────────────────────────────────────────────────────────

@pytest.fixture(scope="module")
def pack() -> BaselinePack:
    return BaselinePack.load()


@pytest.fixture()
def apk(tmp_path: Path) -> Path:
    path = tmp_path / "mini.apk"
    with zipfile.ZipFile(path, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
    return path


def make_ctx(apk: Path, tmp_path: Path, tools: dict | None = None) -> SampleContext:
    return SampleContext(
        apk=apk, apk_sha256="0" * 64,
        tools=Toolchain(paths=tools or {}, versions={}),
        flutter=FlutterTarget(is_flutter=False, snapshot_flags={}),
        scan_cache=ScanCacheProbe.missing(), workdir=tmp_path,
    )


def sr(surface_id: str, facts: dict, state: str = SUCCESS) -> SurfaceResult:
    return SurfaceResult(surface_id=surface_id, state=state, facts=facts,
                         scope={"truncated_classes": []})


def aapt2_facts(**overrides) -> dict:
    facts = {
        "package": "com.example.app", "min_sdk": 21, "target_sdk": 30,
        "debuggable": False, "test_only": False, "allow_backup": False,
        "uses_cleartext_traffic": None,
        "exported_providers": [], "exported_receivers": [],
        "nsc": {"absent": True, "declared_ref": None, "resolved_by_resource_id": False,
                "resolved_path": None, "cleartext_global": None, "cleartext_domains": [],
                "parse_error": None},
        "resource_names_obfuscated": False,
    }
    facts.update(overrides)
    return facts


# ── UT-02 解析层（golden）────────────────────────────────────────────────────

def test_parse_badging_golden():
    parsed = aapt2_nsc.parse_badging(BADGING)
    # 2.1.8：+version_name/app_label（报告「应用」字段数据源）
    assert parsed == {
        "package": "com.example.app", "min_sdk": 21, "target_sdk": 30,
        "version_name": "1.0.0", "app_label": "Example",
    }


def test_parse_xmltree_manifest_golden():
    facts = aapt2_nsc.extract_manifest_facts(aapt2_nsc.parse_xmltree(MANIFEST_XMLTREE))
    assert facts["debuggable"] is False
    assert facts["allow_backup"] is False
    assert facts["nsc_ref"] == "0x7f150008"
    assert facts["manifest_min_sdk"] == 21
    # UT-02e: exported provider 提取（无 permission 的 + 有 permission 的）
    providers = {p["name"]: p for p in facts["exported_providers"]}
    assert "com.example.FileProvider" in providers
    assert providers["com.example.FileProvider"]["permission"] is None
    assert providers["com.example.FileProvider"]["authorities"] == "com.example.provider"
    assert "com.example.ProtectedProvider" in providers
    assert providers["com.example.ProtectedProvider"]["permission"] == "com.example.permission.READ"
    # receiver 无显式 exported 但有 intent-filter → 默认导出
    receivers = {r["name"]: r for r in facts["exported_receivers"]}
    assert receivers["com.example.BootReceiver"]["exported"] is True
    assert receivers["com.example.BootReceiver"]["has_intent_filter"] is True


def test_parse_resource_paths_and_g5_detection():
    """UT-02a 前置：资源 ID → 混淆文件路径映射（AndResGuard 937 随机名形态）。"""
    id_to_path, obfuscated = aapt2_nsc.parse_resource_paths(RESOURCES_DUMP)
    assert id_to_path["0x7f150008"] == "res/4u.xml"
    assert id_to_path["0x7f150010"] == "res/xml/network_security_config.xml"
    assert obfuscated is True   # 2/3 短名 ≥ 50% → G5 检出


def test_parse_nsc_cleartext_global():
    parsed = aapt2_nsc.parse_nsc_xmltree(aapt2_nsc.parse_xmltree(NSC_XMLTREE))
    assert parsed["cleartext_global"] is True


# ── UT-03 apksigner 解析层 ───────────────────────────────────────────────────

def test_parse_apksigner_v1v2():
    facts = apksigner.parse_apksigner_output(APKSIGNER_V1V2)
    assert facts["verified"] is True
    assert (facts["v1"], facts["v2"], facts["v3"]) == (True, True, False)
    assert facts["signer_count"] == 1
    assert facts["cert_subjects"] == ["CN=Example, OU=Dev, O=Example Inc, C=CN"]


def test_parse_apksigner_v1_only():
    facts = apksigner.parse_apksigner_output(APKSIGNER_V1_ONLY)
    assert (facts["v1"], facts["v2"], facts["v3"]) == (True, False, False)


# ── exec 层：工具缺失 → failed（错误即数据，DEC-032）─────────────────────────

def test_aapt2_missing_tool_is_failed_not_silent(apk: Path, tmp_path: Path):
    ctx = make_ctx(apk, tmp_path, tools={"aapt2": None})
    result = aapt2_nsc.scan_aapt2(ctx)
    assert result.state == "failed"
    assert "DEC-032" in result.errors[0]


def test_apksigner_missing_tool_is_failed(apk: Path, tmp_path: Path):
    ctx = make_ctx(apk, tmp_path, tools={"apksigner": None})
    assert apksigner.scan_apksigner(ctx).state == "failed"


def test_apksigner_no_scheme_lines_is_failed(apk: Path, tmp_path: Path,
                                             monkeypatch: pytest.MonkeyPatch):
    """UT-03c：apksigner 跑了但吐不出 scheme 行 → failed（3.7.6 → 未检测，不输出安全）。"""
    fake = tmp_path / "fake-apksigner"      # 占位路径，run_process 被 mock，不会执行
    fake.write_text("#!/bin/sh\n", encoding="utf-8")
    ctx = make_ctx(apk, tmp_path, tools={"apksigner": fake})
    monkeypatch.setattr(apksigner, "run_process",
                        lambda *a, **k: {"exit_code": 1, "stdout": "", "stderr": "boom"})
    result = apksigner.scan_apksigner(ctx)
    assert result.state == "failed"
    assert "no scheme lines" in result.errors[0]


# ── detector 层：3.5.4 三口径（UT-02c/d）────────────────────────────────────

def _detect(pack, rid, surfaces, ctx):
    return detect(pack.record(rid), surfaces, ctx)


def test_354_nsc_global_cleartext_hit(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    nsc = {"absent": False, "declared_ref": "0x7f150008", "resolved_by_resource_id": True,
           "resolved_path": "res/4u.xml", "cleartext_global": True,
           "cleartext_domains": [], "parse_error": None}
    outcome = _detect(pack, "3.5.4", {"aapt2": sr("aapt2", aapt2_facts(nsc=nsc))}, ctx)
    kinds = {h.kind for h in outcome.live_hits}
    assert "nsc_cleartext_global" in kinds
    # 默安 3.5.4 假阴性复现形态：经资源 ID 解析命中混淆文件名
    assert any(h.location == "res/4u.xml" for h in outcome.live_hits)


def test_354_uses_cleartext_attr_hit(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    outcome = _detect(pack, "3.5.4",
                      {"aapt2": sr("aapt2", aapt2_facts(uses_cleartext_traffic=True))}, ctx)
    assert "uses_cleartext_traffic" in {h.kind for h in outcome.live_hits}


def test_354_platform_default_both_directions(pack, apk, tmp_path):
    """UT-02d：无 NSC 时平台默认值随 minSdk 翻转，两个方向都测。"""
    ctx = make_ctx(apk, tmp_path)
    below = _detect(pack, "3.5.4",
                    {"aapt2": sr("aapt2", aapt2_facts(min_sdk=23))}, ctx)
    assert "platform_default_cleartext" in {h.kind for h in below.live_hits}
    above = _detect(pack, "3.5.4",
                    {"aapt2": sr("aapt2", aapt2_facts(min_sdk=24))}, ctx)
    assert above.live_hits == []          # minSdk≥24 无 NSC → 默认禁明文，不得产 Hit


def test_354_explicit_false_overrides_default(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    outcome = _detect(pack, "3.5.4",
                      {"aapt2": sr("aapt2", aapt2_facts(min_sdk=21,
                                                        uses_cleartext_traffic=False))}, ctx)
    assert outcome.live_hits == []


# ── detector 层：3.7.2 / 3.4.3（UT-02e）──────────────────────────────────────

def test_372_allow_backup_directions(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    off = _detect(pack, "3.7.2", {"aapt2": sr("aapt2", aapt2_facts(allow_backup=False))}, ctx)
    assert off.live_hits == []                            # gpcclient 真值形态
    on = _detect(pack, "3.7.2", {"aapt2": sr("aapt2", aapt2_facts(allow_backup=True))}, ctx)
    assert on.live_hits and on.live_hits[0].kind == "allow_backup_enabled"
    undeclared = _detect(pack, "3.7.2", {"aapt2": sr("aapt2", aapt2_facts(allow_backup=None))}, ctx)
    assert undeclared.live_hits[0].detail["inferred_from_default"] is True


def test_343_exported_provider_ownership_of_permission(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    facts = aapt2_facts(exported_providers=[
        {"name": "com.x.Open", "authorities": "com.x.o", "permission": None,
         "read_permission": None, "write_permission": None,
         "exported": True, "has_intent_filter": False},
        {"name": "com.x.Guarded", "authorities": "com.x.g", "permission": "com.x.P",
         "read_permission": None, "write_permission": None,
         "exported": True, "has_intent_filter": False},
    ])
    outcome = _detect(pack, "3.4.3", {"aapt2": sr("aapt2", facts)}, ctx)
    locations = {h.location for h in outcome.live_hits}
    assert locations == {"com.x.Open"}                      # 有 permission 的不命中


# ── detector 层：3.7.6 Janus（UT-03a/b）+ matrix 全链 ────────────────────────

def test_376_janus_conditions(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    v1v2 = {"apksigner": sr("apksigner", {"v1": True, "v2": True, "v3": False}),
            "aapt2": sr("aapt2", aapt2_facts(min_sdk=21))}
    assert _detect(pack, "3.7.6", v1v2, ctx).live_hits == []   # gpcclient 实测形态
    v1only_old = {"apksigner": sr("apksigner", {"v1": True, "v2": False, "v3": False}),
                  "aapt2": sr("aapt2", aapt2_facts(min_sdk=21))}
    hits = _detect(pack, "3.7.6", v1only_old, ctx).live_hits
    assert hits and hits[0].kind == "janus_vulnerable"
    v1only_new = {"apksigner": sr("apksigner", {"v1": True, "v2": False, "v3": False}),
                  "aapt2": sr("aapt2", aapt2_facts(min_sdk=27))}
    assert _detect(pack, "3.7.6", v1only_new, ctx).live_hits == []


def test_372_matrix_negative_can_close_with_single_surface(pack, apk, tmp_path):
    """config 记录闭环：aapt2 单面 success + allowBackup=false + W6 → 安全。"""
    ctx = make_ctx(apk, tmp_path)
    surfaces = {"aapt2": sr("aapt2", aapt2_facts(allow_backup=False))}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row = next(i for i in result.items if i.record_id == "3.7.2")
    assert row.tier == TIER_COVERED
    assert row.result == RESULT_SAFE
    assert row.absence_witness is not None


def test_376_matrix_gpcclient_shape_is_safe(pack, apk, tmp_path):
    """账本真值形态：V1✓V2✓V3✗ + minSdk21 → 3.7.6 = 安全（负面三道门全过）。"""
    ctx = make_ctx(apk, tmp_path)
    surfaces = {
        "apksigner": sr("apksigner", {"v1": True, "v2": True, "v3": False,
                                      "cert_subjects": ["CN=x"], "verified": True}),
        "aapt2": sr("aapt2", aapt2_facts(min_sdk=21)),
        "apk_zip": sr("apk_zip", {"certificates": [], "credentials": []}),
    }
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row = next(i for i in result.items if i.record_id == "3.7.6")
    assert row.tier == TIER_COVERED
    assert row.result == RESULT_SAFE


def test_376_apksigner_failed_blocks_safe(pack, apk, tmp_path):
    """UT-03c 矩阵级：apksigner failed → 3.7.6 未检测，绝不输出「安全」（§6.1）。"""
    ctx = make_ctx(apk, tmp_path)
    surfaces = {
        "apksigner": SurfaceResult.failed("apksigner", "tool unavailable"),
        "aapt2": sr("aapt2", aapt2_facts(min_sdk=21)),
        "apk_zip": sr("apk_zip", {"certificates": [], "credentials": []}),
    }
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row = next(i for i in result.items if i.record_id == "3.7.6")
    assert row.result not in (RESULT_SAFE, RESULT_RISK)
    assert row.tier == "未检测"


# ── UT-02a/b：scan_aapt2 exec 全链（mock run_process，golden 文本驱动）───────

def _mock_aapt2(monkeypatch: pytest.MonkeyPatch, resources_dump: str = RESOURCES_DUMP):
    """按 aapt2 子命令分发的 run_process 替身。"""
    def fake_run_process(cmd, **kwargs):
        joined = " ".join(str(c) for c in cmd)
        if "badging" in joined:
            stdout = BADGING
        elif "resources" in joined:
            stdout = resources_dump
        elif "xmltree" in joined and "AndroidManifest.xml" in joined:
            stdout = MANIFEST_XMLTREE
        elif "xmltree" in joined and "res/4u.xml" in joined:
            stdout = NSC_XMLTREE
        else:
            return {"exit_code": 1, "stdout": "", "stderr": f"unexpected cmd: {joined}"}
        return {"exit_code": 0, "stdout": stdout, "stderr": ""}
    monkeypatch.setattr(aapt2_nsc, "run_process", fake_run_process)


def test_scan_aapt2_resolves_nsc_by_resource_id(apk: Path, tmp_path: Path,
                                                monkeypatch: pytest.MonkeyPatch):
    """UT-02a 全链：manifest 引用 0x7f150008 → dump resources → res/4u.xml →
    xmltree 读取 cleartext=true。**不按固定文件名查找**（R2/W5）。"""
    _mock_aapt2(monkeypatch)
    fake = tmp_path / "fake-aapt2"
    fake.write_text("#!/bin/sh\n", encoding="utf-8")
    ctx = make_ctx(apk, tmp_path, tools={"aapt2": fake})
    result = aapt2_nsc.scan_aapt2(ctx)
    assert result.state == SUCCESS
    nsc = result.facts["nsc"]
    assert nsc["declared_ref"] == "0x7f150008"
    assert nsc["resolved_by_resource_id"] is True
    assert nsc["resolved_path"] == "res/4u.xml"
    assert nsc["cleartext_global"] is True
    assert result.facts["min_sdk"] == 21
    assert result.facts["resource_names_obfuscated"] is True    # G5 检出
    assert result.scope["commands"] and len(result.scope["commands"]) == 4


def test_scan_aapt2_nsc_unresolved_sets_w5_false(apk: Path, tmp_path: Path,
                                                 monkeypatch: pytest.MonkeyPatch):
    """UT-02b：资源表无该 ID → resolved=false + parse_error；面仍 success
    （manifest 事实成立，§6.7），但 W5 不满足 → 3.5.4 负面被拦。"""
    _mock_aapt2(monkeypatch, resources_dump="Package Group 0\n")   # 空资源表
    fake = tmp_path / "fake-aapt2"
    fake.write_text("#!/bin/sh\n", encoding="utf-8")
    ctx = make_ctx(apk, tmp_path, tools={"aapt2": fake})
    result = aapt2_nsc.scan_aapt2(ctx)
    assert result.state == SUCCESS                    # 非整面失败
    assert result.facts["nsc"]["resolved_by_resource_id"] is False
    assert "W5" in result.facts["nsc"]["parse_error"]
    # matrix 级：W5 不满足 → 3.5.4 witnesses 记录 False
    from ampkit_static.baseline.matrix import evaluate_all
    from ampkit_static.baseline.pack import BaselinePack
    from ampkit_static.baseline.detectors import detect
    pack = BaselinePack.load()
    surfaces = {"aapt2": result}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    matrix = evaluate_all(pack, surfaces, outcomes, ctx)
    row = next(i for i in matrix.items if i.record_id == "3.5.4")
    assert row.witnesses["W5_nsc_resolved"] is False


# ── aapt2 build-tools 37 真实渲染格式（gpcclient 首跑取证，双格式兼容）────────

BADGING_37 = """package: name='cn.gov.zcy.gpcclient' versionCode='48001000' versionName='4.80.1' platformBuildVersionName='13' platformBuildVersionCode='33' compileSdkVersion='33' compileSdkVersionCodename='13'
minSdkVersion:'21'
targetSdkVersion:'30'
uses-permission: name='android.permission.INTERNET'
"""

MANIFEST_XMLTREE_37 = """N: android=http://schemas.android.com/apk/res/android
E: manifest (line=2)
  A: package="cn.gov.zcy.gpcclient" (Raw: "cn.gov.zcy.gpcclient")
  E: application (line=202)
    A: http://schemas.android.com/apk/res/android:theme(0x01010000)=@0x7f13000a
    A: http://schemas.android.com/apk/res/android:name(0x01010003)="cn.gov.zcy.gpcclient.GPCClientApp" (Raw: "cn.gov.zcy.gpcclient.GPCClientApp")
    A: http://schemas.android.com/apk/res/android:allowBackup(0x01010280)=false
    A: http://schemas.android.com/apk/res/android:usesCleartextTraffic(0x010104ec)=true
    A: http://schemas.android.com/apk/res/android:networkSecurityConfig(0x01010527)=@0x7f150008
"""

RESOURCES_DUMP_37 = """  type 0x1f xml count=937
      () (file) res/qv.xml type=XML
    resource 0x7f150008 xml/network_security_config
      () (file) res/4u.xml type=XML
    resource 0x7f150009 xml/pangle_file_paths
      () (file) res/XN.xml type=XML
"""


def test_parse_badging_buildtools37_format():
    """新版 badging 用 minSdkVersion:'21'（非 sdkVersion）—— 首跑 min_sdk=None
    导致 3.5.4 平台默认口径失效的根因之一。"""
    parsed = aapt2_nsc.parse_badging(BADGING_37)
    # 2.1.8：versionName 在新版 package 行同样可取；无 application-label 行 → None
    assert parsed == {
        "package": "cn.gov.zcy.gpcclient", "min_sdk": 21, "target_sdk": 30,
        "version_name": "4.80.1", "app_label": None,
    }


def test_manifest_facts_buildtools37_uri_attrs():
    """build-tools 37 属性名带完整 URI 前缀、布尔裸渲染 —— local-name 匹配
    与 true/false 字面量解析（gpcclient allowBackup=false 被读成「未声明」
    → 3.7.2 假风险的根因）。"""
    facts = aapt2_nsc.extract_manifest_facts(aapt2_nsc.parse_xmltree(MANIFEST_XMLTREE_37))
    assert facts["allow_backup"] is False          # 裸 =false → False（非 None）
    assert facts["uses_cleartext_traffic"] is True # 裸 =true → True
    assert facts["nsc_ref"] == "0x7f150008"
    assert facts["debuggable"] is False


def test_resource_paths_buildtools37_format():
    """新版资源行无包前缀无尾冒号：`resource 0x7f150008 xml/name` +
    `() (file) res/4u.xml type=XML`。"""
    id_to_path, obfuscated = aapt2_nsc.parse_resource_paths(RESOURCES_DUMP_37)
    assert id_to_path["0x7f150008"] == "res/4u.xml"
    assert id_to_path["0x7f150009"] == "res/XN.xml"
    assert obfuscated is True                      # 短随机名占比 → G5 检出
