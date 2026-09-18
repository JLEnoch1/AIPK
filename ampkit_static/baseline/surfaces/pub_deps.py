"""pub_deps — 薄封装，只读复用 flutter/pub_fetcher（动作6：依赖源码敏感日志）。

⚠️ 只读契约（IT-11）：PubFetcher 一行不改；`fetch()` 返回拼接源码文本
（无逐文件归属——O 级已知局限，location 记到 dep#L<line>，细化归属需
pub_fetcher 暴露逐文件输出，属只读库演进，另立需求）。

FACTS CONTRACT (design §3.3):
    deps_declared: [DartDependency dict]     泄漏出的精确包名+版本（§3.6）
    deps_recovered: [{name, version, chars, log_lines_indexed}]
    fetch_errors: [str]                      PubFetcher.errors（W4/G4 输入）
    log_call_index: [{dep, line, text}]      机制级预筛（print/log 形态行，
                                             capped 200 字符/行、2000 行）
    offline: bool                            --no-fetch-deps 用户选择

⚠️ log_call_index 的 text 可能含敏感值 —— 仅限 detectors 在内存中做
pack 清单（log_apis × sensitive_vars）合取匹配；Hit.evidence_ref 只允许
引用命中的 api/var token 与位置，**绝不复制原文**（UT-14d 脱敏红线）。

判据在 pack、机制在这里：预筛 regex 是通用 print/log 调用形态（机制常量），
「哪些 api 算日志、哪些变量算敏感」由 3.7.1 的 pack detectors 决定，
合取在 detectors 层完成。
"""
from __future__ import annotations

import re
from typing import TYPE_CHECKING, Any

from ampkit_static.baseline.surfaces import FAILED, SurfaceResult
from ampkit_static.baseline.surfaces.dart_surface import merged_dart_surface

if TYPE_CHECKING:  # runtime import 会成环，见 context.py 纪律
    from ampkit_static.baseline.context import SampleContext

from ampkit_static.flutter.pub_fetcher import PubFetcher

SURFACE_ID = "pub_deps"

__all__ = ["scan_pub_deps", "SURFACE_ID"]

_MAX_DEPS_FETCHED = 40
_MAX_INDEX_LINES = 2000
_MAX_LINE_CHARS = 200

#: 机制级预筛：任何 print/log 形态的调用行（判据清单在 pack 3.7.1 detectors）
_LOG_LINE_RE = re.compile(
    r"(?i)\b(?:print|debugPrint|log|logger|logging|console\s*\.\s*log|"
    r"System\s*\.\s*out\s*\.\s*print\w*)\s*\("
)


def scan_pub_deps(ctx: "SampleContext") -> SurfaceResult:
    if not ctx.flutter.is_flutter or not ctx.flutter.is_aot:
        return SurfaceResult.not_applicable(
            SURFACE_ID, "detect_flutter: is_flutter/is_aot = False（§6.8）")

    surface = merged_dart_surface(ctx)
    if surface is None:
        return SurfaceResult.failed(SURFACE_ID, "libapp.so 提取失败，pub-cache 泄漏不可得")

    deps = surface.dependencies
    facts: dict[str, Any] = {
        "deps_declared": [d.to_dict() for d in deps[:100]],
        "deps_recovered": [],
        "fetch_errors": [],
        "log_call_index": [],
        "offline": not ctx.fetch_deps,
    }
    scope: dict[str, Any] = {
        "applicable": True,
        "deps_declared_count": len(deps),
        "deps_fetch_cap": _MAX_DEPS_FETCHED,
    }

    if not deps:
        # 无 pub-cache 泄漏：无可恢复依赖。W4 语义（泄漏已提取∧镜像可达）——
        # 泄漏面为空 = 无输入，非失败；负面结论由 matrix 按 W4 评估。
        scope["note"] = "无 pub-cache 路径泄漏，依赖源码不可恢复（W4 输入为空）"
        return SurfaceResult(surface_id=SURFACE_ID, facts=facts, scope=scope)

    if not ctx.fetch_deps:
        return SurfaceResult(
            surface_id=SURFACE_ID, state=FAILED, facts=facts,
            scope={**scope, "reason": "offline by --no-fetch-deps"},
            errors=["--no-fetch-deps：离线运行，依赖源码未恢复（G4 形态）——"
                    "敏感日志 detector 相关记录负面结论降未检测，正面命中不受阻（§6.7）"],
        )

    fetcher = PubFetcher()
    index: list[dict[str, Any]] = []
    recovered: list[dict[str, Any]] = []
    for dep in deps[:_MAX_DEPS_FETCHED]:
        text = fetcher.fetch(dep)
        if text is None:
            continue
        log_lines = 0
        for line_no, line in enumerate(text.splitlines(), start=1):
            if _LOG_LINE_RE.search(line):
                log_lines += 1
                if len(index) < _MAX_INDEX_LINES:
                    index.append({
                        "dep": f"{dep.name}-{dep.version}",
                        "line": line_no,
                        "text": line.strip()[:_MAX_LINE_CHARS],
                    })
        recovered.append({
            "name": dep.name, "version": dep.version,
            "chars": len(text), "log_lines_indexed": log_lines,
        })
    if len(deps) > _MAX_DEPS_FETCHED:
        scope["deps_not_fetched"] = len(deps) - _MAX_DEPS_FETCHED

    facts["deps_recovered"] = recovered
    facts["fetch_errors"] = [e[:300] for e in fetcher.errors[:50]]
    facts["log_call_index"] = index
    scope["deps_recovered_count"] = len(recovered)
    scope["log_lines_indexed"] = len(index)
    scope["index_truncated"] = len(index) >= _MAX_INDEX_LINES
    errors = []
    if fetcher.errors:
        errors.append(f"{len(fetcher.errors)} 个镜像拉取失败（G4：私有依赖源码丢失，"
                      f"开源依赖可经 _PUB_MIRROR_HOSTS fallback）")
    return SurfaceResult(
        surface_id=SURFACE_ID,
        # 部分恢复仍是 success（errors 如实申报，W4 由 matrix 按 fetch_errors 判）
        facts=facts,
        scope=scope,
        errors=errors,
        truncated=scope["index_truncated"],
    )
