"""守护：baseline find_tools 部署树候选必须按**数值版本降序**（M3 修复钉）。

背景（2026-10-28 结构治理轮）：`_deploy_tree` 旧实现 `sorted(glob)` 字典序
升序 + `executable()` 取第一个存在者 ⇒ 部署树同时存在 apktool-2.9.3 与
apktool-3.0.2 时**旧版压新版**（'2'<'3'）——正是轴2 漂移事故（apktool
2.9.3 对 assets/*.dex 的行为差令 12/37 项失去负面结论能力）的复发形态；
2.10.x 类版本字典序还会排在 2.9.x 之前（'1'<'9'）。同文件
`_build_tools_candidates` 早已用 `_version_key` 数值降序，本修复复用同一
排序键，两个候选族口径统一。

守护为结构断言：不写死任何具体版本号语义，只钉「最高数值版本排最前」。
"""
from __future__ import annotations

from ampkit_static.baseline import find_tools


def _make_tool(root, rel: str):
    p = root / rel
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text("#!/bin/sh\nexit 0\n", encoding="utf-8")
    p.chmod(0o755)
    return p


def test_deploy_tree_orders_versions_numerically_desc(tmp_path, monkeypatch):
    monkeypatch.setattr(find_tools, "ROOT", tmp_path)
    # 字典序陷阱组合：2.9.3 < 3.0.2（数值）但 "2.9.3" < "3.0.2" 字典序同向；
    # 2.10.0 > 2.9.3（数值）但 "2.10.0" < "2.9.3"（字典序）——旧实现两头都错。
    _make_tool(tmp_path, ".tools/apktool-2.9.3/apktool")
    _make_tool(tmp_path, ".tools/apktool-3.0.2/apktool")
    _make_tool(tmp_path, ".tools/apktool-2.10.0/apktool")

    cands = find_tools._deploy_tree("apktool", "apktool")

    assert cands[0] == tmp_path / ".tools/bin/apktool"  # 无版本 bin 恒第一
    assert cands[1] == tmp_path / ".tools/apktool-3.0.2/apktool"
    assert cands[2] == tmp_path / ".tools/apktool-2.10.0/apktool"
    assert cands[3] == tmp_path / ".tools/apktool-2.9.3/apktool"


def test_deploy_tree_bin_subdir_layout_also_version_sorted(tmp_path, monkeypatch):
    """android-build-tools-<ver>/bin/<binary> 布局同款数值降序。"""
    monkeypatch.setattr(find_tools, "ROOT", tmp_path)
    _make_tool(tmp_path, ".tools/android-build-tools-34.0.0/bin/aapt2")
    _make_tool(tmp_path, ".tools/android-build-tools-37.0.0/bin/aapt2")

    cands = find_tools._deploy_tree("aapt2", "android-build-tools")

    assert cands[1] == tmp_path / ".tools/android-build-tools-37.0.0/bin/aapt2"
    assert cands[2] == tmp_path / ".tools/android-build-tools-34.0.0/bin/aapt2"


def test_find_apktool_resolves_highest_deploy_tree_version(tmp_path, monkeypatch):
    """端到端：finder 链在部署树多版本共存时解析出最高版（DEC-032 第二级）。"""
    monkeypatch.setattr(find_tools, "ROOT", tmp_path)
    monkeypatch.delenv("APKTOOL_BIN", raising=False)
    _make_tool(tmp_path, ".tools/apktool-2.9.3/apktool")
    winner = _make_tool(tmp_path, ".tools/apktool-3.0.2/apktool")

    assert find_tools.find_apktool() == winner


def test_deploy_tree_without_prefix_returns_bin_only(tmp_path, monkeypatch):
    monkeypatch.setattr(find_tools, "ROOT", tmp_path)
    assert find_tools._deploy_tree("nm") == [tmp_path / ".tools/bin/nm"]
