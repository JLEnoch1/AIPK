"""2.1.8 模板轮：合规轨 HTML 报告（简化呈现，与 report.py 同构）。

模板来源：`scripts/render_html_report.py`（漏洞轨 HTML 模板）的
cover / nav / overview 指标卡 / 分布条 / 清单表（搜索+结果筛选）/ 详情卡 /
traceability / print CSS 骨架。2.1.8 章节拍板（docs/test-plan-2.1.8-report-simplify.md）：

  总览 = 三卡（检测项总数/安全/不安全）+ z 注记 + 三段分布条 + 检测对象面板；
  ✂ 七个检测域 / 逐面三态 / 退化计数 / 章节②计数。
  清单 = 四列（序号/检测项/检测结果/依据）；筛选从档位改检测结果。
  详情卡 = 危险等级 + 证据 + 修复建议；✂ 描述与影响 / meta 行 / 取证面三态。
  traceability 尾段保留（AD-10 版本自证）；✂ 附录A/B 面板、章节② 漏洞清单段。

与漏洞轨渲染器的两点结构差异（如实申报，AD-9「渲染器只转格式」不变——
内容一律来自 ReportModel，不读磁盘、不做判定）：

  1. **不读 findings.json**：直接吃 ReportModel（契约字段行），
     比漏洞轨「跑完再读盘」更干净——单一事实源强制成立。
  2. **无 CVSS 面板、无动态段**：合规轨无 CVSS 数据；证据小节只有静态
     取证事实（hit 引用 + witness 内联）。

三态色系（2.1.8，替代 2.1.7 五档卡位）：安全=绿 · 不安全=红 · 未判定=蓝。
无 % KPI（A8/A9）——指标卡只显示计数与「分母恒 37」。
"""
from __future__ import annotations

import html as html_mod
import json
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from ampkit_static.baseline.report import ReportModel

__all__ = ["render_html"]

esc = html_mod.escape

#: 三态卡位（2.1.8 总览三卡）：安全=绿 / 不安全=红 / 未判定=蓝。
#: x/y = 行级 result 聚合（header.danger_counts——W1 恒等式锚，无独立数据源）。
_DANGER_CARDS = (
    ("安全", "safe", "判定通过，防护在位或无命中风险"),
    ("不安全", "risk", "风险命中——需按修复建议整改"),
    ("未判定", "undet", "缺口声明——不是安全结论"),
)

_RESULT_CLASS = {
    "风险": "risk", "安全": "safe",
    "无法确定": "undet", "未检测": "undet", "不适用": "na",
}

#: 清单筛选选项（2.1.8：档位列已裁 → 按检测结果筛）。
_RESULT_FILTERS = ("风险", "安全", "未检测", "无法确定", "不适用")


def _danger_counts(model: "ReportModel") -> dict[str, int]:
    return model.header.get("danger_counts") or {}


def _fmt_toolchain(model: "ReportModel") -> str:
    tools = model.header.get("toolchain") or {}
    return "、".join(f"{name} {ver}" for name, ver in tools.items()) or "—"


def _cover(model: "ReportModel") -> str:
    h = model.header
    sha = h["apk_sha256"]
    short_sha = sha[:16] + "…" + sha[-16:] if len(sha) > 32 else sha
    summary = h.get("cover_summary", "未检测是缺口声明，不代表安全。")
    return f"""
  <header class="cover">
    <div class="shell cover-grid">
      <div>
        <p class="kicker">CLIENT SECURITY COMPLIANCE BASELINE</p>
        <h1>合规基线<br>检测报告</h1>
        <p class="cover-summary">{esc(summary)}</p>
      </div>
      <aside class="artifact">
        <span>检测对象</span>
        <h2>APK <code title="{esc(sha)}">{esc(short_sha)}</code></h2>
        <dl>
          <dt>应用</dt><dd>{esc(str(h.get('应用', '—')))}</dd>
          <dt>基准包</dt><dd>{esc(h['pack_id'])} rev {h['pack_revision']}</dd>
          <dt>代码版本</dt><dd>code {esc(str(h.get('code_version', '?')))}</dd>
          <dt>Flutter</dt><dd>{h['is_flutter']}</dd>
          <dt>工具链</dt><dd>{esc(_fmt_toolchain(model))}</dd>
        </dl>
      </aside>
    </div>
  </header>
"""


def _overview(model: "ReportModel") -> str:
    d = _danger_counts(model)
    total = len(model.matrix_rows)
    safe, risk, undet = d.get("安全", 0), d.get("不安全", 0), d.get("未判定", 0)
    followup = model.tier_counts.get("仍需人工", 0)
    h = model.header
    summary_text = (
        f"本次核验 37 项基准（分母恒 {total}）形成 "
        f"<strong>安全 {safe} 项，不安全 {risk} 项</strong>。"
        f"其余 {undet} 项未判定——未检测是缺口声明，不代表安全"
        f"（仍需人工 {followup} 项）。"
    )
    return f"""
    <section class="section" id="overview">
      <div class="section-title">
        <h2>报告总览</h2>
        <p>三卡只计数不出 % KPI（A8/A9）；「未检测」是缺口声明不是安全结论。</p>
      </div>
      <div class="summary-copy">
        <p>{summary_text}</p>
      </div>
      <div class="metrics">
        <article class="metric"><span>检测项总数</span><strong>{total}</strong><small>分母恒 37</small></article>
        <article class="metric safe"><span>安全</span><strong>{safe}</strong><small>防护在位 / 无命中风险</small></article>
        <article class="metric risk"><span>不安全</span><strong>{risk}</strong><small>风险命中，需整改</small></article>
      </div>
      <div class="tier-bar" aria-label="三态分布">
        <span class="safe" style="flex:{safe}"></span><span class="risk" style="flex:{risk}"></span><span class="undet" style="flex:{undet}"></span>
      </div>
      <div class="scope-grid">
        <article class="info-panel">
          <h3>检测对象</h3>
          <div class="info-list">
            <div><span>APK</span><strong><code>{esc(h['apk_sha256'])}</code></strong></div>
            <div><span>应用</span><strong>{esc(str(h.get('应用', '—')))}</strong></div>
            <div><span>基准包</span><strong>{esc(h['pack_id'])} rev {h['pack_revision']}</strong></div>
            <div><span>工具链</span><strong>{esc(_fmt_toolchain(model))}</strong></div>
          </div>
        </article>
      </div>
    </section>
"""


def _row_search_text(row: dict) -> str:
    return " ".join(filter(None, (
        row["编号"], row["名称"], row["检测结果"], row.get("依据", ""),
    ))).lower()


def _item_list(model: "ReportModel") -> str:
    result_counts: dict[str, int] = {}
    for row in model.matrix_rows:
        result_counts[row["检测结果"]] = result_counts.get(row["检测结果"], 0) + 1
    filter_options = "".join(
        f'<option value="{result}">{result}（{result_counts[result]}）</option>'
        for result in _RESULT_FILTERS if result_counts.get(result, 0) > 0
    )
    rows = ""
    for i, row in enumerate(model.matrix_rows):
        result_cls = _RESULT_CLASS.get(row["检测结果"], "undet")
        basis = (row.get("依据") or "—")[:80]
        rows += (
            f'<tr data-result="{esc(row["检测结果"])}" data-search="{esc(_row_search_text(row))}">'
            f'<td><a href="#item-{i + 1:02d}">{i + 1:02d}</a></td>'
            f'<td><a class="item-link" href="#item-{i + 1:02d}">{esc(row["编号"])} {esc(row["名称"])}</a></td>'
            f'<td><span class="result-badge {result_cls}">{esc(row["检测结果"])}</span></td>'
            f'<td class="basis-cell">{esc(basis)}</td></tr>'
        )
    return f"""
    <section class="section" id="item-list">
      <div class="section-title">
        <h2>检测项清单</h2>
        <p>先看检测结果与依据；点击检测项名称可直接跳转至该项的详细证据与修复建议。</p>
      </div>
      <div class="toolbar">
        <input id="item-search" type="search" placeholder="搜索检测项编号、名称、依据…" aria-label="搜索检测项">
        <select id="result-filter" aria-label="按检测结果筛选">
          <option value="">全部结果</option>
          {filter_options}
        </select>
      </div>
      <p class="result-count" id="list-count">显示 {len(model.matrix_rows)} / {len(model.matrix_rows)} 项</p>
      <div class="table-wrap">
        <table>
          <thead><tr><th>序号</th><th>检测项</th><th>检测结果</th><th>依据</th></tr></thead>
          <tbody>{rows}</tbody>
        </table>
      </div>
    </section>
"""


def _evidence_html(row: dict) -> str:
    """证据节（2.1.8）：hit 引用 + 未检测原因 + witness 内联 + 已搜清单 +
    归属标注 + 命中退化 + proxy。✂ 取证面（三态）行（用户拍板「其余去除」）。

    witness 内联（非附录C 指针）：负面结论搜索范围不得静默——附录C 已裁剪，
    截断呈现 + 完整 JSON 在 report.json/matrix.json（机器载体不变）。
    """
    items = []
    refs = row["evidence_refs"]
    if refs:
        refs_html = "".join(
            f'<li>[{esc(r["surface"])}] {esc(r["kind"])} @ <code>{esc(r["location"])}</code>'
            f" — {esc(r['evidence_ref'])}"
            + ("（线索）" if r.get("clue") else "（死代码）" if r.get("dead_code") else "")
            + "</li>"
            for r in refs
        )
        items.append(f'<h5>证据引用</h5><ul class="evidence-refs">{refs_html}</ul>')
    else:
        items.append('<h5>证据引用</h5><p class="evidence-status">无命中——未检测/无法确定原因见下方。</p>')
    if row["未检测或无法确定原因"]:
        items.append(f'<div class="evidence-line"><span>未检测或无法确定原因</span>'
                     f'<code>{esc(row["未检测或无法确定原因"])}</code></div>')
    if row["uncovered_note"]:
        items.append(f'<div class="evidence-line"><span>已声明缺口</span>'
                     f'<code>{esc(row["uncovered_note"])}</code></div>')
    if row["absence_witness"]:
        witness_text = json.dumps(row["absence_witness"], ensure_ascii=False, sort_keys=True)[:500]
        items.append(f'<div class="evidence-line"><span>absence_witness</span>'
                     f'<code>{esc(witness_text)}</code></div>')
    if row["search_list_version"]:
        counts = row["search_list_version"].get("detector_literal_counts", {})
        items.append(f'<div class="evidence-line"><span>已搜清单</span>'
                     f'<code>pack rev {row["search_list_version"].get("pack_revision")} · '
                     f'{esc(str(counts))}（R10②）</code></div>')
    if row["degradation"]:
        items.append(f'<div class="evidence-line"><span>命中退化</span>'
                     f'<code>{esc(", ".join(row["degradation"]))}</code></div>')
    for note in row["ownership"] or []:
        items.append(f'<div class="evidence-line"><span>归属标注</span><code>{esc(note)}</code></div>')
    if row["proxy_of"]:
        items.append(f'<div class="evidence-line"><span>proxy</span>'
                     f'<code>{esc(row["proxy_of"])} · strength {esc(row["proxy_strength"])}'
                     f'（weak 禁止判安全，R7）</code></div>')
    return f'<div class="evidence-grid">{"".join(items)}</div>'


def _remediation_html(row: dict) -> str:
    value = row["整改建议"]
    if not value or value.startswith("TODO("):
        return ('<section class="item-section remediation"><h4>修复建议</h4>'
                '<p class="evidence-status">待补（pack 整改建议字段为 TODO(期N) 占位）。</p></section>')
    return (f'<section class="item-section remediation"><h4>修复建议</h4>'
            f'<ol><li>{esc(value)}</li></ol></section>')


def _item_card(row: dict, index: int) -> str:
    """2.1.8 瘦身卡：kicker + 名称 + 检测结果徽章 + 危险等级 → 证据 → 修复建议。
    ✂ 档位/判定依据/polarity/结论方向/风险等级（pack）meta 行、描述与影响节、
    method_variant/不适用原因（用户拍板「其余去除」）。"""
    result_cls = _RESULT_CLASS.get(row["检测结果"], "undet")
    return f"""
      <article class="item-card" id="item-{index:02d}">
      <header class="item-head">
        <div>
          <p>{esc(row['编号'])} · 检测项</p>
          <h3>{esc(row['名称'])}</h3>
        </div>
        <span class="result-badge large {result_cls}">{esc(row['检测结果'])}</span>
      </header>
      <div class="item-meta">
        <div><span>危险等级</span><strong class="danger-{result_cls}">{esc(row['危险等级'])}</strong></div>
      </div>
      <section class="item-section">
        <h4>证据</h4>
        {_evidence_html(row)}
      </section>
      {_remediation_html(row)}
      <a class="back-link" href="#item-list">返回检测项清单 ↑</a>
    </article>
"""


def _details(model: "ReportModel") -> str:
    cards = "\n".join(_item_card(row, i + 1) for i, row in enumerate(model.matrix_rows))
    return f"""
    <section class="section" id="details">
      <div class="section-title">
        <h2>检测详情</h2>
        <p>37 项逐项给出危险等级、证据与修复建议；无命中项给出未检测原因（never-silent）。</p>
      </div>
      <p class="result-count" id="detail-count">显示 {len(model.matrix_rows)} / {len(model.matrix_rows)} 项</p>
      <div class="item-list">{cards}</div>
    </section>
"""


def _traceability(model: "ReportModel") -> str:
    h = model.header
    return f"""
    <section class="section" id="traceability">
      <div class="section-title">
        <h2>报告信息</h2>
        <p>报告为离线自包含 HTML；同一 APK 两次扫描产物字节级一致（AD-10：无时间戳/绝对路径）。</p>
      </div>
      <div class="trace">
        <div><span>APK SHA-256</span><code>{esc(h['apk_sha256'])}</code></div>
        <div><span>基准包</span><code>{esc(h['pack_id'])} rev {h['pack_revision']}</code></div>
        <div><span>代码版本</span><code>{esc(str(h.get('code_version', '?')))}</code></div>
        <div><span>工具链（版本）</span><code>{esc(_fmt_toolchain(model))}</code></div>
      </div>
    </section>
"""


_STYLES = """
    :root {
      --ink: #17212b; --muted: #66727d; --paper: #f5f6f8; --surface: #fff;
      --line: #e1e5e9; --navy: #15293a; --navy-2: #213e52;
      --risk: #8f1d2c; --risk-soft: #fdecef;
      --green: #2e7653; --green-soft: #ecf7f1;
      --blue: #326f9e; --blue-soft: #edf5fb;
      --amber: #c47712; --amber-soft: #fff5e5;
      --info: #5d6871; --info-soft: #eef1f3;
      --navy-c: #213e52; --navy-soft: #e7eef4;
      --shadow: 0 12px 30px rgba(22, 41, 55, .07);
      --radius: 14px;
    }
    * { box-sizing: border-box; }
    html { scroll-behavior: smooth; }
    body { margin: 0; background: var(--paper); color: var(--ink);
      font: 15px/1.72 -apple-system, BlinkMacSystemFont, "Segoe UI", "PingFang SC",
        "Hiragino Sans GB", "Microsoft YaHei", sans-serif; }
    a { color: inherit; }
    code { color: #31546b; font-family: "SFMono-Regular", Consolas, "Liberation Mono", monospace;
      font-size: .88em; overflow-wrap: anywhere; }
    .shell { width: min(1080px, calc(100% - 48px)); margin: 0 auto; }
    .cover { background: linear-gradient(135deg, var(--navy) 0%, var(--navy-2) 100%);
      color: #fff; padding: 72px 0 56px; }
    .cover-grid { display: grid; grid-template-columns: 1.6fr 1fr; gap: 40px; align-items: end; }
    .kicker { font-size: 12px; letter-spacing: .24em; text-transform: uppercase;
      color: rgba(255,255,255,.72); margin: 0 0 14px; }
    .cover h1 { font-size: 44px; line-height: 1.18; margin: 0 0 16px; letter-spacing: .01em; }
    .cover-summary { color: rgba(255,255,255,.82); font-size: 15px; max-width: 34em; margin: 0; }
    .artifact { background: rgba(255,255,255,.08); border: 1px solid rgba(255,255,255,.16);
      border-radius: var(--radius); padding: 18px 20px; }
    .artifact > span { font-size: 12px; color: rgba(255,255,255,.66); }
    .artifact h2 { font-size: 17px; margin: 6px 0 12px; overflow-wrap: anywhere; }
    .artifact dl { margin: 0; display: grid; grid-template-columns: auto 1fr; gap: 4px 14px; }
    .artifact dt { font-size: 12px; color: rgba(255,255,255,.6); }
    .artifact dd { margin: 0; font-size: 13px; }
    .nav { position: sticky; top: 0; z-index: 10; background: rgba(255,255,255,.94);
      border-bottom: 1px solid var(--line); backdrop-filter: blur(6px); }
    .nav-inner { display: flex; align-items: center; justify-content: space-between; padding: 10px 0; }
    .nav-links a { text-decoration: none; font-size: 14px; color: var(--muted); margin-right: 22px; }
    .nav-links a:hover { color: var(--ink); }
    .nav button { border: 1px solid var(--line); background: var(--surface); border-radius: 8px;
      padding: 7px 14px; font-size: 13px; cursor: pointer; }
    main { padding: 28px 0 60px; }
    .section { margin-top: 44px; }
    .section-title h2 { font-size: 22px; margin: 0 0 4px; }
    .section-title p { color: var(--muted); font-size: 13px; margin: 0 0 18px; }
    .summary-copy p { font-size: 16px; }
    .metrics { display: grid; grid-template-columns: repeat(3, 1fr); gap: 12px; margin: 18px 0; }
    .metric { background: var(--surface); border-radius: var(--radius); box-shadow: var(--shadow);
      padding: 14px 16px; }
    .metric span { font-size: 12px; color: var(--muted); }
    .metric strong { display: block; font-size: 26px; line-height: 1.2; margin: 4px 0 2px; }
    .metric small { font-size: 11px; color: var(--muted); display: block; }
    .metric.safe strong { color: var(--green); }
    .metric.risk strong { color: var(--risk); }
    .metric.undet strong { color: var(--blue); }
    .tier-bar { display: flex; height: 10px; border-radius: 6px; overflow: hidden;
      background: var(--info-soft); }
    .tier-bar .safe { background: var(--green); }
    .tier-bar .risk { background: var(--risk); }
    .tier-bar .undet { background: var(--blue); }
    .scope-grid { display: grid; grid-template-columns: 1.4fr 1fr; gap: 16px; margin-top: 18px; }
    .scope-panel, .info-panel { background: var(--surface); border-radius: var(--radius);
      box-shadow: var(--shadow); padding: 18px 20px; }
    .scope-panel h3, .info-panel h3 { font-size: 14px; margin: 0 0 12px; }
    .scope-list { list-style: none; margin: 0; padding: 0; display: grid;
      grid-template-columns: 1fr 1fr; gap: 8px 18px; }
    .scope-list li { display: flex; gap: 10px; align-items: baseline; font-size: 13px; }
    .scope-list li span { font-family: monospace; font-size: 12px; color: var(--muted); }
    .info-list { display: grid; gap: 8px; }
    .info-list div { display: flex; justify-content: space-between; gap: 14px;
      border-bottom: 1px dashed var(--line); padding-bottom: 6px; font-size: 13px; }
    .info-list span { color: var(--muted); }
    .toolbar { display: flex; gap: 10px; margin-bottom: 12px; }
    .toolbar input[type="search"] { flex: 1; border: 1px solid var(--line); border-radius: 8px;
      padding: 9px 12px; font-size: 14px; }
    .toolbar select { border: 1px solid var(--line); border-radius: 8px; padding: 9px 12px;
      font-size: 14px; background: var(--surface); }
    .result-count { color: var(--muted); font-size: 13px; margin: 4px 0 10px; }
    .table-wrap { background: var(--surface); border-radius: var(--radius); box-shadow: var(--shadow);
      overflow: auto; }
    table { border-collapse: collapse; width: 100%; }
    th { text-align: left; font-size: 12px; color: var(--muted); padding: 10px 12px;
      border-bottom: 1px solid var(--line); white-space: nowrap; }
    td { padding: 10px 12px; border-bottom: 1px solid var(--line); font-size: 13px; }
    tbody tr:hover { background: var(--paper); }
    .item-link { text-decoration: none; font-weight: 600; }
    .item-link:hover { text-decoration: underline; }
    .basis-cell { max-width: 30em; overflow-wrap: anywhere; color: var(--muted); }
    .result-badge { display: inline-block; border-radius: 999px; padding: 2px 10px;
      font-size: 12px; font-weight: 600; white-space: nowrap; }
    .result-badge.risk { background: var(--risk-soft); color: var(--risk); }
    .result-badge.safe { background: var(--green-soft); color: var(--green); }
    .result-badge.undet { background: var(--blue-soft); color: var(--blue); }
    .result-badge.na { background: var(--info-soft); color: var(--info); }
    .result-badge.large { font-size: 14px; padding: 6px 16px; }
    .danger-risk { color: var(--risk); }
    .danger-safe { color: var(--green); }
    .danger-undet, .danger-na { color: var(--info); }
    .item-card { background: var(--surface); border-radius: var(--radius); box-shadow: var(--shadow);
      padding: 26px 28px; margin-top: 22px; }
    .item-head { display: flex; justify-content: space-between; align-items: flex-start;
      gap: 18px; border-bottom: 1px solid var(--line); padding-bottom: 14px; }
    .item-head p { margin: 0 0 4px; font-size: 12px; color: var(--muted); }
    .item-head h3 { margin: 0; font-size: 19px; }
    .item-meta { display: grid; grid-template-columns: repeat(3, 1fr); gap: 10px 18px;
      padding: 14px 0; }
    .item-meta div { font-size: 13px; border-bottom: 1px dashed var(--line); padding-bottom: 8px; }
    .item-meta span { display: block; font-size: 11px; color: var(--muted); margin-bottom: 2px; }
    .disclaimer { background: var(--amber-soft); border-radius: 8px; padding: 10px 14px;
      font-size: 13px; }
    .item-section { margin-top: 18px; }
    .item-section h4 { font-size: 15px; margin: 0 0 10px; }
    .item-section h5 { font-size: 13px; margin: 14px 0 6px; color: var(--muted); }
    .description-impact { margin: 0; display: grid; grid-template-columns: auto 1fr; gap: 6px 16px; }
    .description-impact dt { font-size: 13px; color: var(--muted); }
    .description-impact dd { margin: 0; font-size: 14px; }
    .evidence-grid { display: grid; gap: 8px; }
    .evidence-line { display: flex; gap: 14px; font-size: 13px; align-items: baseline;
      border-bottom: 1px dashed var(--line); padding-bottom: 6px; }
    .evidence-line span { color: var(--muted); min-width: 9em; font-size: 12px; }
    .evidence-refs { margin: 0; padding-left: 18px; font-size: 13px; }
    .evidence-refs li { margin-bottom: 4px; }
    .evidence-status { color: var(--muted); font-size: 13px; margin: 4px 0; }
    .remediation ol { margin: 0; padding-left: 20px; font-size: 14px; }
    .back-link { display: inline-block; margin-top: 16px; font-size: 13px; color: var(--muted);
      text-decoration: none; }
    .back-link:hover { color: var(--ink); }
    .trace { display: grid; grid-template-columns: repeat(4, 1fr); gap: 14px;
      background: var(--surface); border-radius: var(--radius); box-shadow: var(--shadow);
      padding: 18px 20px; }
    .trace span { display: block; font-size: 12px; color: var(--muted); margin-bottom: 4px; }
    @media (max-width: 900px) {
      .cover-grid, .scope-grid { grid-template-columns: 1fr; }
      .metrics { grid-template-columns: repeat(3, 1fr); }
      .item-meta { grid-template-columns: 1fr 1fr; }
      .trace { grid-template-columns: 1fr 1fr; }
    }
    @media print {
      :root { --paper: #fff; --shadow: none; }
      body { font-size: 11px; }
      .nav, .toolbar, .back-link { display: none !important; }
      .cover { min-height: auto; padding: 34px 0; print-color-adjust: exact;
        -webkit-print-color-adjust: exact; }
      .shell { width: 100%; max-width: none; }
      main { padding: 20px 0; }
      .section { margin-top: 30px; }
      .item-card { break-before: page; break-inside: avoid; box-shadow: none; }
      .result-badge, .tier-bar { print-color-adjust: exact; -webkit-print-color-adjust: exact; }
      .table-wrap, .scope-panel, .info-panel, .metric { box-shadow: none; }
    }
"""

_SCRIPT = """
  <script>
  (function () {
    var rows = Array.prototype.slice.call(
      document.querySelectorAll('#item-list tbody tr'));
    var cards = Array.prototype.slice.call(
      document.querySelectorAll('#details .item-card'));
    var search = document.getElementById('item-search');
    var resultFilter = document.getElementById('result-filter');
    var listCount = document.getElementById('list-count');
    var detailCount = document.getElementById('detail-count');

    function match(row) {
      var q = (search.value || '').trim().toLowerCase();
      var result = resultFilter.value;
      var hitSearch = !q || row.getAttribute('data-search').indexOf(q) !== -1;
      var hitResult = !result || row.getAttribute('data-result') === result;
      return hitSearch && hitResult;
    }
    function apply() {
      var visible = 0;
      rows.forEach(function (r) {
        var show = match(r);
        r.style.display = show ? '' : 'none';
        if (show) visible++;
      });
      var shownIds = {};
      rows.forEach(function (r) {
        if (match(r)) {
          var link = r.querySelector('a[href^="#item-"]');
          if (link) shownIds[link.getAttribute('href')] = true;
        }
      });
      cards.forEach(function (c) {
        var show = shownIds['#' + c.id] !== undefined;
        c.style.display = show ? '' : 'none';
      });
      listCount.textContent = '显示 ' + visible + ' / ' + rows.length + ' 项';
      detailCount.textContent = '显示 ' + visible + ' / ' + cards.length + ' 项';
    }
    if (search) search.addEventListener('input', apply);
    if (resultFilter) resultFilter.addEventListener('change', apply);
  })();
  </script>
"""


def render_html(model: "ReportModel") -> str:
    """渲染完整模板 HTML（cover/nav/overview/清单表/详情卡/traceability/print）。"""
    return f"""<!doctype html>
<html lang="zh-CN">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <meta name="color-scheme" content="light">
  <title>合规基线检测报告 · 37 项</title>
  <style>{_STYLES}</style>
</head>
<body>
{_cover(model)}

  <div class="nav">
    <div class="shell nav-inner">
      <div class="nav-links">
        <a href="#overview">报告总览</a>
        <a href="#item-list">检测项清单</a>
        <a href="#details">检测详情</a>
        <a href="#traceability">报告信息</a>
      </div>
      <button type="button" onclick="window.print()">打印 / 导出 PDF</button>
    </div>
  </div>

  <main class="shell">
{_overview(model)}
{_item_list(model)}
{_details(model)}
{_traceability(model)}
  </main>
{_SCRIPT}
</body>
</html>
"""
