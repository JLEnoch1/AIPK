"""taint — 只读消费 `ampkit scan` 的污点/数据流产物（期2，E1 同款纪律）。

baseline **不自跑** FlowDroid/AppShark（A6：合规轨把 flowdroid_adapter 当只读库
调用的边界不破——本面连库都不调，只读 scan 落盘产物）。与 jadx_semgrep 面
同源的 E1 缓存探测（run.json artifact.sha256 匹配）找到 scan 输出目录后，
按 3.4.1 / 3.4.2 / 3.5.7 判据所需的场景模型提取污点路径与数据流锚点。

数据源优先级（judge 同款口径，pipeline.py judge 段的镜像消费）：
    1. findings.json 里对应场景、带 taint_path 的 finding（IFDS 路径，最强）
    2. stage/appshark/results.json 的 SecurityInfo[category][rule].vulners
       （AppShark 路径，与 1 同格式）
    3. stage/semgrep/results.json 的 source/sink 锚点（heuristic 级，
       evidence_level=cha_reachable 的 finding 佐证）——只作 clue，不作 Hit

FACTS CONTRACT (design §3.3):
    cache_found: bool
    scan_output: str            （目录名，同 jadx_semgrep 口径）
    taint_paths: {scenario_id: [{rule_id, entry_method, source, sink, target}]}
    taint_path_count: int
    heuristic_anchors: {scenario_id: int}   # semgrep source/sink 锚点数
    engine_status: {appshark: str, flowdroid_hint: str}   # 三态/完成度观测

缓存缺失 → failed + 可操作 hint（非对称规则：正面命中不受阻，负面降未检测）。
"""
from __future__ import annotations

import json
from typing import TYPE_CHECKING, Any

from ampkit_static.baseline.surfaces import SurfaceResult

if TYPE_CHECKING:  # runtime import 会成环，见 context.py 纪律
    from ampkit_static.baseline.context import SampleContext

SURFACE_ID = "taint"

__all__ = ["scan_taint", "SURFACE_ID", "TAINT_SCENARIO_MAP"]

_MAX_PATHS_PER_SCENARIO = 200

#: pack 记录 → scenario-pack 场景模型（baseline-pack.json detectors.existing_scenario
#: 的机器化；3.4.1 对应 C04、3.4.2 对应 C01/C02/C03——judge 的场景路由与 union
#: 都以 scenario_id 为键，baseline 侧同键消费即对齐）。
TAINT_SCENARIO_MAP: dict[str, tuple[str, ...]] = {
    "3.4.1": ("android.provider-path-traversal",),
    "3.4.2": ("android.provider-risk", "android.provider-sql"),
    "3.5.7": ("android.network-risk",),   # 敏感数据→网络 sink 的数据流场景
}


def _load_json(path) -> Any:
    try:
        return json.loads(path.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError):
        return None


def scan_taint(ctx: "SampleContext") -> SurfaceResult:
    probe = ctx.scan_cache
    if not probe.found:
        return SurfaceResult.failed(
            SURFACE_ID, probe.hint or "ampkit scan 产物缺失（E1/R12，taint 面）")
    out = probe.scan_output
    if out is None:
        return SurfaceResult.failed(SURFACE_ID, "scan 输出目录未知（E1）")

    findings = _load_json(out / "findings.json")
    if not isinstance(findings, list):
        return SurfaceResult.failed(
            SURFACE_ID,
            f"scan 输出 {out.name} 缺可解析的 findings.json（E1，taint 面）",
        )

    # ── 源1：findings.json 的 taint_path（IFDS 产物，judge 已去重/正典化）──
    taint_paths: dict[str, list[dict[str, Any]]] = {}
    scenario_ids = {s for tup in TAINT_SCENARIO_MAP.values() for s in tup}
    for entry in findings:
        if not isinstance(entry, dict):
            continue
        sid = str(entry.get("scenario_id", ""))
        if sid not in scenario_ids:
            continue
        path = entry.get("taint_path")
        if not path:
            continue
        bucket = taint_paths.setdefault(sid, [])
        if len(bucket) < _MAX_PATHS_PER_SCENARIO:
            bucket.append({
                "rule_id": str(entry.get("scenario_id", "")),
                "entry_method": entry.get("entry_method") or (entry.get("entry") or {}).get("entry_method"),
                "source": entry.get("source"),
                "sink": entry.get("sink"),
                "location": entry.get("location"),
                "engines": list(entry.get("engines") or []),
            })

    # ── 源2：AppShark SecurityInfo（与 flowdroid paths 同格式，union 前形态）──
    appshark_status = "absent"
    raw = _load_json(out / "stage" / "appshark" / "results.json")
    if isinstance(raw, dict):
        security_info = raw.get("SecurityInfo") or {}
        # completion 三态：results 在但 SecurityInfo 空 ≠ 未跑
        appshark_status = "complete" if security_info else "no_findings"
        for sid in scenario_ids:
            bucket = taint_paths.setdefault(sid, [])
            for category_rules in security_info.values():
                for rule in (category_rules or {}).values():
                    for vuln in (rule.get("vulners") or [])[: _MAX_PATHS_PER_SCENARIO]:
                        details = vuln.get("details") or {}
                        if sid not in str(details.get("entryMethod", "")) and rule.get("rule_name") != sid:
                            # AppShark 产物按 rule 组织；跨场景路径由 findings.json
                            # 的 taint_path 承载，这里只收 rule 名能对上场景的
                            continue
                        if len(bucket) >= _MAX_PATHS_PER_SCENARIO:
                            break
                        bucket.append({
                            "rule_id": str(rule.get("rule_name", "")),
                            "entry_method": details.get("entryMethod"),
                            "source": details.get("Source"),
                            "sink": details.get("Sink"),
                            "target": details.get("target") or [],
                            "engines": ["appshark"],
                        })

    # ── 源3：semgrep source/sink 锚点计数（heuristic 佐证，仅观测不产 Hit）──
    heuristic_anchors: dict[str, int] = {}
    semgrep_raw = _load_json(out / "stage" / "semgrep" / "results.json")
    if isinstance(semgrep_raw, dict):
        results = semgrep_raw.get("results")
        if isinstance(results, list):
            for entry in results:
                if not isinstance(entry, dict):
                    continue
                check = str(entry.get("check_id", ""))
                for sid in scenario_ids:
                    if sid in check:
                        heuristic_anchors[sid] = heuristic_anchors.get(sid, 0) + 1

    total = sum(len(v) for v in taint_paths.values())
    return SurfaceResult(
        surface_id=SURFACE_ID,
        facts={
            "cache_found": True,
            "scan_output": out.name,
            "taint_paths": taint_paths,
            "taint_path_count": total,
            "heuristic_anchors": heuristic_anchors,
            "engine_status": {"appshark": appshark_status},
        },
        scope={
            "applicable": True,
            "source": "ampkit scan cache (E1, sha256-matched)",
            "scenarios": sorted(scenario_ids),
            "taint_path_count": total,
            # taint 面贡献的是「场景数据流」这一内容类 —— pack scope 串
            # （如 'ContentProvider.query/delete/update'）由 detector 层解释，
            # 本面不声明内容类覆盖（W6 不经此面关闭）。
            "truncated_classes": (["java_source_patterns"] if total >= _MAX_PATHS_PER_SCENARIO else []),
        },
        truncated=total >= _MAX_PATHS_PER_SCENARIO,
    )
