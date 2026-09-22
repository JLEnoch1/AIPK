"""Presentation layer — two chapters × four formats (design §3.6).

The ReportModel is assembled ONCE; the four renderers (markdown/html/json/
sarif) only change format, never content — that is the structural guarantee
behind UT-14c ("内容一致"). `report.py` makes no judgments: every verdict,
witness, degradation and count arrives decided inside `MatrixResult`.

Chapter rules (§8.3):
  ① 37-item compliance matrix — ALL rows rendered, exempt from
    report_admission severity/ownership gates (§6.6: 标注而非过滤, otherwise
    "3.3.2 判安全因为 DES 命中全被归属门吃掉" — the silent error the
    requirement forbids).
  ② vulnerability list — admission-gated (severity + ownership).

Reproducibility (验收门 4 / AD-10): no timestamps, no scan ids, no absolute
paths inside any of the four artifacts; volatile fields live in summary.json
only (written by runner.py).

SARIF mapping (E2E-04): tier/result map to result.kind —
风险→fail, 安全→pass, 未检测/floor→open, 不适用→notApplicable, proxy→review.
floor/proxy/未检测 rows get level "none": the format structurally cannot
express a safe-semantics conclusion for them.
"""
from __future__ import annotations

import html as html_mod
import json
from dataclasses import dataclass, field
from pathlib import Path
from typing import TYPE_CHECKING, Any

# 档位/结果字面量的单一事实源在 matrix（全轨禁止散写中文档位字面量——report
# 此前硬编码映射键，审计收敛为常量引用）；ownership 协议 helper 来自 detectors。
from ampkit_static.baseline.detectors import is_third_party
from ampkit_static.baseline.matrix import (
    RESULT_NA,
    RESULT_RISK,
    RESULT_SAFE,
    RESULT_UNDETERMINED,
    RESULT_UNTESTED,
    TIER_COVERED,
    TIER_FLOOR,
    TIER_NA,
    TIER_PROXY,
    TIER_UNTESTED,
)

if TYPE_CHECKING:
    from ampkit_static.baseline.context import SampleContext
    from ampkit_static.baseline.matrix import ItemVerdict, MatrixResult
    from ampkit_static.baseline.pack import BaselinePack, BaselineRecord

__all__ = ["render_report", "build_model", "ReportModel"]

SARIF_KIND_BY_RESULT = {
    RESULT_RISK: ("fail", "warning"),
    RESULT_SAFE: ("pass", "none"),
    RESULT_UNDETERMINED: ("review", "none"),
    RESULT_UNTESTED: ("open", "none"),
    RESULT_NA: ("notApplicable", "none"),
}

# 章节② severity 门（provisional：kind → 严重度。smali 归属面落地后接
# report_admission 的完整 gate；ownership 标注已由 detectors 挂在 Hit 上）。
_CHAPTER2_SEVERITY = {
    "credential_appsecret": "high",
    "private_key": "high",
    "crypto_key_material": "high",
    "internal_endpoint": "low",
}


@dataclass
class ReportModel:
    header: dict[str, Any]
    tier_counts: dict[str, Any]
    matrix_rows: list[dict[str, Any]]        # 章节①：37 行 × 21 契约字段
    vulnerabilities: list[dict[str, Any]]    # 章节②：admission-gated
    surface_states: dict[str, str]
    degradations: list[dict[str, Any]]
    witness_rows: list[dict[str, Any]]       # 附录C：负面结论搜索范围

    def to_dict(self) -> dict[str, Any]:
        return {
            "schema_version": "baseline-report/v1",
            "header": self.header,
            "tier_counts": self.tier_counts,
            "matrix": self.matrix_rows,
            "vulnerabilities": self.vulnerabilities,
            "surface_states": self.surface_states,
            "degradations": self.degradations,
            "witness_appendix": self.witness_rows,
        }


def _row(item: "ItemVerdict", record: "BaselineRecord", matrix: "MatrixResult") -> dict[str, Any]:
    """§8.1 的 11 字段 + §8.2 的 10 字段 —— 单一行渲染函数，四格式共用。"""
    rep = record.report
    return {
        # §8.1
        "编号": item.record_id,
        "名称": item.name,
        "风险等级": rep.get("risk_level", ""),
        "检测结果": item.result,
        "检测描述": rep.get("description", "") or record.intent,
        "检测依据": item.judgment_basis,
        "影响说明": rep.get("impact", ""),
        "整改建议": rep.get("remediation", ""),
        "evidence_refs": [
            {"surface": h.surface_id, "kind": h.kind, "location": h.location,
             "evidence_ref": h.evidence_ref, "dead_code": h.dead_code}
            for h in item.hits
        ] + [
            {"surface": h.surface_id, "kind": h.kind, "location": h.location,
             "evidence_ref": h.evidence_ref, "clue": True}
            for h in item.clues
        ],
        "工具输出摘要": {
            "pack_revision": matrix.pack_revision,
            "toolchain": matrix.toolchain,
            "surfaces": item.surfaces_used,
        },
        "未检测或无法确定原因": item.reason,
        # §8.2
        "档位": item.tier,
        "判定依据": item.judgment_basis,
        "polarity": item.polarity,
        "evidence_surfaces_used": item.surfaces_used,     # 逐面三态，禁布尔
        "conclusion_direction": item.conclusion_direction,
        "absence_witness": item.absence_witness,
        "proxy_of": item.proxy_of,
        "proxy_strength": item.proxy_strength,
        "degradation": item.degradations,
        "ownership": item.ownership_notes,
        "method_variant": item.method_variant,
        # 契约外的补充呈现字段
        "uncovered_note": item.uncovered_note,
        "search_list_version": item.search_list_version,
        "mandatory_disclaimer": rep.get("mandatory_disclaimer", ""),
        "not_applicable_reason": rep.get("not_applicable_reason", ""),
    }


def build_model(matrix: "MatrixResult", pack: "BaselinePack", ctx: "SampleContext") -> ReportModel:
    rows = [_row(item, pack.record(item.record_id), matrix) for item in matrix.items]

    proxy_detail = [
        {"编号": i.record_id, "proxy_of": i.proxy_of, "proxy_strength": i.proxy_strength}
        for i in matrix.items if i.tier == "proxy"
    ]
    tier_counts = {
        "分母": len(matrix.items),
        **{tier: matrix.counts[tier] for tier in
           (TIER_COVERED, TIER_UNTESTED, TIER_PROXY, TIER_NA, TIER_FLOOR)},
        "proxy_detail": proxy_detail,          # proxy 单列并强制显示 strength（§8.4/R7）
        "仍需人工": matrix.manual_followup_count,
        # ⚠️ A8/A9：不输出任何 % KPI；禁止 covered+proxy 冒充 covered
    }

    vulnerabilities = []
    for hit in matrix.vulnerability_feed:
        severity = _CHAPTER2_SEVERITY.get(hit.kind)
        if severity is None:
            continue                            # severity 门：不可定级的不进章节②
        if is_third_party(hit.ownership):
            continue                            # ownership 门（仅章节②；矩阵章节标注不过滤）
        vulnerabilities.append({
            "kind": hit.kind, "severity": severity, "location": hit.location,
            "evidence_ref": hit.evidence_ref, "surface": hit.surface_id,
            "ownership": hit.ownership,
        })

    witness_rows = [
        {"编号": i.record_id, "result": i.result, "absence_witness": i.absence_witness,
         "search_list_version": i.search_list_version}
        for i in matrix.items if i.absence_witness
    ]

    return ReportModel(
        header={
            "apk_sha256": matrix.apk_sha256,
            "pack_id": pack.pack_id,
            "pack_revision": matrix.pack_revision,
            # 09-22「时光机报告」误读事故的取证闭环：报告头两轴自证
            # （pack rev = 数据版本，code = 裁决代码版本），历史产物可独立断代
            "code_version": matrix.code_version,
            "toolchain": matrix.toolchain,
            "is_flutter": ctx.flutter.is_flutter,
        },
        tier_counts=tier_counts,
        matrix_rows=rows,
        vulnerabilities=vulnerabilities,
        surface_states=dict(matrix.surface_states),
        degradations=list(matrix.degradation_declarations),
        witness_rows=witness_rows,
    )


# ── renderers（只转格式，不改内容）───────────────────────────────────────────

def render_report(
    matrix: "MatrixResult", pack: "BaselinePack", ctx: "SampleContext", output: Path
) -> dict[str, Path]:
    model = build_model(matrix, pack, ctx)
    output = Path(output)
    output.mkdir(parents=True, exist_ok=True)
    paths = {
        "markdown": output / "report.md",
        "html": output / "report.html",
        "json": output / "report.json",
        "sarif": output / "report.sarif",
    }
    paths["markdown"].write_text(_to_markdown(model), encoding="utf-8")
    paths["html"].write_text(_to_html(model), encoding="utf-8")
    paths["json"].write_text(
        json.dumps(model.to_dict(), ensure_ascii=False, indent=2, sort_keys=False) + "\n",
        encoding="utf-8")
    paths["sarif"].write_text(
        json.dumps(_to_sarif(model, pack), ensure_ascii=False, indent=2) + "\n",
        encoding="utf-8")
    return paths


def _counts_line(model: ReportModel) -> str:
    c = model.tier_counts
    proxy_str = "、".join(
        f"{p['编号']}({p['proxy_strength']})" for p in c["proxy_detail"]
    ) or "无"
    return (
        f"covered {c['covered']}｜未检测 {c['未检测']}｜proxy {c['proxy']}（{proxy_str}）"
        f"｜not_applicable {c['not_applicable']}｜floor {c['floor']}"
        f"（分母恒 {c['分母']}；仍需人工 {c['仍需人工']}）"
    )


def _to_markdown(model: ReportModel) -> str:
    lines: list[str] = []
    lines.append("# 合规基准报告（37 项客户端安全测试基准）")
    lines.append("")
    h = model.header
    lines.append(f"- APK sha256: `{h['apk_sha256']}`")
    lines.append(f"- pack: {h['pack_id']} revision {h['pack_revision']} · code {h.get('code_version', '?')} · Flutter: {h['is_flutter']}")
    lines.append(f"- 工具链: {json.dumps(h['toolchain'], ensure_ascii=False)}")
    lines.append("")
    lines.append("## 五档计数（A8/A9：只计数，不出 % KPI）")
    lines.append("")
    lines.append(_counts_line(model))
    lines.append("")
    lines.append("## ① 37 项合规矩阵（豁免 severity/ownership 门，§8.3）")
    lines.append("")
    lines.append("| 编号 | 名称 | 档位 | 检测结果 | 依据 | polarity | 原因/缺口 |")
    lines.append("|---|---|---|---|---|---|---|")
    for row in model.matrix_rows:
        reason = (row["未检测或无法确定原因"] or row["uncovered_note"] or "").replace("|", "\\|")
        lines.append(
            f"| {row['编号']} | {row['名称']} | {row['档位']} | {row['检测结果']} "
            f"| {row['判定依据']} | {row['polarity'] or '—'} | {reason[:120]} |"
        )
    lines.append("")
    lines.append("### 逐项明细（§8.1 11 字段 + §8.2 10 字段）")
    for row in model.matrix_rows:
        lines.append("")
        lines.append(f"#### {row['编号']} {row['名称']}")
        lines.append("")
        lines.append(f"- 档位: **{row['档位']}** · 检测结果: **{row['检测结果']}** · "
                     f"风险等级: {row['风险等级'] or '—'} · 判定依据: {row['判定依据']} · "
                     f"polarity: {row['polarity'] or '—'} · 结论方向: {row['conclusion_direction']}")
        if row["mandatory_disclaimer"]:
            lines.append(f"- ⚠️ {row['mandatory_disclaimer']}")
        if row["method_variant"]:
            lines.append(f"- method_variant: {row['method_variant']}")
        if row["not_applicable_reason"]:
            lines.append(f"- 不适用原因: {row['not_applicable_reason']}")
        lines.append(f"- 检测描述: {row['检测描述']}")
        if row["影响说明"]:
            lines.append(f"- 影响说明: {row['影响说明']}")
        if row["整改建议"]:
            lines.append(f"- 整改建议: {row['整改建议']}")
        if row["未检测或无法确定原因"]:
            lines.append(f"- 未检测或无法确定原因: {row['未检测或无法确定原因']}")
        if row["uncovered_note"]:
            lines.append(f"- {row['uncovered_note']}")
        surfaces = "、".join(f"{k}={v}" for k, v in row["evidence_surfaces_used"].items())
        lines.append(f"- 取证面（三态）: {surfaces or '—'}")
        if row["evidence_refs"]:
            lines.append("- 证据:")
            for ref in row["evidence_refs"]:
                tag = "（线索）" if ref.get("clue") else ("（死代码）" if ref.get("dead_code") else "")
                lines.append(f"  - [{ref['surface']}] {ref['kind']} @ `{ref['location']}`"
                             f" — {ref['evidence_ref']}{tag}")
        if row["absence_witness"]:
            lines.append(f"- absence_witness: 搜索范围见附录C（pack revision "
                         f"{row['absence_witness'].get('pack_revision')}）")
        if row["search_list_version"]:
            counts = row["search_list_version"].get("detector_literal_counts", {})
            lines.append(f"- 已搜清单: pack revision {row['search_list_version'].get('pack_revision')}"
                         f" · 条目数 {json.dumps(counts, ensure_ascii=False)}（R10②）")
        if row["degradation"]:
            lines.append(f"- 命中退化: {', '.join(row['degradation'])}")
        if row["ownership"]:
            for note in row["ownership"]:
                lines.append(f"- 归属标注: {note}")
        if row["proxy_of"]:
            lines.append(f"- proxy_of: {row['proxy_of']} · strength: {row['proxy_strength']}"
                         f"（weak 禁止产生「安全」，R7）")
    lines.append("")
    lines.append("## ② 漏洞清单（受 severity/ownership 门约束，§8.3）")
    lines.append("")
    if model.vulnerabilities:
        for vuln in model.vulnerabilities:
            lines.append(f"- [{vuln['severity']}] {vuln['kind']} @ `{vuln['location']}`"
                         f" — {vuln['evidence_ref']}（surface: {vuln['surface']}）")
    else:
        lines.append("（本次扫描无章节②条目）")
    lines.append("")
    lines.append("## 附录A 逐面三态（§6.8）")
    lines.append("")
    for sid, state in model.surface_states.items():
        lines.append(f"- {sid} = {state}")
    lines.append("")
    lines.append("## 附录B 退化声明（§6.3，禁止静默降级）")
    lines.append("")
    if model.degradations:
        for deg in model.degradations:
            lines.append(f"- **{deg['id']}**: detect=`{deg['detect']}` → {deg['action']}")
            if deg.get("failed_surfaces"):
                lines.append(f"  - failed 面: {', '.join(deg['failed_surfaces'])}")
            if deg.get("not_applicable_surfaces"):
                lines.append(f"  - not_applicable 面: {', '.join(deg['not_applicable_surfaces'])}")
            if deg.get("degraded_records"):
                lines.append(f"  - 受影响记录: {', '.join(deg['degraded_records'])}")
    else:
        lines.append("（未命中退化条件）")
    lines.append("")
    lines.append("## 附录C 负面结论搜索范围（absence-witness，验收门 2）")
    lines.append("")
    for witness in model.witness_rows:
        lines.append(f"- {witness['编号']}（{witness['result']}）:")
        lines.append("  ```json")
        lines.append("  " + json.dumps(witness["absence_witness"], ensure_ascii=False,
                                       sort_keys=True)[:2000])
        lines.append("  ```")
    lines.append("")
    return "\n".join(lines)


def _to_html(model: ReportModel) -> str:
    esc = html_mod.escape
    rows_html = []
    for row in model.matrix_rows:
        reason = esc(row["未检测或无法确定原因"] or row["uncovered_note"] or "")
        rows_html.append(
            "<tr>"
            f"<td>{esc(row['编号'])}</td><td>{esc(row['名称'])}</td>"
            f"<td>{esc(row['档位'])}</td><td><b>{esc(row['检测结果'])}</b></td>"
            f"<td>{esc(row['判定依据'])}</td><td>{esc(str(row['polarity'] or '—'))}</td>"
            f"<td>{reason[:200]}</td>"
            "</tr>"
        )
    vuln_html = "".join(
        f"<li>[{esc(v['severity'])}] {esc(v['kind'])} @ <code>{esc(v['location'])}</code>"
        f" — {esc(v['evidence_ref'])}</li>"
        for v in model.vulnerabilities
    ) or "<li>（本次扫描无章节②条目）</li>"
    surfaces_html = "".join(
        f"<li><code>{esc(sid)}</code> = {esc(state)}</li>"
        for sid, state in model.surface_states.items()
    )
    deg_html = "".join(
        f"<li><b>{esc(d['id'])}</b>: {esc(d['action'])}</li>" for d in model.degradations
    ) or "<li>（未命中退化条件）</li>"
    detail_json = esc(json.dumps(model.matrix_rows, ensure_ascii=False, indent=1))
    return f"""<!DOCTYPE html>
<html lang="zh">
<head>
<meta charset="utf-8">
<title>合规基准报告（37 项）</title>
<style>
 body{{font-family:system-ui,sans-serif;margin:2rem;color:#222}}
 table{{border-collapse:collapse;width:100%}}
 td,th{{border:1px solid #ccc;padding:4px 8px;font-size:13px;text-align:left}}
 th{{background:#f5f5f5}}
 details pre{{max-height:24rem;overflow:auto;background:#fafafa;padding:8px}}
</style>
</head>
<body>
<h1>合规基准报告（37 项客户端安全测试基准）</h1>
<p>APK sha256: <code>{esc(model.header['apk_sha256'])}</code> ·
 pack {esc(model.header['pack_id'])} rev {model.header['pack_revision']} ·
 code {esc(str(model.header.get('code_version', '?')))} ·
 Flutter: {model.header['is_flutter']}</p>
<h2>五档计数（只计数，不出 % KPI）</h2>
<p><b>{esc(_counts_line(model))}</b></p>
<h2>① 37 项合规矩阵（豁免 admission gate）</h2>
<table>
<tr><th>编号</th><th>名称</th><th>档位</th><th>检测结果</th><th>依据</th><th>polarity</th><th>原因/缺口</th></tr>
{''.join(rows_html)}
</table>
<h2>② 漏洞清单（受 severity/ownership 门约束）</h2>
<ul>{vuln_html}</ul>
<h2>附录A 逐面三态</h2><ul>{surfaces_html}</ul>
<h2>附录B 退化声明</h2><ul>{deg_html}</ul>
<details><summary>逐项明细（21 契约字段，JSON）</summary><pre>{detail_json}</pre></details>
</body>
</html>
"""


def _to_sarif(model: ReportModel, pack: "BaselinePack") -> dict[str, Any]:
    rules = [
        {
            "id": record.item_id,
            "shortDescription": {"text": record.name},
            "fullDescription": {"text": record.intent},
            "properties": {
                "tier": record.tier, "polarity": record.polarity,
                "judgment_basis": str(record.raw.get("judgment_basis", "")),
            },
        }
        for record in pack.records
    ]
    results = []
    for row in model.matrix_rows:
        kind, level = SARIF_KIND_BY_RESULT[row["检测结果"]]
        result: dict[str, Any] = {
            "ruleId": row["编号"],
            "kind": kind,
            "level": level,
            "message": {"text": row["未检测或无法确定原因"] or f"{row['检测结果']}（{row['conclusion_direction']}）"},
            "properties": {
                "tier": row["档位"],
                "conclusion_direction": row["conclusion_direction"],
                "surfaces_used": row["evidence_surfaces_used"],
                "absence_witness_present": row["absence_witness"] is not None,
                "proxy_strength": row["proxy_strength"],
            },
        }
        locations = [
            {"physicalLocation": {"artifactLocation": {"uri": ref["location"]}}}
            for ref in row["evidence_refs"] if ref.get("location")
        ]
        if locations:
            result["locations"] = locations[:20]
        results.append(result)
    return {
        "$schema": "https://json.schemastore.org/sarif-2.1.0.json",
        "version": "2.1.0",
        "runs": [{
            "tool": {"driver": {
                "name": "ampkit-baseline",
                # SARIF 语义：driver.version = 工具（代码）版本；pack 是数据版本，
                # 归 properties（此前混装成 "pack-rev{N}"，两轴都读不出来）
                "version": str(model.header.get("code_version") or "unknown"),
                "properties": {"pack_revision": model.header["pack_revision"]},
                "informationUri": "https://example.internal/ampkit/baseline",
                "rules": rules,
            }},
            "results": results,
        }],
    }
