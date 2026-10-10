"""UT-14：report.py 四格式 + 21 契约字段 + 脱敏红线 + 退化声明 + IT-03 透传。"""
from __future__ import annotations

import json
import zipfile
from html.parser import HTMLParser
from pathlib import Path

import pytest

from ampkit_static.baseline import run_baseline
from ampkit_static.baseline.pack import BaselinePack

SECRET_VALUE = "s3cr3t-value-123456"

# §8.1 的 11 字段 + §8.2 的 10 字段（row schema 的验收清单，UT-14a）
# + 2.1.7/2.1.8 呈现字段（危险等级/依据——契约外补充，同 pack 零变化纪律）
CONTRACT_FIELDS_81 = (
    "编号", "名称", "风险等级", "检测结果", "检测描述", "检测依据",
    "影响说明", "整改建议", "evidence_refs", "工具输出摘要", "未检测或无法确定原因",
)
CONTRACT_FIELDS_82 = (
    "档位", "判定依据", "polarity", "evidence_surfaces_used", "conclusion_direction",
    "absence_witness", "proxy_of", "proxy_strength", "degradation", "ownership",
    "method_variant",
)
PRESENTED_FIELDS = ("危险等级", "依据")


@pytest.fixture(scope="module")
def pack() -> BaselinePack:
    return BaselinePack.load()


@pytest.fixture()
def micro_run(tmp_path: Path) -> Path:
    """微夹具（含明文凭据）跑全链，返回输出目录 —— UT-14 各测试共用形态。"""
    apk = tmp_path / "micro.apk"
    with zipfile.ZipFile(apk, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
        archive.writestr("assets/config.json", json.dumps({"appSecret": SECRET_VALUE}))
    out = tmp_path / "report-out"
    run_baseline(apk, out)
    return out


# ── UT-14a：每项 11+10 字段完备（37 行全覆盖）───────────────────────────────

def test_every_row_carries_full_contract(micro_run: Path, pack: BaselinePack):
    report = json.loads((micro_run / "report.json").read_text(encoding="utf-8"))
    rows = report["matrix"]
    assert len(rows) == 37
    for row in rows:
        missing = [k for k in (*CONTRACT_FIELDS_81, *CONTRACT_FIELDS_82, *PRESENTED_FIELDS)
                   if k not in row]
        assert not missing, f"{row.get('编号')}: 缺契约字段 {missing}"
        assert row["编号"] in {r.item_id for r in pack.records}


# ── UT-14c：四格式可解析、内容一致 ───────────────────────────────────────────

def test_four_formats_parse_and_agree(micro_run: Path):
    report = json.loads((micro_run / "report.json").read_text(encoding="utf-8"))
    sarif = json.loads((micro_run / "report.sarif").read_text(encoding="utf-8"))
    md = (micro_run / "report.md").read_text(encoding="utf-8")
    html_text = (micro_run / "report.html").read_text(encoding="utf-8")

    # md：covered 行的 finding 块（2.1.8 v6：清单/详情只列 covered）——块数 =
    # report.json matrix 档位 covered 计数（数据不裁剪：json 仍 37 行全量）
    covered = sum(1 for row in report["matrix"] if row["档位"] == "covered")
    assert md.count("### 3.") == covered
    # html：可被标准解析器完整喂入（标签闭合健全）
    parser = HTMLParser()
    parser.feed(html_text)
    parser.close()
    assert "<table>" in html_text
    # sarif：37 results + 37 rules（机器格式恒全量）
    results = sarif["runs"][0]["results"]
    assert len(results) == 37
    # 跨格式一致性：json 行结果 == sarif kind 映射（同一 ReportModel 渲染）
    from ampkit_static.baseline.report import SARIF_KIND_BY_RESULT
    by_rule = {r["ruleId"]: r for r in results}
    for row in report["matrix"]:
        kind, level = SARIF_KIND_BY_RESULT[row["检测结果"]]
        assert by_rule[row["编号"]]["kind"] == kind
        assert by_rule[row["编号"]]["level"] == level


# ── UT-14d：凭据脱敏（全部输出格式，slice1 redact 惯例的链级复证）────────────

def test_credential_value_never_emitted_in_any_format(micro_run: Path):
    for name in ("report.md", "report.html", "report.json", "report.sarif",
                 "matrix.json", "summary.json"):
        blob = (micro_run / name).read_bytes()
        assert SECRET_VALUE.encode() not in blob, f"{name} 泄露明文凭据值"


# ── UT-14e：退化声明（§6.3 无静默降级）──────────────────────────────────────

def test_degradation_section_rendered(micro_run: Path):
    """微夹具非 Flutter → G3 必命中。2.1.8 v6：清单/详情只列 covered 行，退化
    申报的机器载体 = report.json degradations（恒全量）+ covered 行内
    「命中退化」证据行（呈现侧）——never-silent 不落空。"""
    report = json.loads((micro_run / "report.json").read_text(encoding="utf-8"))
    g3 = next(d for d in report["degradations"] if d["id"] == "G3_not_flutter")
    assert g3["not_applicable_surfaces"] == ["dart_surface", "pub_deps"]
    # 呈现侧：covered 行里命中退化的必须在卡内申报；md 无附录B 章节
    md = (micro_run / "report.md").read_text(encoding="utf-8")
    assert "附录B" not in md
    covered_with_degradation = [
        row for row in report["matrix"]
        if row["档位"] == "covered" and row["degradation"]
    ]
    for row in covered_with_degradation:
        rid = row["编号"]
        block = md.split(f"### {rid} ·", 1)
        assert len(block) == 2 and "命中退化" in block[1], (
            f"{rid} 卡缺「命中退化」行（covered 行退化必须呈现侧申报）")


# ── IT-03：absence_witness 从 matrix 透传到报告可复核 ────────────────────────

def test_witness_passthrough_matrix_to_report(pack: BaselinePack, tmp_path: Path):
    """matrix 行与附录C 的 witness 是同一对象搬运（report 只搬不改，AD-9）。"""
    from ampkit_static.baseline.context import SampleContext, ScanCacheProbe, Toolchain
    from ampkit_static.baseline.matrix import (
        TIER_COVERED, ItemVerdict, MatrixResult,
    )
    from ampkit_static.baseline.report import build_model
    from ampkit_static.flutter.flutter_detect import FlutterTarget

    ctx = SampleContext(
        apk=tmp_path, apk_sha256="0" * 64, tools=Toolchain(paths={}, versions={}),
        flutter=FlutterTarget(is_flutter=False, snapshot_flags={}),
        scan_cache=ScanCacheProbe.missing(), workdir=tmp_path,
    )
    witness_payload = {"searched": {"detector_literal_counts": {"shell_so_names": 12}},
                       "pack_revision": pack.revision, "surface_scope": {},
                       "note": "第三方可按本范围复跑验证（验收门 2）"}
    items = [
        ItemVerdict(record_id=r.item_id, name=r.name, tier="未检测", result="未检测",
                    judgment_basis="", polarity=r.polarity, conclusion_direction="no_verdict")
        for r in pack.records
    ]
    items[0] = ItemVerdict(
        record_id="3.1.3", name=pack.record("3.1.3").name, tier=TIER_COVERED,
        result="风险", judgment_basis="artifact", polarity="hit_is_safe",
        conclusion_direction="negative_conclusion", absence_witness=witness_payload,
    )
    matrix = MatrixResult(
        apk_sha256="0" * 64, pack_revision=pack.revision, toolchain={}, items=items,
        counts={TIER_COVERED: 1, "未检测": 36, "proxy": 0, "not_applicable": 0, "floor": 0},
        manual_followup_count=0, surface_states={}, degradation_declarations=[],
        vulnerability_feed=[],
    )
    model = build_model(matrix, pack, ctx)
    assert len(model.witness_rows) == 1
    assert model.witness_rows[0]["编号"] == "3.1.3"
    assert model.witness_rows[0]["absence_witness"] == witness_payload   # 同一对象，非重建
    row = next(r for r in model.matrix_rows if r["编号"] == "3.1.3")
    assert row["absence_witness"] == witness_payload


# ── BT-UT-06/07/08（2.1.3 bug 车 R3）：四格式报告头落 code_version ───────────
# 动机（09-22 时光机报告误读事故）：旧链接取出的 rev4 报告无法自证代码年代，
# 被当成新 APK 的结果。matrix.json 已有 code_version（防线③），报告头补齐后
# 任何一份历史产物都能独立断代。

def test_md_html_header_carries_code_version(micro_run: Path):
    """BT-UT-06：md 与 html 的头部行必须带 code 版本（2.1.8 v6 形态：
    「代码版本: {ver}」行；pack rev 两轴自证保留在 report.json header）。"""
    from ampkit_static import __version__
    md = (micro_run / "report.md").read_text(encoding="utf-8")
    header_md = md.split("\n\n")[0] + "\n" + md.split("\n\n")[1]
    assert f"代码版本: {__version__}" in header_md, f"md 头部缺 code 版本: {header_md[:200]}"
    html = (micro_run / "report.html").read_text(encoding="utf-8")
    assert f"代码版本</dt><dd>{__version__}" in html or f">{__version__}<" in html


def test_json_meta_carries_code_version(micro_run: Path):
    """BT-UT-07：report.json header 落 code_version。"""
    from ampkit_static import __version__
    report = json.loads((micro_run / "report.json").read_text(encoding="utf-8"))
    assert report["header"]["code_version"] == __version__


def test_sarif_driver_version_semantics(micro_run: Path, pack: BaselinePack):
    """BT-UT-08：SARIF 规范语义 —— driver.version = 工具（代码）版本；
    pack 数据版本移入 driver.properties（此前混装成 'pack-rev{N}'）。"""
    from ampkit_static import __version__
    sarif = json.loads((micro_run / "report.sarif").read_text(encoding="utf-8"))
    driver = sarif["runs"][0]["tool"]["driver"]
    assert driver["version"] == __version__
    assert driver["properties"]["pack_revision"] == pack.revision
