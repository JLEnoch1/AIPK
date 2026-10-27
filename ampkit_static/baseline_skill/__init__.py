"""baseline_skill — web 合规轨引擎（2026-10-12 换水管，DEC：web 合规轨完全替换）。

来源：reverse-skill `skills/baseline-compliance-detect`（skill 仓库是**作者源**，
本包内这份是**运行源**）——发布包不携带 reverse-skill checkout，webapp 在容器里
经 `ampkit_static.baseline_skill.scan_baseline.run()` 驱动合规基线检测。

包内副本的容器适配（与 reverse-skill 原版的两点差异，如实申报）：
  1. 工具解析：`find_tool/find_aapt2` 的 PATH/SDK 兜底之外，接入 DEC-032 部署树
     解析（`ampkit_static.baseline.find_tools`——`.tools/bin`、`.tools/<prefix>-*/`
     容器树生效）；vendor 时由本模块包一层（见 scan_baseline 内 `_TOOLS_BRIDGED`）。
  2. LLM 调用链：包内副本天然可 `from ampkit_static.llm_adapter import …`，
     无需 sys.path 自举。

同步守护：`tests/test_baseline_skill_sync.py` 校验两份脚本除适配段外逐字节一致
（改 skill 源 → 必须同步 vendor → 守护红）。
"""
from ampkit_static.baseline_skill.scan_baseline import run  # noqa: F401

__all__ = ["run"]
