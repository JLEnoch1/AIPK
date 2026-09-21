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

import os
import re
import threading
import time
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
_CONTEXT_WINDOW = 5        # ±5 行窗口（合取判据在 detectors，见 _dual_detector_371）
_MAX_SOURCE_BYTES_PER_DEP = 16_000_000   # PubFetcher 构造参数（默认 2MB 截断大包）

#: 依赖拉取的**整体** wall-clock 预算（秒）。内网镜像够用，且把最坏情况从
#: 「不可预测」压成有界 —— 见 `_fetch_with_deadline` 的为什么。
_OVERALL_FETCH_DEADLINE_SECONDS = 90.0

#: 机制级预筛：任何 print/log 形态的调用行（判据清单在 pack 3.7.1 detectors）
_LOG_LINE_RE = re.compile(
    r"(?i)\b(?:print|debugPrint|log|logger|logging|console\s*\.\s*log|"
    r"System\s*\.\s*out\s*\.\s*print\w*)\s*\("
)


def _fetch_with_deadline(fetcher: Any, dep: Any, budget: float) -> tuple[Any, str | None]:
    """在 daemon 线程里跑一次 `fetcher.fetch(dep)`，最多等 `budget` 秒。

    为什么不能只靠 PubFetcher 的 per-request `timeout=4.0`：它挡不住「TCP 已建立
    但对端静默不返回」这一形态。实测（2026-09-21，A 路径账本补跑）内网镜像
    `pub.cai-inc.com` 就是如此——连接 `ESTABLISHED`、进程 0% CPU、**24 分钟只耗
    44 秒 CPU**，而 40 dep × 3 镜像 × 4s 的理论上限才 8 分钟，说明 per-request
    超时在某些 socket 阶段并未生效。`PubFetcher` 是只读库（IT-11），不能改它，
    所以整体 deadline 只能在**调用侧**强制。

    `daemon=True` 是必须的：放弃等待时线程不得阻塞解释器退出。
    （`ThreadPoolExecutor` 的 worker 是非 daemon 且经 atexit join，一个挂死的
    worker 能把整个进程退出卡住 —— 对扫描器是致命的。）

    Return `(text, error)`；`error is None` 表示成功。error 串形态与原先
    except 分支一致（`Type: message`），由调用侧补 `dep-version: ` 前缀。
    """
    box: dict[str, Any] = {}

    def _run() -> None:
        try:
            box["text"] = fetcher.fetch(dep)
        except Exception as exc:  # noqa: BLE001 — 单包含器化（EOFError/解压异常等）
            box["error"] = f"{type(exc).__name__}: {str(exc)[:120]}"

    worker = threading.Thread(target=_run, daemon=True)
    worker.start()
    worker.join(budget)
    if worker.is_alive():
        return None, f"OverallTimeout: 单次拉取超过剩余预算 {budget:.0f}s（对端静默不返回）"
    return box.get("text"), box.get("error")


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

    # timeout=4：40 deps × 3 镜像级联，10s 超时在死镜像上放大为 20 分钟
    # （gpcclient 首跑实测）；4s 对内网镜像足够，级联最坏 ~8 分钟。
    fetcher = PubFetcher(timeout=4.0, max_bytes=_MAX_SOURCE_BYTES_PER_DEP)
    index: list[dict[str, Any]] = []
    recovered: list[dict[str, Any]] = []
    fetch_failures: list[str] = []
    # 开发机代理 workaround：系统代理（Clash 等）会拦截内网镜像域名导致
    # SSL UNEXPECTED_EOF（gpcclient 首跑 G4 误报根因）。no_proxy 值来自
    # 泄漏 dep 自身的 pub_host —— 数据驱动零硬编码；生产内网无代理不受影响。
    # PubFetcher 只读（IT-11），故在其调用侧临时置环境、fetch 完恢复。
    mirror_hosts = sorted({d.pub_host for d in deps[:_MAX_DEPS_FETCHED] if d.pub_host})
    saved_no_proxy = os.environ.get("no_proxy")
    if mirror_hosts:
        merged = ",".join(filter(None, [saved_no_proxy, *mirror_hosts]))
        os.environ["no_proxy"] = merged
    # 整体 wall-clock 预算：per-request timeout 挡不住「对端静默不返回」（见
    # _fetch_with_deadline）。到点即 break，未尝试的依赖数如实进 scope + errors。
    deadline = time.monotonic() + _OVERALL_FETCH_DEADLINE_SECONDS
    overall_timeout = False
    attempted = 0
    try:
        for dep in deps[:_MAX_DEPS_FETCHED]:
            remaining = deadline - time.monotonic()
            if remaining <= 0:
                overall_timeout = True
                break
            attempted += 1
            text, fetch_error = _fetch_with_deadline(fetcher, dep, remaining)
            if fetch_error is not None:
                fetch_failures.append(f"{dep.name}-{dep.version}: {fetch_error}")
                if fetch_error.startswith("OverallTimeout"):
                    overall_timeout = True
                    break
                continue
            if text is None:
                continue
            lines = text.splitlines()
            log_lines = 0
            for line_no, line in enumerate(lines, start=1):
                if _LOG_LINE_RE.search(line):
                    log_lines += 1
                    if len(index) < _MAX_INDEX_LINES:
                        # ±窗口上下文：真值形态 print('🛸$res') 的敏感变量在
                        # 插值变量/相邻调用里（getTokenInfo），不在同一行 ——
                        # 合取窗口在 detector 层（判据），窗口载荷在这里（机制）。
                        lo = max(0, line_no - 1 - _CONTEXT_WINDOW)
                        hi = min(len(lines), line_no + _CONTEXT_WINDOW)
                        index.append({
                            "dep": f"{dep.name}-{dep.version}",
                            "line": line_no,
                            "text": line.strip()[:_MAX_LINE_CHARS],
                            "context": [l.strip()[:_MAX_LINE_CHARS]
                                        for l in lines[lo:hi] if l.strip()],
                        })
            recovered.append({
                "name": dep.name, "version": dep.version,
                "chars": len(text), "log_lines_indexed": log_lines,
            })
    finally:
        if saved_no_proxy is None:
            os.environ.pop("no_proxy", None)
        else:
            os.environ["no_proxy"] = saved_no_proxy
    if overall_timeout:
        # Never truncate silently：因整体预算耗尽而**没尝试**的依赖必须计数 + 进
        # fetch_errors（→ G4 照常申报，附录B 可见），不能只留一个 break。
        not_attempted = min(len(deps), _MAX_DEPS_FETCHED) - attempted
        scope["overall_timeout"] = True
        scope["deps_not_attempted"] = not_attempted
        fetch_failures.append(
            f"OverallTimeout: 依赖拉取触达整体预算 {_OVERALL_FETCH_DEADLINE_SECONDS:.0f}s "
            f"上限 —— 已尝试 {attempted} 个、剩余 {not_attempted} 个未尝试"
            f"（per-request timeout 挡不住「对端静默不返回」，故在调用侧强制 deadline）")
    scope["fetch_deadline_seconds"] = _OVERALL_FETCH_DEADLINE_SECONDS
    fetcher.errors.extend(fetch_failures)
    if len(deps) > _MAX_DEPS_FETCHED:
        scope["deps_not_fetched"] = len(deps) - _MAX_DEPS_FETCHED

    facts["deps_recovered"] = recovered
    facts["fetch_errors"] = [e[:300] for e in fetcher.errors[:50]]
    facts["log_call_index"] = index
    scope["deps_recovered_count"] = len(recovered)
    scope["log_lines_indexed"] = len(index)
    scope["index_truncated"] = len(index) >= _MAX_INDEX_LINES
    errors = []
    # 可观测性：多少个**依赖**没恢复（不是多少条镜像错误 —— 1 个依赖会级联 3 个
    # 镜像产生 3 条 error，按 error 计数会把 4 个失败依赖显示成 12）。落 scope 即
    # 自动进报告的取证面附录（absence_witness.surface_scope.pub_deps），让「环境
    # 退化」在项级可见，而不只是附录B 的一句脚注。
    in_scope = min(len(deps), _MAX_DEPS_FETCHED)
    unrecovered = max(0, in_scope - len(recovered))
    if fetcher.errors or unrecovered:
        scope["deps_unrecovered_count"] = unrecovered
        scope["mirror_error_count"] = len(fetcher.errors)
    if fetcher.errors:
        errors.append(f"{len(fetcher.errors)} 个镜像拉取失败（G4：私有依赖源码丢失，"
                      f"开源依赖可经 _PUB_MIRROR_HOSTS fallback）")
        # ⚠️ 这里**只加观测，不动裁决**。已知但未修的契约矛盾（需 pack rev 才能
        # 收敛，勿在此处顺手改）：pack 的 G4 曾声明 `failed_surfaces=["pub_deps"]`
        # （rev5 已改为 []），因为运行时 G4 形态下面三态确实是 success ——
        # 部分依赖不可达，已恢复部分的正面命中有效（§6.7 正面命中只需一面），
        # 且 matrix 的 G4 触发条件本身要求 success，旧值与之循环矛盾。
        # 两条出路都要动别处，故未在代码侧强改：
        #   A 已采用（pack rev5：failed_surfaces → []，detect 文本按实际触发校准）；
        #   B 若日后要按「G4 = 面 failed」表达，必须同时把 detectors 对 facts 的
        #     消费与 state 解耦（否则 3.7.1 的正面命中会随面一起消失），且 matrix
        #     的 G4 触发条件要改成状态无关 —— 动完必须重跑 A 路径账本。
        # 另：不能用 truncated + truncated_classes=["dep_source_text"] 表达。
        # 实测 14 条声明 pub_deps 的记录里**无一**要求 dep_source_text
        # （_SCOPE_CLASS_HINTS 只映射 6 种 scope 串形态，12 个内容类里 6 个
        # 永不会被要求），故该类名挡不住任何东西，反而因列表非 None 绕过
        # matrix 的「无类细分 → 保守阻塞」分支，净效果严格变差。
    return SurfaceResult(
        surface_id=SURFACE_ID,
        # 部分恢复仍是 success（errors 如实申报，W4 由 matrix 按 fetch_errors 判）
        facts=facts,
        scope=scope,
        errors=errors,
        truncated=scope["index_truncated"],
    )
