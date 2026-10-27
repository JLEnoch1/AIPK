"""Native plugin (MethodChannel) analysis for Flutter APKs.

Flutter's dangerous operations — WebView ``loadUrl``, SQL, file IO, network —
live in the *native* plugin layer (Java/Kotlin in ``classes.dex``), bridged from
Dart over a ``MethodChannel``. The Dart business logic sits in ``libapp.so``
(native machine code, un-decompilable), but the **channel name** and **method
name** are string constants present on *both* sides:

  - the Dart surface, extracted by :mod:`surface_extract` as
    ``method_channels``, and
  - the JADX-decompiled Java source (``new MethodChannel(..., "com.x/ch")``).

This module aligns those two halves and traces data flow *inside* the native
handler. It is pure, deterministic, offline logic — no FlowDroid, no LLM, no
subprocess — so it is fully unit-testable against synthetic JADX output.

The reachability gap: ``libapp.so`` cannot be decompiled, so we cannot prove the
Dart side actually calls ``invokeMethod("openUrl", …)``. What we *can* prove
deterministically is the native half of the bridge: channel + method are wired,
and inside the handler the tainted ``call.argument(...)`` value reaches a
``loadUrl`` sink. The remaining "did Dart really invoke it" question is left to
the six-gate layer (reachability is then model-assessed, never tool-verified).
"""
from __future__ import annotations

import re
from dataclasses import dataclass, field
from pathlib import Path
from typing import Any

# ────────────────────────────────────────────────────────────
# Recognition patterns (JADX-decompiled Java / Kotlin→Java)
# ────────────────────────────────────────────────────────────

# `new MethodChannel(..., "channel/name")` or `MethodChannel(..., "ch")`.
# We find the call, then extract the *last* string literal in its argument list
# (the channel name is the final positional argument).
_METHOD_CHANNEL_RE = re.compile(r"\bnew\s+MethodChannel\s*\(|\bMethodChannel\s*\(")

# `void onMethodCall(MethodCall call, Result result)` — the handler entry point.
_ON_METHOD_CALL_RE = re.compile(
    r"\b(?:public\s+)?void\s+onMethodCall\s*\(\s*(?:final\s+)?MethodCall\s+(\w+)"
)

# Lambda-form handler: `setMethodCallHandler((call, result) -> {...})` or
# `setMethodCallHandler((MethodCall call, MethodChannel.Result result) -> {...})`.
_LAMBDA_HANDLER_RE = re.compile(
    r"\.setMethodCallHandler\s*\(\s*\(\s*([^)]*)\)\s*->\s*\{"
)

# Method dispatch: `call.method.equals("openUrl")` / `"openUrl".equals(call.method)`
# / `call.method == "openUrl"` / `call.method.equals("openUrl")`.
_DISPATCH_RE = re.compile(
    r'(?:(\w+)\.method\.equals\s*\(\s*"([^"]+)"\s*\)'
    r'|"([^"]+)"\s*\.equals\s*\(\s*(\w+)\.method\s*\)'
    r'|(\w+)\.method\s*(?:==|!=)\s*"([^"]+)"'
    r'|"([^"]+)"\s*(?:==|!=)\s*(\w+)\.method)'
)

# `call.argument("url")` — with optional cast / explicit generic.
# Also `call.<String>argument("url")` and `(String) call.argument("url")`.
# Parameterized by the MethodCall variable name, because JADX does NOT preserve
# the javac parameter name — it synthesizes its own (``call``, ``methodCall``,
# ``methodCall2``, …). Hardcoding ``call`` silently misses real handlers.
def _argument_call_re(call_var: str) -> re.Pattern[str]:
    return re.compile(
        rf"{re.escape(call_var)}\s*\.\s*(?:<[^>]*>\s*)?argument\s*\(\s*\"([^\"]+)\"\s*\)"
    )


# Assignment of an argument to a local: `String url = ... call.argument("url")`.
def _arg_assign_re(call_var: str) -> re.Pattern[str]:
    return re.compile(
        r"\b(?:final\s+)?(?:String|Object|Map|List|[\w<>?\[\].]+)\s+(\w+)\s*=\s*"
        r"(?:\([^)]*\)\s*)?"
        rf"{re.escape(call_var)}\s*\.\s*(?:<[^>]*>\s*)?argument\s*\(\s*\"([^\"]+)\"\s*\)"
    )


# Loose assignment form. JADX folds `String url = call.argument("url"); if (url
# == null) return;` into `(url = (String) call.argument("url")) == null` — the
# assignment is an expression *inside* a condition, with no type prefix. This
# looser form catches any `ident = ... call.argument("key")` assignment
# regardless of context (declaration, inline condition, field write). Recall is
# favoured here; the six-gate layer is where precision is enforced.
def _arg_assign_re_loose(call_var: str) -> re.Pattern[str]:
    return re.compile(
        rf"\b(\w+)\s*=\s*(?:\([^)]*\)\s*)?"
        rf"{re.escape(call_var)}\s*\.\s*(?:<[^>]*>\s*)?argument\s*\(\s*\"([^\"]+)\"\s*\)"
    )

# WebView loadUrl sink (the first vertical-slice sink). We locate ``.loadUrl(``
# and then balance the parens to extract the full argument expression (which may
# itself contain nested calls like ``call.argument("url")``).
_LOAD_URL_CALL_RE = re.compile(r"\.loadUrl\s*\(")

# Strip a surrounding cast: `(String) url` → `url`.
_CAST_STRIP_RE = re.compile(r"^\s*\([^)]*\)\s*([A-Za-z_$][\w$]*)\s*$")

# Simple identifier (a local variable carrying taint).
_IDENT_RE = re.compile(r"^[A-Za-z_$][\w$]*$")


# ────────────────────────────────────────────────────────────
# Data model
# ────────────────────────────────────────────────────────────


@dataclass
class NativeHandler:
    """A MethodChannel handler discovered in JADX-decompiled source."""

    channel_name: str
    file: str  # path relative to the JADX sources root
    call_var: str = "call"  # MethodCall parameter name (JADX-synthesized)
    method_calls: list[str] = field(default_factory=list)  # dispatched method names
    argument_keys: list[str] = field(default_factory=list)  # call.argument("x") keys
    sink_calls: list[str] = field(default_factory=list)  # e.g. ["loadUrl"]
    handler_body: str = ""  # onMethodCall method body (for taint tracing)

    def to_dict(self) -> dict[str, Any]:
        return {
            "channel_name": self.channel_name,
            "file": self.file,
            "call_var": self.call_var,
            "method_calls": list(self.method_calls),
            "argument_keys": list(self.argument_keys),
            "sink_calls": list(self.sink_calls),
        }


@dataclass
class TaintPath:
    """A source→sink data flow proven inside one native handler."""

    argument_key: str  # "url"
    sink: str  # "loadUrl"
    variable: str  # carrying local variable; "" when the argument is inline
    file: str

    def to_dict(self) -> dict[str, Any]:
        return {
            "source": f'call.argument("{self.argument_key}")',
            "argument_key": self.argument_key,
            "sink": self.sink,
            "variable": self.variable,
            "file": self.file,
        }


# ────────────────────────────────────────────────────────────
# Method-body extraction
# ────────────────────────────────────────────────────────────


def _balanced_body(text: str, open_index: int) -> str:
    """Return the balanced `{...}` block starting at ``open_index``.

    ``open_index`` must point at the opening brace. Handles nested braces and
    string literals (naively — sufficient for JADX output).
    """
    depth = 0
    in_string = False
    escape = False
    for i in range(open_index, len(text)):
        ch = text[i]
        if in_string:
            if escape:
                escape = False
            elif ch == "\\":
                escape = True
            elif ch == '"':
                in_string = False
            continue
        if ch == '"':
            in_string = True
        elif ch == "{":
            depth += 1
        elif ch == "}":
            depth -= 1
            if depth == 0:
                return text[open_index : i + 1]
    return text[open_index:]


def _balanced_parens(text: str, open_index: int) -> tuple[str, int] | None:
    """Return ``(content, close_index)`` for a balanced paren group.

    ``open_index`` must point at the opening ``(``. Handles nested parens and
    string literals, so ``f(call.argument("x"))`` yields the full argument.
    """
    if open_index >= len(text) or text[open_index] != "(":
        return None
    depth = 0
    in_string = False
    escape = False
    for i in range(open_index, len(text)):
        ch = text[i]
        if in_string:
            if escape:
                escape = False
            elif ch == "\\":
                escape = True
            elif ch == '"':
                in_string = False
            continue
        if ch == '"':
            in_string = True
        elif ch == "(":
            depth += 1
        elif ch == ")":
            depth -= 1
            if depth == 0:
                return text[open_index + 1 : i], i
    return None


def extract_handler_body(text: str, call_var: str = "call") -> str:
    """Return the onMethodCall body, or ``""`` if not found."""
    for m in _ON_METHOD_CALL_RE.finditer(text):
        brace = text.find("{", m.end())
        if brace == -1:
            continue
        body = _balanced_body(text, brace)
        # The body must reference the MethodCall variable to be a real handler.
        if call_var in body:
            return body
    return ""


def _lambda_call_var(params: str) -> str | None:
    """Return the MethodCall variable name from a lambda parameter list.

    The first parameter is the ``MethodCall`` (conventionally ``call``). Accepts
    both ``call, result`` and ``MethodCall call, Result result`` forms.
    """
    first = params.split(",", 1)[0].strip()
    if not first:
        return None
    # "MethodCall call" → "call"; "call" → "call".
    return first.split()[-1]


def extract_handler(text: str) -> tuple[str, str] | None:
    """Return ``(call_var, body)`` for a MethodChannel handler, or None.

    Recognises both the explicit anonymous-class form (``void onMethodCall``)
    and the lambda form (``setMethodCallHandler((call, result) -> {…})``).
    """
    # Explicit onMethodCall form.
    for m in _ON_METHOD_CALL_RE.finditer(text):
        call_var = m.group(1)
        brace = text.find("{", m.end())
        if brace == -1:
            continue
        body = _balanced_body(text, brace)
        if call_var in body:
            return call_var, body
    # Lambda form.
    for m in _LAMBDA_HANDLER_RE.finditer(text):
        call_var = _lambda_call_var(m.group(1))
        if not call_var:
            continue
        brace = text.find("{", m.end() - 1)
        if brace == -1:
            continue
        body = _balanced_body(text, brace)
        if call_var in body:
            return call_var, body
    return None


# ────────────────────────────────────────────────────────────
# Extraction
# ────────────────────────────────────────────────────────────


def _channel_literal(text: str) -> str | None:
    """Extract the channel name from the first MethodChannel(...) constructor.

    The channel name is the last string literal in the argument list.
    """
    for m in _METHOD_CHANNEL_RE.finditer(text):
        brace = text.find("(", m.start())
        if brace == -1:
            continue
        depth = 0
        literals: list[str] = []
        in_string = False
        escape = False
        buf = ""
        for i in range(brace, len(text)):
            ch = text[i]
            if in_string:
                if escape:
                    buf += ch
                    escape = False
                elif ch == "\\":
                    buf += ch
                    escape = True
                elif ch == '"':
                    literals.append(buf)
                    buf = ""
                    in_string = False
                else:
                    buf += ch
                continue
            if ch == '"':
                in_string = True
            elif ch == "(":
                depth += 1
            elif ch == ")":
                depth -= 1
                if depth == 0:
                    # Last string literal before the close paren is the channel.
                    return literals[-1] if literals else None
    return None


def find_native_handlers(sources_root: Path) -> list[NativeHandler]:
    """Scan a JADX sources tree for MethodChannel handlers.

    A source file is a candidate if it contains both a ``MethodChannel``
    constructor (giving the channel name) and an ``onMethodCall`` handler.
    """
    handlers: list[NativeHandler] = []
    if not sources_root.is_dir():
        return handlers
    for java_file in sorted(sources_root.rglob("*.java")):
        try:
            text = java_file.read_text(encoding="utf-8", errors="replace")
        except OSError:
            continue
        channel = _channel_literal(text)
        if not channel:
            continue
        handler = extract_handler(text)
        if not handler:
            continue
        call_var, body = handler
        methods = sorted({m for m in _extract_dispatched(body, call_var)})
        argument_keys = sorted({k for k in _argument_call_re(call_var).findall(body)})
        sinks = sorted({s for s in _extract_sinks(body)})
        handlers.append(
            NativeHandler(
                channel_name=channel,
                file=str(java_file.relative_to(sources_root)),
                call_var=call_var,
                method_calls=methods,
                argument_keys=argument_keys,
                sink_calls=sinks,
                handler_body=body,
            )
        )
    return handlers


def _extract_dispatched(body: str, call_var: str) -> list[str]:
    """Collect dispatched method names from call.method comparisons."""
    out: list[str] = []
    for m in _DISPATCH_RE.finditer(body):
        # Each alternative contributes a method name at a different group index.
        # Group pairs: (1,2) a.method.equals("b"), (3,4) "b".equals(a.method),
        # (5,6) a.method=="b", (7,8) "b"==a.method.
        for var_idx, lit_idx in ((1, 2), (3, 4), (5, 6), (7, 8)):
            if m.group(var_idx) and m.group(lit_idx):
                out.append(m.group(lit_idx))
    return out


def _extract_sinks(body: str) -> list[str]:
    """Collect sink method names present in a handler body."""
    return ["loadUrl" for _ in _LOAD_URL_CALL_RE.finditer(body)]


def _load_url_args(body: str) -> list[str]:
    """Return the argument expressions of every ``loadUrl(...)`` call."""
    args: list[str] = []
    for m in _LOAD_URL_CALL_RE.finditer(body):
        open_index = body.find("(", m.end() - 1)
        if open_index == -1:
            continue
        group = _balanced_parens(body, open_index)
        if group is None:
            continue
        content, _ = group
        args.append(content.strip())
    return args


# ────────────────────────────────────────────────────────────
# Handler-internal taint tracing (source → sink)
# ────────────────────────────────────────────────────────────


def trace_handler_taint(handler: NativeHandler) -> list[TaintPath]:
    """Trace ``call.argument(...)`` → ``loadUrl(...)`` inside one handler.

    Deterministic and local (single-method) — it does not cross method
    boundaries, matching the fixed shape of a Flutter plugin handler. It proves
    the *native* half of the bridge: a tainted argument reaches the sink.

    Handles three JADX emission shapes:
      A. ``loadUrl(call.argument("url"))``              — inline argument call
      B. ``loadUrl((String) call.argument("url"))``     — cast-wrapped argument
      C. ``String url = call.argument("url"); loadUrl(url)`` — via local
    """
    body = handler.handler_body
    if not body:
        return []

    arg_call = _argument_call_re(handler.call_var)

    # Local variables assigned from a tainted argument. Use the loose form so
    # both `String url = call.argument("url")` and JADX's folded
    # `(url = call.argument("url")) == null` are captured.
    tainted_vars: dict[str, str] = {
        m.group(1): m.group(2) for m in _arg_assign_re_loose(handler.call_var).finditer(body)
    }

    paths: list[TaintPath] = []
    for arg_expr in _load_url_args(body):
        # Shapes A & B: an argument call inside the sink argument (the regex is
        # not anchored, so it also matches through a leading cast).
        inline = arg_call.search(arg_expr)
        if inline:
            key = inline.group(1)
            paths.append(TaintPath(argument_key=key, sink="loadUrl", variable="", file=handler.file))
            continue
        # Shape C: cast-wrapped local, then a plain local variable.
        variable = ""
        cast = _CAST_STRIP_RE.match(arg_expr)
        if cast:
            variable = cast.group(1)
        elif _IDENT_RE.match(arg_expr):
            variable = arg_expr
        if variable and variable in tainted_vars:
            paths.append(
                TaintPath(
                    argument_key=tainted_vars[variable],
                    sink="loadUrl",
                    variable=variable,
                    file=handler.file,
                )
            )
    return paths


# ────────────────────────────────────────────────────────────
# Channel alignment (Dart surface ↔ native handler)
# ────────────────────────────────────────────────────────────


def align_channels(
    dart_channels: list[str],
    handlers: list[NativeHandler],
) -> list[NativeHandler]:
    """Return handlers whose channel name appears in the Dart surface.

    The Dart side leaks the same channel string (``surface.method_channels``).
    A handler is "wired" only when both sides reference the same channel name —
    this is the strongest cross-language evidence available without decompiling
    ``libapp.so``.
    """
    dart_set = set(dart_channels)
    return [h for h in handlers if h.channel_name in dart_set]
