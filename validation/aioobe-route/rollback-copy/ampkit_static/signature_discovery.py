"""Deterministic source-signature discovery from Semgrep anchors.

The LLM must not invent Soot signatures.  When a rule identifies an
application-defined source (for example a ContentProvider callback parameter),
this module converts the enclosing JADX method declaration into a concrete Soot
signature.  The signature can then be fed back into FlowDroid and its use is
fully traceable to a file/line rule match.
"""
from __future__ import annotations

import re
from pathlib import Path
from typing import Any


JAVA_LANG_TYPES = {
    "Boolean", "Byte", "Character", "Class", "Double", "Float", "Integer",
    "Long", "Object", "Short", "String", "StringBuffer", "StringBuilder",
    "Throwable", "Void",
}
PRIMITIVES = {"boolean", "byte", "char", "double", "float", "int", "long", "short", "void"}


def _strip_generics(value: str) -> str:
    previous = value
    while True:
        current = re.sub(r"<[^<>]*>", "", previous)
        if current == previous:
            return current
        previous = current


def _resolve_type(raw: str, package: str, imports: dict[str, str]) -> str:
    value = re.sub(r"@[\w.]+(?:\([^)]*\))?\s*", "", raw).strip()
    value = re.sub(r"\b(?:final|volatile|transient)\b\s*", "", value).strip()
    value = _strip_generics(value).replace("...", "[]").replace(" ", "")
    dimensions = ""
    while value.endswith("[]"):
        dimensions += "[]"
        value = value[:-2]
    if value in PRIMITIVES or "." in value or not value:
        resolved = value
    elif value in imports:
        resolved = imports[value]
    elif value in JAVA_LANG_TYPES:
        resolved = f"java.lang.{value}"
    else:
        resolved = f"{package}.{value}" if package else value
    return resolved + dimensions


def _split_parameters(raw: str) -> list[str]:
    result: list[str] = []
    current: list[str] = []
    depth = 0
    for char in raw:
        if char == "<":
            depth += 1
        elif char == ">" and depth:
            depth -= 1
        if char == "," and depth == 0:
            result.append("".join(current).strip())
            current = []
        else:
            current.append(char)
    if current:
        result.append("".join(current).strip())
    return [value for value in result if value]


def _declaration_near(lines: list[str], line_number: int) -> tuple[str, int] | None:
    """Return the nearest enclosing-looking Java declaration and its line."""
    start = min(max(line_number - 1, 0), max(len(lines) - 1, 0))
    for index in range(start, max(-1, start - 120), -1):
        candidate = lines[index].strip()
        if not candidate or candidate.startswith(("//", "*", "@")):
            continue
        # Join bounded multi-line signatures until the opening brace/semicolon.
        joined = candidate
        cursor = index + 1
        while "{" not in joined and ";" not in joined and cursor < min(len(lines), index + 12):
            joined += " " + lines[cursor].strip()
            cursor += 1
        if re.search(r"\b(?:if|for|while|switch|catch|new)\s*\(", joined):
            continue
        if re.search(r"\b[\w.$<>?\[\]]+\s+[A-Za-z_$][\w$]*\s*\([^;]*\)\s*(?:throws\s+[^\{]+)?\{", joined):
            return joined, index + 1
    return None


def soot_signature_for_anchor(source_root: Path, anchor: dict[str, Any]) -> dict[str, Any] | None:
    relative = str(anchor.get("path") or anchor.get("file") or "").replace("\\", "/").lstrip("./")
    try:
        line_number = int(anchor.get("line") or 0)
    except (TypeError, ValueError):
        return None
    if not relative or line_number <= 0:
        return None
    source_file = (source_root / relative).resolve()
    try:
        source_file.relative_to(source_root.resolve())
    except ValueError:
        return None
    if not source_file.is_file():
        return None
    text = source_file.read_text(encoding="utf-8", errors="replace")
    lines = text.splitlines()
    declaration = _declaration_near(lines, line_number)
    if not declaration:
        return None
    declaration_text, declaration_line = declaration

    package_match = re.search(r"(?m)^\s*package\s+([\w.]+)\s*;", text)
    package = package_match.group(1) if package_match else ""
    imports = {
        imported.rsplit(".", 1)[-1]: imported
        for imported in re.findall(r"(?m)^\s*import\s+([\w.]+)\s*;", text)
        if not imported.endswith(".*")
    }
    class_name = source_file.stem.split("$", 1)[0]
    qualified_class = f"{package}.{class_name}" if package else class_name

    normalized = re.sub(r"\s+", " ", declaration_text)
    method_match = re.search(
        r"(?:^|\s)([\w.$<>?\[\]]+)\s+([A-Za-z_$][\w$]*)\s*\((.*?)\)\s*(?:throws\s+[^\{]+)?\{",
        normalized,
    )
    if not method_match:
        return None
    return_type = _resolve_type(method_match.group(1), package, imports)
    method_name = method_match.group(2)
    parameter_types: list[str] = []
    for parameter in _split_parameters(method_match.group(3)):
        cleaned = re.sub(r"@[\w.]+(?:\([^)]*\))?\s*", "", parameter).strip()
        tokens = cleaned.split()
        if len(tokens) < 2:
            continue
        type_text = " ".join(tokens[:-1])
        parameter_types.append(_resolve_type(type_text, package, imports))
    signature = (
        f"<{qualified_class}: {return_type} {method_name}"
        f"({','.join(parameter_types)})>"
    )
    return {
        "signature": signature,
        "anchor": {"path": relative, "line": line_number},
        "declaration_line": declaration_line,
        "method_name": method_name,
        "discovery": "semgrep_anchor_enclosing_method",
    }


def discover_scenario_source_signatures(
    source_root: Path | None,
    facts: list[dict[str, Any]],
    scenario_id: str,
) -> list[dict[str, Any]]:
    if source_root is None or not source_root.is_dir():
        return []
    discovered: list[dict[str, Any]] = []
    seen: set[str] = set()
    for fact in facts:
        if fact.get("scenario_id") != scenario_id or fact.get("kind") != "source":
            continue
        item = soot_signature_for_anchor(source_root, fact.get("anchor") or {})
        # Only a rule anchored on the application method declaration may turn
        # that method into a FlowDroid source.  A source API used *inside* a
        # method must stay an API source; promoting its enclosing method would
        # over-taint every parameter/local and manufacture extra paths.
        if (
            item
            and item["anchor"]["line"] == item["declaration_line"]
            and item["signature"] not in seen
        ):
            seen.add(item["signature"])
            item["fact_id"] = fact.get("fact_id")
            item["rule_id"] = fact.get("rule_id")
            discovered.append(item)
    return discovered
