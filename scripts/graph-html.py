#!/usr/bin/env python3
"""
AIPK Knowledge Graph — generates a SELF-CONTAINED SVG graph (no CDN, no network).

Layered layout: Goals → Hypotheses → Decisions, color-coded by status.
Zero external dependencies: the SVG is embedded directly in the HTML.

Usage:
    python scripts/graph-html.py                 # writes graph.html
    python scripts/graph-html.py --out g.html    # custom path
    python scripts/graph-html.py --svg           # write graph.svg (bare SVG)
"""

import sys
import yaml
from pathlib import Path

STATE_FILE = Path(__file__).resolve().parent.parent / "project-state.yaml"
OUT_HTML = Path(__file__).resolve().parent.parent / "graph.html"
OUT_SVG = Path(__file__).resolve().parent.parent / "graph.svg"

# ── colors by status ─────────────────────────────────────────

FILL = {
    "achieved":   "#d5f5e3", "verified": "#d5f5e3", "committed": "#d5f5e3",
    "active":     "#d6eaf8", "open":     "#fdebd0",
    "proposed":   "#e8daef",
    "blocked":    "#fadbd8", "abandoned": "#fadbd8", "refuted": "#fadbd8",
    "superseded": "#d5d8dc", "inconclusive": "#fdebd0",
}
STROKE = {
    "achieved":   "#2d9a3e", "verified": "#2d9a3e", "committed": "#2d9a3e",
    "active":     "#2596be", "open":     "#e67e22",
    "proposed":   "#8e44ad",
    "blocked":    "#c0392b", "abandoned": "#c0392b", "refuted": "#c0392b",
    "superseded": "#7f8c8d", "inconclusive": "#e67e22",
}
TEXT = {
    "achieved":   "#1a5c2a", "verified": "#1a5c2a", "committed": "#1a5c2a",
    "active":     "#1a5c7a", "open":     "#8a4b08",
    "proposed":   "#5b2c6f",
    "blocked":    "#78281f", "abandoned": "#78281f", "refuted": "#78281f",
    "superseded": "#4d5656", "inconclusive": "#8a4b08",
}
ICON = {
    "achieved": "✓", "verified": "✓", "committed": "✓",
    "active": "●", "open": "○", "proposed": "◎",
    "blocked": "✗", "abandoned": "✗", "refuted": "✗",
    "superseded": "→", "inconclusive": "?",
}

def trunc(t, w):
    return t if len(t) <= w else t[:w-1] + "…"

def esc(t):
    return (t.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
             .replace('"', "&quot;"))

# ── layout engine ────────────────────────────────────────────

NODE_W = 150
NODE_H = 60
GAP_X = 14
GAP_Y = 90          # vertical gap between layers
GROUP_GAP = 46      # horizontal gap between hypothesis status groups

def layout(state):
    """Compute node positions. Returns (pos, edges, width, height).

    Layout:
      Row 0: Goals (horizontal)
      Row 1: Hypotheses — verified
      Row 2: Hypotheses — refuted
      Row 3: Hypotheses — open
      Row 4: Decisions
    """
    goals = state.get("goals", [])
    hyps = state.get("hypotheses", [])
    decs = state.get("decisions", [])

    pos = {}   # id -> (x, y, row)
    edges = []

    # ── Row 0: Goals ──
    y = 20
    x = 20
    for g in goals:
        pos[g["id"]] = (x, y, 0)
        x += NODE_W + GAP_X
    goals_width = x

    # ── Rows 1-3: Hypotheses grouped by status ──
    groups = [
        ("verified", [h for h in hyps if h["status"] == "verified"]),
        ("refuted",  [h for h in hyps if h["status"] == "refuted"]),
        ("open",     [h for h in hyps if h["status"] == "open"]),
    ]
    hyps_widths = []
    row = 1
    for status, group in groups:
        y += NODE_H + GAP_Y
        x = 20
        for h in group:
            pos[h["id"]] = (x, y, row)
            x += NODE_W + GAP_X
        hyps_widths.append(x)
        row += 1

    # ── Row 4: Decisions ──
    y += NODE_H + GAP_Y
    x = 20
    for d in decs:
        pos[d["id"]] = (x, y, 4)
        x += NODE_W + GAP_X
    decs_width = x

    width = max([goals_width, *hyps_widths, decs_width]) + 20
    height = y + NODE_H + 20

    # ── Edges ──
    # goal -> sub_goal (within goals layer)
    for g in goals:
        for sg in g.get("sub_goals", []):
            if sg in pos and g["id"] in pos:
                edges.append((g["id"], sg, "sub", "solid"))

    # goal -> superseded_by
    for g in goals:
        if "superseded_by" in g and g["superseded_by"] in pos:
            edges.append((g["id"], g["superseded_by"], "superseded", "dashed"))

    # hypothesis -> enables/blocks goal
    for h in hyps:
        for gid in h.get("enables", []):
            if gid in pos and h["id"] in pos:
                edges.append((h["id"], gid, "enables", "solid"))
        for gid in h.get("blocks", []):
            if gid in pos and h["id"] in pos:
                edges.append((h["id"], gid, "blocks", "dashed"))

    # hypothesis -> blocked_by (dependency, pointed at)
    for h in hyps:
        for bid in h.get("blocked_by", []):
            if bid in pos and h["id"] in pos:
                edges.append((bid, h["id"], "needed_by", "solid"))

    # hypothesis -> blocks decision
    for d in decs:
        for bid in d.get("blocked_by", []):
            if bid in pos and d["id"] in pos:
                edges.append((bid, d["id"], "blocks", "dashed"))

    return pos, edges, width, height


# ── SVG generation ───────────────────────────────────────────

def node_rect(x, y, fill, stroke, txt):
    return (f'<rect x="{x}" y="{y}" width="{NODE_W}" height="{NODE_H}" rx="10" '
            f'fill="{fill}" stroke="{stroke}" stroke-width="1.6"/>')

def node_lines(x, y, node_id, status, title_lines):
    """Render node text (id line + up to 2 title lines)."""
    out = []
    cx = x + NODE_W / 2
    # id line
    out.append(f'<text x="{cx}" y="{y+20}" text-anchor="middle" '
               f'font-size="12" font-weight="bold" fill="{TEXT.get(status, "#333")}">'
               f'{esc(node_id)} {ICON.get(status, "?")}</text>')
    # title line 1
    line1 = title_lines[0] if len(title_lines) > 0 else ""
    out.append(f'<text x="{cx}" y="{y+38}" text-anchor="middle" '
               f'font-size="10" fill="{TEXT.get(status, "#333")}">{esc(trunc(line1, 22))}</text>')
    # title line 2
    line2 = title_lines[1] if len(title_lines) > 1 else ""
    if line2:
        out.append(f'<text x="{cx}" y="{y+52}" text-anchor="middle" '
                   f'font-size="10" fill="{TEXT.get(status, "#333")}">{esc(trunc(line2, 22))}</text>')
    return "\n".join(out)

def edge_path(src_pos, dst_pos, rel, width):
    """Draw an edge between two nodes, auto-orienting by row."""
    x1, y1, r1 = src_pos
    x2, y2, r2 = dst_pos
    cx1 = x1 + NODE_W / 2
    cx2 = x2 + NODE_W / 2

    color = {
        "sub": "#555", "superseded": "#7f8c8d",
        "enables": "#2d9a3e", "blocks": "#c0392b", "needed_by": "#e67e22",
    }.get(rel, "#555")
    dash = ' stroke-dasharray="5,4"' if rel in ("superseded", "blocks") else ""
    marker = 'url(#arrow)' if rel != "superseded" else 'url(#arrow-gray)'

    if r1 == r2:
        # same row: horizontal curve above the nodes
        if cx2 >= cx1:
            start = (x1 + NODE_W, y1 + NODE_H * 0.35)
            end = (x2, y2 + NODE_H * 0.35)
        else:
            start = (x1, y1 + NODE_H * 0.35)
            end = (x2 + NODE_W, y2 + NODE_H * 0.35)
        mid_y = y1 - 28
        d = f"M {start[0]} {start[1]} C {start[0]} {mid_y}, {end[0]} {mid_y}, {end[0]} {end[1]}"
        lx, ly = (start[0] + end[0]) / 2, mid_y - 4
    elif r1 < r2:
        # src above dst: vertical down from src bottom to dst top
        start = (cx1, y1 + NODE_H)
        end = (cx2, y2)
        mid_y = (start[1] + end[1]) / 2
        d = f"M {start[0]} {start[1]} C {start[0]} {mid_y}, {end[0]} {mid_y}, {end[0]} {end[1]}"
        lx, ly = (start[0] + end[0]) / 2, mid_y - 5
    else:
        # src below dst: vertical up from src top to dst bottom
        start = (cx1, y1)
        end = (cx2, y2 + NODE_H)
        mid_y = (start[1] + end[1]) / 2
        d = f"M {start[0]} {start[1]} C {start[0]} {mid_y}, {end[0]} {mid_y}, {end[0]} {end[1]}"
        lx, ly = (start[0] + end[0]) / 2, mid_y - 5

    label = {"enables": "enables", "blocks": "blocks", "needed_by": "needs",
             "sub": "", "superseded": "superseded"}.get(rel, "")
    out = f'<path d="{d}" fill="none" stroke="{color}" stroke-width="1.4"{dash} marker-end="{marker}"/>'
    if label:
        out += (f'\n<text x="{lx}" y="{ly}" text-anchor="middle" '
                f'font-size="8.5" fill="{color}">{label}</text>')
    return out

def build_svg(state):
    pos, edges, width, height = layout(state)
    goals = state.get("goals", [])
    hyps = state.get("hypotheses", [])
    decs = state.get("decisions", [])
    labels = state.get("labels", {})

    def lab(node_id):
        return labels.get(node_id, node_id)

    # label lines per node type — 优先中文短标签
    def goal_lines(g):
        return [lab(g["id"]), f"进度 {g.get('progress', 0):.0%}"]

    def hyp_lines(h):
        return [lab(h["id"])]

    def dec_lines(d):
        return [lab(d["id"])]

    parts = []
    parts.append(f'<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 {width} {height}" '
                 f'width="{width}" height="{height}" font-family="-apple-system, Menlo, sans-serif">')
    parts.append('<defs>')
    parts.append('<marker id="arrow" viewBox="0 0 10 10" refX="9" refY="5" '
                 'markerWidth="7" markerHeight="7" orient="auto-start-reverse">'
                 '<path d="M 0 0 L 10 5 L 0 10 z" fill="#555"/></marker>')
    parts.append('<marker id="arrow-gray" viewBox="0 0 10 10" refX="9" refY="5" '
                 'markerWidth="7" markerHeight="7" orient="auto-start-reverse">'
                 '<path d="M 0 0 L 10 5 L 0 10 z" fill="#7f8c8d"/></marker>')
    parts.append('</defs>')

    # layer labels
    parts.append(f'<text x="20" y="{20 - 8}" font-size="13" font-weight="bold" fill="#333">🎯 Goals</text>')

    # hypothesis group labels (verified / refuted / open rows)
    hyps_rows = {}
    for h in hyps:
        row = pos[h["id"]][2]
        hyps_rows.setdefault(row, []).append(h)
    row_labels = {
        1: ("verified", "#2d9a3e"),
        2: ("refuted", "#c0392b"),
        3: ("open", "#e67e22"),
    }
    for row, group in sorted(hyps_rows.items()):
        y = pos[group[0]["id"]][1]
        label, color = row_labels.get(row, ("", "#333"))
        if label:
            parts.append(f'<text x="20" y="{y - 8}" font-size="12" font-weight="bold" fill="{color}">💡 {label} ({len(group)})</text>')

    decs_y = next(iter([pos[d["id"]][1] for d in decs]), 600)
    parts.append(f'<text x="20" y="{decs_y - 8}" font-size="13" font-weight="bold" fill="#333">🔧 Decisions</text>')

    # edges first (behind nodes)
    for src, dst, rel, style in edges:
        if src in pos and dst in pos:
            parts.append(edge_path(pos[src], pos[dst], rel, width))

    # nodes
    for g in goals:
        x, y, _ = pos[g["id"]]
        st = g["status"]
        parts.append(node_rect(x, y, FILL.get(st, "#fff"), STROKE.get(st, "#999"), TEXT.get(st, "#333")))
        parts.append(node_lines(x, y, g["id"], st, goal_lines(g)))
        # hover tooltip
        parts.append(f'<title>{esc(g["id"])} — {esc(g["name"])} ({esc(st)})</title>')

    for h in hyps:
        x, y, _ = pos[h["id"]]
        st = h["status"]
        parts.append(node_rect(x, y, FILL.get(st, "#fff"), STROKE.get(st, "#999"), TEXT.get(st, "#333")))
        parts.append(node_lines(x, y, h["id"], st, hyp_lines(h)))
        evidence = ""
        if h.get("evidence"):
            evidence = h["evidence"][0]
        tip = f'{esc(h["id"])} [{esc(st)}] — {esc(h["claim"])}'
        if evidence:
            tip += f"\n证据: {esc(evidence)}"
        parts.append(f'<title>{tip}</title>')

    for d in decs:
        x, y, _ = pos[d["id"]]
        st = d["status"]
        parts.append(node_rect(x, y, FILL.get(st, "#fff"), STROKE.get(st, "#999"), TEXT.get(st, "#333")))
        parts.append(node_lines(x, y, d["id"], st, dec_lines(d)))
        tip = f'{esc(d["id"])} [{esc(st)}] — {esc(d["name"])}'
        if d.get("note"):
            tip += f"\n{esc(d['note'])}"
        parts.append(f'<title>{tip}</title>')

    parts.append('</svg>')
    return "\n".join(parts)


# ── HTML wrapper ─────────────────────────────────────────────

def build_html(state):
    svg = build_svg(state)
    meta = state.get("meta", {})
    title = meta.get("project", "Project")
    last_update = meta.get("last_update", "?")
    version = meta.get("state_version", "?")

    # legend items
    legend = [
        ("verified / achieved", "#2d9a3e"),
        ("active", "#2596be"),
        ("open / uncertain", "#e67e22"),
        ("proposed", "#8e44ad"),
        ("refuted / dead-end", "#c0392b"),
        ("superseded", "#7f8c8d"),
    ]
    legend_html = "".join(
        f'<span><span class="dot" style="background:{c}"></span>{l}</span>' for l, c in legend
    )

    return f"""<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>{title} — Knowledge Graph</title>
<style>
  body {{ margin: 0; padding: 20px; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif; background: #fafafa; }}
  header {{ max-width: 1600px; margin: 0 auto 16px; }}
  h1 {{ font-size: 1.35em; margin: 0 0 4px; }}
  .meta {{ color: #666; font-size: 0.85em; }}
  .legend {{ display: flex; gap: 16px; margin-top: 10px; flex-wrap: wrap; font-size: 0.8em; }}
  .legend span {{ display: inline-flex; align-items: center; gap: 5px; }}
  .dot {{ width: 12px; height: 12px; border-radius: 50%; display: inline-block; }}
  .graph {{ background: #fff; border: 1px solid #e0e0e0; border-radius: 8px; padding: 16px; overflow: auto; max-height: 85vh; }}
  .graph svg {{ display: block; max-width: 100%; height: auto; }}
</style>
</head>
<body>
<header>
  <h1>{title} — Knowledge Graph</h1>
  <div class="meta">last update: {last_update} · state v{version} · auto-generated · zero-dependency (inline SVG)</div>
  <div class="legend">{legend_html}</div>
</header>
<div class="graph">
{svg}
</div>
</body>
</html>"""


def main():
    out = OUT_HTML
    svg_only = "--svg" in sys.argv
    for i, a in enumerate(sys.argv):
        if a == "--out" and i + 1 < len(sys.argv):
            out = Path(sys.argv[i + 1])

    state = yaml.safe_load(STATE_FILE.read_text())

    if svg_only:
        OUT_SVG.write_text(build_svg(state))
        print(f"✅ SVG 已生成: {OUT_SVG}")
        return

    out.write_text(build_html(state))
    print(f"✅ 图谱已生成: {out}")
    print(f"   双击打开即可查看（零依赖，无需联网）。")
    print(f"   重新生成: python scripts/graph-html.py")


if __name__ == "__main__":
    main()
