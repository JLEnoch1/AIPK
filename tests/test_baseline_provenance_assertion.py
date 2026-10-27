"""C3 来源断言 — detector/surface 不得把单样本特征写死进判定路径。

守的是"单样本过拟合"的代码层兜底（`docs/findings/_truth-authoring-protocol.md` §5）。
作者纪律守人侧；本测试守代码侧，防回退：

1. 政采云系样本特征字面量（包名 / 版本 / sha256）不得出现在 **可执行字符串常量**
   —— 注释与 docstring 不算（它们不进 verdict 路径）。
2. verdict 路径不得读 `ctx.apk.stem/.name/.parent/.parts/.suffix` 作判定输入
   —— 文件名/stem 不是合规判据；APK 身份只允许经 `ctx.apk_sha256` 用于 cache key。

现状（2026-09-22 基线）：两条均已满足 —— `gpcclient`/`8ee2a0bc` 只出现在注释，
`ctx.apk` 全部用于传子进程路径 / redaction / summary。本断言把这俩不变式固化。
"""
from __future__ import annotations

import ast
import sys
from pathlib import Path

REPO = Path(__file__).resolve().parent.parent
BASELINE = REPO / "ampkit_static" / "baseline"

# 政采云系样本特征 —— 任何一条出现在可执行字符串 = 把单样本写死进判定。
# 8ee2a0bc… 是 gpcclient 4.80.1 的 sha256（夹具 A primary_sample）。
FORBIDDEN_LITERALS = (
    "cn.gov.zcy",
    "gpcclient",
    "4.80.1",
    "8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63",
)

# ctx.apk 上禁止的属性 —— 文件名/stem 不是合规判据；身份只走 ctx.apk_sha256。
FORBIDDEN_APK_ATTRS = {"stem", "name", "parent", "parts", "suffix"}


def _iter_source_files() -> list[Path]:
    files = [
        BASELINE / "detectors.py",
        BASELINE / "matrix.py",
        BASELINE / "runner.py",
        BASELINE / "context.py",
        BASELINE / "pack.py",
        BASELINE / "report.py",
        BASELINE / "find_tools.py",
        BASELINE / "ground_truth.py",
    ]
    files += sorted((BASELINE / "surfaces").glob("*.py"))
    return files


def _docstring_node_ids(tree: ast.AST) -> set[int]:
    """AST docstring 常量节点的 id 集合（模块/函数/类首 Expr 常量）。

    docstring 是 AST 节点（ast.Constant），但不在 verdict 路径 —— 显式排除，
    否则 detectors.py 里大量 `gpcclient 首跑教训` docstring 会误报。
    """
    ds: set[int] = set()
    for node in ast.walk(tree):
        if isinstance(node, (ast.FunctionDef, ast.AsyncFunctionDef, ast.ClassDef, ast.Module)):
            body = getattr(node, "body", [])
            if (body and isinstance(body[0], ast.Expr)
                    and isinstance(body[0].value, ast.Constant)
                    and isinstance(body[0].value.value, str)):
                ds.add(id(body[0].value))
    return ds


def test_no_forbidden_sample_literals_in_executable_strings() -> None:
    """可执行字符串常量里不得出现政采云系样本特征。"""
    offenders: list[str] = []
    for path in _iter_source_files():
        tree = ast.parse(path.read_text(encoding="utf-8"))
        docstrings = _docstring_node_ids(tree)
        for node in ast.walk(tree):
            if not isinstance(node, ast.Constant) or not isinstance(node.value, str):
                continue
            if id(node) in docstrings:
                continue
            for lit in FORBIDDEN_LITERALS:
                if lit in node.value:
                    offenders.append(
                        f"{path.relative_to(REPO)}:{node.lineno} 字面量 '{lit}' "
                        f"出现在可执行字符串（单样本过拟合，写进判定路径）"
                    )
    assert not offenders, "\n".join(offenders)


def test_no_ctx_apk_filename_attr_in_verdict_path() -> None:
    """verdict 路径不得读 ctx.apk.stem/.name/.parent/.parts/.suffix。

    `ctx.apk` 作为 Path 传给子进程（aapt2/apksigner/apktool/zip）合法；
    `.is_file()` 守护合法；文件名/stem 作判定输入 = 把样本身份写死。身份只允许
    经 `ctx.apk_sha256`（cache key，context.py 唯一合法哈希用途）。
    """
    offenders: list[str] = []
    for path in _iter_source_files():
        tree = ast.parse(path.read_text(encoding="utf-8"))
        for node in ast.walk(tree):
            if not isinstance(node, ast.Attribute) or node.attr not in FORBIDDEN_APK_ATTRS:
                continue
            # 匹配 <something>.apk.<forbidden> —— node.value 必须是 attr="apk" 的 Attribute
            inner = node.value
            if isinstance(inner, ast.Attribute) and inner.attr == "apk":
                offenders.append(
                    f"{path.relative_to(REPO)}:{node.lineno} "
                    f"ctx.apk.{node.attr} 不得用于 verdict 输入（身份走 ctx.apk_sha256）"
                )
    assert not offenders, "\n".join(offenders)


if __name__ == "__main__":
    test_no_forbidden_sample_literals_in_executable_strings()
    test_no_ctx_apk_filename_attr_in_verdict_path()
    print("ok: provenance clean")
