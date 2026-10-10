"""IT-01/IT-02(lite)/E2E-01(lite)/E2E-10(lite): cli → runner → matrix → report 全链。

用微夹具 APK 走真实 run_baseline()（真 pack、真 registry、真四格式渲染），
断言链级契约：37 行恒满、五档计数自洽、产物零 volatile、重放字节一致、
surfaces_used 与 pack 声明一致（IT-02）、cli 分发独立（IT-01/A7）。
"""
from __future__ import annotations

import json
import re
import zipfile
from pathlib import Path

import pytest

import ampkit_static.cli as cli
from ampkit_static.baseline import BaselineError, run_baseline
from ampkit_static.baseline.pack import BaselinePack

ROOT = Path(__file__).resolve().parent.parent


@pytest.fixture()
def apk(tmp_path: Path) -> Path:
    """非 Flutter 微夹具：assets 明文凭据 + 公钥证书（V1/3.5.6 形态的合成等价物）。"""
    path = tmp_path / "micro.apk"
    with zipfile.ZipFile(path, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
        archive.writestr("assets/config.json", json.dumps({"appSecret": "s3cr3t-value-123456"}))
        archive.writestr("assets/ag_root.cer", b"-----BEGIN CERTIFICATE-----\nMIIB\n-----END CERTIFICATE-----\n")
        # 合法 DEX 头（未加壳形态）
        archive.writestr("classes.dex", b"dex\n035\x00" + b"\x00" * 120)
    return path


@pytest.fixture(scope="module")
def pack() -> BaselinePack:
    return BaselinePack.load()


# ── E2E-01 lite：单命令出全套产物 ────────────────────────────────────────────

def test_run_baseline_produces_all_artifacts(apk: Path, tmp_path: Path):
    out = tmp_path / "out1"
    summary = run_baseline(apk, out)
    for name in ("report.md", "report.html", "report.json", "report.sarif"):
        assert (out / name).is_file(), name
    matrix = json.loads((out / "matrix.json").read_text(encoding="utf-8"))
    assert len(matrix["items"]) == 37                    # 恒 37 行，无 a/b 聚合痕迹
    assert sum(matrix["counts"].values()) == 37          # 五档计数分母 37
    assert matrix["schema_version"] == "baseline-matrix/v1"
    assert summary["counts"] == matrix["counts"]
    # §8.4：不出 % KPI（禁的是百分比数值，不是「%」字符本身——标题文案自述规则）；仍需人工计数在
    # 2.1.8：五档计数进 report.json，md 总览为三卡口径（见 _counts_line 注释）
    md = (out / "report.md").read_text(encoding="utf-8")
    assert "仍需人工" in md
    counts_section = md.split("## 检测项清单")[0]       # 总览节（含「五档计数见 report.json」句）
    assert not re.search(r"\d+(?:\.\d+)?\s*%", counts_section)
    assert "covered 率" not in counts_section


def test_matrix_json_has_no_volatile_fields(apk: Path, tmp_path: Path):
    """AD-10/验收门4：matrix.json 零时间戳零绝对路径；volatile 只进 summary.json。"""
    out = tmp_path / "out-v"
    run_baseline(apk, out)
    blob = (out / "matrix.json").read_text(encoding="utf-8")
    assert "generated_at" not in blob
    assert str(out) not in blob and str(tmp_path) not in blob
    summary_blob = (out / "summary.json").read_text(encoding="utf-8")
    assert "generated_at" in summary_blob               # volatile 收敛于此


def test_rerun_is_byte_identical(apk: Path, tmp_path: Path):
    """E2E-10 lite：同 APK 两次扫描，matrix.json 与四格式产物字节一致。"""
    out_a, out_b = tmp_path / "a", tmp_path / "b"
    run_baseline(apk, out_a)
    run_baseline(apk, out_b)
    for name in ("matrix.json", "report.md", "report.html", "report.json", "report.sarif"):
        assert (out_a / name).read_bytes() == (out_b / name).read_bytes(), name


def test_missing_apk_raises_baseline_error(tmp_path: Path):
    with pytest.raises(BaselineError):
        run_baseline(tmp_path / "nope.apk", tmp_path / "out")


def test_artifacts_self_report_code_version(apk: Path, tmp_path: Path):
    """matrix.json + summary.json 落代码版本（0b 纪律①延伸）。

    2026-09-22 I5 事故的取证痛点：产物只有 pack rev、没有代码版本，
    「文件新/进程旧」的嵌合体无法从 matrix.json 直接读出。"""
    from ampkit_static import __version__
    out = tmp_path / "out-ver"
    summary = run_baseline(apk, out)
    matrix = json.loads((out / "matrix.json").read_text(encoding="utf-8"))
    assert summary["code_version"] == __version__
    assert matrix["code_version"] == __version__
    assert summary["pack_revision"] == matrix["pack_revision"]


# ── IT-02 lite：surfaces_used 与 pack 声明一致 ───────────────────────────────

def test_surfaces_used_match_pack_declarations(apk: Path, tmp_path: Path, pack: BaselinePack):
    out = tmp_path / "out2"
    run_baseline(apk, out)
    matrix = json.loads((out / "matrix.json").read_text(encoding="utf-8"))
    for row in matrix["items"]:
        record = pack.record(row["record_id"])
        declared = set(record.evidence_surfaces)
        used = set(row["surfaces_used"]) - {"flutter_detect"}   # ctx 通道为诚实加行
        assert used <= declared, f"{row['record_id']}: {used - declared} 不在 pack 声明内"
        assert set(row["surfaces_used"]) >= declared, \
            f"{row['record_id']}: 声明面缺三态行 {declared - set(row['surfaces_used'])}"


def test_v1_shape_goes_to_chapter2(apk: Path, tmp_path: Path):
    """A1/E9 全链：appSecret 命中 → 章节②，3.3.1 矩阵行不被定案为风险。"""
    out = tmp_path / "out3"
    run_baseline(apk, out)
    report = json.loads((out / "report.json").read_text(encoding="utf-8"))
    matrix = json.loads((out / "matrix.json").read_text(encoding="utf-8"))
    assert any(v["kind"] == "credential_appsecret" for v in report["vulnerabilities"])
    row = next(i for i in matrix["items"] if i["record_id"] == "3.3.1")
    assert row["result"] != "风险"
    # 公钥证书 = safe artifact：不进章节②、不产 3.5.6 风险（§6.1 两类区分）
    row356 = next(i for i in matrix["items"] if i["record_id"] == "3.5.6")
    assert row356["result"] != "风险"
    assert not any(v["kind"] == "private_key" for v in report["vulnerabilities"])


def test_sarif_kinds_never_encode_safe_for_floor(apk: Path, tmp_path: Path):
    """E2E-04：floor/proxy/未检测行的 SARIF level 恒 none（结构上无 safe 语义）。"""
    out = tmp_path / "out4"
    run_baseline(apk, out)
    sarif = json.loads((out / "report.sarif").read_text(encoding="utf-8"))
    results = sarif["runs"][0]["results"]
    assert len(results) == 37
    assert len(sarif["runs"][0]["tool"]["driver"]["rules"]) == 37
    by_rule = {r["ruleId"]: r for r in results}
    for rid in ("3.6.1", "3.6.2", "3.6.3", "3.6.4", "3.4.4", "3.4.5"):
        assert by_rule[rid]["level"] == "none"
        assert by_rule[rid]["kind"] == "open"
    assert by_rule["3.1.7"]["kind"] == "review"
    for result in results:
        if result["kind"] in ("open", "review", "notApplicable"):
            assert result["level"] == "none"


# ── IT-01：cli 分发独立性 + 命名红线 ─────────────────────────────────────────

def test_cli_parses_baseline_subcommand(apk: Path, tmp_path: Path):
    args = cli.build_parser().parse_args(
        ["baseline", str(apk), "--output", str(tmp_path / "cli-out"), "--no-fetch-deps"])
    assert args.command == "baseline"
    assert args.apk == apk
    assert args.no_fetch_deps is True


def test_cli_main_dispatches_baseline(apk: Path, tmp_path: Path, capsys):
    import sys
    out = tmp_path / "cli-main"
    argv = ["ampkit", "baseline", str(apk), "--output", str(out)]
    old = sys.argv
    sys.argv = argv
    try:
        code = cli.main()
    finally:
        sys.argv = old
    assert code == 0
    printed = capsys.readouterr().out
    assert "baseline pack_rev=" in printed and "covered=" in printed
    assert (out / "matrix.json").is_file()


def test_cli_missing_apk_exits_2(tmp_path: Path, capsys):
    import sys
    argv = ["ampkit", "baseline", str(tmp_path / "ghost.apk"), "--output", str(tmp_path / "o")]
    old = sys.argv
    sys.argv = argv
    try:
        code = cli.main()
    finally:
        sys.argv = old
    assert code == 2
    assert "baseline input error" in capsys.readouterr().err


def test_no_compliance_naming_leak():
    """IT-01/R9：ampkit_static/compliance/ 不得存在；baseline 包公开符号无 compliance。"""
    assert not (ROOT / "ampkit_static" / "compliance").exists()
    import ampkit_static.baseline as baseline_pkg
    for name in baseline_pkg.__all__:
        assert "compliance" not in name.lower()


def test_scan_subparser_unchanged():
    """C4/A7：baseline 子命令的加入不改 scan/scan-flutter 的解析行为。"""
    args = cli.build_parser().parse_args(["scan", "x.apk", "--profile", "static-m2"])
    assert args.command == "scan" and args.profile == "static-m2"
    args = cli.build_parser().parse_args(["scan-flutter", "y.apk", "--fetch-deps"])
    assert args.command == "scan-flutter" and args.fetch_deps is True


# ── IT-05：baseline↔scan 缓存依赖（E1/R12）───────────────────────────────────

def _make_fake_scan_cache(root: Path, sha256: str) -> Path:
    scan_dir = root / "scan-x"
    (scan_dir / "stage/semgrep").mkdir(parents=True)
    (scan_dir / "stage/semgrep/results.json").write_text(json.dumps({
        "results": [{"check_id": "android.crypto-risk.ecb", "path": "src/A.java",
                     "start": {"line": 7}, "extra": {"severity": "WARNING", "message": "ECB"}}],
    }), encoding="utf-8")
    (scan_dir / "run.json").write_text(json.dumps({"artifact": {"sha256": sha256}}),
                                       encoding="utf-8")
    return scan_dir


def test_it05_scan_cache_present_jadx_semgrep_success(tmp_path: Path):
    """①缓存存在 → jadx_semgrep success，且事实来自缓存（baseline 不自跑
    jadx/semgrep——本面结构上无 run_process 调用，A6）。"""
    import hashlib
    apk = tmp_path / "cached.apk"
    with zipfile.ZipFile(apk, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
        archive.writestr("assets/k.p12", b"\x30\x82fake-pkcs12")
    sha = hashlib.sha256(apk.read_bytes()).hexdigest()
    cache = _make_fake_scan_cache(tmp_path / "scanout", sha)
    out = tmp_path / "out-it05a"
    run_baseline(apk, out, cache_dir=cache)
    matrix = json.loads((out / "matrix.json").read_text(encoding="utf-8"))
    assert matrix["surface_states"]["jadx_semgrep"] == "success"
    row = next(i for i in matrix["items"] if i["record_id"] == "3.3.2")
    assert row["surfaces_used"]["jadx_semgrep"] == "success"


def test_it05_cache_missing_positive_hit_unblocked(tmp_path: Path):
    """②缓存缺失 → jadx_semgrep failed + 可操作 hint；**正面命中不受阻塞**
    （样例按计划用 3.5.6：apk_zip 命中私钥即风险，不经 jadx_semgrep）。"""
    apk = tmp_path / "nocache.apk"
    with zipfile.ZipFile(apk, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
        archive.writestr("assets/client.p12", b"\x30\x82fake-pkcs12")
    out = tmp_path / "out-it05b"
    run_baseline(apk, out)
    matrix = json.loads((out / "matrix.json").read_text(encoding="utf-8"))
    assert matrix["surface_states"]["jadx_semgrep"] == "failed"
    row356 = next(i for i in matrix["items"] if i["record_id"] == "3.5.6")
    assert row356["result"] == "风险"          # 正面命中任一面即定案（§6.7）
    assert row356["conclusion_direction"] == "positive_hit"
    # 依赖 jadx_semgrep 的负面结论被拦（诚实降级）
    row332 = next(i for i in matrix["items"] if i["record_id"] == "3.3.2")
    assert row332["result"] in ("未检测", "无法确定")


# ── IT-07 / E2E-06：非 Flutter 旅程（C5）─────────────────────────────────────

def test_it07_non_flutter_full_report_no_dart_blockers(tmp_path: Path):
    """非 Flutter 样本：37 行照出；dart/pub = not_applicable（非 failed）；
    **任何行不因这两面判未检测**（完成标准 12 集成级复证）。"""
    apk = tmp_path / "java-only.apk"
    with zipfile.ZipFile(apk, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
        archive.writestr("classes.dex", b"dex\n035\x00" + b"\x00" * 120)
    out = tmp_path / "out-it07"
    run_baseline(apk, out)
    matrix = json.loads((out / "matrix.json").read_text(encoding="utf-8"))
    assert len(matrix["items"]) == 37
    assert matrix["surface_states"]["dart_surface"] == "not_applicable"
    assert matrix["surface_states"]["pub_deps"] == "not_applicable"
    for row in matrix["items"]:
        reason = row["reason"] or ""
        # C5 破坏的精确形态：面**状态**（NA 被当 failed/未运行）或 W2/W4 挡了负面。
        # detector 成熟度申报（INCOMPLETE_CRITERIA 文本提到层名）不是 C5 问题。
        for blocker in ("面 dart_surface", "面 pub_deps",
                        "W2_dart_unobfuscated", "W4_deps_reachable"):
            assert blocker not in reason, \
                f"{row['record_id']} 因 dart/pub 面状态被挡（C5 破坏）: {blocker}"
        # 三态字段同样不得把 NA 记成 failed
        for sid, state in row["surfaces_used"].items():
            if sid in ("dart_surface", "pub_deps"):
                assert state == "not_applicable"
    # 3.7.5 G3 翻转：非 Flutter → 不再是 not_applicable 档（covered 路径，
    # 微夹具无 .so → elf NA → W3 不满足 → 诚实未检测，但档位已翻转）
    row375 = next(i for i in matrix["items"] if i["record_id"] == "3.7.5")
    assert row375["tier"] != "not_applicable"
    assert "G3_not_flutter" in row375["degradations"]


# ── E2E-13：加壳 APK 旅程（G2 退化链 + 双源判壳 + 正面命中不受阻）────────────

def test_e2e13_packed_apk_journey(tmp_path: Path):
    """B4 形态（夹具脚本同源字节）：非法 DEX 魔数 + 壳 .so 名 → 双源判壳。
    3.1.3 = 安全（hit_is_safe 正面命中，任一面即定案）且**任何情况下不判风险**；
    G2 全局申报；DEX 面记录未检测；apk_zip 面正面命中（私钥）不受阻。"""
    apk = tmp_path / "B4-packed.apk"
    with zipfile.ZipFile(apk, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
        archive.writestr("classes.dex", b"\xcf\x77\x4c\xc7" + b"\x00" * 124)
        archive.writestr("lib/arm64-v8a/libDexHelper.so", b"\x7fELF" + b"\x00" * 200)
        archive.writestr("assets/client.p12", b"\x30\x82fake-pkcs12")
    out = tmp_path / "out-e2e13"
    run_baseline(apk, out)
    matrix = json.loads((out / "matrix.json").read_text(encoding="utf-8"))
    items = {i["record_id"]: i for i in matrix["items"]}

    row313 = items["3.1.3"]
    assert row313["result"] == "安全"                    # 壳特征命中 = hit_is_safe 正面
    assert row313["conclusion_direction"] == "positive_hit"
    assert any(h["kind"] == "packer_detected" for h in row313["hits"])
    assert row313["result"] != "风险"                     # 未知壳也不得判风险（E2E-13 变体）

    declared = {d["id"] for d in matrix["degradation_declarations"]}
    assert "G2_packed" in declared                        # 退化申报不静默（§6.3）

    assert items["3.5.6"]["result"] == "风险"             # apk_zip 正面命中不受 G2 阻塞
    assert items["3.3.2"]["result"] in ("未检测", "无法确定")  # DEX 面记录诚实降级


# ── E2E-01 补充：真实签名的合成 Flutter APK（B1 形态，prototype 夹具）────────

PROTOTYPE_APK = ROOT / "prototype/flutter-methodchannel/apks/safe.apk"


@pytest.mark.skipif(not PROTOTYPE_APK.is_file(), reason="prototype 夹具 APK 未入库")
def test_e2e01_on_synthetic_flutter_apk(tmp_path: Path):
    """B1 形态冒烟：真实签名的合成 Flutter AOT APK 上全链无崩溃、37 行、
    产物齐、flutter 面按快照实况出三态（本机无 aapt2/apksigner → 诚实 failed）。"""
    out = tmp_path / "out-b1"
    summary = run_baseline(PROTOTYPE_APK, out)
    assert sum(summary["counts"].values()) == 37
    for name in ("report.md", "report.html", "report.json", "report.sarif", "matrix.json"):
        assert (out / name).is_file(), name
    matrix = json.loads((out / "matrix.json").read_text(encoding="utf-8"))
    assert matrix["apk_sha256"] == summary["apk_sha256"]
    # Flutter 样本：dart_surface 不得是 not_applicable
    assert matrix["surface_states"].get("dart_surface") in ("success", "failed")


# ── IT-04：pack 驱动完整性（改清单 → 判定随之变化，无硬编码旁路）─────────────

def test_it04_pack_literal_change_flips_detection(tmp_path: Path):
    """R10①/D19：把 3.1.9 的 su_paths 整表换成哨兵字面量 → detector 只命中
    哨兵、不再消费原清单首项 —— 证明判据内容零硬编码，非开发者改 pack 即生效。"""
    from ampkit_static.baseline.context import SampleContext, ScanCacheProbe, Toolchain
    from ampkit_static.baseline.detectors import detect
    from ampkit_static.baseline.pack import DEFAULT_PACK_PATH
    from ampkit_static.baseline.surfaces import SurfaceResult
    from ampkit_static.flutter.flutter_detect import FlutterTarget

    sentinel = "/data/ampkit-it04-sentinel/su"
    cfg = json.loads(DEFAULT_PACK_PATH.read_text(encoding="utf-8"))
    for record in cfg["items"]:
        if record["id"] == "3.1.9":
            record["detectors"]["su_paths"] = [sentinel]
    mutated = tmp_path / "mutated-pack.json"
    mutated.write_text(json.dumps(cfg, ensure_ascii=False), encoding="utf-8")
    mutated_pack = BaselinePack.load(mutated)

    apk = tmp_path / "it04.apk"
    with zipfile.ZipFile(apk, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
    ctx = SampleContext(
        apk=apk, apk_sha256="0" * 64, tools=Toolchain(paths={}, versions={}),
        flutter=FlutterTarget(is_flutter=False, snapshot_flags={}),
        scan_cache=ScanCacheProbe.missing(), workdir=tmp_path,
    )
    # smali 面同时报告哨兵与原清单首项的命中——detector 只应消费 pack 现行清单
    smali = SurfaceResult(
        surface_id="smali", state="success",
        facts={"decompile_ok": True, "literal_matches": {
            sentinel: [{"loc": "smali/a.smali:1", "ownership": "first_party", "domain": "string"}],
            "/system/bin/su": [{"loc": "smali/b.smali:2", "ownership": "first_party", "domain": "string"}],
        }, "dead_classes": []},
        scope={"truncated_classes": []},
    )
    outcome = detect(mutated_pack.record("3.1.9"), {"smali": smali}, ctx)
    evidence = " ".join(h.evidence_ref for h in outcome.live_hits)
    assert sentinel in evidence                 # 新清单生效
    assert "/system/bin/su" not in evidence     # 旧清单不再被消费（无硬编码旁路）


# ── 架构守护（对抗性审计的收敛项，防回潮）────────────────────────────────────

def test_chapter2_severity_kinds_are_registered():
    """Hit.kind 词汇漂移防线：report 的 severity 映射不得用未登记 kind。"""
    from ampkit_static.baseline.detectors import KNOWN_HIT_KINDS
    from ampkit_static.baseline.report import _CHAPTER2_SEVERITY
    assert set(_CHAPTER2_SEVERITY) <= KNOWN_HIT_KINDS


def test_scope_class_hints_cover_every_pack_scope_string(pack: BaselinePack):
    """SCOPE_CLASS_HINTS 脆性守护：pack 全部 scope/file_targets 串都必须能
    派生内容类。新增 scope 形态悄悄漏配 = W6 失真（binary_content 静默变
    可关闭），本测试是 hint 表 ↔ pack 数据的 round-trip 防线。"""
    from ampkit_static.baseline.detectors import _SCOPE_CLASS_HINTS, _iter_scope_strings
    for record in pack.records:
        for scope_string in _iter_scope_strings(record):
            assert any(hint in scope_string for hint, _ in _SCOPE_CLASS_HINTS), \
                f"{record.item_id}: scope 串 {scope_string!r} 无内容类映射（补 hint 或改 pack 措辞）"


def test_surfaces_never_import_context_at_runtime():
    """import 纪律（context.py docstring）：surfaces 对 context 只允许
    TYPE_CHECKING 引用 —— runtime import 会闭合 context↔surfaces 环。"""
    import ast
    surfaces_dir = ROOT / "ampkit_static" / "baseline" / "surfaces"
    for path in sorted(surfaces_dir.glob("*.py")):
        tree = ast.parse(path.read_text(encoding="utf-8"))
        guarded: set[int] = set()
        for node in ast.walk(tree):
            if isinstance(node, ast.If):
                test = node.test
                is_tc = (isinstance(test, ast.Name) and test.id == "TYPE_CHECKING") or \
                        (isinstance(test, ast.Attribute) and test.attr == "TYPE_CHECKING")
                if is_tc:
                    for sub in ast.walk(node):
                        if isinstance(sub, (ast.Import, ast.ImportFrom)):
                            guarded.add(id(sub))
        for node in ast.walk(tree):
            if isinstance(node, ast.ImportFrom) and id(node) not in guarded:
                assert "baseline.context" not in (node.module or ""), \
                    f"{path.name}: runtime import of context（环风险，改 TYPE_CHECKING）"


def test_ownership_marker_single_source():
    """ownership 字符串协议单一事实源：smali 生产、matrix/report 消费同一常量。"""
    from ampkit_static.baseline import detectors
    from ampkit_static.baseline.surfaces import THIRD_PARTY_MARKER, smali_ownership
    assert detectors.THIRD_PARTY_MARKER is THIRD_PARTY_MARKER
    classified = smali_ownership.classify_path_ownership("com.tencent.mm.X", "cn.gov.zcy.app")
    assert classified.startswith(THIRD_PARTY_MARKER)
    assert detectors.is_third_party(classified)


def test_hit_ownership_never_crosses_files(apk: Path, tmp_path: Path):
    """BT-IT-01（tripwire）：任何 Hit 的 third_party 归属标注必须能在其 location
    路径里找到对应前缀 —— 浙里报 c9a7f6 实锤的跨文件错标（一方文件被盖
    third_party:androidx）在此形态下必炸。微夹具无 absence 命中时本断言空转，
    真覆盖由 BT-UT-01/02（合成）与 BT-E2E-05（真样本）承担。"""
    out = tmp_path / "out-own"
    run_baseline(apk, out)
    matrix = json.loads((out / "matrix.json").read_text(encoding="utf-8"))
    assert sum(matrix["counts"].values()) == 37
    for item_ in matrix["items"]:
        for hit in item_["hits"]:
            own = hit.get("ownership", "unknown")
            if own.startswith("third_party:"):
                prefix_path = "/" + own.split(":", 1)[1].replace(".", "/") + "/"
                assert prefix_path in "/" + hit["location"], (
                    f"{item_['record_id']}: 归属 {own} 与命中位置 {hit['location']} 矛盾"
                    f"（跨文件错标形态，B1）"
                )
