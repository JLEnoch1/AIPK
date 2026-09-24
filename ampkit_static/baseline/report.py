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
from ampkit_static.baseline.report_html import render_html

if TYPE_CHECKING:
    from ampkit_static.baseline.context import SampleContext
    from ampkit_static.baseline.matrix import ItemVerdict, MatrixResult
    from ampkit_static.baseline.pack import BaselinePack, BaselineRecord

__all__ = ["render_report", "build_model", "ReportModel", "_DANGER_BY_RESULT"]

SARIF_KIND_BY_RESULT = {
    RESULT_RISK: ("fail", "warning"),
    RESULT_SAFE: ("pass", "none"),
    RESULT_UNDETERMINED: ("review", "none"),
    RESULT_UNTESTED: ("open", "none"),
    RESULT_NA: ("notApplicable", "none"),
}

#: 危险等级三态（2.1.7 模板轮拍板）：**呈现别名**，不是新裁决——值是已定
#: 「检测结果」的确定性函数（单一映射、无独立数据源、不得反向影响裁决）。
#: 漏洞轨报告的危险等级位（高危/中危/低危）在合规轨没有对应判据数据
#: （pack risk_level 全 TODO(期N)），故映射到检测结果的客户视角：命中风险
#: →不安全、判安全→安全、其余（无法确定/未检测/不适用）→未判定。
_DANGER_BY_RESULT = {
    RESULT_RISK: "不安全",
    RESULT_SAFE: "安全",
    RESULT_UNDETERMINED: "未判定",
    RESULT_UNTESTED: "未判定",
    RESULT_NA: "未判定",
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
            # 2.1.7：逐行新增呈现字段「危险等级」（_DANGER_BY_RESULT 映射）且
            # 工具输出摘要 toolchain 改版本-only（AD-10）——行字段形状变化如实申报
            "schema_version": "baseline-report/v1.1",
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
            # 2.1.7 AD-10：报告侧 toolchain 版本-only（matrix.json 仍落
            # {path, version}——它是 E2E diff 输入且工具漂移取证需要路径；
            # 报告是给人读的，路径只会泄漏环境）
            "toolchain": {
                name: info.get("version", "unavailable")
                for name, info in matrix.toolchain.items()
            },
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
        "危险等级": _DANGER_BY_RESULT[item.result],   # 呈现别名（2.1.7，非新裁决）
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
            # 版本-only（同 _row 工具输出摘要；路径留在 matrix.json）
            "toolchain": {
                name: info.get("version", "unavailable")
                for name, info in matrix.toolchain.items()
            },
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
    lines.append("# 合规基线检测报告（37 项客户端安全测试基准）")
    lines.append("")
    h = model.header
    lines.append(f"- APK sha256: `{h['apk_sha256']}`")
    lines.append(f"- pack: {h['pack_id']} revision {h['pack_revision']} · code {h.get('code_version', '?')} · Flutter: {h['is_flutter']}")
    lines.append(f"- 工具链: {json.dumps(h['toolchain'], ensure_ascii=False)}（版本；解析路径见 matrix.json）")
    lines.append("")
    lines.append("> 五档结论只覆盖本 pack 声明的判据与取证面；「未检测」是缺口声明不是安全结论，"
                 "未判定项不代表无风险。")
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
    lines.append("### 逐项明细（§8.1 11 字段 + §8.2 10 字段；模板形态＝漏洞轨 finding 块）")
    for row in model.matrix_rows:
        lines.extend(_render_item_block(row))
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


def _is_todo(value: str) -> bool:
    return not value or value.startswith("TODO(")


def _render_item_block(row: dict[str, Any]) -> list[str]:
    """单个检测项的 finding 块（漏洞轨 `_render_finding_block` 的模板形态移植）。

    结构序（W6）：`### 编号 · 名称` 头部 bullets → 描述与影响 → 证据 → 修复建议。
    证据小节只含静态取证面事实（W3：无 代码片段/Source→Sink/API 追踪/运行时截图）。
    """
    lines: list[str] = ["", f"### {row['编号']} · {row['名称']}", ""]
    lines.append(f"- **危险等级**：`{row['危险等级']}`")
    lines.append(f"- **检测结果**：`{row['检测结果']}`（档位 {row['档位']}）")
    lines.append(f"- 判定依据：`{row['判定依据']}` · polarity：`{row['polarity'] or '—'}`"
                 f" · 结论方向：{row['conclusion_direction']}")
    if row["mandatory_disclaimer"]:
        lines.append(f"- ⚠️ {row['mandatory_disclaimer']}")
    if row["method_variant"]:
        lines.append(f"- method_variant: {row['method_variant']}")
    if row["not_applicable_reason"]:
        lines.append(f"- 不适用原因: {row['not_applicable_reason']}")
    # ── 描述与影响 ──
    lines.extend(["", "#### 描述与影响", ""])
    lines.append(f"- **描述**：{row['检测描述']}")
    impact = row["影响说明"]
    lines.append(f"- **影响**：{impact if not _is_todo(impact) else '待补（pack ' + row['风险等级'] + '）'}"
                 if _is_todo(impact) or row["风险等级"].startswith("TODO")
                 else f"- **影响**：{impact}")
    # ── 证据 ──
    lines.extend(["", "#### 证据", ""])
    surfaces = "、".join(f"{k}={v}" for k, v in row["evidence_surfaces_used"].items())
    lines.append(f"- 取证面（三态）: {surfaces or '—'}")
    if row["evidence_refs"]:
        lines.append("- 证据引用:")
        for ref in row["evidence_refs"]:
            tag = "（线索）" if ref.get("clue") else ("（死代码）" if ref.get("dead_code") else "")
            lines.append(f"  - [{ref['surface']}] {ref['kind']} @ `{ref['location']}`"
                         f" — {ref['evidence_ref']}{tag}")
    else:
        lines.append("- 证据引用: （无命中——见下方未检测/无法确定原因）")
    if row["未检测或无法确定原因"]:
        lines.append(f"- 未检测或无法确定原因: {row['未检测或无法确定原因']}")
    if row["uncovered_note"]:
        lines.append(f"- {row['uncovered_note']}")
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
    # ── 修复建议 ──
    lines.extend(["", "#### 修复建议", ""])
    remediation = row["整改建议"]
    if _is_todo(remediation):
        lines.append("1. 待补（pack 整改建议字段为 TODO(期N) 占位）")
    else:
        lines.append(f"1. {remediation}")
    return lines


def _to_html(model: ReportModel) -> str:
    """2.1.7 模板轮：HTML 全模板对等渲染移交 `report_html.render_html`。

    旧内联轻量 html（表格+details 折叠）已被漏洞轨模板形态取代——结构/样式/
    print CSS 见 report_html.py（AD-9 不变：仍只转格式，内容一律来自 model）。
    """
    return render_html(model)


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
