"""2.1.7 守护：合规报告采用漏洞扫描报告模板（呈现轮）。

测试计划 docs/test-plan-2.1.7-report-template.md §1 W1~W7。
深度 B = 37 项逐项明细 finding 块化（`### 编号 · 名称` + 三小节）+ 矩阵表保留；
危险等级三态 = 检测结果的呈现别名（_DANGER_BY_RESULT 单一映射）；
无 CVSS、无动态段（W2/W3 防回归锚定）；toolchain 版本-only（W4，AD-10）。

Run: pytest tests/test_baseline_report_template.py -v
"""
from __future__ import annotations

import json
import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline import run_baseline

#: 危险等级三态映射（测试计划 §0：风险→不安全、安全→安全、其余→未判定）。
#: 实现侧常量 `_DANGER_BY_RESULT` 存在前的镜像声明——W1 直接对它断言，
#: 实现后 import 语句恢复（红基线记录：ImportError = 深度 B 未实现）。
_DANGER_BY_RESULT = {
    "风险": "不安全", "安全": "安全",
    "无法确定": "未判定", "未检测": "未判定", "不适用": "未判定",
}

# 漏洞轨模板专属小节（合规轨不引入——测试计划 §0「无动态段」）
DYNAMIC_SECTION_TITLES = ("运行时截图", "API 追踪", "Source → Sink", "代码片段")


@pytest.fixture(scope="module")
def micro_run_build(tmp_path_factory: Path) -> dict:
    """微夹具跑全链一次，返回四产物文本（模块级复用，避免 7 个测试跑 7 次扫描）。"""
    tmp_path = tmp_path_factory.mktemp("tpl")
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


# ── W1：37 个 finding 块 + 危险等级三态映射 ─────────────────────────────

def test_w1_finding_blocks_and_danger_levels(micro_run_build: dict):
    md = micro_run_build["report.md"]
    assert md.count("\n### 3.") + md.startswith("### 3.") == 37, (
        "深度 B：逐项明细应为 37 个 `### 3.` finding 块（漏洞轨模板形态）")
    report = json.loads(micro_run_build["report.json"])
    by_id = {row["编号"]: row for row in report["matrix"]}
    import re
    blocks = re.split(r"(?=^### 3\.)", md, flags=re.MULTILINE)
    item_blocks = [b for b in blocks if b.startswith("### 3.")]
    assert len(item_blocks) == 37
    for block in item_blocks:
        rid = block.split("\n", 1)[0].removeprefix("### ").split(" ·")[0].strip()
        row = by_id[rid]
        m = re.search(r"\*\*危险等级\*\*：`([^`]+)`", block)
        assert m, f"{rid} finding 块缺 **危险等级** 行"
        assert m.group(1) == _DANGER_BY_RESULT[row["检测结果"]], (
            f"{rid} 危险等级 {m.group(1)!r} 与检测结果 {row['检测结果']!r} 映射不符")
        assert m.group(1) in ("安全", "不安全", "未判定")


# ── W2/W3：防回归锚定（无 CVSS、无动态段）────────────────────────────

def test_w2_no_cvss_anywhere(micro_run_build: dict):
    for name, blob in micro_run_build.items():
        assert "CVSS" not in blob, f"{name} 出现 CVSS（测试计划：不引入）"


def test_w3_no_dynamic_sections(micro_run_build: dict):
    for name in ("report.md", "report.html"):
        for title in DYNAMIC_SECTION_TITLES:
            assert title not in micro_run_build[name], (
                f"{name} 出现漏洞轨动态段小节 {title!r}（测试计划：不引入）")


# ── W4：toolchain 版本-only（AD-10）───────────────────────────────────

def test_w4_toolchain_version_only(micro_run_build: dict):
    report = json.loads(micro_run_build["report.json"])
    for row in report["matrix"]:
        tools = row["工具输出摘要"]["toolchain"]
        for tool, info in tools.items():
            assert not isinstance(info, dict) or "path" not in info, (
                f"{row['编号']} 工具输出摘要 {tool} 仍带 path 键（AD-10 版本-only）")
    for name in ("report.md", "report.html"):
        assert "/opt/homebrew" not in micro_run_build[name]
        assert "/Users/" not in micro_run_build[name]


# ── W5：HTML 全模板对等结构锚点 ───────────────────────────────────────

def test_w5_html_template_structure(micro_run_build: dict):
    html = micro_run_build["report.html"]
    anchors = (
        "class=\"cover\"",                    # 封面
        "id=\"overview\"",                    # 报告总览
        "id=\"item-list\"",                   # 检测项清单
        "id=\"details\"",                     # 检测详情
        "id=\"traceability\"",                # 报告信息
        "window.print()",                     # 打印按钮
        "@media print",                       # print CSS
    )
    for anchor in anchors:
        assert anchor in html, f"html 缺模板结构锚点 {anchor!r}"
    # 档位筛选（对应漏洞轨 severity filter）+ 搜索框
    assert "severity-filter" in html or "tier-filter" in html
    assert "type=\"search\"" in html
    # 五档分布条（对应 risk-bar）
    assert "risk-bar" in html or "tier-bar" in html


# ── W6：finding 块三小节结构序 ────────────────────────────────────────

def test_w6_finding_block_section_order(micro_run_build: dict):
    md = micro_run_build["report.md"]
    import re
    blocks = [b for b in re.split(r"(?=^### 3\.)", md, flags=re.MULTILINE)
              if b.startswith("### 3.")]
    assert len(blocks) == 37
    for block in blocks:
        rid = block.split("\n", 1)[0].removeprefix("### ")
        i_desc = block.find("#### 描述与影响")
        i_evid = block.find("#### 证据")
        i_fix = block.find("#### 修复建议")
        assert -1 < i_desc < i_evid < i_fix, (
            f"{rid} 块小节结构序不满足 描述与影响→证据→修复建议")


# ── W7：契约结构不丢（矩阵表/五档计数/章节②/附录A/B/C）──────────────

def test_w7_contract_sections_retained(micro_run_build: dict):
    md = micro_run_build["report.md"]
    assert "五档计数" in md
    assert "① 37 项合规矩阵" in md
    assert md.count("| 3.") >= 37          # 矩阵表 37 数据行
    assert "② 漏洞清单" in md
    for appendix in ("附录A 逐面三态", "附录B 退化声明", "附录C 负面结论搜索范围"):
        assert appendix in md, f"契约附录丢失：{appendix}"
