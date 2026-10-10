"""Presentation layer — 2.1.8 简化模板（呈现轮）× 四格式。

The ReportModel is assembled ONCE; the four renderers (markdown/html/json/
sarif) only change format, never content — that is the structural guarantee
behind UT-14c ("内容一致"). `report.py` makes no judgments: every verdict,
witness, degradation and count arrives decided inside `MatrixResult`.

2.1.8 章节规则（用户拍板，docs/test-plan-2.1.8-report-simplify.md §0）：

  报告总览   三卡（检测项总数/安全/不安全）+ z 注记 + 检测对象面板。
             x/y = 行级 result 聚合（恒等式 x+y+z=37，无独立数据源）。
             ✂ 七个检测域 / 逐面三态 / 退化计数 / 章节②计数（W2）。
  检测项清单 四列：序号｜检测项｜检测结果｜依据（依据=_basis_line 机械合成）。
  检测详情   卡 = 危险等级 + 证据 + 修复建议；✂ 描述与影响/meta 行/取证面三态。
  报告信息   traceability 四行（AD-10 版本自证锚点）。

**数据不裁剪红线（W6）**：呈现裁剪 ≠ 数据裁剪——report.json 仍带 21 契约
字段 + vulnerabilities + degradations + witness_appendix（机器消费契约
不动）；章节② 与附录A/B/C 只是 MD/HTML 不再渲染。never-silent 落点迁移：
退化 → 逐项证据节「命中退化」行；witness → 逐项证据节内联（§6.3/验收门 2
的机器侧载体仍在 matrix.json/report.json）。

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
    matrix_rows: list[dict[str, Any]]        # 37 行 × 契约字段 + 呈现字段
    vulnerabilities: list[dict[str, Any]]    # 章节② 数据（report.json 保留；MD/HTML 不渲染）
    surface_states: dict[str, str]
    degradations: list[dict[str, Any]]
    witness_rows: list[dict[str, Any]]       # 负面结论搜索范围（report.json 保留）

    def to_dict(self) -> dict[str, Any]:
        return {
            # 2.1.8：row +「依据」呈现字段、header +「应用」；MD/HTML 章节裁剪
            # （数据不裁剪红线见模块 docstring）——行字段形状变化如实申报
            "schema_version": "baseline-report/v1.2",
            "header": self.header,
            "tier_counts": self.tier_counts,
            "matrix": self.matrix_rows,
            "vulnerabilities": self.vulnerabilities,
            "surface_states": self.surface_states,
            "degradations": self.degradations,
            "witness_appendix": self.witness_rows,
        }


def _basis_line(item: "ItemVerdict") -> str:
    """依据列的机械合成（2.1.8，零 pack 变化——呈现字段非契约字段）。

    优先级：hits → clues → reason → uncovered_note → 判据枚举 → "—"。
    hits 取首条 `{kind} @ {location}`（多命中加计数）；无命中行落
    未检测/无法确定原因（缺口声明口径）。语义化的作者句不在本车——
    人工核验轨（D-A2-1）的依据句走 report-baseline-style.json 手写侧。
    """
    if item.hits:
        first = item.hits[0]
        base = f"{first.kind} @ {first.location}"
        if len(item.hits) > 1:
            base += f"（等 {len(item.hits)} 处命中）"
        return base
    if item.clues:
        first = item.clues[0]
        return f"线索：{first.kind} @ {first.location}"
    if item.reason:
        return item.reason
    if item.uncovered_note:
        return item.uncovered_note
    return item.judgment_basis or "—"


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
        "依据": _basis_line(item),                    # 清单四列之一（2.1.8 机械合成）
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
            # 2.1.8：应用显示身份（aapt2 badging；面 failed → "—" 诚实缺省）
            "应用": (f"{matrix.app_label} {matrix.app_version_name}".strip() or "—"),
            # 版本-only（同 _row 工具输出摘要；路径留在 matrix.json）
            "toolchain": {
                name: info.get("version", "unavailable")
                for name, info in matrix.toolchain.items()
            },
            "is_flutter": ctx.flutter.is_flutter,
            # 2.1.8：封面导语（纯呈现文案；人工核验轨复用渲染器时可覆写为
            # 判定口径句——内容来自 model，AD-9 不变量保持）
            "cover_summary": "未检测是缺口声明，不代表安全。",
            # 2.1.8：总览三卡数据（行级 result 聚合，W1 恒等式锚）
            "danger_counts": {
                "安全": sum(1 for r in rows if r["检测结果"] == RESULT_SAFE),
                "不安全": sum(1 for r in rows if r["检测结果"] == RESULT_RISK),
                "未判定": sum(
                    1 for r in rows
                    if r["检测结果"] in (RESULT_UNDETERMINED, RESULT_UNTESTED, RESULT_NA)
                ),
            },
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
    """总览摘要句（2.1.8 三卡口径）：x/y 来自 header.danger_counts
    （行级 result 聚合——与 tier_counts 平行的派生视图，非独立数据源）。"""
    d = model.header["danger_counts"]
    c = model.tier_counts
    return (
        f"本次核验 37 项基准（分母恒 {c['分母']}）形成 "
        f"安全 {d['安全']} 项，不安全 {d['不安全']} 项。"
        f"其余 {d['未判定']} 项未判定——未检测是缺口声明，不代表安全"
        f"（仍需人工 {c['仍需人工']} 项，§8.4；五档计数见 report.json）。"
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
    lines.append(f"> {h.get('cover_summary', '未检测是缺口声明，不代表安全。')}")
    lines.append("")
    # ── 报告总览：三卡口径（2.1.8）──
    lines.append("## 报告总览")
    lines.append("")
    lines.append(_counts_line(model))
    lines.append("")
    lines.append("检测对象：")
    lines.append(f"- APK: `{h['apk_sha256']}`")
    lines.append(f"- 应用: {h.get('应用', '—')}")
    lines.append(f"- 基准包: {h['pack_id']} revision {h['pack_revision']}")
    lines.append(f"- 工具链: {json.dumps(h['toolchain'], ensure_ascii=False)}")
    lines.append("")
    # ── 检测项清单：四列（2.1.8）──
    lines.append("## 检测项清单")
    lines.append("")
    lines.append("| 序号 | 检测项 | 检测结果 | 依据 |")
    lines.append("|---|---|---|---|")
    for i, row in enumerate(model.matrix_rows, start=1):
        basis = (row["依据"] or "—").replace("|", "\\|")
        lines.append(
            f"| {i:02d} | {row['编号']} {row['名称']} | {row['检测结果']} | {basis[:80]} |"
        )
    lines.append("")
    # ── 检测详情：逐项 finding 块（2.1.8 瘦身卡）──
    lines.append("## 检测详情")
    lines.append("")
    for row in model.matrix_rows:
        lines.extend(_render_item_block(row))
    lines.append("")
    # ── 报告信息：traceability（AD-10 版本自证锚点）──
    lines.append("## 报告信息")
    lines.append("")
    lines.append(f"- APK SHA-256: `{h['apk_sha256']}`")
    lines.append(f"- 基准包: {h['pack_id']} revision {h['pack_revision']}")
    lines.append(f"- 代码版本: {h.get('code_version', '?')}")
    lines.append(f"- 工具链（版本）: {json.dumps(h['toolchain'], ensure_ascii=False)}")
    lines.append("")
    return "\n".join(lines)


def _is_todo(value: str) -> bool:
    return not value or value.startswith("TODO(")


def _render_item_block(row: dict[str, Any]) -> list[str]:
    """单个检测项的 finding 块（2.1.8 瘦身卡）。

    卡 = 头部（编号·名称 + 危险等级）→ 证据 → 修复建议。结构序（W4）固定；
    ✂ 描述与影响 / 档位 / 判定依据 / polarity / 结论方向 / 风险等级（pack）/
    method_variant（用户拍板「其余去除」）。证据节内联 witness（附录C 已裁剪，
    负面结论搜索范围不得静默）；退化逐项申报（附录B 已裁剪，§6.3 迁移落点）。
    """
    lines: list[str] = ["", f"### {row['编号']} · {row['名称']}", ""]
    lines.append(f"- **危险等级**：`{row['危险等级']}`（检测结果：`{row['检测结果']}`）")
    # ── 证据 ──
    lines.extend(["", "#### 证据", ""])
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
        # 2.1.8：附录C 已裁剪 → witness 内联（截断呈现；完整 JSON 在
        # report.json / matrix.json——验收门 2 机器载体不变）
        lines.append(f"- absence_witness: {json.dumps(row['absence_witness'], ensure_ascii=False, sort_keys=True)[:500]}")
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
