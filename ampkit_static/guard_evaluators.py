"""Guard evaluator registry for ampkit_static.

Each scenario registers a GuardEvaluator that knows how to
evaluate guard/sanitizer evidence for its specific vulnerability
pattern. The registry selects the evaluator by scenario_id.
"""
from __future__ import annotations

import re
from pathlib import Path
from typing import Any


class GuardEvaluator:
    """Base class for scenario-specific guard evaluation.

    Subclasses implement evaluate() to analyze a source file and
    determine whether a guard/sanitizer dominates the sink according
    to the scenario's proof obligations.
    """

    # Registry of evaluator classes by scenario_id
    _registry: dict[str, type[GuardEvaluator]] = {}

    scenario_id: str = ""
    policy: str = ""

    def evaluate(self, source_file: Path | None) -> dict[str, Any]:
        """Evaluate guard evidence for this scenario.

        Args:
            source_file: Path to the decompiled Java source file,
                or None if unavailable.

        Returns:
            A dict with at minimum: policy, status, proven, and
            scenario-specific proof_obligations.
        """
        raise NotImplementedError

    @classmethod
    def register(cls, scenario_id: str, evaluator_cls: type[GuardEvaluator]) -> None:
        """Register an evaluator class for a scenario_id."""
        cls._registry[scenario_id] = evaluator_cls

    @classmethod
    def for_scenario(cls, scenario_id: str) -> GuardEvaluator:
        """Get an evaluator instance for a scenario_id."""
        if scenario_id not in cls._registry:
            raise KeyError(
                f"No guard evaluator registered for scenario '{scenario_id}'. "
                f"Available: {list(cls._registry.keys())}"
            )
        return cls._registry[scenario_id]()

    @classmethod
    def has_evaluator(cls, scenario_id: str) -> bool:
        """Check if an evaluator is registered for a scenario_id."""
        return scenario_id in cls._registry


# ─── Proof obligation helpers (shared) ───

def balanced_region(text: str, start: int, opener: str, closer: str) -> tuple[str, int] | None:
    if start >= len(text) or text[start] != opener:
        return None
    depth = 0
    quote: str | None = None
    escaped = False
    for index in range(start, len(text)):
        char = text[index]
        if quote:
            if escaped:
                escaped = False
            elif char == "\\":
                escaped = True
            elif char == quote:
                quote = None
            continue
        if char in ('"', "'"):
            quote = char
        elif char == opener:
            depth += 1
        elif char == closer:
            depth -= 1
            if depth == 0:
                return text[start + 1 : index], index + 1
    return None


def parse_if_blocks(text: str) -> list[dict[str, Any]]:
    blocks = []
    for match in re.finditer(r"\bif\s*\(", text):
        paren_start = text.find("(", match.start())
        condition_region = balanced_region(text, paren_start, "(", ")")
        if not condition_region:
            continue
        condition, after_condition = condition_region
        cursor = after_condition
        while cursor < len(text) and text[cursor].isspace():
            cursor += 1
        then_region = balanced_region(text, cursor, "{", "}")
        if not then_region:
            continue
        then_body, after_then = then_region
        cursor = after_then
        while cursor < len(text) and text[cursor].isspace():
            cursor += 1
        else_body = None
        after_else = cursor
        if text.startswith("else", cursor):
            cursor += 4
            while cursor < len(text) and text[cursor].isspace():
                cursor += 1
            else_region = balanced_region(text, cursor, "{", "}")
            if else_region:
                else_body, after_else = else_region
        blocks.append(
            {
                "condition": condition,
                "then": then_body,
                "else": else_body,
                "start": match.start(),
                "end": after_else,
            }
        )
    return blocks


def resolve_constants(text: str) -> dict[str, str]:
    return dict(
        re.findall(
            r"(?:static\s+final\s+String|String)\s+([A-Za-z_$][\w$]*)\s*=\s*\"([^\"]+)\"\s*;",
            text,
        )
    )


def resolve_boolean(text: str, condition: str) -> str:
    stripped = condition.strip()
    name = stripped[1:].strip() if stripped.startswith("!") else stripped
    if re.fullmatch(r"[A-Za-z_$][\w$]*", name):
        match = re.search(
            rf"\bboolean\s+{re.escape(name)}\s*=\s*(.*?);", text, re.S
        )
        if match:
            expression = match.group(1).strip()
            return f"!({expression})" if stripped.startswith("!") else expression
    return condition


def allow_predicate(
    text: str, condition: str, uri_var: str
) -> tuple[bool, dict[str, Any]]:
    constants = resolve_constants(text)
    expression = resolve_boolean(text, condition)
    compact = re.sub(r"\s+", "", expression)
    negative = compact.startswith("!(") or compact.startswith("!")
    scheme_match = re.search(
        rf'(?P<token>"[^"]+"|[A-Za-z_$][\w$]*)\.equals\({re.escape(uri_var)}\.getScheme\(\)\)',
        expression,
        re.S,
    )
    host_match = re.search(
        rf'(?P<token>"[^"]+"|[A-Za-z_$][\w$]*)\.equals\({re.escape(uri_var)}\.getHost\(\)\)',
        expression,
        re.S,
    )
    def value(match: re.Match[str] | None) -> str | None:
        if not match:
            return None
        token = match.group("token")
        return token.strip('"') if token.startswith('"') else constants.get(token)
    scheme = value(scheme_match)
    host = value(host_match)
    has_and = "&&" in expression
    return (
        scheme == "https" and bool(host) and has_and,
        {
            "resolved_condition": expression,
            "negative_condition": negative,
            "scheme": scheme,
            "host": host,
            "requires_both": has_and,
        },
    )


# ─── DeeplinkWebView evaluator ───

class DeeplinkWebViewGuardEvaluator(GuardEvaluator):
    """Guard evaluator for android.deeplink-webview scenario.

    Checks whether a fail-closed allowlist (https scheme + host check)
    dominates the WebView.loadUrl sink, preventing external data from
    reaching the sink without validation.
    """

    scenario_id = "android.deeplink-webview"
    policy = "deeplink-webview-allowlist/v1"

    def evaluate(self, source_file: Path | None) -> dict[str, Any]:
        base = {
            "policy": self.policy,
            "status": "not_seen",
            "proven": False,
            "source_file": str(source_file) if source_file else None,
            "proof_obligations": {
                "same_tainted_value": False,
                "https_allowlist": False,
                "host_allowlist": False,
                "fail_closed": False,
                "dominates_sink": False,
                "not_reassigned": False,
            },
            "trace": [],
        }
        if not source_file:
            base["status"] = "not_proven"
            base["trace"].append("JADX display source unavailable")
            return base
        text = source_file.read_text(encoding="utf-8", errors="replace")
        sink_matches = list(re.finditer(r"\.loadUrl\(\s*([A-Za-z_$][\w$]*)\s*\)", text))
        guard_seen = "getScheme()" in text or "getHost()" in text or "isAllowed" in text
        if not sink_matches:
            base["status"] = "seen_not_proven" if guard_seen else "not_seen"
            base["trace"].append("No simple loadUrl(variable) sink in display source")
            return base
        for sink in sink_matches:
            tainted_var = sink.group(1)
            uri_match = re.search(
                rf"\bUri\s+([A-Za-z_$][\w$]*)\s*=\s*Uri\.parse\(\s*{re.escape(tainted_var)}\s*\)\s*;",
                text,
            )
            if not uri_match:
                continue
            uri_var = uri_match.group(1)
            base["proof_obligations"]["same_tainted_value"] = True
            for block in parse_if_blocks(text):
                predicate_ok, detail = allow_predicate(text, block["condition"], uri_var)
                if not predicate_ok:
                    continue
                base["proof_obligations"]["https_allowlist"] = detail["scheme"] == "https"
                base["proof_obligations"]["host_allowlist"] = bool(detail["host"])
                sink_in_then = ".loadUrl(" in block["then"]
                sink_in_else = block["else"] is not None and ".loadUrl(" in block["else"]
                negative = detail["negative_condition"]
                allowed_branch = "else" if negative else "then"
                rejected_body = block["then"] if negative else (block["else"] or "")
                sink_in_allowed = sink_in_else if negative else sink_in_then
                sink_in_rejected = sink_in_then if negative else sink_in_else
                sink_after = sink.start() >= block["end"]
                explicit_reject = "return;" in rejected_body or "throw " in rejected_body
                implicit_end_reject = (
                    block["else"] is not None
                    and sink_in_allowed
                    and not sink_in_rejected
                    and not re.sub(r"[\s}]", "", text[block["end"] :])
                )
                early_return_shape = (
                    block["else"] is None
                    and negative
                    and explicit_reject
                    and sink_after
                )
                fail_closed = explicit_reject or implicit_end_reject
                dominates = sink_in_allowed or early_return_shape
                assignment_region_start = max(uri_match.end(), block["start"])
                assignment_region = text[assignment_region_start : sink.start()]
                reassigned = bool(
                    re.search(rf"\b{re.escape(tainted_var)}\s*=(?!=)", assignment_region)
                )
                base["proof_obligations"]["fail_closed"] = fail_closed
                base["proof_obligations"]["dominates_sink"] = dominates
                base["proof_obligations"]["not_reassigned"] = not reassigned
                base["trace"].append(
                    {
                        "tainted_value": tainted_var,
                        "parsed_uri": uri_var,
                        "condition": detail["resolved_condition"],
                        "allowed_branch": allowed_branch,
                        "scheme": detail["scheme"],
                        "host": detail["host"],
                        "explicit_reject": explicit_reject,
                        "implicit_method_end_reject": implicit_end_reject,
                        "sink_in_allowed_branch": sink_in_allowed,
                        "sink_in_rejected_branch": bool(sink_in_rejected),
                        "reassigned_before_sink": reassigned,
                    }
                )
                if all(base["proof_obligations"].values()) and not sink_in_rejected:
                    base["status"] = "proven"
                    base["proven"] = True
                    return base
        base["status"] = "seen_not_proven" if guard_seen else "not_seen"
        if not base["trace"]:
            base["trace"].append(
                "Guard-like API/call did not satisfy all control-flow proof obligations"
            )
        return base


# ─── Register evaluators ───

GuardEvaluator.register("android.deeplink-webview", DeeplinkWebViewGuardEvaluator)
