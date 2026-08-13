"""Map Soot/FlowDroid path nodes back to bounded JADX source locations.

Known limitations (v2):
  - JADX decompilation format changes can make method declarations unrecognizable
  - Overloaded methods (same name, different parameters) may match the wrong overload
  - Anonymous/inner class mapping depends on JADX output layout
  - The precision field tracks how reliable each mapping is:
    - "statement": exact line matched (high confidence)
    - "method": method declaration matched (medium confidence)
    - "class_only": only class file found (low confidence)
    - "unmapped": no mapping possible
"""
from __future__ import annotations

import re
from pathlib import Path
from typing import Any


SOOT_METHOD = re.compile(r"<([^:>]+):\s+(.+?)\s+([\w$<>]+)\(([^)]*)\)>")

# JADX may emit type-qualified parameter names like "String p0" or "int i"
JAVA_PARAM = re.compile(r"(?:final\s+)?([\w.$<>?\[\]]+)\s+(?:[\w$]+)")


def _arity(arguments: str) -> int:
    value = arguments.strip()
    return 0 if not value else value.count(",") + 1


def _soot_to_java_type(soot_type: str) -> str:
    """Convert a Soot type to a likely Java type name for matching.

    Examples:
      java.lang.String → String
      android.content.Intent → Intent
      int → int
    """
    if "." not in soot_type:
        return soot_type
    return soot_type.rsplit(".", 1)[-1]


def _soot_param_types(arguments: str) -> list[str]:
    """Extract parameter type names from Soot signature arguments.

    Returns short type names (without package) for matching against
    Java source code.
    """
    value = arguments.strip()
    if not value:
        return []
    parts = [p.strip() for p in value.split(",")]
    return [_soot_to_java_type(p) for p in parts if p]


def _source_file_for_class(sources: Path, class_name: str) -> tuple[Path | None, str | None]:
    # JADX generally writes inner/anonymous classes into the outer class file.
    outer = class_name.split("$", 1)[0]
    relative = outer.replace(".", "/") + ".java"
    candidate = sources / relative
    if candidate.is_file():
        return candidate, relative
    # Some decompilers keep a literal $ file; retain this bounded fallback.
    literal_relative = class_name.replace(".", "/") + ".java"
    literal = sources / literal_relative
    if literal.is_file():
        return literal, literal_relative
    return None, relative


def _method_regions(lines: list[str], method_name: str, arity: int) -> list[tuple[int, int]]:
    """Find method declaration regions in Java source.

    Matches method declarations by name and arity (number of parameters).
    This is more reliable than matching by name alone, but overloaded methods
    with the same arity may still match incorrectly.
    """
    regions: list[tuple[int, int]] = []
    escaped = re.escape(method_name)
    declaration = re.compile(
        rf"(?:^|\s){escaped}\s*\((?P<args>[^)]*)\)\s*(?:throws\s+[^{{]+)?{{"
    )
    for index, line in enumerate(lines):
        match = declaration.search(line)
        if not match or _arity(match.group("args")) != arity:
            continue
        depth = line.count("{") - line.count("}")
        end = index
        while depth > 0 and end + 1 < len(lines):
            end += 1
            depth += lines[end].count("{") - lines[end].count("}")
        regions.append((index, end))
    return regions


def _method_regions_with_params(
    lines: list[str],
    method_name: str,
    param_types: list[str],
) -> list[tuple[int, int]]:
    """Find method declaration regions with parameter type matching.

    This is more precise than arity-only matching for overloaded methods.
    Falls back to arity-only matching if parameter type matching fails.
    """
    # First try with arity matching
    arity = len(param_types)
    arity_regions = _method_regions(lines, method_name, arity)

    if len(arity_regions) <= 1 or not param_types:
        return arity_regions

    # Multiple regions found — try to disambiguate using parameter types
    precise_regions: list[tuple[int, int]] = []
    escaped = re.escape(method_name)
    declaration = re.compile(
        rf"(?:^|\s){escaped}\s*\((?P<args>[^)]*)\)\s*(?:throws\s+[^{{]+)?{{"
    )
    for index, line in enumerate(lines):
        match = declaration.search(line)
        if not match:
            continue
        args_text = match.group("args")
        if _arity(args_text) != arity:
            continue

        # Try to match parameter types
        java_params = JAVA_PARAM.findall(args_text)
        if len(java_params) == len(param_types):
            # Check if the short type names match
            type_match = True
            for java_type, soot_type in zip(java_params, param_types):
                java_short = java_type.rsplit(".", 1)[-1] if "." in java_type else java_type
                if java_short != soot_type and java_short.lower() != soot_type.lower():
                    # Allow some flexibility: remove generics
                    java_base = re.sub(r"<[^>]*>", "", java_short)
                    soot_base = re.sub(r"<[^>]*>", "", soot_type)
                    if java_base != soot_base:
                        type_match = False
                        break
            if type_match:
                depth = line.count("{") - line.count("}")
                end = index
                while depth > 0 and end + 1 < len(lines):
                    end += 1
                    depth += lines[end].count("{") - lines[end].count("}")
                precise_regions.append((index, end))

    return precise_regions if precise_regions else arity_regions


def _called_api(statement: str) -> tuple[str | None, str | None]:
    matches = list(SOOT_METHOD.finditer(statement or ""))
    if not matches:
        return None, None
    called = matches[-1]
    return called.group(3), called.group(1)


def _statement_line(
    lines: list[str],
    regions: list[tuple[int, int]],
    statement: str,
) -> tuple[int | None, str]:
    api_name, api_class = _called_api(statement)
    if not regions:
        return None, "class_only"
    if api_name:
        if api_name == "<init>" and api_class:
            token = re.compile(rf"\bnew\s+{re.escape(api_class.rsplit('.', 1)[-1])}\s*\(")
        else:
            token = re.compile(rf"(?:\.|\b){re.escape(api_name)}\s*\(")
        matches: list[int] = []
        for start, end in regions:
            matches.extend(
                index + 1 for index in range(start, end + 1) if token.search(lines[index])
            )
        literals = re.findall(r'"([^"\\]*(?:\\.[^"\\]*)*)"', statement or "")
        if literals and len(matches) > 1:
            literal_matches = [
                line_number
                for line_number in matches
                if all(literal in lines[line_number - 1] for literal in literals)
            ]
            if literal_matches:
                matches = literal_matches
        if len(matches) == 1:
            return matches[0], "statement"
    # A method declaration is still a stable code location, but is explicitly
    # marked approximate rather than presented as the exact source/sink line.
    return regions[0][0] + 1, "method"


def map_path_nodes_to_jadx(
    taint_path: list[str],
    sources: Path | None,
    *,
    path_nodes: list[dict[str, Any]] | None = None,
) -> list[dict[str, Any]]:
    raw_nodes = list(taint_path or [])
    structured = list(path_nodes or [])
    node_count = max(len(raw_nodes), len(structured))
    if node_count == 0:
        return []
    mapped: list[dict[str, Any]] = []
    cache: dict[str, list[str]] = {}
    for index in range(node_count):
        node = raw_nodes[index] if index < len(raw_nodes) else ""
        detail = structured[index] if index < len(structured) else {}
        statement = str(detail.get("statement") or "")
        signature_text = str(detail.get("method") or node)
        signature_match = SOOT_METHOD.search(signature_text)
        entry: dict[str, Any] = {
            "node": node or signature_text,
            "method_signature": signature_match.group(0) if signature_match else None,
            "class_name": signature_match.group(1) if signature_match else None,
            "method_name": signature_match.group(3) if signature_match else None,
            "source_file": None,
            "source_file_path": None,
            "line_number": None,
            "precision": "unmapped",
            "statement": statement or None,
            "access_path": detail.get("access_path"),
        }
        if not signature_match or sources is None:
            mapped.append(entry)
            continue
        source_file, relative = _source_file_for_class(sources, signature_match.group(1))
        entry["source_file"] = relative
        if source_file is None:
            entry["precision"] = "class_not_found"
            mapped.append(entry)
            continue
        entry["source_file_path"] = str(source_file)
        if relative not in cache:
            cache[relative] = source_file.read_text(
                encoding="utf-8", errors="replace"
            ).splitlines()
        lines = cache[relative]

        # Use parameter-type-aware matching for overloaded methods
        param_types = _soot_param_types(signature_match.group(4))
        regions = _method_regions_with_params(
            lines,
            signature_match.group(3),
            param_types,
        )
        line_number, precision = _statement_line(lines, regions, statement)
        entry["line_number"] = line_number
        entry["precision"] = precision
        mapped.append(entry)
    return mapped
