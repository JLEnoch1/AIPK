"""baseline_skill 同步守护：reverse-skill 作者源 ↔ ampkit_static 运行源。

reverse-skill checkout 不进发布包也不进 GitHub（独立仓库）；web 合规轨的
运行源是 `ampkit_static/baseline_skill/scan_baseline.py`。两份必须逐字节一致
——改 skill 源（判据/报告模板/LLM 复核）必须同步 vendor，否则容器跑的是旧判
据而本地 skill 验证的是新判据（换水管轮的漂移轴）。
"""
from __future__ import annotations

from pathlib import Path

import pytest

from ampkit_static.stages.infra import ROOT
from ampkit_static.webapp import server

SKILL_SCRIPT = (
    ROOT / "reverse-skill" / "skills" / "baseline-compliance-detect"
    / "scripts" / "scan_baseline.py"
)
VENDOR_SCRIPT = ROOT / "ampkit_static" / "baseline_skill" / "scan_baseline.py"


@pytest.mark.skipif(not SKILL_SCRIPT.is_file(), reason="reverse-skill checkout absent")
def test_skill_source_and_vendor_are_byte_identical():
    assert VENDOR_SCRIPT.is_file(), "vendor 副本缺失（ampkit_static/baseline_skill/）"
    src = SKILL_SCRIPT.read_bytes()
    vend = VENDOR_SCRIPT.read_bytes()
    assert src == vend, (
        "skill 作者源与 vendor 运行源漂移——改 reverse-skill 判据后必须 "
        "cp 同步到 ampkit_static/baseline_skill/scan_baseline.py"
    )


def test_webapp_resolves_vendor_first():
    """web 服务进程的扫描器解析链：env 覆盖 → repo reverse-skill → **包内 vendor 兜底**。

    容器没有 reverse-skill checkout，靠 vendor 副本运行——兜底必须存在。
    """
    script = server._baseline_skill_script()
    assert script.is_file(), f"解析链全部落空: {script}"


def test_scanner_module_importable_and_run_callable():
    """包内直接 import（容器路径），run 签名带 llm_review/keep_decode kwarg。"""
    from ampkit_static.baseline_skill import scan_baseline

    assert callable(scan_baseline.run)
    assert callable(scan_baseline.llm_review_items)
    # 值域与单向棘轮常量在位（换水管核心判据的防漂移锚）
    assert scan_baseline._TIGHTEN_OK == {
        ("安全", "风险"), ("安全", "未检测"), ("未检测", "风险"),
    }
    assert scan_baseline.RESULT_CLASS["风险"] == "risk"
