"""UT-05/UT-06(+jadx 单测面)：dart_surface / pub_deps 薄封装 + jadx_semgrep 缓存面。

只读契约（UT-05a）由 IT-11 的 git-diff 断言守（本文件不重复）；此处测行为：
三态（not_applicable vs failed，UT-05f）、G1/G4 退化、动作6 敏感日志合取
（判据在 pack、机制在面、合取在 detector）、脱敏红线（UT-14d）、E1 缓存
缺失的诚实 failed + hint。
"""
from __future__ import annotations

import json
import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline.context import SampleContext, ScanCacheProbe, Toolchain
from ampkit_static.baseline.detectors import detect
from ampkit_static.baseline.pack import BaselinePack
from ampkit_static.baseline.surfaces import FAILED, NOT_APPLICABLE, SUCCESS
from ampkit_static.baseline.surfaces import dart_surface, jadx_semgrep, pub_deps
from ampkit_static.flutter.surface_extract import DartDependency, DartSurface

LIBAPP = b"ELFHDR\x00/system/bin/su\x00flutter_jailbreak_detection\x00https://api.example.com/v1\x00"


@pytest.fixture(scope="module")
def pack() -> BaselinePack:
    return BaselinePack.load()


@pytest.fixture()
def flutter_apk(tmp_path: Path) -> Path:
    path = tmp_path / "flutter-mini.apk"
    with zipfile.ZipFile(path, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
        archive.writestr("lib/arm64-v8a/libapp.so", LIBAPP)
    return path


def make_ctx(apk: Path, tmp_path: Path, *, sha: str, is_flutter: bool = True,
             obfuscate: bool = False, fetch_deps: bool = True,
             scan_cache: ScanCacheProbe | None = None,
             specs: dict | None = None) -> SampleContext:
    from ampkit_static.flutter.flutter_detect import FlutterTarget
    flutter = FlutterTarget(
        is_flutter=is_flutter, is_aot=is_flutter,
        is_obfuscated=obfuscate,
        abis=["arm64-v8a"] if is_flutter else [],
        libapp_paths=["lib/arm64-v8a/libapp.so"] if is_flutter else [],
        snapshot_flags={"obfuscate": obfuscate, "product": True} if is_flutter else {},
    )
    (tmp_path / "stage").mkdir(parents=True, exist_ok=True)
    return SampleContext(
        apk=apk, apk_sha256=sha, tools=Toolchain(paths={}, versions={}),
        flutter=flutter, scan_cache=scan_cache or ScanCacheProbe.missing(),
        workdir=tmp_path / "stage", fetch_deps=fetch_deps,
        scan_specs=specs or {},
    )


# ── dart_surface ─────────────────────────────────────────────────────────────

def test_dart_non_flutter_is_not_applicable(flutter_apk: Path, tmp_path: Path):
    """UT-05f：非 Flutter → not_applicable（不是 failed，C5/完成标准 12）。"""
    ctx = make_ctx(flutter_apk, tmp_path, sha="na" * 32, is_flutter=False)
    result = dart_surface.scan_dart_surface(ctx)
    assert result.state == NOT_APPLICABLE
    assert not result.blocks_negative


def test_dart_obfuscated_is_failed_g1(flutter_apk: Path, tmp_path: Path):
    """UT-05b：obfuscate=true → failed（G1），字符串池不可信。"""
    ctx = make_ctx(flutter_apk, tmp_path, sha="ob" * 32, obfuscate=True)
    result = dart_surface.scan_dart_surface(ctx)
    assert result.state == FAILED
    assert result.blocks_negative
    assert "G1" in result.errors[0]
    assert result.facts["snapshot_flags"]["obfuscate"] is True


def test_dart_extracts_literals_from_string_pool(flutter_apk: Path, tmp_path: Path):
    """UT-05c 形态：字符串池字面量匹配（presence Flutter 侧判据通路）。"""
    ctx = make_ctx(flutter_apk, tmp_path, sha="lit" * 21 + "l",
                   specs={"dart_surface": frozenset({"/system/bin/su", "flutter_jailbreak_detection"})})
    result = dart_surface.scan_dart_surface(ctx)
    assert result.state == SUCCESS
    matches = result.facts["literal_matches"]
    assert "/system/bin/su" in matches
    assert "flutter_jailbreak_detection" in matches
    assert result.facts["string_count"] > 0


def test_dart_missing_libapp_is_failed(flutter_apk: Path, tmp_path: Path):
    ctx = make_ctx(flutter_apk, tmp_path, sha="miss" * 8)
    ctx.flutter.libapp_paths.clear()      # frozen dataclass? FlutterTarget 非 frozen —— 可改
    result = dart_surface.scan_dart_surface(ctx)
    assert result.state == FAILED


# ── pub_deps ─────────────────────────────────────────────────────────────────

class _FakeFetcher:
    """PubFetcher 替身：可编排的 fetch 结果 + errors（只读契约下唯一注入点）。"""

    sources: dict[str, str | None] = {}
    fail_with: list[str] = []

    def __init__(self, *a, **k):
        self.errors = list(type(self).fail_with)

    def fetch(self, dep):
        return type(self).sources.get(dep.name)


def _ctx_with_deps(tmp_path: Path, sha: str, deps: list[DartDependency],
                   fetch_deps: bool = True) -> SampleContext:
    apk = tmp_path / "stub.apk"
    if not apk.exists():
        with zipfile.ZipFile(apk, "w") as archive:
            archive.writestr("AndroidManifest.xml", b"<manifest/>")
    surface = DartSurface(dependencies=deps, pub_cache_leaks=["leak"])
    dart_surface._SURFACE_MEMO[sha] = surface      # 绕过 zip 提取（单测边界）
    return make_ctx(apk, tmp_path, sha=sha, fetch_deps=fetch_deps)


def test_pub_non_flutter_is_not_applicable(flutter_apk: Path, tmp_path: Path):
    ctx = make_ctx(flutter_apk, tmp_path, sha="pna" * 10 + "pn", is_flutter=False)
    assert pub_deps.scan_pub_deps(ctx).state == NOT_APPLICABLE


def test_pub_no_deps_is_success_with_note(tmp_path: Path):
    """无 pub-cache 泄漏 = 无输入，非失败（W4 输入为空，matrix 判）。"""
    ctx = _ctx_with_deps(tmp_path, sha="nodeps" * 5 + "nd", deps=[])
    result = pub_deps.scan_pub_deps(ctx)
    assert result.state == SUCCESS
    assert "泄漏" in result.scope["note"]


def test_pub_offline_is_failed_g4(tmp_path: Path):
    """UT-05e（用户选择离线形态）：--no-fetch-deps → failed + G4 文案。"""
    dep = DartDependency(name="flutter_official_webview", version="2.8.7",
                         pub_host="pub.cai-inc.com", leaked_path="p")
    ctx = _ctx_with_deps(tmp_path, sha="off" * 10 + "of", deps=[dep], fetch_deps=False)
    result = pub_deps.scan_pub_deps(ctx)
    assert result.state == FAILED
    assert result.facts["offline"] is True


def test_pub_indexes_log_lines_and_records_errors(tmp_path: Path, monkeypatch: pytest.MonkeyPatch):
    """UT-05d 机制面 + UT-05e：预筛 print/log 行入索引；镜像失败进 fetch_errors。"""
    dep = DartDependency(name="flutter_official_webview", version="2.8.7",
                         pub_host="pub.cai-inc.com", leaked_path="p")
    _FakeFetcher.sources = {
        "flutter_official_webview": (
            "void a() {\n"
            "  print('🚀🚀 $data access_token=SECRET-VALUE');\n"
            "  print('hello world');\n"
            "  debugPrint('resp $res accessToken');\n"
            "}\n"
        ),
    }
    _FakeFetcher.fail_with = ["https://pub.cai-inc.com/x: 404"]
    monkeypatch.setattr(pub_deps, "PubFetcher", _FakeFetcher)
    ctx = _ctx_with_deps(tmp_path, sha="idx" * 10 + "ix", deps=[dep])
    result = pub_deps.scan_pub_deps(ctx)
    assert result.state == SUCCESS
    index = result.facts["log_call_index"]
    assert len(index) == 3                       # print×2 + debugPrint×1；'hello' 行也在（预筛是机制级）
    assert all(e["dep"] == "flutter_official_webview-2.8.7" for e in index)
    assert result.facts["fetch_errors"] and "404" in result.facts["fetch_errors"][0]
    assert result.errors                           # G4 申报不静默


def test_pub_partial_fetch_keeps_success_and_reports_unrecovered(
        tmp_path: Path, monkeypatch: pytest.MonkeyPatch):
    """G4 形态的裁决不变式：部分依赖不可达 → **state 保持 success**，只加观测。

    三条都不能破（都曾差点被"顺手修"打破，见 pub_deps.py 的 ⚠️ 注释）：
      1. state 必须仍是 success —— detectors 只在 success 时消费本面 facts，
         判 failed 会让已命中的敏感日志（正面命中）随面一起消失，违反 §6.7
         「正面命中只需一面」；
      2. `truncated` 不得因 fetch 失败而置位 —— 没有任何记录要求
         `dep_source_text` 内容类（实测 14 条声明 pub_deps 的记录 required 全为空，
         只有 3.3.1 要求别处的类），所以 truncated_classes 挡不住东西，反而绕过
         matrix 的保守阻塞分支；
      3. 未恢复数量必须落 scope（→ 报告取证面附录），不能只当附录B 脚注。
    """
    dep_ok = DartDependency(name="flutter_official_webview", version="2.8.7",
                            pub_host="pub.cai-inc.com", leaked_path="p")
    dep_bad = DartDependency(name="private_sdk", version="1.0.0",
                             pub_host="pub.cai-inc.com", leaked_path="q")
    _FakeFetcher.sources = {"flutter_official_webview": "void a() {\n  print('$token');\n}\n"}
    _FakeFetcher.fail_with = ["https://pub.cai-inc.com/private_sdk-1.0.0.tar.gz: HTTP Error 502"]
    monkeypatch.setattr(pub_deps, "PubFetcher", _FakeFetcher)
    ctx = _ctx_with_deps(tmp_path, sha="part" * 7 + "pa", deps=[dep_ok, dep_bad])

    result = pub_deps.scan_pub_deps(ctx)

    assert result.state == SUCCESS                       # 不变式 1
    assert result.facts["log_call_index"], "正面命中必须保住"
    assert result.truncated is False                     # 不变式 2
    assert "truncated_classes" not in result.scope       # 不得伪造按类阻塞
    assert result.scope["deps_unrecovered_count"] == 1   # 不变式 3（依赖数）
    assert result.scope["mirror_error_count"] == 1
    assert result.errors and "G4" in result.errors[0]    # 申报不静默


def test_unrecovered_counts_deps_not_mirror_errors(tmp_path: Path,
                                                   monkeypatch: pytest.MonkeyPatch):
    """1 个依赖级联 3 个镜像 = 3 条 error，但只算 **1** 个未恢复依赖。

    曾按 `len(fetch_errors)` 计数，把「4 个依赖失败」报成「12」——真样本
    gpcclient 4.80.1 上我据此误读过一次（对外说成「12 个私有依赖没拉到」）。
    两个量都有用，但必须分开：deps_unrecovered_count 是依赖粒度（影响面），
    mirror_error_count 是请求粒度（诊断用）。
    """
    dep = DartDependency(name="private_sdk", version="1.0.0",
                         pub_host="pub.cai-inc.com", leaked_path="p")
    _FakeFetcher.sources = {}
    _FakeFetcher.fail_with = [
        "https://pub.flutter-io.cn/…: HTTP Error 502: Bad Gateway",
        "https://pub.cai-inc.com/…: HTTP Error 502: Bad Gateway",
        "https://pub.dev/…: SSL: CERTIFICATE_VERIFY_FAILED: certificate has expired",
    ]
    monkeypatch.setattr(pub_deps, "PubFetcher", _FakeFetcher)
    ctx = _ctx_with_deps(tmp_path, sha="cnt" * 10 + "ct", deps=[dep])

    result = pub_deps.scan_pub_deps(ctx)

    assert result.scope["deps_unrecovered_count"] == 1
    assert result.scope["mirror_error_count"] == 3
    assert result.state == SUCCESS


def test_pub_overall_deadline_bounds_a_hanging_mirror(tmp_path: Path,
                                                      monkeypatch: pytest.MonkeyPatch):
    """整体 wall-clock deadline 必须兜住「对端静默不返回」的镜像。

    实测形态（2026-09-21，A 路径账本补跑）：内网镜像 TCP `ESTABLISHED`、进程 0% CPU、
    **24 分钟只耗 44 秒 CPU**；而 40 dep × 3 镜像 × per-request 4s 的理论上限才 8 分钟
    —— 说明 `PubFetcher(timeout=4.0)` 在某些 socket 阶段并未生效。PubFetcher 是只读库
    （IT-11）不能改，所以 deadline 只能在调用侧用 daemon 线程强制。
    """
    import time as _time

    class _HangFetcher:
        def __init__(self, *a, **k):
            self.errors: list[str] = []

        def fetch(self, dep):
            _time.sleep(30)          # 对端静默不返回
            return None

    monkeypatch.setattr(pub_deps, "PubFetcher", _HangFetcher)
    monkeypatch.setattr(pub_deps, "_OVERALL_FETCH_DEADLINE_SECONDS", 0.3)
    deps = [DartDependency(name=f"dep{i}", version="1.0.0",
                           pub_host="pub.cai-inc.com", leaked_path="p")
            for i in range(5)]
    ctx = _ctx_with_deps(tmp_path, sha="hang" * 8, deps=deps)

    started = _time.monotonic()
    result = pub_deps.scan_pub_deps(ctx)
    elapsed = _time.monotonic() - started

    assert elapsed < 5.0, f"整体 deadline 未生效：耗时 {elapsed:.1f}s（睡 30s 的 fetch 必须被放弃）"
    assert result.state == SUCCESS                  # 仍不翻 state（见 pub_deps 的 ⚠️ 注释）
    assert result.scope["overall_timeout"] is True
    assert result.scope["deps_not_attempted"] == 4  # 只尝试了第 1 个就触达预算
    assert result.scope["fetch_deadline_seconds"] == 0.3
    # Never truncate silently：没尝试的依赖必须进 fetch_errors → G4 照常申报
    assert any("OverallTimeout" in e for e in result.facts["fetch_errors"])
    assert result.errors and "G4" in result.errors[0]


def test_pub_fast_fetch_has_no_timeout_markers(tmp_path: Path,
                                               monkeypatch: pytest.MonkeyPatch):
    """正常拉取不得留下超时痕迹（deadline 存在 ≠ 触发）。"""
    dep = DartDependency(name="dio", version="5.4.0",
                         pub_host="pub.flutter-io.cn", leaked_path="p")
    _FakeFetcher.sources = {"dio": "void a() {}\n"}
    _FakeFetcher.fail_with = []
    monkeypatch.setattr(pub_deps, "PubFetcher", _FakeFetcher)
    ctx = _ctx_with_deps(tmp_path, sha="fast" * 8, deps=[dep])

    result = pub_deps.scan_pub_deps(ctx)

    assert "overall_timeout" not in result.scope
    assert "deps_not_attempted" not in result.scope
    assert result.scope["deps_recovered_count"] == 1


def test_pub_full_fetch_reports_no_unrecovered(tmp_path: Path, monkeypatch: pytest.MonkeyPatch):
    """全部依赖可达 → 不落 deps_unrecovered_count（无退化时不制造噪音）。"""
    dep = DartDependency(name="flutter_official_webview", version="2.8.7",
                         pub_host="pub.cai-inc.com", leaked_path="p")
    _FakeFetcher.sources = {"flutter_official_webview": "void a() {}\n"}
    _FakeFetcher.fail_with = []
    monkeypatch.setattr(pub_deps, "PubFetcher", _FakeFetcher)
    ctx = _ctx_with_deps(tmp_path, sha="full" * 7 + "fu", deps=[dep])

    result = pub_deps.scan_pub_deps(ctx)

    assert result.state == SUCCESS
    assert result.truncated is False
    assert "deps_unrecovered_count" not in result.scope
    assert result.errors == []


# ── 3.7.1 detector：pack 清单合取 + 脱敏红线 ─────────────────────────────────

def _pub_result(index: list[dict]) -> object:
    from ampkit_static.baseline.surfaces import SurfaceResult
    return SurfaceResult(surface_id="pub_deps", state=SUCCESS,
                         facts={"log_call_index": index, "fetch_errors": [],
                                "deps_declared": [], "deps_recovered": [], "offline": False},
                         scope={"truncated_classes": []})


def test_371_sensitive_log_conjunction_from_pack(pack: BaselinePack, tmp_path: Path):
    """UT-05d：print(…access_token…) 命中（默安假阴性纠正）；print('hello') 不命中。
    判据（log_apis × sensitive_vars）来自 pack，detector 只做合取。"""
    ctx = make_ctx(tmp_path / "x.apk", tmp_path, sha="371" * 10 + "37", is_flutter=True)
    pub = _pub_result([
        {"dep": "flutter_official_webview-2.8.7", "line": 44,
         "text": "print('🚀🚀🚀 $data')  // access_token=abc"},
        {"dep": "flutter_official_webview-2.8.7", "line": 9,
         "text": "print('hello')"},
    ])
    outcome = detect(pack.record("3.7.1"), {"pub_deps": pub}, ctx)
    hits = outcome.hits_by_detector["artifact_sensitive_log"]
    assert len(hits) == 1
    assert hits[0].location == "flutter_official_webview-2.8.7#L44"
    # UT-14d 脱敏红线：evidence_ref 不得含行原文/凭据值
    assert "abc" not in hits[0].evidence_ref
    assert "$data" not in hits[0].evidence_ref
    assert "access_token" in hits[0].evidence_ref      # 命中的 var token 允许（清单词）


def test_371_debuggable_detector(pack: BaselinePack, tmp_path: Path):
    from ampkit_static.baseline.surfaces import SurfaceResult
    ctx = make_ctx(tmp_path / "x.apk", tmp_path, sha="371d" * 8, is_flutter=True)
    aapt2 = SurfaceResult(surface_id="aapt2", state=SUCCESS,
                          facts={"debuggable": True, "test_only": False},
                          scope={"truncated_classes": []})
    outcome = detect(pack.record("3.7.1"), {"aapt2": aapt2}, ctx)
    kinds = [h.kind for h in outcome.hits_by_detector["config_debuggable"]]
    assert kinds == ["debuggable_true"]


# ── jadx_semgrep（E1/R12）────────────────────────────────────────────────────

def test_jadx_cache_missing_is_failed_with_hint(tmp_path: Path, flutter_apk: Path):
    ctx = make_ctx(flutter_apk, tmp_path, sha="jmiss" * 6 + "jm")
    result = jadx_semgrep.scan_jadx_semgrep(ctx)
    assert result.state == FAILED
    assert "ampkit scan" in result.errors[0]           # 可操作 hint（IT-05②）


def test_jadx_reads_scan_cache(tmp_path: Path, flutter_apk: Path):
    scan_dir = tmp_path / "scan-1"
    (scan_dir / "stage/semgrep").mkdir(parents=True)
    results = {"results": [
        {"check_id": "android.crypto-risk.ecb", "path": "src/A.java",
         "start": {"line": 10}, "extra": {"severity": "WARNING", "message": "ECB mode"}},
    ]}
    semgrep_path = scan_dir / "stage/semgrep/results.json"
    semgrep_path.write_text(json.dumps(results), encoding="utf-8")
    probe = ScanCacheProbe(found=True, scan_output=scan_dir,
                           semgrep_results=semgrep_path, jadx_sources=None, hint="")
    ctx = make_ctx(flutter_apk, tmp_path, sha="jhit" * 8, scan_cache=probe)
    result = jadx_semgrep.scan_jadx_semgrep(ctx)
    assert result.state == SUCCESS
    assert result.facts["semgrep_fact_count"] == 1
    assert result.facts["semgrep_facts"][0]["check_id"] == "android.crypto-risk.ecb"
    # 绝对路径不进 facts（AD-10 可重放）
    assert str(tmp_path) not in json.dumps(result.facts)


def test_jadx_bad_schema_is_failed(tmp_path: Path, flutter_apk: Path):
    scan_dir = tmp_path / "scan-2"
    (scan_dir / "stage/semgrep").mkdir(parents=True)
    semgrep_path = scan_dir / "stage/semgrep/results.json"
    semgrep_path.write_text('{"unexpected": true}', encoding="utf-8")
    probe = ScanCacheProbe(found=True, scan_output=scan_dir,
                           semgrep_results=semgrep_path, jadx_sources=None, hint="")
    ctx = make_ctx(flutter_apk, tmp_path, sha="jbad" * 8, scan_cache=probe)
    assert jadx_semgrep.scan_jadx_semgrep(ctx).state == FAILED


# ── UT-06：regex_eval（动作8，白名单正则安全求值）────────────────────────────

def test_endswith_leading_dot_verdicts():
    """UT-06a（V3 一手结论）：缺前导点可绕过；带前导点正确防护。"""
    from ampkit_static.baseline.surfaces.regex_eval import analyze_endswith_domain
    bypass = analyze_endswith_domain("zcygov.cn", "zcygov.cn")
    assert bypass.bypassable and bypass.matches_attacker == ["evil-zcygov.cn"]
    guarded = analyze_endswith_domain(".zcygov.cn", "zcygov.cn")
    assert not guarded.bypassable and guarded.matches_attacker == []


def test_regex_eval_refusals_are_data_not_exceptions():
    """UT-06b：解码失败 / 括号不平衡 / ReDoS 形态 → 拒绝求值并标记，不 hang 不抛。"""
    from ampkit_static.baseline.surfaces.regex_eval import (
        evaluate_whitelist_pattern, is_redos_shape,
    )
    unbalanced = evaluate_whitelist_pattern(r"^(.*\.zcygov\.cn", legit_domains=[], attacker_domains=[])
    assert unbalanced.refused and "括号" in unbalanced.refuse_reason
    redos = evaluate_whitelist_pattern(r"^(a+)+$", legit_domains=["aaa"], attacker_domains=[])
    assert redos.refused and "ReDoS" in redos.refuse_reason
    assert is_redos_shape(r"(x*)*y")
    assert not is_redos_shape(r"^https?://([^/]+\.)?zcygov\.cn$")
    bad_decode = evaluate_whitelist_pattern("[z-a]", legit_domains=[], attacker_domains=[])
    assert bad_decode.refused and "解码失败" in bad_decode.refuse_reason


def test_regex_eval_legit_pattern_passes_samples():
    from ampkit_static.baseline.surfaces.regex_eval import evaluate_whitelist_pattern
    outcome = evaluate_whitelist_pattern(
        r"^https?://([^/]+\.)?zcygov\.cn(/|$)",
        legit_domains=["https://app.zcygov.cn/api", "https://zcygov.cn"],
        attacker_domains=["https://evil-zcygov.cn", "https://zcygov.cn.evil.com"],
    )
    assert not outcome.refused
    assert len(outcome.matches_legit) == 2
    assert outcome.matches_attacker == [] and not outcome.bypassable


def test_371_window_conjunction_catches_interpolated_vars(pack: BaselinePack, tmp_path: Path):
    """真值形态（gpcclient V2）：print('🛸$res') 行内无敏感字样，
    access_token 在 ±窗口上下文（getTokenInfo 调用行）→ 仍须命中。"""
    ctx = make_ctx(tmp_path / "x.apk", tmp_path, sha="371w" * 8, is_flutter=True)
    pub = _pub_result([
        {"dep": "flutter_official_webview-2.8.7", "line": 59,
         "text": "print('🛸🛸🛸🛸🛸🛸$res');",
         "context": ["final res = await Koi.callSync('/flutter_user/getTokenInfo', params);",
                     "print('🛸🛸🛸🛸🛸🛸$res');"]},
        {"dep": "flutter_official_webview-2.8.7", "line": 9,
         "text": "print('hello');", "context": ["var x = 1;"]},
    ])
    outcome = detect(pack.record("3.7.1"), {"pub_deps": pub}, ctx)
    hits = outcome.hits_by_detector["artifact_sensitive_log"]
    assert len(hits) == 1
    assert "±窗口上下文" in hits[0].evidence_ref
    assert "🛸" not in hits[0].evidence_ref          # 脱敏红线：原文不进证据
