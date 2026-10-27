#!/usr/bin/env python3
"""
AIPK Knowledge Graph — Obsidian-style force-directed graph.

Self-contained HTML (no CDN). Hand-written force-directed layout engine:
  - nodes repel each other (Coulomb), edges pull connected nodes (spring)
  - drag nodes, scroll to zoom, drag background to pan
  - hover a node → highlight its neighbors, dim everything else
  - click a node → side panel with full detail

Usage:
    python scripts/graph-force.py                 # writes graph-force.html
    python scripts/graph-force.py --out g.html    # custom path
"""

import sys
import json
import yaml
from pathlib import Path

STATE_FILE = Path(__file__).resolve().parent.parent / "project-state.yaml"
OUT_HTML = Path(__file__).resolve().parent.parent / "graph-force.html"

# ── status → color / radius ─────────────────────────────────

COLOR = {
    "achieved":   "#2d9a3e", "verified": "#2d9a3e", "committed": "#2d9a3e",
    "active":     "#2596be",
    "open":       "#e67e22",
    "proposed":   "#8e44ad",
    "blocked":    "#c0392b", "abandoned": "#c0392b", "refuted": "#c0392b",
    "superseded": "#7f8c8d", "inconclusive": "#e67e22",
    "experiment": "#7f8c8d",
}

# node radius by type
RADIUS = {"goal": 11, "hypothesis": 8, "decision": 9, "experiment": 5}


def trunc(t, w):
    return t if len(t) <= w else t[:w-1] + "…"


def extract_graph(state):
    """Extract nodes + edges from project-state.yaml."""
    nodes = []
    edges = []
    labels = state.get("labels", {})

    def lab(node_id):
        """Return short Chinese label, fall back to ID."""
        return labels.get(node_id, node_id)

    # ── Goals ──
    for g in state.get("goals", []):
        nodes.append({
            "id": g["id"],
            "label": lab(g["id"]),
            "title": g["name"],
            "group": "goal",
            "status": g["status"],
            "color": COLOR.get(g["status"], "#999"),
            "radius": RADIUS["goal"],
            "progress": g.get("progress", 0),
        })
        for sg in g.get("sub_goals", []):
            edges.append({"source": g["id"], "target": sg, "type": "sub"})
        if "superseded_by" in g:
            edges.append({"source": g["id"], "target": g["superseded_by"], "type": "superseded"})

    # ── Hypotheses ──
    for h in state.get("hypotheses", []):
        nodes.append({
            "id": h["id"],
            "label": lab(h["id"]),
            "title": h["claim"],
            "group": "hypothesis",
            "status": h["status"],
            "color": COLOR.get(h["status"], "#999"),
            "radius": RADIUS["hypothesis"],
            "impact": h.get("impact", ""),
            "evidence": h.get("evidence", []),
        })
        for gid in h.get("enables", []):
            edges.append({"source": h["id"], "target": gid, "type": "enables"})
        for gid in h.get("blocks", []):
            edges.append({"source": h["id"], "target": gid, "type": "blocks"})
        for bid in h.get("blocked_by", []):
            edges.append({"source": bid, "target": h["id"], "type": "needs"})

    # ── Decisions ──
    for d in state.get("decisions", []):
        nodes.append({
            "id": d["id"],
            "label": lab(d["id"]),
            "title": d["name"],
            "group": "decision",
            "status": d["status"],
            "color": COLOR.get(d["status"], "#999"),
            "radius": RADIUS["decision"],
            "note": d.get("note", ""),
        })
        for bid in d.get("blocked_by", []):
            edges.append({"source": bid, "target": d["id"], "type": "blocks"})

    # ── Experiments ──
    for e in state.get("experiments", []):
        nodes.append({
            "id": e["id"],
            "label": lab(e["id"]),
            "title": e.get("what", ""),
            "group": "experiment",
            "status": "experiment",
            "color": COLOR["experiment"],
            "radius": RADIUS["experiment"],
            "date": str(e.get("date", "")),
            "result": e.get("result", ""),
        })
        hids = e.get("hypothesis_tested", [])
        if isinstance(hids, str):
            hids = [hids]
        for hid in hids:
            edges.append({"source": e["id"], "target": hid, "type": "tests"})

    return nodes, edges


# ── JS engine (inlined) ─────────────────────────────────────

def build_html(state):
    nodes, edges = extract_graph(state)
    meta = state.get("meta", {})
    title = meta.get("project", "Project")

    data_js = json.dumps({"nodes": nodes, "edges": edges}, ensure_ascii=False)

    return f"""<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>{title} — Force Graph</title>
<style>
  * {{ margin: 0; padding: 0; box-sizing: border-box; }}
  body {{ font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif; background: #1e1e2e; overflow: hidden; height: 100vh; }}
  #canvas {{ display: block; cursor: grab; }}
  #canvas.dragging {{ cursor: grabbing; }}
  #legend {{ position: fixed; top: 14px; left: 14px; background: rgba(30,30,46,0.85); border: 1px solid #3a3a4a; border-radius: 8px; padding: 10px 14px; color: #ccc; font-size: 12px; backdrop-filter: blur(6px); }}
  #legend .title {{ font-weight: 600; margin-bottom: 6px; color: #eee; }}
  #legend .row {{ display: flex; align-items: center; gap: 7px; margin: 3px 0; }}
  #legend .dot {{ width: 10px; height: 10px; border-radius: 50%; display: inline-block; flex-shrink: 0; }}
  #legend .sq {{ width: 10px; height: 10px; border-radius: 2px; display: inline-block; flex-shrink: 0; }}
  #panel {{ position: fixed; top: 14px; right: 14px; width: 300px; max-height: 80vh; overflow: auto; background: rgba(30,30,46,0.92); border: 1px solid #3a3a4a; border-radius: 8px; padding: 14px; color: #ccc; font-size: 13px; display: none; backdrop-filter: blur(6px); }}
  #panel h2 {{ font-size: 14px; color: #eee; margin-bottom: 6px; }}
  #panel .status {{ font-size: 11px; text-transform: uppercase; letter-spacing: 0.5px; margin-bottom: 8px; }}
  #panel .field {{ margin: 6px 0; }}
  #panel .field b {{ color: #aaa; font-weight: 500; }}
  #panel .ev {{ font-size: 12px; color: #aaa; margin: 2px 0; padding-left: 8px; border-left: 2px solid #3a3a4a; }}
  #hint {{ position: fixed; bottom: 12px; left: 50%; transform: translateX(-50%); color: #666; font-size: 11px; }}
</style>
</head>
<body>
<canvas id="canvas"></canvas>

<div id="legend">
  <div class="title">AIPK Knowledge Graph</div>
  <div class="row"><span class="dot" style="background:#2d9a3e"></span> verified / achieved</div>
  <div class="row"><span class="dot" style="background:#2596be"></span> active</div>
  <div class="row"><span class="dot" style="background:#e67e22"></span> open / uncertain</div>
  <div class="row"><span class="dot" style="background:#8e44ad"></span> proposed</div>
  <div class="row"><span class="dot" style="background:#c0392b"></span> refuted / dead-end</div>
  <div class="row"><span class="dot" style="background:#7f8c8d"></span> superseded / experiment</div>
  <div class="row" style="margin-top:6px"><span class="sq" style="background:#888"></span> decision (square)</div>
</div>

<div id="panel"></div>
<div id="hint">拖拽节点 · 滚轮缩放 · 拖背景平移 · 悬停高亮邻居 · 点击查看详情</div>

<script>
const DATA = {data_js};

// ── physics ────────────────────────────────────────────────
const nodes = DATA.nodes.map(n => ({{
  ...n,
  x: Math.random() * 800 - 400,
  y: Math.random() * 800 - 400,
  vx: 0, vy: 0,
}}));
const edges = DATA.edges;
const nodeById = Object.fromEntries(nodes.map(n => [n.id, n]));

// prune edges whose endpoints don't exist
const validEdges = edges.filter(e => nodeById[e.source] && nodeById[e.target]);

const REPULSION = 4000;
const SPRING_LEN = 90;
const SPRING_K = 0.04;
const CENTER_G = 0.008;
const DAMPING = 0.82;

function physicsTick() {{
  // repulsion (O(n²))
  for (let i = 0; i < nodes.length; i++) {{
    const a = nodes[i];
    for (let j = i + 1; j < nodes.length; j++) {{
      const b = nodes[j];
      let dx = a.x - b.x, dy = a.y - b.y;
      let d2 = dx*dx + dy*dy;
      if (d2 < 1) d2 = 1;
      const d = Math.sqrt(d2);
      const f = REPULSION / d2;
      const fx = dx / d * f, fy = dy / d * f;
      a.vx += fx; a.vy += fy;
      b.vx -= fx; b.vy -= fy;
    }}
  }}

  // spring (edges)
  for (const e of validEdges) {{
    const a = nodeById[e.source], b = nodeById[e.target];
    const dx = b.x - a.x, dy = b.y - a.y;
    const d = Math.sqrt(dx*dx + dy*dy) || 1;
    const f = (d - SPRING_LEN) * SPRING_K;
    const fx = dx / d * f, fy = dy / d * f;
    a.vx += fx; a.vy += fy;
    b.vx -= fx; b.vy -= fy;
  }}

  // center gravity + integrate + damp
  for (const n of nodes) {{
    n.vx -= n.x * CENTER_G;
    n.vy -= n.y * CENTER_G;
    n.vx *= DAMPING;
    n.vy *= DAMPING;
    n.x += n.vx;
    n.y += n.vy;
  }}
}}

// ── render ─────────────────────────────────────────────────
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

// camera
let scale = 0.9, panX = 0, panY = 0;
let hoverId = null, selectedId = null;

function toWorld(sx, sy) {{
  return {{ x: (sx - panX) / scale, y: (sy - panY) / scale }};
}}
function toScreen(wx, wy) {{
  return {{ x: wx * scale + panX, y: wy * scale + panY }};
}}

function neighborsOf(id) {{
  const set = new Set([id]);
  for (const e of validEdges) {{
    if (e.source === id) set.add(e.target);
    if (e.target === id) set.add(e.source);
  }}
  return set;
}}

function draw() {{
  ctx.clearRect(0, 0, W, H);
  ctx.fillStyle = '#1e1e2e';
  ctx.fillRect(0, 0, W, H);

  const activeSet = hoverId ? neighborsOf(hoverId) : null;
  const hoverSet = hoverId ? neighborsOf(hoverId) : new Set();

  // edges
  for (const e of validEdges) {{
    const a = nodeById[e.source], b = nodeById[e.target];
    const pa = toScreen(a.x, a.y), pb = toScreen(b.x, b.y);
    let alpha = 0.35, color = '#666';
    if (e.type === 'enables') color = '#2d9a3e';
    else if (e.type === 'blocks') color = '#c0392b';
    else if (e.type === 'needs') color = '#e67e22';
    else if (e.type === 'tests') color = '#7f8c8d';
    else if (e.type === 'sub') color = '#888';

    if (activeSet) {{
      const on = (e.source === hoverId || e.target === hoverId);
      if (!on) {{ alpha = 0.05; }}
      else alpha = 0.9;
    }}
    ctx.globalAlpha = alpha;
    ctx.strokeStyle = color;
    ctx.lineWidth = 1.2;
    if (e.type === 'blocks' || e.type === 'superseded') ctx.setLineDash([4,3]);
    else ctx.setLineDash([]);
    ctx.beginPath();
    ctx.moveTo(pa.x, pa.y);
    ctx.lineTo(pb.x, pb.y);
    ctx.stroke();
  }}
  ctx.setLineDash([]);
  ctx.globalAlpha = 1;

  // nodes
  for (const n of nodes) {{
    const p = toScreen(n.x, n.y);
    const r = n.radius * scale;

    let alpha = 1;
    if (activeSet) {{
      if (n.id !== hoverId && !activeSet.has(n.id)) alpha = 0.12;
      else alpha = 1;
    }}

    ctx.globalAlpha = alpha;

    // node body
    ctx.fillStyle = n.color;
    ctx.strokeStyle = '#1e1e2e';
    ctx.lineWidth = 1.5;
    if (n.group === 'decision') {{
      // square
      ctx.fillRect(p.x - r, p.y - r, r * 2, r * 2);
      ctx.strokeRect(p.x - r, p.y - r, r * 2, r * 2);
    }} else {{
      ctx.beginPath();
      ctx.arc(p.x, p.y, r, 0, Math.PI * 2);
      ctx.fill();
      ctx.stroke();
    }}

    // label
    ctx.fillStyle = (n.group === 'experiment') ? '#999' : '#ddd';
    ctx.font = (n.group === 'goal' ? '11px' : '10px') + ' -apple-system, Menlo, sans-serif';
    ctx.textAlign = 'center';
    const ly = p.y + r + 13;
    if (n.group === 'experiment') {{
      // experiment: show Chinese label + date below
      ctx.fillText(n.label, p.x, ly);
      ctx.fillStyle = '#777';
      ctx.font = '9px -apple-system, Menlo, sans-serif';
      ctx.fillText(n.date || '', p.x, ly + 11);
    }} else {{
      // primary: Chinese short label
      ctx.fillText(n.label, p.x, ly);
      // secondary: tiny gray ID for cross-reference
      ctx.fillStyle = '#777';
      ctx.font = '8px -apple-system, Menlo, sans-serif';
      ctx.fillText(n.id, p.x, ly + 11);
    }}
  }}
  ctx.globalAlpha = 1;
}}

// ── interaction ────────────────────────────────────────────
let dragging = null, panning = false, lastX = 0, lastY = 0;

function hitTest(sx, sy) {{
  for (let i = nodes.length - 1; i >= 0; i--) {{
    const n = nodes[i];
    const p = toScreen(n.x, n.y);
    const r = Math.max(n.radius * scale, 6);
    const dx = sx - p.x, dy = sy - p.y;
    if (dx*dx + dy*dy <= r*r) return n;
  }}
  return null;
}}

canvas.addEventListener('mousedown', (e) => {{
  const node = hitTest(e.offsetX, e.offsetY);
  if (node) {{
    dragging = node;
    canvas.classList.add('dragging');
  }} else {{
    panning = true;
  }}
  lastX = e.offsetX; lastY = e.offsetY;
}});

window.addEventListener('mousemove', (e) => {{
  const mx = e.offsetX ?? e.clientX, my = e.offsetY ?? e.clientY;
  if (dragging) {{
    const w = toWorld(mx, my);
    dragging.x = w.x; dragging.y = w.y;
    dragging.vx = 0; dragging.vy = 0;
  }} else if (panning) {{
    panX += mx - lastX; panY += my - lastY;
  }}
  lastX = mx; lastY = my;

  if (!dragging && !panning) {{
    const h = hitTest(mx, my);
    const newHover = h ? h.id : null;
    if (newHover !== hoverId) {{
      hoverId = newHover;
      if (!hoverId) hidePanel();
    }}
  }}
}});

window.addEventListener('mouseup', () => {{
  dragging = null; panning = false;
  canvas.classList.remove('dragging');
}});

canvas.addEventListener('wheel', (e) => {{
  e.preventDefault();
  const factor = e.deltaY < 0 ? 1.1 : 0.9;
  const mx = e.offsetX, my = e.offsetY;
  const before = toWorld(mx, my);
  scale *= factor;
  scale = Math.max(0.2, Math.min(3, scale));
  const after = toWorld(mx, my);
  panX += (after.x - before.x) * scale;
  panY += (after.y - before.y) * scale;
}}, {{ passive: false }});

canvas.addEventListener('click', (e) => {{
  const node = hitTest(e.offsetX, e.offsetY);
  if (node) showPanel(node); else hidePanel();
}});

// ── detail panel ───────────────────────────────────────────
function showPanel(n) {{
  const p = document.getElementById('panel');
  const statusColor = n.color;
  let html = `<h2>${{n.id}}</h2>
    <div class="status" style="color:${{statusColor}}">${{n.group}} · ${{n.status}}</div>`;
  if (n.title) html += `<div class="field"><b>标题</b>: ${{n.title}}</div>`;
  if (n.group === 'goal' && n.progress !== undefined)
    html += `<div class="field"><b>进度</b>: ${{Math.round(n.progress*100)}}%</div>`;
  if (n.impact) html += `<div class="field"><b>影响</b>: ${{n.impact}}</div>`;
  if (n.date) html += `<div class="field"><b>日期</b>: ${{n.date}}</div>`;
  if (n.result) html += `<div class="field"><b>结果</b>: ${{n.result}}</div>`;
  if (n.note) html += `<div class="field"><b>说明</b>: ${{n.note}}</div>`;
  if (n.evidence && n.evidence.length) {{
    html += `<div class="field"><b>证据</b>:</div>`;
    for (const ev of n.evidence) html += `<div class="ev">${{ev}}</div>`;
  }}
  // connections
  const conns = validEdges.filter(e => e.source === n.id || e.target === n.id);
  if (conns.length) {{
    html += `<div class="field"><b>关系 ((${{conns.length}}))</b>:</div>`;
    for (const e of conns) {{
      const other = e.source === n.id ? e.target : e.source;
      const dir = e.source === n.id ? '→' : '←';
      html += `<div class="ev">${{dir}} ${{other}} <span style="color:#777">(${{e.type}})</span></div>`;
    }}
  }}
  p.innerHTML = html;
  p.style.display = 'block';
}}
function hidePanel() {{
  document.getElementById('panel').style.display = 'none';
}}

// ── main loop ──────────────────────────────────────────────
let settled = 0;
function loop() {{
  if (!dragging) {{
    for (let k = 0; k < 3; k++) physicsTick();
  }}
  draw();
  requestAnimationFrame(loop);
}}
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
    print(f"✅ 力导向图谱已生成: {out}")
    print(f"   双击打开（零依赖，无需联网）。")
    print(f"   重新生成: python scripts/graph-force.py")


if __name__ == "__main__":
    main()
