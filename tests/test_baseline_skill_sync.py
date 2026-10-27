"""baseline_skill 同步守护：reverse-skill 作者源 ↔ ampkit_static 运行源（整目录）。

背景（单点风险，2026-10-27 修）：`reverse-skill/` 是独立仓库的本地 checkout，
**既不进 AIPK 发布包也不进 AIPK GitHub**；而 `skills/baseline-compliance-detect/`
在上游 reverse-skill 仓库里长期处于 **untracked** 状态（从未 commit）。因此
`SKILL.md`（25 项判据的人工轨道工作流）与 `references/criteria-notes.md`（判据
防坑笔记）曾经**只存在于开发机本地一份**——机器丢了就没了，而 CLAUDE.md 又把
SKILL.md 列为「必读文件」。

修法：三份作者源文件全部 vendor 进包内 `ampkit_static/baseline_skill/`（随
`pack.sh` 的 `cp -R ampkit_static` 进 part1，容器与 GitHub 各留一份），并把守护
从「单文件字节比对」升级为「整目录结构比对」：

  * vendor 侧完整性 **不依赖 checkout**（CI/容器恒可校验）
  * 作者源新增文件未登记进映射表 → 红（防将来加 reference 忘 vendor）
  * vendor 侧出现映射表外的孤儿文件 → 红
  * 映射到的每一对文件必须逐字节一致
"""
from __future__ import annotations

from pathlib import Path

import pytest

from ampkit_static.stages.infra import ROOT
from ampkit_static.webapp import server

SKILL_DIR = ROOT / "reverse-skill" / "skills" / "baseline-compliance-detect"
VENDOR_DIR = ROOT / "ampkit_static" / "baseline_skill"

# 作者源相对路径 → vendor 相对路径。
# 作者源把引擎放在 scripts/ 下；vendor 摊平到包根（`from ... import scan_baseline`）。
VENDOR_MAP: dict[str, str] = {
    "scripts/scan_baseline.py": "scan_baseline.py",
    "SKILL.md": "SKILL.md",
    "references/criteria-notes.md": "references/criteria-notes.md",
}

# vendor 侧允许存在的额外文件（打包 shim，作者源没有对应物）
VENDOR_EXTRA_ALLOWED = {"__init__.py"}

# 两侧都不参与比对的噪音
JUNK_NAMES = {".DS_Store"}
JUNK_DIR_NAMES = {"__pycache__"}
JUNK_SUFFIXES = {".pyc", ".pyo"}

# 内容锚：防止 vendor 出空文件/截断副本（结构断言，与版本号无关）
CONTENT_ANCHORS = {
    "SKILL.md": ("baseline-compliance-detect", "scan_baseline.py", "未检测"),
    "references/criteria-notes.md": ("rev9", "TracerPid", "词边界"),
    "scripts/scan_baseline.py": ("def run(", "_TIGHTEN_OK", "RESULT_CLASS"),
}


def _is_junk(path: Path) -> bool:
    return (
        path.name in JUNK_NAMES
        or path.suffix in JUNK_SUFFIXES
        or any(part in JUNK_DIR_NAMES for part in path.parts)
    )


def _author_files() -> list[Path]:
    """作者源目录下参与比对的全部文件（相对 SKILL_DIR）。"""
    return sorted(
        p for p in SKILL_DIR.rglob("*") if p.is_file() and not _is_junk(p.relative_to(SKILL_DIR))
    )


def _vendor_files() -> list[Path]:
    return sorted(
        p for p in VENDOR_DIR.rglob("*") if p.is_file() and not _is_junk(p.relative_to(VENDOR_DIR))
    )


# ── vendor 侧完整性：不依赖 checkout，CI/容器恒可校验 ────────────────────────


def test_vendor_copies_all_present_and_non_empty():
    """三份作者源文件在包内都有非空副本（单点风险的正面守护）。"""
    missing, empty = [], []
    for vendor_rel in VENDOR_MAP.values():
        p = VENDOR_DIR / vendor_rel
        if not p.is_file():
            missing.append(vendor_rel)
        elif p.stat().st_size == 0:
            empty.append(vendor_rel)
    assert not missing, (
        f"vendor 副本缺失: {missing}——作者源只存在于本机 reverse-skill checkout，"
        f"必须 cp 到 ampkit_static/baseline_skill/ 并入库"
    )
    assert not empty, f"vendor 副本为空文件: {empty}"


def test_vendor_content_anchors_present():
    """vendor 副本含关键锚点串——挡住空壳/截断/错文件覆盖。"""
    for author_rel, anchors in CONTENT_ANCHORS.items():
        text = (VENDOR_DIR / VENDOR_MAP[author_rel]).read_text(encoding="utf-8")
        for anchor in anchors:
            assert anchor in text, (
                f"vendor {VENDOR_MAP[author_rel]} 缺锚点 {anchor!r}——副本可能已截断或被覆盖"
            )


def test_vendor_has_no_unmapped_files():
    """vendor 侧不得出现映射表 + 白名单之外的孤儿文件（防止两边结构悄悄分叉）。"""
    allowed = set(VENDOR_MAP.values()) | VENDOR_EXTRA_ALLOWED
    orphans = [
        str(p.relative_to(VENDOR_DIR)) for p in _vendor_files()
        if str(p.relative_to(VENDOR_DIR)) not in allowed
    ]
    assert not orphans, (
        f"vendor 目录出现未登记文件: {orphans}——请登记进 VENDOR_MAP 或 VENDOR_EXTRA_ALLOWED"
    )


# ── 作者源 ↔ vendor 一致性：需要本机 checkout ────────────────────────────────


@pytest.mark.skipif(not SKILL_DIR.is_dir(), reason="reverse-skill checkout absent")
def test_every_mapped_pair_is_byte_identical():
    for author_rel, vendor_rel in VENDOR_MAP.items():
        src = SKILL_DIR / author_rel
        vend = VENDOR_DIR / vendor_rel
        assert src.is_file(), f"作者源缺文件: {author_rel}（映射表需更新）"
        assert vend.is_file(), f"vendor 副本缺失: {vendor_rel}"
        assert src.read_bytes() == vend.read_bytes(), (
            f"{author_rel} ↔ {vendor_rel} 字节漂移——改 skill 源（判据/报告模板/"
            f"LLM 复核/工作流文档）后必须 cp 同步到 ampkit_static/baseline_skill/"
        )


@pytest.mark.skipif(not SKILL_DIR.is_dir(), reason="reverse-skill checkout absent")
def test_author_source_has_no_unvendored_files():
    """作者源新增文件（如新的 references/*.md）必须登记进 VENDOR_MAP。

    这是「SKILL.md 只存在本机一份」事故的结构性防复发门：作者源里任何参与比对
    的文件，要么已 vendor，要么测试红。
    """
    unvendored = [
        str(p.relative_to(SKILL_DIR)) for p in _author_files()
        if str(p.relative_to(SKILL_DIR)) not in VENDOR_MAP
    ]
    assert not unvendored, (
        f"作者源有未 vendor 的文件: {unvendored}——它们在 AIPK 仓库与发布包里都不存在，"
        f"只活在本机 checkout（单点风险）。请 cp 进 ampkit_static/baseline_skill/ "
        f"并登记到本文件的 VENDOR_MAP"
    )


# ── 运行时解析链与模块契约（原有守护，保持不变）────────────────────────────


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
