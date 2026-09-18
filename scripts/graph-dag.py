#!/usr/bin/env python3
"""
AIPK Layered DAG — 拓扑分层图（Sugiyama 垂直布局）

层次（纵轴）= 因果深度（拓扑排序，由依赖边自动决定），不是状态。
状态 = 颜色，类型 = 形状。

纵轴（上→下）= 拓扑 rank: 源头(实验/起点) → 直接推论 → 二级依赖 → 顶层目标
横轴（左→右）= 同 rank 内排列

形状:
  圆形     = experiment (证据)
  圆角矩形 = hypothesis (假设) + goal (目标, 带进度条)
  菱形     = decision (决策)

颜色(状态):
  绿 = verified/achieved/committed
  蓝 = active
  橙 = open
  紫 = proposed
  红 = refuted/abandoned/blocked
  灰 = superseded/experiment

交互:
  拖节点 = 层内水平移动(纵轴锁定, 不跨层)
  拖背景 = 无限平移
  滚轮 = 缩放
  悬停 = 高亮依赖链
  点击 = 详情
  双击 = fit

Usage:
    python scripts/graph-dag.py
"""

import sys
import json
import yaml
from pathlib import Path

STATE_FILE = Path(__file__).resolve().parent.parent / "project-state.yaml"
OUT_HTML = Path(__file__).resolve().parent.parent / "graph-dag.html"

FILL = {
    "achieved": "#d5f5e3", "verified": "#d5f5e3", "committed": "#d5f5e3",
    "active": "#d6eaf8", "open": "#fdebd0", "proposed": "#e8daef",
    "blocked": "#fadbd8", "abandoned": "#fadbd8", "refuted": "#fadbd8",
    "superseded": "#e5e7eb", "inconclusive": "#fdebd0", "experiment": "#eceff1",
}
STROKE = {
    "achieved": "#2d9a3e", "verified": "#2d9a3e", "committed": "#2d9a3e",
    "active": "#2596be", "open": "#e67e22", "proposed": "#8e44ad",
    "blocked": "#c0392b", "abandoned": "#c0392b", "refuted": "#c0392b",
    "superseded": "#9aa0a6", "inconclusive": "#e67e22", "experiment": "#9aa0a6",
}
TEXT = {
    "achieved": "#1a5c2a", "verified": "#1a5c2a", "committed": "#1a5c2a",
    "active": "#1a5c7a", "open": "#8a4b08", "proposed": "#5b2c6f",
    "blocked": "#78281f", "abandoned": "#78281f", "refuted": "#78281f",
    "superseded": "#4d5656", "inconclusive": "#8a4b08", "experiment": "#4d5656",
}

NODE_W = 140
NODE_H = 46
NODE_GAP_X = 18
LAYER_GAP_Y = 34
MARGIN_LEFT = 220
MARGIN_TOP = 30

# 拓扑 rank 语义标签
RANK_SEMANTICS = {
    0: "源头（实验·起点）",
    1: "直接推论",
    2: "二级依赖",
    3: "三级依赖",
    4: "四级依赖",
}

def trunc(t, w):
    return t if len(t) <= w else t[:w-1] + "…"


# ── data extraction ─────────────────────────────────────────

def extract(state):
    nodes = []
    edges = []
    labels = state.get("labels", {})

    def lab(nid):
        return labels.get(nid, nid)

    for g in state.get("goals", []):
        nodes.append({"id": g["id"], "label": lab(g["id"]), "title": g["name"],
                      "group": "goal", "status": g["status"], "progress": g.get("progress", 0)})
        for sg in g.get("sub_goals", []):
            edges.append({"source": sg, "target": g["id"], "type": "sub"})
        if "superseded_by" in g:
            edges.append({"source": g["id"], "target": g["superseded_by"], "type": "superseded"})

    for h in state.get("hypotheses", []):
        nodes.append({"id": h["id"], "label": lab(h["id"]), "title": h["claim"],
                      "group": "hypothesis", "status": h["status"],
                      "impact": h.get("impact", ""), "evidence": h.get("evidence", [])})
        for gid in h.get("enables", []):
            edges.append({"source": h["id"], "target": gid, "type": "enables"})
        for gid in h.get("blocks", []):
            edges.append({"source": h["id"], "target": gid, "type": "blocks"})
        for bid in h.get("blocked_by", []):
            edges.append({"source": bid, "target": h["id"], "type": "needs"})

    for d in state.get("decisions", []):
        nodes.append({"id": d["id"], "label": lab(d["id"]), "title": d["name"],
                      "group": "decision", "status": d["status"], "note": d.get("note", "")})
        for bid in d.get("blocked_by", []):
            edges.append({"source": bid, "target": d["id"], "type": "blocks"})

    for e in state.get("experiments", []):
        nodes.append({"id": e["id"], "label": lab(e["id"]), "title": e.get("what", ""),
                      "group": "experiment", "status": "experiment",
                      "date": str(e.get("date", "")), "result": e.get("result", "")})
        hids = e.get("hypothesis_tested", [])
        if isinstance(hids, str):
            hids = [hids]
        for hid in hids:
            edges.append({"source": e["id"], "target": hid, "type": "tests"})

    for ee in state.get("extra_edges", []):
        edges.append({"source": ee["source"], "target": ee["target"], "type": ee["type"]})

    return nodes, edges


# ── topological rank ────────────────────────────────────────

def topo_rank(nodes, edges):
    """rank = 1 + max(rank of predecessors). 因果深度，由边决定，不是状态."""
    rank = {n["id"]: 0 for n in nodes}
    for _ in range(len(nodes) + 10):
        changed = False
        for e in edges:
            if rank[e["target"]] < rank[e["source"]] + 1:
                rank[e["target"]] = rank[e["source"]] + 1
                changed = True
        if not changed:
            break
    return rank


def layout(state):
    nodes, edges = extract(state)
    rank = topo_rank(nodes, edges)

    # 层内排序：类型优先（experiment < hypothesis < decision < goal），再按 id
    type_order = {"experiment": 0, "hypothesis": 1, "decision": 2, "goal": 3}

    by_rank = {}
    for n in nodes:
        by_rank.setdefault(rank[n["id"]], []).append(n)
    for r, group in by_rank.items():
        group.sort(key=lambda n: (type_order.get(n["group"], 9), n["id"]))

    # 垂直布局：纵轴 = rank
    ranks = sorted(by_rank.keys())
    pos = {}
    layer_y = {}
    y = MARGIN_TOP + NODE_H / 2
    for r in ranks:
        layer_y[r] = y
        x = MARGIN_LEFT
        for n in by_rank[r]:
            pos[n["id"]] = (x, y - NODE_H / 2, NODE_W, NODE_H, r)
            x += NODE_W + NODE_GAP_X
        y += NODE_H + LAYER_GAP_Y

    max_x = MARGIN_LEFT
    for n in nodes:
        x, yy, w, h, l = pos[n["id"]]
        max_x = max(max_x, x + w)
    width = max_x + 60
    height = y + 60

    return nodes, edges, pos, rank, ranks, layer_y, width, height


# ── JS data ─────────────────────────────────────────────────

def build_data(state):
    nodes, edges, pos, rank, ranks, layer_y, width, height = layout(state)

    js_nodes = []
    for n in nodes:
        x, y, w, h, r = pos[n["id"]]
        js_nodes.append({
            "id": n["id"], "label": n["label"], "title": n["title"],
            "group": n["group"], "status": n["status"],
            "cx": x + w / 2, "cy": y + h / 2, "w": w, "h": h, "rank": r,
            "lockY": y + h / 2,
            "progress": n.get("progress"),
            "impact": n.get("impact", ""), "evidence": n.get("evidence", []),
            "result": n.get("result", ""), "date": n.get("date", ""), "note": n.get("note", ""),
            "fill": FILL.get(n["status"], "#fff"), "stroke": STROKE.get(n["status"], "#999"),
            "text": TEXT.get(n["status"], "#333"),
        })

    # 左侧纵轴图例 = rank 语义
    headers = []
    for r in ranks:
        sem = RANK_SEMANTICS.get(r, f"rank {r}")
        headers.append({"label": f"rank {r} · {sem}", "y": layer_y[r], "x": 16, "color": "#555"})

    return {"nodes": js_nodes, "edges": edges, "headers": headers, "width": width, "height": height}


# ── HTML ────────────────────────────────────────────────────

def build_html(state):
    data = build_data(state)
    meta = state.get("meta", {})
    title = meta.get("project", "Project")
    data_js = json.dumps(data, ensure_ascii=False)

    return f"""<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>{title} — Topological DAG</title>
<style>
  * {{ margin: 0; padding: 0; box-sizing: border-box; }}
  body {{ font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif; background: #fafafa; overflow: hidden; height: 100vh; }}
  #canvas {{ display: block; cursor: grab; }}
  #canvas.panning, #canvas.dragging {{ cursor: grabbing; }}
  #legend {{ position: fixed; top: 14px; left: 14px; background: rgba(255,255,255,0.92); border: 1px solid #e0e0e0; border-radius: 8px; padding: 10px 14px; color: #333; font-size: 12px; box-shadow: 0 2px 8px rgba(0,0,0,0.06); }}
  #legend .t {{ font-weight: 600; margin-bottom: 6px; }}
  #legend .sec {{ margin-top: 6px; color: #888; font-size: 11px; }}
  #legend .r {{ display: flex; align-items: center; gap: 7px; margin: 3px 0; }}
  #legend .dot {{ width: 10px; height: 10px; border-radius: 50%; display: inline-block; }}
  #legend .dia {{ width: 10px; height: 10px; transform: rotate(45deg); display: inline-block; border: 1.5px solid #999; }}
  #panel {{ position: fixed; top: 14px; right: 14px; width: 300px; max-height: 80vh; overflow: auto; background: #2b2b3a; color: #ccc; border-radius: 8px; padding: 14px; font-size: 13px; display: none; z-index: 10; }}
  #panel h2 {{ font-size: 14px; margin: 0 0 6px; color: #eee; }}
  #panel .st {{ font-size: 11px; text-transform: uppercase; letter-spacing: 0.5px; margin-bottom: 8px; }}
  #panel .f {{ margin: 5px 0; }}
  #panel .f b {{ color: #999; font-weight: 500; }}
  #panel .ev {{ font-size: 12px; color: #999; margin: 2px 0; padding-left: 8px; border-left: 2px solid #444; }}
  #hint {{ position: fixed; bottom: 12px; left: 50%; transform: translateX(-50%); color: #888; font-size: 11px; background: rgba(255,255,255,0.7); padding: 4px 12px; border-radius: 12px; }}
</style>
</head>
<body>
<canvas id="canvas"></canvas>

<div id="legend">
  <div class="t">{title} — 拓扑分层</div>
  <div class="sec">层次(纵轴) = 因果深度</div>
  <div class="sec">状态(颜色) · 类型(形状)</div>
  <div class="r"><span class="dot" style="background:#2d9a3e"></span> verified / achieved / committed</div>
  <div class="r"><span class="dot" style="background:#2596be"></span> active</div>
  <div class="r"><span class="dot" style="background:#e67e22"></span> open</div>
  <div class="r"><span class="dot" style="background:#8e44ad"></span> proposed</div>
  <div class="r"><span class="dot" style="background:#c0392b"></span> refuted / abandoned</div>
  <div class="r"><span class="dot" style="background:#9aa0a6"></span> superseded / experiment</div>
  <div class="sec" style="margin-top:8px">形状:</div>
  <div class="r"><span class="dot" style="background:#fff;border:1.5px solid #999"></span> 实验(证据)</div>
  <div class="r"><span style="width:10px;height:7px;border:1.5px solid #999;border-radius:2px;display:inline-block"></span> 假设/目标</div>
  <div class="r"><span class="dia"></span> 决策</div>
</div>

<div id="panel"></div>
<div id="hint">纵轴=因果深度 · 状态=颜色 · 拖节点=层内移动 · 拖背景=平移 · 滚轮=缩放 · 悬停=高亮 · 双击=fit</div>

<script>
const DATA = {data_js};

const nodes = DATA.nodes;
const nodeById = Object.fromEntries(nodes.map(n => [n.id, n]));
const edges = DATA.edges.filter(e => nodeById[e.source] && nodeById[e.target]);
const adj = {{}};
for (const e of edges) {{
  (adj[e.source] ||= []).push(e.target);
  (adj[e.target] ||= []).push(e.source);
}}

const canvas = document.getElementById('canvas');
const ctx = canvas.getContext('2d');
let W, H, DPR;
function resize() {{
  DPR = window.devicePixelRatio || 1;
  W = window.innerWidth; H = window.innerHeight;
  canvas.width = W * DPR; canvas.height = H * DPR;
  canvas.style.width = W + 'px'; canvas.style.height = H + 'px';
  ctx.setTransform(DPR, 0, 0, DPR, 0, 0);
}}
resize();
window.addEventListener('resize', resize);

let scale = 0.85, panX = 0, panY = 0;
function toWorld(sx, sy) {{ return {{ x: (sx - panX)/scale, y: (sy - panY)/scale }}; }}
function toScreen(wx, wy) {{ return {{ x: wx*scale + panX, y: wy*scale + panY }}; }}

function fitView() {{
  const xs = nodes.map(n => n.cx), ys = nodes.map(n => n.cy);
  const minX = Math.min(...xs) - 120, maxX = Math.max(...xs) + 120;
  const minY = Math.min(...ys) - 60, maxY = Math.max(...ys) + 60;
  const bw = maxX - minX, bh = maxY - minY;
  scale = Math.min(W / bw, H / bh, 1.05);
  panX = (W - bw * scale) / 2 - minX * scale;
  panY = (H - bh * scale) / 2 - minY * scale;
}}
fitView();

const EDGE_COLOR = {{ tests:'#9aa0a6', sub:'#888', enables:'#2d9a3e', blocks:'#c0392b', needs:'#e67e22', superseded:'#9aa0a6' }};
const EDGE_DASH = {{ blocks:[5,4], superseded:[5,4] }};

function drawEdge(e, alpha) {{
  const a = nodeById[e.source], b = nodeById[e.target];
  const pa = toScreen(a.cx, a.cy), pb = toScreen(b.cx, b.cy);
  const color = EDGE_COLOR[e.type] || '#888';
  ctx.globalAlpha = alpha; ctx.strokeStyle = color; ctx.lineWidth = 1.4;
  ctx.setLineDash(EDGE_DASH[e.type] || []);
  const mx = (pa.x + pb.x) / 2;
  ctx.beginPath(); ctx.moveTo(pa.x, pa.y);
  ctx.bezierCurveTo(mx, pa.y, mx, pb.y, pb.x, pb.y); ctx.stroke();
  const ang = Math.atan2(pb.y - pa.y, pb.x - pa.x);
  ctx.fillStyle = color; ctx.beginPath();
  ctx.moveTo(pb.x, pb.y);
  ctx.lineTo(pb.x - 10*Math.cos(ang) - 5*Math.cos(ang+0.5), pb.y - 10*Math.sin(ang) - 5*Math.sin(ang+0.5));
  ctx.lineTo(pb.x - 10*Math.cos(ang) - 5*Math.cos(ang-0.5), pb.y - 10*Math.sin(ang) - 5*Math.sin(ang-0.5));
  ctx.closePath(); ctx.fill();
  ctx.setLineDash([]); ctx.globalAlpha = 1;
}}

function roundRect(x, y, w, h, r) {{
  ctx.beginPath(); ctx.moveTo(x+r, y);
  ctx.arcTo(x+w, y, x+w, y+h, r); ctx.arcTo(x+w, y+h, x, y+h, r);
  ctx.arcTo(x, y+h, x, y, r); ctx.arcTo(x, y, x+w, y, r); ctx.closePath();
}}

function drawNode(n, alpha) {{
  const p = toScreen(n.cx, n.cy);
  const w = n.w * scale, h = n.h * scale;
  ctx.globalAlpha = alpha;
  ctx.fillStyle = n.fill; ctx.strokeStyle = n.stroke; ctx.lineWidth = 1.6;

  if (n.group === 'experiment') {{
    // 圆形（小）
    const r = Math.min(w, h) * 0.55;
    ctx.beginPath(); ctx.arc(p.x, p.y, r, 0, Math.PI*2); ctx.fill(); ctx.stroke();
    // label below
    ctx.fillStyle = n.text; ctx.textAlign = 'center';
    ctx.font = '600 ' + (11*scale) + 'px -apple-system, Menlo, sans-serif';
    ctx.fillText(truncate(n.label, 10), p.x, p.y + r + 12*scale);
  }} else if (n.group === 'decision') {{
    // 菱形
    const hw = w/2, hh = h/2;
    ctx.beginPath();
    ctx.moveTo(p.x, p.y - hh); ctx.lineTo(p.x + hw, p.y);
    ctx.lineTo(p.x, p.y + hh); ctx.lineTo(p.x - hw, p.y);
    ctx.closePath(); ctx.fill(); ctx.stroke();
    // label inside
    ctx.fillStyle = n.text; ctx.textAlign = 'center';
    ctx.font = '600 ' + (10*scale) + 'px -apple-system, Menlo, sans-serif';
    ctx.fillText(truncate(n.label, 9), p.x, p.y - 2*scale);
    ctx.fillStyle = '#999'; ctx.font = (8*scale) + 'px -apple-system, Menlo, sans-serif';
    ctx.fillText(n.id, p.x, p.y + 10*scale);
  }} else {{
    // 圆角矩形（hypothesis / goal）
    roundRect(p.x - w/2, p.y - h/2, w, h, 8*scale); ctx.fill(); ctx.stroke();
    ctx.fillStyle = n.text; ctx.textAlign = 'center';
    ctx.font = '600 ' + (12*scale) + 'px -apple-system, Menlo, sans-serif';
    ctx.fillText(truncate(n.label, 12), p.x, p.y - 2*scale);
    ctx.fillStyle = '#999'; ctx.font = (9*scale) + 'px -apple-system, Menlo, sans-serif';
    ctx.fillText(n.id, p.x, p.y + 12*scale);
    if (n.group === 'goal' && n.progress != null) {{
      const bw = w - 12*scale, bx = p.x - bw/2, by = p.y + h/2 - 7*scale;
      ctx.fillStyle = '#e0e0e0'; roundRect(bx, by, bw, 4*scale, 2*scale); ctx.fill();
      ctx.fillStyle = n.stroke; roundRect(bx, by, bw*n.progress, 4*scale, 2*scale); ctx.fill();
    }}
  }}
  ctx.globalAlpha = 1;
}}

function truncate(t, w) {{ return t.length <= w ? t : t.slice(0, w-1) + '…'; }}

let hoverId = null;
function draw() {{
  ctx.clearRect(0, 0, W, H);
  ctx.fillStyle = '#fafafa'; ctx.fillRect(0, 0, W, H);
  const focusSet = hoverId ? new Set([hoverId, ...(adj[hoverId]||[])]) : null;

  // 左侧 rank 图例
  ctx.textAlign = 'left';
  for (const hd of DATA.headers) {{
    const p = toScreen(hd.x, hd.y);
    ctx.fillStyle = hd.color; ctx.font = 'bold 12px -apple-system, Menlo, sans-serif';
    ctx.fillText(hd.label, p.x, p.y + 4);
  }}

  for (const e of edges) {{
    let alpha = 0.35;
    if (focusSet) {{ const on = e.source===hoverId || e.target===hoverId; alpha = on ? 0.9 : 0.05; }}
    drawEdge(e, alpha);
  }}
  for (const n of nodes) {{
    let alpha = 1;
    if (focusSet) alpha = focusSet.has(n.id) ? 1 : 0.12;
    drawNode(n, alpha);
  }}
}}

let dragging = null, panning = false, lastX = 0, lastY = 0;
function hitTest(sx, sy) {{
  for (let i = nodes.length - 1; i >= 0; i--) {{
    const n = nodes[i];
    const p = toScreen(n.cx, n.cy);
    const hw = n.w * scale / 2 + 4, hh = n.h * scale / 2 + 4;
    if (Math.abs(sx - p.x) <= hw && Math.abs(sy - p.y) <= hh) return n;
  }}
  return null;
}}

canvas.addEventListener('mousedown', (e) => {{
  const n = hitTest(e.offsetX, e.offsetY);
  if (n) {{ dragging = n; canvas.classList.add('dragging'); }}
  else {{ panning = true; canvas.classList.add('panning'); }}
  lastX = e.offsetX; lastY = e.offsetY;
}});
window.addEventListener('mousemove', (e) => {{
  const mx = e.offsetX ?? e.clientX, my = e.offsetY ?? e.clientY;
  if (dragging) {{
    const w = toWorld(mx, my);
    dragging.cx = w.x; dragging.cy = dragging.lockY;  // 层内移动, 纵轴锁定
  }} else if (panning) {{ panX += mx - lastX; panY += my - lastY; }}
  lastX = mx; lastY = my;
  if (!dragging && !panning) {{
    const h = hitTest(mx, my); const nh = h ? h.id : null;
    if (nh !== hoverId) hoverId = nh;
  }}
}});
window.addEventListener('mouseup', () => {{ dragging = null; panning = false; canvas.classList.remove('dragging'); canvas.classList.remove('panning'); }});
canvas.addEventListener('wheel', (e) => {{
  e.preventDefault();
  const f = e.deltaY < 0 ? 1.1 : 0.9;
  const mx = e.offsetX, my = e.offsetY;
  const before = toWorld(mx, my);
  scale = Math.max(0.1, Math.min(5, scale * f));
  const after = toWorld(mx, my);
  panX += (after.x - before.x) * scale; panY += (after.y - before.y) * scale;
}}, {{ passive: false }});
canvas.addEventListener('click', (e) => {{
  const n = hitTest(e.offsetX, e.offsetY); if (n) showPanel(n); else hidePanel();
}});
canvas.addEventListener('dblclick', (e) => {{ if (!hitTest(e.offsetX, e.offsetY)) fitView(); }});

function showPanel(n) {{
  const p = document.getElementById('panel');
  let html = `<h2>${{n.id}}</h2><div class="st" style="color:${{n.stroke}}">${{n.group}} · ${{n.status}} · rank ${{n.rank}}</div>`;
  if (n.title) html += `<div class="f"><b>标题</b>: ${{n.title}}</div>`;
  if (n.group === 'goal' && n.progress != null) html += `<div class="f"><b>进度</b>: ${{Math.round(n.progress*100)}}%</div>`;
  if (n.impact) html += `<div class="f"><b>影响</b>: ${{n.impact}}</div>`;
  if (n.date) html += `<div class="f"><b>日期</b>: ${{n.date}}</div>`;
  if (n.result) html += `<div class="f"><b>结果</b>: ${{n.result}}</div>`;
  if (n.note) html += `<div class="f"><b>说明</b>: ${{n.note}}</div>`;
  if (n.evidence && n.evidence.length) {{
    html += `<div class="f"><b>证据</b>:</div>`;
    for (const ev of n.evidence) html += `<div class="ev">${{ev}}</div>`;
  }}
  const conns = edges.filter(e => e.source === n.id || e.target === n.id);
  if (conns.length) {{
    html += `<div class="f"><b>关系 (${{conns.length}})</b>:</div>`;
    for (const e of conns) {{
      const other = e.source === n.id ? e.target : e.source;
      const dir = e.source === n.id ? '→' : '←';
      html += `<div class="ev">${{dir}} ${{other}} <span style="color:#777">(${{e.type}})</span></div>`;
    }}
  }}
  p.innerHTML = html; p.style.display = 'block';
}}
function hidePanel() {{ document.getElementById('panel').style.display = 'none'; }}
document.addEventListener('click', (e) => {{ if (!hitTest(e.offsetX, e.offsetY)) hidePanel(); }});

function loop() {{ draw(); requestAnimationFrame(loop); }}
loop();
</script>
</body>
</html>"""


def main():
    out = OUT_HTML
    for i, a in enumerate(sys.argv):
        if a == "--out" and i + 1 < len(sys.argv):
            out = Path(sys.argv[i + 1])
    state = yaml.safe_load(STATE_FILE.read_text())
    out.write_text(build_html(state))
    print(f"✅ 拓扑分层 DAG 已生成: {out}")
    print(f"   层=因果深度 · 状态=颜色 · 类型=形状 · 拖节点=层内移动")
    print(f"   重新生成: python scripts/graph-dag.py")


if __name__ == "__main__":
    main()
