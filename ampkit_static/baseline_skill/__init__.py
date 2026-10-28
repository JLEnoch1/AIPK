"""baseline_skill — web 合规轨引擎（2026-10-12 换水管：/api/baseline 从老
baseline.run_baseline 整体切换到本 skill scanner）。

来源与角色（如实申报；旧版本 docstring 曾描述不存在的「容器适配差异」，
2026-10-28 结构治理轮修正——Track-2 审计 F8）：

  * **作者源** = `reverse-skill/skills/baseline-compliance-detect` 本机
    checkout——独立仓库，且上游对该 skill 目录长期 untracked（从未 commit）。
  * **本包 = vendor 副本**，与作者源**逐字节一致**：同步守护
    `tests/test_baseline_skill_sync.py` 以 read_bytes 逐文件比对，**没有
    「适配段豁免」**。作者源不进 git、不进发布包 ⇒ 本副本是唯一入库、
    唯一进容器的运行源。
  * 运行解析顺序（`webapp/server._baseline_skill_script()`）：
    `$AMPKIT_BASELINE_SKILL_SCRIPT`（显式指认）→ reverse-skill checkout
    （本地开发）→ 本包 vendor 副本（容器）。
  * 本 `__init__.py` 是包内唯一 vendor-extra 文件（`VENDOR_EXTRA_ALLOWED`），
    不参与字节比对，只提供 `from ampkit_static.baseline_skill import run`
    便捷入口。

scan_baseline.py 本体**没有任何 vendor 侧改写**：

  1. 工具解析自带 DEC-032 惯例 finder（`find_tool` / `find_aapt2`：
     PATH → `.tools/` 部署树 → ANDROID_HOME → mac fallback）——旧文档声称的
     `_TOOLS_BRIDGED` 桥接层（包一层 `baseline.find_tools`）**从未存在**，
     两模块各自独立实现同款惯例。
  2. LLM 调用链 lazy import `ampkit_static.llm_adapter`，并自带 sys.path
     自举（作者源按独立脚本运行、vendor 副本按包内模块运行，两条路径
     行为一致——这正是字节同步可行的前提）。

改动纪律：任何引擎修改必须**先落作者源、再逐字节同步 vendor 副本**
（否则 test_baseline_skill_sync 红，pr_gate 不过）。
"""
from ampkit_static.baseline_skill.scan_baseline import run  # noqa: F401

__all__ = ["run"]
