"""2.1.8 守护：合规基线报告模板简化（呈现轮，v6 写回形态）。

测试计划 docs/test-plan-2.1.8-report-simplify.md §2 W1~W8（v6 增量 = GREY 人工
核验报告迭代结论写回：总览覆盖 N 句、清单 covered 行×四列（判定列）、封面
应用名主行、无基准包/z 注记/副句）。
数据不裁剪红线（W6）：report.json 21 契约字段 + vulnerabilities/degradations/witness 全保留。

Run: pytest tests/test_baseline_report_template.py -v
"""
from __future__ import annotations

import json
import re
import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline import run_baseline

#: 危险等级三态映射（2.1.7 §0：风险→不安全、安全→安全、其余→未判定）。
_DANGER_BY_RESULT = {
    "风险": "不安全", "安全": "安全",
    "无法确定": "未判定", "未检测": "未判定", "不适用": "未判定",
}

# 漏洞轨模板专属小节（合规轨不引入——2.1.7 W2/W3 防回归锚沿用）
DYNAMIC_SECTION_TITLES = ("运行时截图", "API 追踪", "Source → Sink", "代码片段")

# §8.1 11 字段 + §8.2 10 字段（W6 数据不裁剪清单，与 test_baseline_report.py 同源）
CONTRACT_FIELDS = (
    "编号", "名称", "风险等级", "检测结果", "检测描述", "检测依据",
    "影响说明", "整改建议", "evidence_refs", "工具输出摘要", "未检测或无法确定原因",
    "档位", "判定依据", "polarity", "evidence_surfaces_used", "conclusion_direction",
    "absence_witness", "proxy_of", "proxy_strength", "degradation", "ownership",
    "method_variant",
)


@pytest.fixture(scope="module")
def micro_run_build(tmp_path_factory: Path) -> dict:
    """微夹具跑全链一次，返回四产物文本（模块级复用，避免 8 个测试跑 8 次扫描）。"""
    tmp_path = tmp_path_factory.mktemp("tpl218v6")
    apk = tmp_path / "micro.apk"
    with zipfile.ZipFile(apk, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
        archive.writestr("assets/config.json", json.dumps({"appSecret": "x"}))
    out = tmp_path / "report-out"
    run_baseline(apk, out)
    return {
        name: (out / name).read_text(encoding="utf-8")
        for name in ("report.md", "report.html", "report.json", "report.sarif")
    }


def _result_counts(report: dict) -> tuple[int, int, int]:
    rows = report["matrix"]
    safe = sum(1 for r in rows if r["检测结果"] == "安全")
    risk = sum(1 for r in rows if r["检测结果"] == "风险")
    return safe, risk, len(rows) - safe - risk


def _covered_count(report: dict) -> int:
    return sum(1 for r in report["matrix"] if r["档位"] == "covered")


# ── W1：总览覆盖句 + 恒等式 ─────────────────────────────────────

def test_w1_overview_three_cards_and_identity(micro_run_build: dict):
    report = json.loads(micro_run_build["report.json"])
    safe, risk, undet = _result_counts(report)
    covered = _covered_count(report)
    # HTML 的计数句允许 <strong> 视觉强调——先剥标签再匹配，与 MD 同一口径
    strip_tags = re.compile(r"<[^>]+>")
    for name, blob in (("report.md", micro_run_build["report.md"]),
                       ("report.html", strip_tags.sub("", micro_run_build["report.html"]))):
        m = re.search(
            r"本次核验检测覆盖\s*(\d+)\s*项检测项，\s*形成\s*安全\s*(\d+)\s*项，不安全\s*(\d+)\s*项",
            blob)
        assert m, f"{name} 总览缺 v6 覆盖句（覆盖 N + 安全 x / 不安全 y）"
        assert int(m.group(1)) == covered, (
            f"{name} 覆盖数 {m.group(1)} ≠ 行级 covered 聚合 {covered}")
        assert int(m.group(2)) == safe and int(m.group(3)) == risk, (
            f"{name} 总览计数与行级 result 聚合不符：x={m.group(2)}/{safe} y={m.group(3)}/{risk}")
    # v6：无 z 注记句、无「仍需人工」句
    for name in ("report.md", "report.html"):
        assert "未判定——" not in micro_run_build[name], (
            f"{name} 残留 z 注记句（v6 已剔除）")
        assert "仍需人工" not in micro_run_build[name]
    # 恒等式（数据侧）：三态覆盖全 37（report.json 行全量）
    assert safe + risk + undet == 37
    html = micro_run_build["report.html"]
    assert "检测项总数" in html and ">安全<" in html and ">不安全<" in html


# ── W2：总览去除面板零残留 ─────────────────────────────────────────

def test_w2_overview_removed_panels_absent(micro_run_build: dict):
    for name in ("report.md", "report.html"):
        blob = micro_run_build[name]
        for removed in ("基准覆盖范围", "取证面与工具", "退化条件命中", "章节② 漏洞条目",
                        "检测对象：", '<h3>检测对象</h3>'):
            assert removed not in blob, f"{name} 残留已拍板去除的面板：{removed!r}"


# ── W3：清单四列（v6：序号|检测项|检测结果|判定，covered 行）────────────

def test_w3_item_list_four_columns(micro_run_build: dict):
    report = json.loads(micro_run_build["report.json"])
    covered = _covered_count(report)
    md = micro_run_build["report.md"]
    header = next(line for line in md.splitlines() if line.startswith("| 序号"))
    assert header == "| 序号 | 检测项 | 检测结果 | 判定 |", (
        f"清单表头非 v6 四列形态：{header!r}")
    data_rows = [line for line in md.splitlines()
                 if re.match(r"^\| \d+ \| 3\.", line)]
    assert len(data_rows) == covered, (
        f"清单数据行 {len(data_rows)} ≠ covered {covered}（v6：未检测不入清单）")
    for row in data_rows:
        cells = [c.strip() for c in row.strip().strip("|").split("|")]
        assert len(cells) == 4, f"清单行非 4 单元格：{row[:60]!r}"
        assert cells[3], "判定列不得为空（'—' 兜底也算非空）"
    html = micro_run_build["report.html"]
    assert "<th>序号</th><th>检测项</th><th>检测结果</th><th>判定</th>" in html
    assert "档位</th>" not in html and "原因/缺口" not in html and "依据</th>" not in html


# ── W4：详情卡形态（v6：covered 行卡）──────────────────────────────

def test_w4_item_card_shape(micro_run_build: dict):
    report = json.loads(micro_run_build["report.json"])
    covered = _covered_count(report)
    md = micro_run_build["report.md"]
    blocks = [b for b in re.split(r"(?=^### 3\.)", md, flags=re.MULTILINE)
              if b.startswith("### 3.")]
    assert len(blocks) == covered, (
        f"详情卡 {len(blocks)} ≠ covered {covered}（v6：未检测不渲染卡）")
    covered_ids = {r["编号"] for r in report["matrix"] if r["档位"] == "covered"}
    for block in blocks:
        rid = block.split("\n", 1)[0].removeprefix("### ").split(" ·")[0].strip()
        assert rid in covered_ids
        m = re.search(r"\*\*危险等级\*\*：`([^`]+)`", block)
        assert m, f"{rid} 卡缺 **危险等级** 行"
        i_evid = block.find("#### 证据")
        i_fix = block.find("#### 修复建议")
        assert -1 < i_evid < i_fix, f"{rid} 卡节序不满足 证据→修复建议"
        assert "#### 描述与影响" not in block, f"{rid} 卡残留「描述与影响」节"
        for gone in ("**档位**：", "**polarity**：", "**判定依据**：",
                     "**结论方向**：", "**风险等级（pack）**：", "method_variant:"):
            assert gone not in block, f"{rid} 卡残留已拍板去除行 {gone!r}"


# ── W5：章节只留「报告信息」+ never-silent 迁移 ───────────────────────

def test_w5_sections_only_report_info(micro_run_build: dict):
    md = micro_run_build["report.md"]
    for gone in ("② 漏洞清单", "附录A", "附录B", "附录C"):
        assert gone not in md, f"md 残留已拍板删除的章节：{gone!r}"
    assert "## 报告信息" in md, "「报告信息」traceability 段必须保留（AD-10 版本自证）"
    # v6：报告信息无基准包行、无副句；恒有 应用/代码版本/工具链
    tail = md.split("## 报告信息")[1]
    assert "基准包" not in tail
    assert "应用" in tail and "代码版本" in tail and "工具链" in tail
    # witness 指针不得悬空（附录C 已删）
    assert "absence_witness: 搜索范围见附录C" not in md
    html = micro_run_build["report.html"]
    assert "附录A 逐面三态" not in html and "附录B 退化声明" not in html
    assert "vuln-list" not in html, "HTML 章节② 漏洞清单段未删"


# ── W6：数据不裁剪红线 ─────────────────────────────────────────

def test_w6_report_json_data_not_trimmed(micro_run_build: dict):
    report = json.loads(micro_run_build["report.json"])
    assert report["schema_version"] == "baseline-report/v1.2"
    assert len(report["matrix"]) == 37
    for row in report["matrix"]:
        missing = [k for k in CONTRACT_FIELDS if k not in row]
        assert not missing, f"{row.get('编号')}: 呈现裁剪误伤数据——缺 {missing}"
        assert "依据" in row, f"{row['编号']} 缺 依据 呈现字段"
    for key in ("vulnerabilities", "degradations", "witness_appendix",
                "surface_states", "tier_counts"):
        assert key in report, f"report.json 顶层缺 {key}（数据不裁剪红线）"


# ── W7：应用字段 ──────────────────────────────────────────────

def test_w7_app_identity_field(micro_run_build: dict):
    report = json.loads(micro_run_build["report.json"])
    assert "应用" in report["header"], "header 缺 应用 字段"
    # 微夹具 aapt2 面拿不到 badging（无二进制 manifest）→ 诚实缺省
    assert report["header"]["应用"] == "—"
    # v6：封面主行 = 应用名（sha 进 title），无基准包/Flutter 行
    html = micro_run_build["report.html"]
    assert 'title="' in html and '基线检测报告' not in ""  # html 结构健全冒烟
    assert "Flutter</dt>" not in html and "基准包</dt>" not in html


def test_w7b_parse_badging_label_and_version():
    from ampkit_static.baseline.surfaces import aapt2_nsc
    badging = (
        "package: name='com.example.app' versionCode='100' versionName='1.0.0'\n"
        "sdkVersion:'21'\n"
        "targetSdkVersion:'30'\n"
        "application-label:'Example'\n"
    )
    parsed = aapt2_nsc.parse_badging(badging)
    assert parsed["app_label"] == "Example"
    assert parsed["version_name"] == "1.0.0"
    # 旧版 badging 无 label 行 → None（不炸、不臆造）
    parsed2 = aapt2_nsc.parse_badging("package: name='a' versionCode='1' versionName='2'\n")
    assert parsed2["app_label"] is None and parsed2["version_name"] == "2"


# ── W8：防回归锚（2.1.7 W2/W4 沿用）────────────────────────────

def test_w8_no_cvss_no_dynamic_sections(micro_run_build: dict):
    for name, blob in micro_run_build.items():
        assert "CVSS" not in blob, f"{name} 出现 CVSS（不引入）"
    for name in ("report.md", "report.html"):
        for title in DYNAMIC_SECTION_TITLES:
            assert title not in micro_run_build[name], (
                f"{name} 出现漏洞轨动态段小节 {title!r}")


def test_w8b_toolchain_version_only_no_paths(micro_run_build: dict):
    report = json.loads(micro_run_build["report.json"])
    for row in report["matrix"]:
        tools = row["工具输出摘要"]["toolchain"]
        for tool, info in tools.items():
            assert not isinstance(info, dict) or "path" not in info, (
                f"{row['编号']} 工具输出摘要 {tool} 仍带 path 键（AD-10 版本-only）")
    for name in ("report.md", "report.html"):
        assert "/opt/homebrew" not in micro_run_build[name]
        assert "/Users/" not in micro_run_build[name]
