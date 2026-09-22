"""Orchestration — one scan: one context, each surface exactly once (design §3.7).

run_baseline() is the track's only entry point (cli.py delegates here). It owns
sequencing and nothing else: criteria live in the pack, facts in the surfaces,
verdicts in the matrix, presentation in the report. If this module grows
judgment logic, the layering has leaked (design §11.3 rule 4).

Data-flow declaration required by IT-10: the 37-row matrix and chapter ② do
**not** flow through union_aggregator/evidence_chain — the five-tier scale and
the 6-level verdict scale are parallel and non-interchangeable (§3.2, AD-6).
"""
from __future__ import annotations

from collections.abc import Callable
from pathlib import Path

from ampkit_static import __version__
from ampkit_static.baseline.context import BaselineError, build_context
from ampkit_static.baseline.detectors import collect_scan_specs, detect
from ampkit_static.baseline.matrix import CURRENT_PHASE, evaluate_all
from ampkit_static.baseline.pack import BaselinePack
from ampkit_static.baseline.report import render_report
from ampkit_static.baseline.surfaces import SURFACE_REGISTRY, check_registry, run_surfaces
from ampkit_static.stages.infra import write_json

__all__ = ["run_baseline", "BaselineError"]


def _redact_volatile(obj, apk: Path, output: Path):
    """AD-10 单一收敛点：matrix.json 零绝对路径。

    工具失败的 error 串会原样携带命令行参数（aapt2 proto 解析失败/apktool
    decode 异常都内嵌样本与输出目录的绝对路径）——写盘前把样本绝对路径换成
    basename、输出目录换成占位符。volatile 信息归 summary.json（AD-10；
    环境依赖性由 test_matrix_json_has_no_volatile_fields 在工具齐备时暴露，
    2026-09-20 修 scanner 不修测试）。
    """
    subs: list[tuple[str, str]] = []
    apk_p = Path(apk)
    for src, repl in ((apk_p, apk_p.name), (Path(output), "<output>")):
        for cand in {str(src), str(src.resolve())}:
            if cand and cand != repl:
                subs.append((cand, repl))

    def walk(o):
        if isinstance(o, str):
            for src, repl in subs:
                o = o.replace(src, repl)
            return o
        if isinstance(o, dict):
            return {k: walk(v) for k, v in o.items()}
        if isinstance(o, list):
            return [walk(v) for v in o]
        return o

    return walk(obj)


def run_baseline(
    apk: Path,
    output: Path,
    *,
    pack_path: Path | None = None,
    cache_dir: Path | None = None,
    fetch_deps: bool = True,
    progress: Callable[[str, str], None] | None = None,
) -> dict:
    """Run the 37-item baseline scan and write all artifacts under `output`.

    Artifacts:
        matrix.json    验收结果载体（E2E-02 diff 的直接输入；零 volatile 字段）
        report.md / report.html / report.json / report.sarif   双章节四格式
        summary.json   运行摘要（generated_at 等 volatile 字段只允许在此，AD-10）

    Raises only `BaselineError` (user-input level); every tool/surface failure
    is data (tri-state) and degrades rows honestly — the 37-row report always
    renders (design §5).

    `progress(stage, detail)` is an optional observer for the web layer
    (stage keys: pack/context/surfaces/matrix/report — same vocabulary as the
    webapp's baseline skeleton). Observation only: defaults to a no-op, never
    affects artifacts, and observer exceptions are swallowed.
    """

    def _emit(stage: str, detail: str) -> None:
        if progress is None:
            return
        try:
            progress(stage, detail)
        except Exception:  # noqa: BLE001 — observer must never kill the run
            pass

    _emit("pack", f"running — loading baseline-pack (worker {__version__})")
    pack = BaselinePack.load(pack_path)
    # bug-2 防线：实现面必须与 pack 面 id 完全对齐，否则 matrix join 静默丢面
    check_registry({spec.id for spec in pack.surface_specs.values()})
    # 进度里同时落 pack rev 与代码版本：2026-09-22 I5 事故的 UI 上只能看到
    # 「rev6」，进程里的旧代码不可见 —— 两个轴都打出来，嵌合体当场现形
    _emit("pack", f"done — {pack.pack_id} rev{pack.revision}, {len(pack.records)} records, code {__version__}")

    _emit("context", "running — building sample context")
    ctx = build_context(
        apk, output, cache_dir=cache_dir, fetch_deps=fetch_deps,
        # 判据注入（R10①/D19）：pack 字面量清单 → 字面量扫描面（匿名字符串集）
        scan_specs=collect_scan_specs(pack, CURRENT_PHASE),
    )
    _emit("context", f"done — sha256 {ctx.apk_sha256[:12]}")

    # 只跑「当前期次记录声明 ∩ 已注册」的面；未注册面（taint/semantic）不跑，
    # matrix 按缺面如实降级（AD-5，报告恒 37 行）
    declared: set[str] = set()
    for record in pack.records:
        if record.phase is not None and record.phase <= CURRENT_PHASE:
            declared.update(record.evidence_surfaces)
    surface_ids = sorted(sid for sid in declared if sid in SURFACE_REGISTRY)
    _emit("surfaces", f"running — {len(surface_ids)} surfaces: {', '.join(surface_ids)}")

    def _on_surface(surface_id: str, phase: str) -> None:
        if phase == "start":
            _emit("surfaces", f"running — {surface_id}")

    surfaces = run_surfaces(surface_ids, ctx, on_surface=_on_surface)
    _emit(
        "surfaces",
        "done — " + ", ".join(f"{sid}={surfaces[sid].state}" for sid in surface_ids),
    )

    _emit("matrix", "running — detecting + evaluating 37 records")
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    matrix = evaluate_all(pack, surfaces, outcomes, ctx, current_phase=CURRENT_PHASE)
    _emit(
        "matrix",
        "done — " + " ".join(f"{tier}={n}" for tier, n in matrix.counts.items()),
    )

    output = Path(output)
    output.mkdir(parents=True, exist_ok=True)
    _emit("report", "running — writing matrix.json + 4 report formats")
    write_json(output / "matrix.json", _redact_volatile(matrix.to_dict(), ctx.apk, output))
    report_paths = render_report(matrix, pack, ctx, output)

    from datetime import datetime, timezone

    summary = {
        "apk": str(ctx.apk),
        "apk_sha256": ctx.apk_sha256,
        "pack_id": pack.pack_id,
        "pack_revision": pack.revision,
        "code_version": __version__,
        "current_phase": CURRENT_PHASE,
        "counts": dict(matrix.counts),
        "manual_followup_count": matrix.manual_followup_count,
        "surfaces_run": surface_ids,
        "surface_states": dict(matrix.surface_states),
        "artifacts": {name: str(path) for name, path in report_paths.items()},
        "matrix_json": str(output / "matrix.json"),
        # volatile —— 只出现在 summary.json，绝不进 matrix.json/报告内容（AD-10）
        "generated_at": datetime.now(timezone.utc).isoformat(timespec="seconds"),
    }
    write_json(output / "summary.json", summary)
    _emit("report", "done — matrix.json + report.md/html/json/sarif + summary.json written")
    return summary
