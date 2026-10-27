"""End-to-end Flutter APK audit orchestration + report.

Ties the Flutter subsystem together into a single runnable path:

    APK → detect_flutter → (extract libapp.so) → extract_surface →
          (recover dependency source, if any) → AgentAuditor → report

and writes a maintainer-grade report: for each admitted candidate, the entrance
location, the attack-path reasoning, and the six-gate rationale that justifies
the verdict. A report that cannot show *why* a candidate was kept/dropped is the
exact failure mode the six-gate standard exists to prevent.
"""
from __future__ import annotations

import json
from dataclasses import dataclass
from pathlib import Path
from zipfile import ZipFile
from typing import Any

from .agent_auditor import AgentAuditor, LLMClient, RealLLM, SourceIndex
from .candidate import Candidate, CandidateTracker
from .flutter_detect import FlutterTarget, detect_flutter
from .native_auditor import audit_native_plugins
from .six_gate import CLASSIFICATIONS
from .surface_extract import DartSurface, extract_surface
from ampkit_static.report_admission import (
    FLUTTER_CLASSIFICATION_ZH,
    flutter_admission_decision,
)


def extract_libapp(apk: Path, abi: str) -> bytes | None:
    """Read the libapp.so bytes for a preferred ABI from an APK."""
    with ZipFile(apk) as archive:
        # Prefer arm64-v8a (most common release target), then any libapp.so.
        preferred = f"lib/{abi}/libapp.so"
        names = archive.namelist()
        if preferred in names:
            return archive.read(preferred)
        for name in names:
            if name.endswith("/libapp.so"):
                return archive.read(name)
    return None


def build_surface(apk: Path, target: FlutterTarget) -> DartSurface:
    """Extract the merged Dart surface across all ABIs in the APK."""
    surface = DartSurface()
    for libapp_path in target.libapp_paths:
        with ZipFile(apk) as archive:
            data = archive.read(libapp_path)
        surface = surface.merge(extract_surface(data))
    return surface


def recover_dependency_source(surface: DartSurface, fetcher=None) -> SourceIndex:
    """Build a SourceIndex of recovered dependency source.

    ``fetcher`` is an optional callable ``(dependency) -> str | None`` that
    returns source text for a dependency (e.g. by pulling the pub archive). When
    omitted, the index is empty and the agent works from the surface alone.
    """
    sources: dict[str, str] = {}
    if fetcher is not None:
        for dep in surface.dependencies:
            # 单包含器化：镜像截断/解压异常（EOFError 等）不得击穿整个审计——
            # 与 baseline/surfaces/pub_deps.py 的容器化同款（gpcclient 首跑教训；
            # 2026-09-20 冒烟实测 audioplayers-4.1.0 截断 tar.gz 曾致整次中止）。
            try:
                text = fetcher(dep)
            except Exception:  # noqa: BLE001 — 单依赖失败降级为无源码
                continue
            if text:
                sources[dep.name] = text
    return SourceIndex(sources)


@dataclass
class AuditResult:
    """The full outcome of a Flutter APK audit."""

    target: FlutterTarget
    surface: DartSurface
    candidates: list[Candidate]
    tracker: CandidateTracker

    def summary(self) -> dict[str, Any]:
        counts = {c: 0 for c in CLASSIFICATIONS}
        for cand in self.candidates:
            verdict = cand.verdict or "unknown"
            counts[verdict] = counts.get(verdict, 0) + 1
        return {
            "is_flutter": self.target.is_flutter,
            "is_aot": self.target.is_aot,
            "is_obfuscated": self.target.is_obfuscated,
            "dependencies": len(self.surface.dependencies),
            "urls": len(self.surface.urls),
            "method_channels": len(self.surface.method_channels),
            "candidates": counts,
        }


def audit_apk(
    apk: Path,
    llm: LLMClient | None = None,
    *,
    dep_fetcher=None,
    refute: bool = True,
    abi: str = "arm64-v8a",
    jadx_sources: Path | None = None,
) -> AuditResult:
    """Run the full Flutter agentic audit on an APK.

    ``llm`` defaults to a ``RealLLM`` (reads AMPKIT_LLM_* env). Pass a
    ``ScriptedLLM`` or any ``LLMClient`` for tests/replay.

    ``jadx_sources`` optionally points at a JADX-decompiled Java source tree;
    when provided, the native plugin (MethodChannel) layer is audited too and
    its candidates are merged into the result.
    """
    target = detect_flutter(apk)
    if not target.analyzable:
        # Not a Flutter AOT app — surface is empty; nothing to audit.
        return AuditResult(target, DartSurface(), [], CandidateTracker())

    surface = build_surface(apk, target)
    source_index = recover_dependency_source(surface, dep_fetcher)
    auditor = AgentAuditor(
        surface,
        source_index,
        llm or RealLLM(),
        refute=refute,
    )
    candidates = auditor.audit()

    # Native plugin layer: align the Dart channel names with JADX-decompiled
    # MethodChannel handlers and trace handler-internal taint. Merged into the
    # same tracker so dedup is cross-layer.
    if jadx_sources is not None:
        native_candidates = audit_native_plugins(surface, jadx_sources, tracker=auditor.tracker)
        seen = {c.key for c in candidates}
        candidates = candidates + [c for c in native_candidates if c.key not in seen]

    return AuditResult(target, surface, candidates, auditor.tracker)


def render_report(result: AuditResult) -> str:
    """Render a maintainer-grade markdown report from an audit result."""
    t = result.target
    s = result.surface
    lines = [
        "# Flutter 静态审计报告",
        "",
        f"- Flutter AOT: `{t.is_aot}`",
        f"- 混淆: `{t.is_obfuscated}`（混淆开启时 Dart 符号/字符串不可恢复，仅符号级分析）",
        f"- ABI: `{', '.join(t.abis) or 'n/a'}`",
        f"- 依赖: {len(s.dependencies)}，URL: {len(s.urls)}，MethodChannel: {len(s.method_channels)}",
        "",
    ]

    if s.dependencies:
        lines += ["## 依赖清单", ""]
        for dep in s.dependencies:
            lines.append(f"- `{dep.name}`@{dep.version} (pub: `{dep.pub_host}`)")
        lines.append("")

    lines += ["## Findings", ""]
    admitted = [
        c
        for c in result.candidates
        if flutter_admission_decision(c.verdict, c.pub_host)[0]
    ]
    if not admitted:
        lines += [
            "无已采纳候选。注意：这不是“全量安全结论”，只表示在可恢复的 Dart 表面上、",
            "六关准入下没有产生可报告的候选；未恢复的一方主工程机器码仍是覆盖缺口。",
            "",
        ]
    else:
        for cand in admitted:
            admission = cand.admission or {}
            gates = admission.get("gates", {})
            classification_zh = FLUTTER_CLASSIFICATION_ZH.get(
                cand.verdict or "", cand.verdict or "未知"
            )
            lines += [
                f"### [{classification_zh}] {cand.title}",
                "",
                f"- 假设：{cand.hypothesis}",
                f"- 入口定位：`{cand.source_class or 'unknown'}` → sink `{cand.sink_class}.{cand.sink_method}` (`{cand.kind}`)",
                f"- 攻击路径推理：{admission.get('reasoning', '')}",
                "",
                "六关判定：",
                "",
            ]
            for gate_id in (
                "reachability", "attacker_control", "trust_boundary",
                "preconditions", "upstream_filter", "real_issue",
            ):
                g = gates.get(gate_id, {})
                lines.append(
                    f"- {gate_id}: `{g.get('result', 'unknown')}` — {g.get('rationale', '')}"
                )
                for ev in g.get("evidence", []):
                    lines.append(f"  - {ev}")
            lines.append("")
    return "\n".join(lines)


def write_report(result: AuditResult, out_path: Path) -> Path:
    """Write the markdown report and a machine-readable findings JSON."""
    out_path.mkdir(parents=True, exist_ok=True)
    (out_path / "report.md").write_text(render_report(result), encoding="utf-8")
    findings = {
        "summary": result.summary(),
        "candidates": [c.to_dict() for c in result.candidates],
    }
    (out_path / "findings.json").write_text(
        json.dumps(findings, ensure_ascii=False, indent=2) + "\n", encoding="utf-8"
    )
    return out_path / "report.md"
