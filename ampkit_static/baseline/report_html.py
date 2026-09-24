"""2.1.7 模板轮：合规轨 HTML 报告（漏洞轨模板全对等移植）。

模板来源：`scripts/render_html_report.py`（漏洞轨 1253 行 HTML 模板）——
cover / nav / overview 指标卡 / 分布条 / 清单表（搜索+档位筛选）/ 详情卡 /
traceability / print CSS 的结构与样式骨架原样移植，三档色系换五档色系。

与漏洞轨渲染器的两点结构差异（如实申报，AD-9「渲染器只转格式」不变——
内容一律来自 ReportModel，不读磁盘、不做判定）：

  1. **不读 findings.json**：直接吃 ReportModel（matrix_rows 等 21 契约
     字段行），比漏洞轨「跑完再读盘」更干净——单一事实源强制成立。
  2. **无 CVSS 面板、无动态段**（测试计划 W2/W3 锚定）：合规轨无 CVSS
     数据；证据小节只有静态取证面事实（面三态 + hit 引用 + witness 指针）。

五档色系（对应漏洞轨 --critical/--red/--amber/--blue/--info）：
  covered=绿 · 未检测=蓝 · proxy=琥珀 · not_applicable=灰 · floor=藏青。
无 % KPI（A8/A9）——指标卡只显示计数与「分母恒 37」。
"""
from __future__ import annotations

import html as html_mod
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from ampkit_static.baseline.report import ReportModel

__all__ = ["render_html"]

esc = html_mod.escape

#: 五档呈现名（tier_counts 键 → 中文短名 + 色系类名 + 副文案）。
#: 首位覆盖绿、其余同漏洞轨三卡的「优先级导引」文案位。
_TIER_CARDS = (
    ("covered", "已定案", "covered", "机器下了结论的项（含安全与风险两侧）"),
    ("未检测", "未检测", "untested", "缺口声明——不是安全结论"),
    ("proxy", "代理提示", "proxy", "静态不可定案，给线索"),
    ("not_applicable", "不适用", "na", "方法对该样本结构性失效"),
    ("floor", "底线项", "floor", "静态不可定案，需动态/服务端"),
)

#: 37 项七个域（对应漏洞轨 scope-list 的 11 安全域位）。
_SCOPE_DOMAINS = (
    ("3.1", "逆向工程防护（9 项）"),
    ("3.2", "本地用户数据安全（3 项）"),
    ("3.3", "加密算法安全（2 项）"),
    ("3.4", "进程间数据交互（6 项）"),
    ("3.5", "通信安全（7 项）"),
    ("3.6", "会话管理（4 项）"),
    ("3.7", "应用开发规范（6 项）"),
)

_RESULT_CLASS = {
    "风险": "risk", "安全": "safe",
    "无法确定": "undet", "未检测": "undet", "不适用": "na",
}


def _counts(model: "ReportModel") -> dict[str, int]:
    c = model.tier_counts
    return {tier: c.get(tier, 0) for tier, *_ in _TIER_CARDS}


def _fmt_toolchain(model: "ReportModel") -> str:
    tools = model.header.get("toolchain") or {}
    return "、".join(f"{name} {ver}" for name, ver in tools.items()) or "—"


def _cover(model: "ReportModel") -> str:
    h = model.header
    sha = h["apk_sha256"]
    short_sha = sha[:16] + "…" + sha[-16:] if len(sha) > 32 else sha
    return f"""
  <header class="cover">
    <div class="shell cover-grid">
      <div>
        <p class="kicker">CLIENT SECURITY COMPLIANCE BASELINE</p>
        <h1>合规基线<br>检测报告</h1>
        <p class="cover-summary">面向研发整改的 37 项客户端安全基线矩阵，逐项给出档位、证据与修复建议；未检测是缺口声明，不代表安全。</p>
      </div>
      <aside class="artifact">
        <span>检测对象</span>
        <h2>APK <code title="{esc(sha)}">{esc(short_sha)}</code></h2>
        <dl>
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
    c = _counts(model)
    total = c["covered"] + c["未检测"] + c["proxy"] + c["not_applicable"] + c["floor"]
    followup = model.tier_counts.get("仍需人工", 0)
    proxy_detail = "、".join(
        f"{p['编号']}({p['proxy_strength']})" for p in model.tier_counts["proxy_detail"]
    ) or "无"
    scope_items = "".join(
        f'<li><span>{code}</span>{label}</li>' for code, label in _SCOPE_DOMAINS
    )
    surface_items = "".join(
        f'<div><span>{esc(sid)}</span><strong>{esc(state)}</strong></div>'
        for sid, state in model.surface_states.items()
    )
    deg_count = len(model.degradations)
    vuln_count = len(model.vulnerabilities)
    summary_text = (
        f"经过本次合规基线检测，37 项基准（分母恒 37）形成 "
        f"<strong>已定案 {c['covered']} 项、未检测 {c['未检测']} 项、代理提示 {c['proxy']} 项、"
        f"不适用 {c['not_applicable']} 项、底线项 {c['floor']} 项</strong>的结论分布，"
        f"需人工跟进 <strong>{followup} 项</strong>。"
    )
    return f"""
    <section class="section" id="overview">
      <div class="section-title">
        <h2>报告总览</h2>
        <p>五档分开计数（A8/A9：不出 % KPI）；「未检测」是缺口声明不是安全结论。</p>
      </div>
      <div class="summary-copy">
        <p>{summary_text}</p>
      </div>
      <div class="metrics">
        <article class="metric"><span>检测项总数</span><strong>{total}</strong><small>分母恒 37</small></article>
        <article class="metric covered"><span>已定案</span><strong>{c['covered']}</strong><small>机器下了结论（含风险与安全）</small></article>
        <article class="metric untested"><span>未检测</span><strong>{c['未检测']}</strong><small>缺口声明——不是安全</small></article>
        <article class="metric proxy"><span>代理提示</span><strong>{c['proxy']}</strong><small>{esc(proxy_detail)}（weak 禁止判安全）</small></article>
        <article class="metric na"><span>不适用</span><strong>{c['not_applicable']}</strong><small>方法结构性失效</small></article>
        <article class="metric floor"><span>底线项</span><strong>{c['floor']}</strong><small>需动态 / 服务端取证</small></article>
      </div>
      <div class="tier-bar" aria-label="五档分布">
        <span class="covered"></span><span class="untested"></span><span class="proxy"></span><span class="na"></span><span class="floor"></span>
      </div>

      <div class="scope-grid">
        <article class="scope-panel">
          <h3>基准覆盖范围 · 七个检测域</h3>
          <ul class="scope-list">{scope_items}</ul>
        </article>
        <article class="info-panel">
          <h3>取证面与工具</h3>
          <div class="info-list">
            {surface_items}
            <div><span>工具链（版本）</span><strong>{esc(_fmt_toolchain(model))}</strong></div>
            <div><span>退化条件命中</span><strong>{deg_count} 项</strong></div>
            <div><span>章节② 漏洞条目</span><strong>{vuln_count} 条</strong></div>
          </div>
        </article>
      </div>
    </section>
"""


def _row_search_text(row: dict) -> str:
    return " ".join(filter(None, (
        row["编号"], row["名称"], row["检测结果"], row["档位"], row["判定依据"],
    ))).lower()


def _item_list(model: "ReportModel") -> str:
    c = _counts(model)
    filter_options = "".join(
        f'<option value="{tier}">{label}（{c[tier]}）</option>'
        for tier, label, _, _ in _TIER_CARDS if c[tier] > 0
    )
    rows = ""
    for i, row in enumerate(model.matrix_rows):
        result_cls = _RESULT_CLASS.get(row["检测结果"], "undet")
        reason = (row["未检测或无法确定原因"] or row["uncovered_note"] or "")[:60]
        rows += (
            f'<tr data-tier="{esc(row["档位"])}" data-search="{esc(_row_search_text(row))}">'
            f'<td><a href="#item-{i + 1:02d}">{i + 1:02d}</a></td>'
            f'<td><span class="result-badge {result_cls}">{esc(row["检测结果"])}</span></td>'
            f'<td><a class="item-link" href="#item-{i + 1:02d}">{esc(row["编号"])} {esc(row["名称"])}</a></td>'
            f'<td>{esc(row["档位"])}</td><td>{esc(reason)}</td></tr>'
        )
    return f"""
    <section class="section" id="item-list">
      <div class="section-title">
        <h2>检测项清单</h2>
        <p>先看检测结果与档位；点击检测项名称可直接跳转至该项的详细说明与证据。</p>
      </div>
      <div class="toolbar">
        <input id="item-search" type="search" placeholder="搜索检测项编号、名称、档位…" aria-label="搜索检测项">
        <select id="tier-filter" aria-label="按档位筛选">
          <option value="">全部档位</option>
          {filter_options}
        </select>
      </div>
      <p class="result-count" id="list-count">显示 {len(model.matrix_rows)} / {len(model.matrix_rows)} 项</p>
      <div class="table-wrap">
        <table>
          <thead><tr><th>序号</th><th>检测结果</th><th>检测项</th><th>档位</th><th>原因/缺口</th></tr></thead>
          <tbody>{rows}</tbody>
        </table>
      </div>
    </section>
"""


def _evidence_html(row: dict) -> str:
    surfaces = "、".join(f"{k}={v}" for k, v in row["evidence_surfaces_used"].items())
    items = []
    items.append(f'<div class="evidence-line"><span>取证面（三态）</span><code>{esc(surfaces or "—")}</code></div>')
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
        items.append('<div class="evidence-line"><span>absence_witness</span>'
                     '<code>搜索范围详见报告附录C（Markdown/JSON 格式）</code></div>')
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
    result_cls = _RESULT_CLASS.get(row["检测结果"], "undet")
    impact = row["影响说明"]
    impact_html = esc(impact) if impact and not impact.startswith("TODO(") else "待补（pack 影响说明为 TODO(期N) 占位）"
    disclaimer = (f'<p class="disclaimer">⚠️ {esc(row["mandatory_disclaimer"])}</p>'
                  if row["mandatory_disclaimer"] else "")
    variant = (f'<div class="evidence-line"><span>method_variant</span>'
               f'<code>{esc(row["method_variant"])}</code></div>'
               if row["method_variant"] else "")
    na_reason = (f'<div class="evidence-line"><span>不适用原因</span>'
                 f'<code>{esc(row["not_applicable_reason"])}</code></div>'
                 if row["not_applicable_reason"] else "")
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
        <div><span>档位</span><strong>{esc(row['档位'])}</strong></div>
        <div><span>判定依据</span><strong>{esc(row['判定依据'] or '—')}</strong></div>
        <div><span>polarity</span><strong>{esc(row['polarity'] or '—')}</strong></div>
        <div><span>结论方向</span><strong>{esc(row['conclusion_direction'])}</strong></div>
        <div><span>风险等级（pack）</span><strong>{esc(row['风险等级'] or '—')}</strong></div>
      </div>
      {disclaimer}
      <section class="item-section">
        <h4>描述与影响</h4>
        <dl class="description-impact">
          <dt>描述</dt><dd>{esc(row['检测描述'])}</dd>
          <dt>影响</dt><dd>{impact_html}</dd>
        </dl>
        {variant}{na_reason}
      </section>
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
    vuln_html = "".join(
        f'<li>[{esc(v["severity"])}] {esc(v["kind"])} @ <code>{esc(v["location"])}</code>'
        f" — {esc(v['evidence_ref'])}</li>"
        for v in model.vulnerabilities
    ) or "<li>（本次扫描无章节②条目）</li>"
    return f"""
    <section class="section" id="details">
      <div class="section-title">
        <h2>检测详情</h2>
        <p>37 项逐项给出档位、判定依据、取证面证据与修复建议；无命中项给出未检测原因（never-silent）。</p>
      </div>
      <p class="result-count" id="detail-count">显示 {len(model.matrix_rows)} / {len(model.matrix_rows)} 项</p>
      <div class="item-list">{cards}</div>
      <div class="section-title" style="margin-top:40px">
        <h2>② 漏洞清单（受 severity/ownership 门约束，§8.3）</h2>
      </div>
      <ul class="vuln-list">{vuln_html}</ul>
    </section>
"""


def _traceability(model: "ReportModel") -> str:
    h = model.header
    deg_html = "".join(
        f'<li><b>{esc(d["id"])}</b>: {esc(d["action"])}</li>' for d in model.degradations
    ) or "<li>（未命中退化条件）</li>"
    surface_html = "".join(
        f'<div><span>{esc(sid)}</span><code>{esc(state)}</code></div>'
        for sid, state in model.surface_states.items()
    )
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
      <div class="scope-grid">
        <article class="info-panel">
          <h3>附录A 逐面三态（§6.8）</h3>
          <div class="info-list">{surface_html}</div>
        </article>
        <article class="info-panel">
          <h3>附录B 退化声明（§6.3 禁止静默降级）</h3>
          <ul class="deg-list">{deg_html}</ul>
        </article>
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
    .metrics { display: grid; grid-template-columns: repeat(6, 1fr); gap: 12px; margin: 18px 0; }
    .metric { background: var(--surface); border-radius: var(--radius); box-shadow: var(--shadow);
      padding: 14px 16px; }
    .metric span { font-size: 12px; color: var(--muted); }
    .metric strong { display: block; font-size: 26px; line-height: 1.2; margin: 4px 0 2px; }
    .metric small { font-size: 11px; color: var(--muted); display: block; }
    .metric.covered strong { color: var(--green); }
    .metric.untested strong { color: var(--blue); }
    .metric.proxy strong { color: var(--amber); }
    .metric.na strong { color: var(--info); }
    .metric.floor strong { color: var(--navy-c); }
    .tier-bar { display: flex; height: 10px; border-radius: 6px; overflow: hidden;
      background: var(--info-soft); }
    .tier-bar .covered { background: var(--green); }
    .tier-bar .untested { background: var(--blue); }
    .tier-bar .proxy { background: var(--amber); }
    .tier-bar .na { background: var(--info); }
    .tier-bar .floor { background: var(--navy-c); }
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
    .vuln-list { font-size: 14px; }
    .deg-list { font-size: 13px; padding-left: 18px; }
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
    var tierFilter = document.getElementById('tier-filter');
    var listCount = document.getElementById('list-count');
    var detailCount = document.getElementById('detail-count');

    function match(row) {
      var q = (search.value || '').trim().toLowerCase();
      var tier = tierFilter.value;
      var hitSearch = !q || row.getAttribute('data-search').indexOf(q) !== -1;
      var hitTier = !tier || row.getAttribute('data-tier') === tier;
      return hitSearch && hitTier;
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
    if (tierFilter) tierFilter.addEventListener('change', apply);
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
