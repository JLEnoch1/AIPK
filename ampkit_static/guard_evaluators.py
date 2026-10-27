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
    # "requires both scheme AND host" holds under two shapes JADX emits:
    #   (A && B)          — the positive conjunction
    #   !A || !B          — its De Morgan equivalent (a negative guard: reject
    #                       unless both hold). JADX inverts `if (!(A && B))`
    #                       into `if (!A || !B)` for handlers in anonymous
    #                       inner classes, which the raw `&&` check misses.
    has_and = "&&" in expression or (
        negative and "||" in expression and scheme and host
    )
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
                # "Fail-closed" means: when the guard rejects, the sink is
                # unreachable. Two shapes satisfy this:
                #   explicit_reject       — reject branch returns/throws.
                #   implicit_end_reject   — sink sits only in the allowed branch
                #     and no sink appears *after* the if (so a rejected value
                #     never falls through to a later sink). We check "no later
                #     sink" by position rather than "nothing after the block"
                #     because JADX wraps the guard in an anonymous-inner-class
                #     handler, leaving closing braces/parens (`});`) after the
                #     if — which the old `not re.sub(r"[\s}]", ...)` mistook
                #     for a real statement.
                implicit_end_reject = (
                    block["else"] is not None
                    and sink_in_allowed
                    and not sink_in_rejected
                    and not any(s.start() >= block["end"] for s in sink_matches)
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


# ─── IntentRedirect evaluator ───

# Patterns that indicate external (attacker-controlled) input
ATTACKER_CONTROLLED_INPUT_PATTERNS = [
    r"\.getStringExtra\(",
    r"\.getDataString\(",
    r"\.getQueryParameter\(",
    r"\.getStringExtra\(.*\)",
]


class IntentRedirectGuardEvaluator(GuardEvaluator):
    """Guard evaluator for android.intent-redirect scenario.

    Checks whether a fail-closed allowlist (setPackage/setComponent/
    resolveActivity/permission) dominates the startActivity sink,
    preventing an external Intent from reaching unexpected components.

    Proof obligations:
    1. same_tainted_value: getIntent() result (or derivation) reaches
       startActivity argument.
    2. guard_seen: setPackage/setComponent/resolveActivity/permission
       called on tainted Intent before sink.
    3. guard_result_controls_branch: Guard call result determines
       whether startActivity is reached.
    4. fail_closed: If guard fails, sink unreachable.
    5. allowlist_not_attacker_controlled: setPackage/setComponent
       argument is compile-time constant, not external input.
    6. guard_dominates_sink: Guard allow-branch contains sink, or
       reject-branch prevents reaching sink.
    """

    scenario_id = "android.intent-redirect"
    policy = "intent-target-allowlist/v1"

    def evaluate(self, source_file: Path | None) -> dict[str, Any]:
        base = {
            "policy": self.policy,
            "status": "not_seen",
            "proven": False,
            "source_file": str(source_file) if source_file else None,
            "proof_obligations": {
                "same_tainted_value": False,
                "guard_seen": False,
                "guard_result_controls_branch": False,
                "fail_closed": False,
                "allowlist_not_attacker_controlled": False,
                "guard_dominates_sink": False,
            },
            "trace": [],
        }
        if not source_file:
            base["status"] = "not_proven"
            base["trace"].append("JADX display source unavailable")
            return base
        text = source_file.read_text(encoding="utf-8", errors="replace")

        # ─── Obligation 1: same_tainted_value ───
        # Find getIntent() assignments and startActivity() calls
        # Check that the same tainted Intent variable flows from source to sink
        intent_var_match = re.search(
            r"\bIntent\s+([A-Za-z_$][\w$]*)\s*=\s*.*?getIntent\(\)", text
        )
        if not intent_var_match:
            # Also check: Intent intent = getIntent();
            intent_var_match = re.search(
                r"\b([A-Za-z_$][\w$]*)\s*=\s*.*?getIntent\(\)", text
            )
        if not intent_var_match:
            base["status"] = "not_seen"
            base["trace"].append("No getIntent() assignment found in source")
            return base
        intent_var = intent_var_match.group(1)
        base["proof_obligations"]["same_tainted_value"] = True

        # ─── Obligation 2: guard_seen ───
        # Check for setPackage, setComponent, resolveActivity, or permission check
        # Also check for generic guard boolean function calls (isTargetAllowed, isAllowed, etc.)
        guard_seen_patterns = [
            (r"\b" + re.escape(intent_var) + r"\.setPackage\(", "setPackage"),
            (r"\b" + re.escape(intent_var) + r"\.setComponent\(", "setComponent"),
            (r"\b" + re.escape(intent_var) + r"\.resolveActivity\(", "resolveActivity"),
            (r"enforcePermission|checkPermission", "permission_check"),
            # Generic guard boolean function calls that indicate a guard check exists
            (r"\bisTargetAllowed\b|\bisAllowed\b|\bisSafe\b|\bisWhitelisted\b|\bisValid\b|\ballowed\b", "generic_guard"),
        ]
        guard_seen = False
        guard_type = None
        for pattern, label in guard_seen_patterns:
            if re.search(pattern, text):
                guard_seen = True
                guard_type = label
                break
        base["proof_obligations"]["guard_seen"] = guard_seen

        if not guard_seen:
            base["status"] = "not_seen"
            base["trace"].append("No guard pattern (setPackage/setComponent/resolveActivity/permission) found")
            return base

        # ─── Obligation 5: allowlist_not_attacker_controlled ───
        # Check if setPackage/setComponent argument comes from external input
        attacker_controlled = False
        if guard_type in ("setPackage", "setComponent"):
            # Extract the argument to setPackage/setComponent
            arg_match = re.search(
                rf"\b{re.escape(intent_var)}\.(?:setPackage|setComponent)\(([^)]+)\)",
                text,
            )
            if arg_match:
                arg = arg_match.group(1).strip()
                # Check if arg is a string literal or static final constant
                if arg.startswith('"') and arg.endswith('"'):
                    # Compile-time constant string → not attacker-controlled
                    attacker_controlled = False
                elif re.fullmatch(r"[A-Za-z_$][\w$]*", arg):
                    # Could be a constant — check resolve_constants
                    constants = resolve_constants(text)
                    if arg in constants:
                        attacker_controlled = False
                    else:
                        # Variable but not a known constant — check if derived from external input
                        for ext_pattern in ATTACKER_CONTROLLED_INPUT_PATTERNS:
                            # Check if the argument variable is assigned from external input
                            assignment_match = re.search(
                                rf"\b{re.escape(arg)}\s*=\s*.*({ext_pattern})", text
                            )
                            if assignment_match:
                                attacker_controlled = True
                                break
                        # Also check direct chaining: intent.setPackage(intent.getStringExtra(...))
                        for ext_pattern in ATTACKER_CONTROLLED_INPUT_PATTERNS:
                            if re.search(ext_pattern, arg):
                                attacker_controlled = True
                                break
                else:
                    # Complex expression — check for attacker-controlled patterns
                    for ext_pattern in ATTACKER_CONTROLLED_INPUT_PATTERNS:
                        if re.search(ext_pattern, arg):
                            attacker_controlled = True
                            break
        base["proof_obligations"]["allowlist_not_attacker_controlled"] = not attacker_controlled

        # ─── Obligation 3 & 4 & 6: guard_result_controls_branch, fail_closed, guard_dominates_sink ───
        # Use parse_if_blocks to check if the guard controls a branch containing startActivity
        sink_pattern = rf"\bstartActivity\(\s*{re.escape(intent_var)}\s*\)"
        sink_alt_pattern = rf"\b\w+\.startActivity\(\s*{re.escape(intent_var)}\s*\)"
        sink_matches = list(re.finditer(sink_pattern, text)) + list(re.finditer(sink_alt_pattern, text))

        # Check if startActivity is in any if-block controlled by guard
        controls_branch = False
        fail_closed = False
        dominates = False

        for block in parse_if_blocks(text):
            condition = block["condition"]
            then_body = block["then"]
            else_body = block["else"]

            # Check if condition references guard-related APIs/patterns
            # Broadened to include generic guard boolean variables (allowed, isAllowed, etc.)
            # that may result from a prior guard API call
            guard_in_condition = bool(
                re.search(
                    r"isTargetAllowed|isAllowed|isSafe|isWhitelisted|"
                    r"setPackage|setComponent|resolveActivity|"
                    r"enforcePermission|checkPermission|"
                    r"allowed|isPermitted|isValid",
                    condition,
                )
            ) or bool(
                re.search(
                    rf"{re.escape(intent_var)}\.(?:getPackage|getComponent|resolveActivity)",
                    condition,
                )
            )

            if not guard_in_condition:
                continue

            # Check which branch has the sink
            sink_in_then = any(
                re.search(rf"\bstartActivity\(", then_body)
                for _ in [1]
            ) or bool(re.search(rf"\bstartActivity\(", then_body))
            sink_in_else = else_body is not None and bool(re.search(rf"\bstartActivity\(", else_body))

            # Determine which branch is the "allow" branch
            # Negative conditions: if (!allowed) means then = reject, else = allow
            negative_condition = condition.strip().startswith("!")

            if negative_condition:
                allow_branch_has_sink = sink_in_else
                reject_branch_has_sink = sink_in_then
                reject_body = then_body
            else:
                allow_branch_has_sink = sink_in_then
                reject_branch_has_sink = sink_in_else or False
                reject_body = else_body or ""

            # Obligation 3: guard_result_controls_branch
            if allow_branch_has_sink or (negative_condition and not reject_branch_has_sink):
                controls_branch = True

            # Obligation 4: fail_closed
            explicit_reject = "return;" in reject_body or "throw " in reject_body
            # Implicit method-end reject: else branch is None and no code after the if block
            remaining_after_block = re.sub(r"[\s}]", "", text[block["end"]:])
            implicit_end_reject = (
                else_body is None
                and not allow_branch_has_sink
                and not remaining_after_block
            )
            # Early return shape: if (!guard) { return; } ... startActivity(intent);
            early_return_shape = (
                negative_condition
                and explicit_reject
                and not allow_branch_has_sink
            )
            fail_closed = explicit_reject or implicit_end_reject or early_return_shape

            # Obligation 6: guard_dominates_sink
            dominates = allow_branch_has_sink or early_return_shape

            base["trace"].append({
                "condition": condition,
                "guard_in_condition": guard_in_condition,
                "negative_condition": negative_condition,
                "sink_in_then": sink_in_then,
                "sink_in_else": sink_in_else,
                "allow_branch_has_sink": allow_branch_has_sink,
                "reject_branch_has_sink": reject_branch_has_sink,
                "explicit_reject": explicit_reject,
                "implicit_end_reject": implicit_end_reject,
                "early_return_shape": early_return_shape,
                "guard_type": guard_type,
                "attacker_controlled": attacker_controlled,
            })

            # If this block satisfies all remaining obligations, we can prove
            if controls_branch and fail_closed and dominates and not attacker_controlled:
                break

        base["proof_obligations"]["guard_result_controls_branch"] = controls_branch
        base["proof_obligations"]["fail_closed"] = fail_closed
        base["proof_obligations"]["guard_dominates_sink"] = dominates

        # ─── Final verdict ───
        # Conservative: any unproven obligation → seen_not_proven
        if all(base["proof_obligations"].values()):
            base["status"] = "proven"
            base["proven"] = True
        else:
            base["status"] = "seen_not_proven"
            if not base["trace"]:
                base["trace"].append(
                    "Guard-like API/call did not satisfy all control-flow proof obligations"
                )
        return base


# ─── Register evaluators ───

GuardEvaluator.register("android.deeplink-webview", DeeplinkWebViewGuardEvaluator)
GuardEvaluator.register("android.intent-redirect", IntentRedirectGuardEvaluator)


# ─── LLM semantic guard evaluation (advisory layer) ───


def llm_guard_assessment(
    source_file: Path | None,
    scenario_id: str,
    guard_config: dict[str, Any],
    *,
    llm_config: Any | None = None,
    timeout_seconds: int = 30,
) -> dict[str, Any]:
    """Run LLM semantic guard assessment as an advisory layer.

    This is NOT a replacement for the formal regex-based guard evaluators.
    It provides semantic understanding of guard effectiveness that regex
    cannot capture:
    - contains() bypass (e.g., url.contains("example.com") matches "evil.example.com")
    - Custom validator effectiveness (e.g., isTargetAllowed() logic)
    - setPackage() with attacker-controlled arguments
    - Complex guard chains that regex can't trace

    The LLM assessment is advisory_only and never overrides tool-level
    guard proofs. It is stored in finding.extensions.llm_guard_assessment.

    Returns dict with:
      - assessment_method: "llm_semantic"
      - advisory_only: True
      - guard_effective: bool | None  (None = inconclusive)
      - reasoning: str
      - bypass_scenarios: list[str]  (if guard appears bypassable)
      - confidence: "high" | "medium" | "low"
    """
    if not source_file or not source_file.is_file():
        return {
            "assessment_method": "llm_semantic",
            "advisory_only": True,
            "guard_effective": None,
            "reasoning": "Source file unavailable for LLM guard assessment",
            "bypass_scenarios": [],
            "confidence": "low",
        }

    try:
        text = source_file.read_text(encoding="utf-8", errors="replace")
    except OSError:
        return {
            "assessment_method": "llm_semantic",
            "advisory_only": True,
            "guard_effective": None,
            "reasoning": "Could not read source file for LLM guard assessment",
            "bypass_scenarios": [],
            "confidence": "low",
        }

    # Build scenario-specific guard assessment prompt
    sink_method = guard_config.get("sink_method_signature", "")
    policy = guard_config.get("policy", scenario_id)

    if scenario_id == "android.deeplink-webview":
        prompt = _build_deeplink_webview_guard_prompt(text, sink_method)
    elif scenario_id == "android.intent-redirect":
        prompt = _build_intent_redirect_guard_prompt(text, sink_method)
    else:
        prompt = _build_generic_guard_prompt(text, scenario_id, sink_method)

    # Call LLM
    from ampkit_static.llm_adapter import LLMConfig, call_llm
    if llm_config is None:
        llm_config = LLMConfig.from_env()

    result = call_llm(
        prompt,
        llm_config,
        system_prompt=(
            "You are an expert Android security reviewer evaluating guard/sanitizer effectiveness. "
            "You assess whether a guard check is fail-closed (always blocks malicious input) or "
            "bypassable (can be circumvented by an attacker). Respond with valid JSON only."
        ),
        timeout_seconds=timeout_seconds,
    )

    if result["status"] != "complete":
        return {
            "assessment_method": "llm_semantic",
            "advisory_only": True,
            "guard_effective": None,
            "reasoning": f"LLM call failed: {result.get('error', 'unknown')}",
            "bypass_scenarios": [],
            "confidence": "low",
        }

    return _parse_llm_guard_assessment(result.get("response") or "")


def _build_deeplink_webview_guard_prompt(source_text: str, sink_method: str) -> str:
    """Build prompt for LLM guard assessment of deeplink-webview scenario."""
    # Truncate to focus on guard-relevant code
    truncated = source_text[:30_000] if len(source_text) > 30_000 else source_text
    return f"""Evaluate the guard/sanitizer effectiveness for a WebView deeplink vulnerability.

**Sink**: loadUrl() is called with a URL from external Intent data.
**Guard**: The app checks URI scheme and host before loading.

**Source code**:
```java
{truncated}
```

Assess:
1. Is getScheme()/getHost() used to check the URL?
2. Does the check use contains() (bypassable: "evil.example.com" matches contains("example.com"))?
3. Does the check use equals() (more secure but still needs exact match)?
4. Is the guard fail-closed (if check fails, loadUrl is NOT reached)?
5. Can the guard be bypassed by an attacker?

Respond with JSON:
```json
{{
  "guard_effective": true/false/null,
  "reasoning": "brief explanation",
  "bypass_scenarios": ["scenario1", "scenario2"],
  "confidence": "high/medium/low"
}}
```"""


def _build_intent_redirect_guard_prompt(source_text: str, sink_method: str) -> str:
    """Build prompt for LLM guard assessment of intent-redirect scenario."""
    truncated = source_text[:30_000] if len(source_text) > 30_000 else source_text
    return f"""Evaluate the guard/sanitizer effectiveness for an Intent redirect vulnerability.

**Sink**: startActivity() is called with a tainted Intent from getIntent().
**Guard**: The app checks the target package/component before forwarding.

**Source code**:
```java
{truncated}
```

Assess:
1. Is setPackage()/setComponent() used to constrain the target?
2. Is the argument to setPackage() a compile-time constant (safe) or attacker-controlled (bypassable)?
3. Does equals()/contains() check the target package name?
4. Is the guard fail-closed (if check fails, startActivity is NOT reached)?
5. Can the guard be bypassed by an attacker providing a crafted Intent?

Respond with JSON:
```json
{{
  "guard_effective": true/false/null,
  "reasoning": "brief explanation",
  "bypass_scenarios": ["scenario1", "scenario2"],
  "confidence": "high/medium/low"
}}
```"""


def _build_generic_guard_prompt(source_text: str, scenario_id: str, sink_method: str) -> str:
    """Build prompt for LLM guard assessment of a generic scenario."""
    truncated = source_text[:30_000] if len(source_text) > 30_000 else source_text
    return f"""Evaluate the guard/sanitizer effectiveness for vulnerability: {scenario_id}.

**Sink method**: {sink_method or 'N/A'}

**Source code**:
```java
{truncated}
```

Assess:
1. Is there a guard check before the sink?
2. Is the guard fail-closed (if check fails, sink is NOT reached)?
3. Can the guard be bypassed by an attacker?

Respond with JSON:
```json
{{
  "guard_effective": true/false/null,
  "reasoning": "brief explanation",
  "bypass_scenarios": ["scenario1", "scenario2"],
  "confidence": "high/medium/low"
}}
```"""


def _parse_llm_guard_assessment(raw_response: str) -> dict[str, Any]:
    """Parse LLM guard assessment response."""
    import json

    # Strip markdown fences
    json_text = raw_response
    fence_match = re.search(r"```(?:json)?\s*\n(.*?)\n```", raw_response, re.S)
    if fence_match:
        json_text = fence_match.group(1)

    try:
        data = json.loads(json_text)
    except json.JSONDecodeError:
        brace_match = re.search(r"\{[\s\S]*\}", raw_response)
        if brace_match:
            try:
                data = json.loads(brace_match.group())
            except json.JSONDecodeError:
                return {
                    "assessment_method": "llm_semantic",
                    "advisory_only": True,
                    "guard_effective": None,
                    "reasoning": "Could not parse LLM response",
                    "bypass_scenarios": [],
                    "confidence": "low",
                }
        else:
            return {
                "assessment_method": "llm_semantic",
                "advisory_only": True,
                "guard_effective": None,
                "reasoning": "Could not parse LLM response",
                "bypass_scenarios": [],
                "confidence": "low",
            }

    guard_effective = data.get("guard_effective")
    if guard_effective is not None and not isinstance(guard_effective, bool):
        guard_effective = None

    return {
        "assessment_method": "llm_semantic",
        "advisory_only": True,
        "guard_effective": guard_effective,
        "reasoning": str(data.get("reasoning", "")),
        "bypass_scenarios": [
            str(s) for s in (data.get("bypass_scenarios") or []) if isinstance(s, str)
        ],
        "confidence": str(data.get("confidence", "medium")).lower(),
    }
