"""共享词汇闭包守护 —— 内容类（content class）名字的单一事实源。

N1（2026-09-21，合规基准报告分诊）：`smali_ownership` 自报
`truncated_classes=["smali_literals"]`、`jadx_semgrep` 自报 `["semgrep_facts"]`，
两者都**不在** `CONTENT_CLASSES` 词汇表里（后者其实是 facts 的键名，串了namespace）。

后果不是报错，而是**静默失效**。裁决层的逻辑是：

    truncated_classes is None → 保守：整面截断挡住该类（matrix.py:395 / detectors.py:232）
    否则                      → 只挡列在里面的类（detectors.py:234）

所以写错类名比不写更糟：非空列表绕过了保守分支，而 `klass in truncated_classes`
又永不命中 → smali 命中数触 5000 上限（此后剩余文件不再搜）时，`dex_text` 仍被
算作「已覆盖」，一个不完整的搜索照样能支撑负面结论。

本文件用 AST 扫全部面模块，把「面侧自报的类名」与「裁决侧消费的类名」锁在同一个
词汇表上。类名是字符串协议、跨模块传递、写错不报错 —— 正是
`.claude/skills/audit-shared-vocabulary` 针对的形态。
"""
from __future__ import annotations

import ast
from pathlib import Path

from ampkit_static.baseline.detectors import (
    CONTENT_CLASSES,
    SURFACE_COVERS,
    _SCOPE_CLASS_HINTS,
)
from ampkit_static.baseline.surfaces import CONTENT_CLASSES as VOCAB_SOURCE

SURFACES_DIR = (
    Path(__file__).resolve().parent.parent / "ampkit_static" / "baseline" / "surfaces"
)

#: `binary_content` 故意无面可满足（detectors.py 注释：期1 无面可提供原始二进制
#: 深检）——任何要求它的记录都无法关闭负面结论，这是账本 kind=open 的机器化表达。
DELIBERATELY_UNCOVERED = {"binary_content"}


def _class_name_literals(node: ast.AST) -> list[str]:
    """只取**作为类名出现**的字符串字面量。

    必须限定位置，否则会过度收集出假违规：
      · `["dex_text"] if analysis["matches_truncated"] else []`
        —— 下标键 `matches_truncated` 不是类名，不能收集（故不走 IfExp.test）；
      · `truncated_classes.add("cert_content" if kind == "certificates" else "text_content")`
        —— 比较操作数 `certificates` 是 facts 的 kind 名，不是类名。
    所以只递归 列表/集合/元组的元素、IfExp 的两个分支、以及 Call 的实参
    （`sorted(set(truncated_classes))` 这类不产字面量）。
    """
    out: list[str] = []
    if isinstance(node, (ast.List, ast.Set, ast.Tuple)):
        for element in node.elts:
            out.extend(_class_name_literals(element))
    elif isinstance(node, ast.IfExp):
        out.extend(_class_name_literals(node.body))
        out.extend(_class_name_literals(node.orelse))
    elif isinstance(node, ast.Call):
        for arg in node.args:
            out.extend(_class_name_literals(arg))
    elif isinstance(node, ast.Constant) and isinstance(node.value, str):
        out.append(node.value)
    return out


def _self_reported_classes(module: Path) -> list[str]:
    """一个面模块里所有「自报 truncated_classes」位置出现的字符串字面量。

    覆盖三种写法（都已存在于代码库）：
      1. dict 字面量键      —— `"truncated_classes": (["dex_text"] if … else [])`
      2. 下标赋值           —— `scope["truncated_classes"] = sorted(set(…))`
      3. 变量 append/add    —— `truncated_classes.append("dep_source_text")`
                               `truncated_classes.add("cert_content")`
    """
    tree = ast.parse(module.read_text(encoding="utf-8"))
    found: list[str] = []
    for node in ast.walk(tree):
        if isinstance(node, ast.Dict):
            for key, value in zip(node.keys, node.values):
                if isinstance(key, ast.Constant) and key.value == "truncated_classes":
                    found.extend(_class_name_literals(value))
        elif isinstance(node, ast.Assign):
            for target in node.targets:
                if (isinstance(target, ast.Subscript)
                        and isinstance(target.slice, ast.Constant)
                        and target.slice.value == "truncated_classes"):
                    found.extend(_class_name_literals(node.value))
        elif isinstance(node, ast.Call):
            fn = node.func
            if (isinstance(fn, ast.Attribute) and fn.attr in {"append", "add"}
                    and isinstance(fn.value, ast.Name)
                    and fn.value.id == "truncated_classes" and node.args):
                found.extend(_class_name_literals(node.args[0]))
    return found


def test_surfaces_exist_to_scan():
    """守护本身别空转：目录/模块必须在。"""
    assert SURFACES_DIR.is_dir(), SURFACES_DIR
    assert len(list(SURFACES_DIR.glob("*.py"))) >= 10


def test_surface_truncated_classes_are_vocabulary():
    """面侧自报的每个类名都必须在 CONTENT_CLASSES 里（N1 的直接回归守护）。"""
    offenders: dict[str, list[str]] = {}
    for module in sorted(SURFACES_DIR.glob("*.py")):
        bad = sorted(set(_self_reported_classes(module)) - set(CONTENT_CLASSES))
        if bad:
            offenders[module.name] = bad
    assert not offenders, (
        "以下面自报了词汇表外的内容类名，截断会在裁决层静默失效"
        f"（matrix.py:395 / detectors.py:232-234）：{offenders}；"
        f"合法名字见 surfaces.CONTENT_CLASSES = {list(CONTENT_CLASSES)}"
    )


def _surface_id_of(module: Path) -> str | None:
    """模块里 `SURFACE_ID = "xxx"` 的值。"""
    tree = ast.parse(module.read_text(encoding="utf-8"))
    for node in ast.walk(tree):
        if not isinstance(node, ast.Assign):
            continue
        for target in node.targets:
            if (isinstance(target, ast.Name) and target.id == "SURFACE_ID"
                    and isinstance(node.value, ast.Constant)
                    and isinstance(node.value.value, str)):
                return node.value.value
    return None


def test_self_reported_classes_actually_covered_by_that_surface():
    """更严一层：面自报的类必须是它**自己**在 SURFACE_COVERS 里声明能覆盖的类。

    否则类名虽在词汇表内，`detectors.py:226` 的 `klass not in SURFACE_COVERS[sid]`
    会先 `continue` 掉，阻塞同样落空。
    """
    bad: dict[str, list[str]] = {}
    for module in sorted(SURFACES_DIR.glob("*.py")):
        reported = set(_self_reported_classes(module))
        if not reported:
            continue
        sid = _surface_id_of(module)
        assert sid is not None, f"{module.name} 自报了 truncated_classes 却没有 SURFACE_ID"
        allowed = SURFACE_COVERS.get(sid, frozenset())
        if reported - allowed:
            bad[f"{module.name}(SURFACE_ID={sid})"] = sorted(reported - allowed)
    assert not bad, f"面自报了它自己在 SURFACE_COVERS 里并不覆盖的类：{bad}"


def test_vocabulary_single_source():
    """detectors 的 CONTENT_CLASSES 必须是 surfaces 词汇层的**同一个对象**（re-export，
    不是复制）。复制即漂移 —— 4d68bda5 收敛过的四类信息泄露之一。"""
    assert CONTENT_CLASSES is VOCAB_SOURCE


def test_surface_covers_within_vocabulary():
    """裁决侧消费的两张表也必须只用词汇表内的名字。"""
    covered = set().union(*SURFACE_COVERS.values()) if SURFACE_COVERS else set()
    assert covered - set(CONTENT_CLASSES) == set()
    assert {klass for _, klass in _SCOPE_CLASS_HINTS} - set(CONTENT_CLASSES) == set()


def test_every_class_covered_except_deliberate():
    """除故意无面的 binary_content 外，每个内容类都至少有一个面能覆盖。

    新增内容类却忘了在 SURFACE_COVERS 里给面 → 要求该类的记录永远无法关闭负面
    结论（全部降未检测），且不会有任何报错。
    """
    covered = set().union(*SURFACE_COVERS.values()) if SURFACE_COVERS else set()
    assert set(CONTENT_CLASSES) - covered == DELIBERATELY_UNCOVERED


def test_every_surface_id_in_covers_table():
    """每个面模块的 SURFACE_ID 都必须在 SURFACE_COVERS 里有条目（可为空集，
    如 dex/taint/semantic）。缺条目 = `SURFACE_COVERS.get(sid, frozenset())`
    静默返回空 → 该面的截断永远挡不住任何类。"""
    from ampkit_static.baseline.surfaces import SURFACE_REGISTRY

    missing = sorted(set(SURFACE_REGISTRY) - set(SURFACE_COVERS))
    assert not missing, f"SURFACE_COVERS 缺条目：{missing}"
