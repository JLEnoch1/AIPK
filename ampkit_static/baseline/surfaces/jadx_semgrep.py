"""jadx_semgrep — 只读复用主功能 `ampkit scan` 产物（E1/R12）。

baseline **不自跑** jadx/semgrep（A6 最小可执行）：本面读
`ctx.scan_cache`（build_context 按 run.json artifact.sha256 匹配探测）指向的
`stage/semgrep/results.json` 与 JADX 源码树。

FACTS CONTRACT (design §3.3):
    cache_found: bool
    scan_output: str           （summary 用相对/文件名，不放绝对路径进报告内容）
    semgrep_facts: [{check_id, path, line, severity, message}]  capped
    semgrep_fact_count: int
    has_jadx_sources: bool

缓存缺失 → failed + 可操作 hint（「先跑 ampkit scan」）——非对称规则保证
正面命中项不受阻塞（IT-05/E2E-08），只有依赖本面的负面结论降未检测。
"""
from __future__ import annotations

import json
from typing import TYPE_CHECKING, Any

from ampkit_static.baseline.surfaces import SurfaceResult

if TYPE_CHECKING:  # runtime import 会成环，见 context.py 纪律
    from ampkit_static.baseline.context import SampleContext

SURFACE_ID = "jadx_semgrep"

__all__ = ["scan_jadx_semgrep", "SURFACE_ID"]

_MAX_FACTS = 5000


def scan_jadx_semgrep(ctx: "SampleContext") -> SurfaceResult:
    probe = ctx.scan_cache
    if not probe.found:
        return SurfaceResult.failed(SURFACE_ID, probe.hint or "ampkit scan 产物缺失（E1/R12）")
    if probe.semgrep_results is None:
        return SurfaceResult.failed(
            SURFACE_ID,
            f"scan 输出 {probe.scan_output.name if probe.scan_output else '?'} 缺 "
            f"stage/semgrep/results.json（E1）",
        )
    try:
        raw = json.loads(probe.semgrep_results.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError) as exc:
        return SurfaceResult.failed(SURFACE_ID, f"semgrep results 不可读: {exc}")

    results = raw.get("results") if isinstance(raw, dict) else None
    if not isinstance(results, list):
        return SurfaceResult.failed(SURFACE_ID, "semgrep results.json 无 results 数组（schema 不符）")

    facts_list: list[dict[str, Any]] = []
    for entry in results[:_MAX_FACTS]:
        if not isinstance(entry, dict):
            continue
        start = entry.get("start") or {}
        extra = entry.get("extra") or {}
        facts_list.append({
            "check_id": str(entry.get("check_id", "")),
            "path": str(entry.get("path", "")),
            "line": start.get("line"),
            "severity": str(extra.get("severity", "")),
            "message": str(extra.get("message", ""))[:200],
        })
    return SurfaceResult(
        surface_id=SURFACE_ID,
        facts={
            "cache_found": True,
            "scan_output": probe.scan_output.name if probe.scan_output else "",
            "semgrep_facts": facts_list,
            "semgrep_fact_count": len(results),
            "has_jadx_sources": probe.jadx_sources is not None,
        },
        scope={
            "applicable": True,
            "source": "ampkit scan cache (E1, sha256-matched)",
            "semgrep_result_count": len(results),
            "facts_cap": _MAX_FACTS,
            # 类名必须取自 surfaces.CONTENT_CLASSES（此处曾写 "semgrep_facts"，那是
            # 上面 facts 的键名，不是内容类 → 截断在 matrix 侧静默失效）。
            "truncated_classes": (["java_source_patterns"] if len(results) > _MAX_FACTS else []),
        },
        truncated=len(results) > _MAX_FACTS,
    )
