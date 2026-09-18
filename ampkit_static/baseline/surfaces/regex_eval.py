"""regex_eval — 白名单正则安全求值（动作8，3.5.2/3.5.3 辅助线索）。

⚠️ 这不是 pack 取证面（11 面清单无 regex_eval）—— 是 detectors / 期3
semantic 面共用的**工具模块**，注册进 SURFACE_REGISTRY 会被 check_registry
正确拒绝（bug-2 断言的守护范围）。

一手结论（V3，findings 2026-09-15）：Dart 白名单 `endsWith("zcygov.cn")`
缺前导点 → `evil-zcygov.cn` 通过校验（可绕过）；Java 层
`endsWith(".zcygov.cn")` 带前导点 → 正确挡住。**两层必须分开看**（该发现
2026-09-15 定级修正为 hardening：深链入口被 Java 层正确防护）。

安全求值三道防线（UT-06b）：
1. 解码失败 / 括号不平衡 → 拒绝求值（refused + 原因）
2. ReDoS 结构形态（嵌套量词、超大重复上界）→ 拒绝求值
3. 通过结构检查的模式才进入实测：攻击者域名 + 合法主域两组样本
所有拒绝都是**数据**（EvalOutcome.refused），不 raise 不 hang。
"""
from __future__ import annotations

import re
from dataclasses import dataclass, field

__all__ = ["EvalOutcome", "evaluate_whitelist_pattern", "analyze_endswith_domain",
           "is_redos_shape"]

_MAX_PATTERN_LEN = 512
_MAX_SAMPLE_DOMAINS = 20

# ReDoS 结构形态：嵌套量词 (a+)+ / (a*)* / (a{2,}){2,}，以及超大重复上界
_NESTED_QUANTIFIER_RE = re.compile(r"[+*}]\s*[)\]]\s*[+*{]|[+*]\)|\{\d{4,},")
_BIG_REPEAT_RE = re.compile(r"\{(\d+),(\d*)\}")


@dataclass(frozen=True)
class EvalOutcome:
    """一次白名单求值的结果 —— 线索（clue）语义，永不直接定案。"""

    pattern: str
    refused: bool
    refuse_reason: str = ""
    matches_legit: list[str] = field(default_factory=list)
    matches_attacker: list[str] = field(default_factory=list)
    bypassable: bool = False          # 攻击者样本命中 → 可绕过线索

    def to_dict(self) -> dict:
        return {
            "pattern": self.pattern, "refused": self.refused,
            "refuse_reason": self.refuse_reason,
            "matches_legit": list(self.matches_legit),
            "matches_attacker": list(self.matches_attacker),
            "bypassable": self.bypassable,
        }


def _balanced(pattern: str) -> bool:
    depth = 0
    escaped = False
    for char in pattern:
        if escaped:
            escaped = False
            continue
        if char == "\\":
            escaped = True
        elif char == "(":
            depth += 1
        elif char == ")":
            depth -= 1
            if depth < 0:
                return False
    return depth == 0 and not escaped


def is_redos_shape(pattern: str) -> bool:
    """结构级 ReDoS 形态检测（不执行模式本身）。"""
    if _NESTED_QUANTIFIER_RE.search(pattern):
        return True
    for match in _BIG_REPEAT_RE.finditer(pattern):
        high = match.group(2)
        if (high and int(high) > 1000) or (not high and int(match.group(1)) > 1000):
            return True
    return False


def evaluate_whitelist_pattern(
    pattern: str,
    *,
    legit_domains: list[str],
    attacker_domains: list[str],
) -> EvalOutcome:
    """解码 → 结构检查 → 双组样本实测。任何拒绝都是数据，不 raise。"""
    if not pattern or len(pattern) > _MAX_PATTERN_LEN:
        return EvalOutcome(pattern[:80], refused=True, refuse_reason="空或超长模式")
    if not _balanced(pattern):
        return EvalOutcome(pattern, refused=True, refuse_reason="括号不平衡")
    if is_redos_shape(pattern):
        return EvalOutcome(pattern, refused=True, refuse_reason="ReDoS 结构形态（嵌套量词/超大重复）")
    try:
        compiled = re.compile(pattern)
    except re.error as exc:
        return EvalOutcome(pattern, refused=True, refuse_reason=f"解码失败: {exc}")

    legit_hits = [d for d in legit_domains[:_MAX_SAMPLE_DOMAINS] if compiled.search(d)]
    attacker_hits = [d for d in attacker_domains[:_MAX_SAMPLE_DOMAINS] if compiled.search(d)]
    return EvalOutcome(
        pattern=pattern, refused=False,
        matches_legit=legit_hits, matches_attacker=attacker_hits,
        bypassable=bool(attacker_hits),
    )


def analyze_endswith_domain(
    literal: str,
    main_domain: str,
) -> EvalOutcome:
    """endsWith("…") 字面量的前导点判定（V3 一手结论的机器化）。

    `endsWith("zcygov.cn")`   → evil-zcygov.cn 命中 → bypassable（缺前导点）
    `endsWith(".zcygov.cn")`  → evil-zcygov.cn 不命中 → 正确防护
    """
    domain = literal.strip().strip('"').strip("'")
    if not domain or "." not in domain:
        return EvalOutcome(literal, refused=True, refuse_reason="非域名字面量")
    attacker = f"evil-{domain.lstrip('.')}"
    legit = f"app.{domain.lstrip('.')}"
    bypassable = attacker.endswith(domain)
    return EvalOutcome(
        pattern=f'endsWith("{domain}")', refused=False,
        matches_legit=[legit] if legit.endswith(domain) else [],
        matches_attacker=[attacker] if bypassable else [],
        bypassable=bypassable,
    )
