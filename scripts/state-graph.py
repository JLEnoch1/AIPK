#!/usr/bin/env python3
"""
AIPK State Graph — ASCII renderer for project-state.yaml.

Usage:
    python scripts/state-graph.py                 # full graph
    python scripts/state-graph.py --dead-ends     # dead ends only
    python scripts/state-graph.py --critical-path # critical path only
    python scripts/state-graph.py --no-color      # disable ANSI colors
"""

import sys
import yaml
from pathlib import Path

STATE_FILE = Path(__file__).resolve().parent.parent / "project-state.yaml"
USE_COLOR = "--no-color" not in sys.argv and sys.stdout.isatty()

# ── visual vocabulary ────────────────────────────────────────

ICONS = {
    "achieved": "✓", "verified": "✓", "committed": "✓",
    "active": "●", "open": "○", "proposed": "◎",
    "blocked": "✗", "abandoned": "✗", "refuted": "✗",
    "superseded": "→", "inconclusive": "?",
}

COLORS = {
    "achieved": "\033[32m", "verified": "\033[32m", "committed": "\033[32m",
    "active": "\033[36m", "open": "\033[33m", "proposed": "\033[35m",
    "blocked": "\033[31m", "abandoned": "\033[31m", "refuted": "\033[31m",
    "superseded": "\033[90m", "inconclusive": "\033[33m",
}
RST = "\033[0m" if USE_COLOR else ""

def ic(status):
    return ICONS.get(status, "?")

def co(status, text):
    if not USE_COLOR:
        return text
    return f"{COLORS.get(status, '')}{text}{RST}"

def trunc(text, w):
    return text if len(text) <= w else text[:w-1] + "…"

# ── build graph from state ──────────────────────────────────

def build_graph(state, mode="full"):
    goals = state.get("goals", [])
    hyps = {h["id"]: h for h in state.get("hypotheses", [])}

    # index: which hypotheses relate to which goals
    h_by_goal = {}  # goal_id → [(hypothesis, relation)]
    for h in state.get("hypotheses", []):
        for gid in h.get("enables", []):
            h_by_goal.setdefault(gid, []).append((h, "enables"))
        for gid in h.get("blocks", []):
            h_by_goal.setdefault(gid, []).append((h, "blocks"))

    # index: which decisions are blocked by which hypotheses
    d_by_h = {}
    for d in state.get("decisions", []):
        for bid in d.get("blocked_by", []):
            d_by_h.setdefault(bid, []).append(d)

    lines = []

    for g in goals:
        gs = g["status"]
        gid = g["id"]

        if mode == "critical-path" and gs in ("abandoned", "achieved"):
            continue

        # goal header
        pct = f"{g.get('progress', 0):.0%}"
        lines.append(f"  {co(gs, ic(gs))}  {co(gs, '['+gid+']')}  {trunc(g['name'], 42)}  {co(gs, pct)}")

        if gs == "abandoned" and "superseded_by" in g:
            lines.append(f"     └─ → {g['superseded_by']}")

        # sub-goals
        for sgid in g.get("sub_goals", []):
            sg = next((x for x in goals if x["id"] == sgid), None)
            if sg:
                sp = f"{sg.get('progress', 0):.0%}"
                lines.append(f"     {co(sg['status'], ic(sg['status']))}─ {co(sg['status'], '['+sgid+']')}  {trunc(sg['name'], 38)}  {co(sg['status'], sp)}")

        # collect hypotheses for this goal (including sub-goals)
        related = []
        seen_ids = set()
        for target_id in [gid] + g.get("sub_goals", []):
            for h, rel in h_by_goal.get(target_id, []):
                if h["id"] not in seen_ids:
                    seen_ids.add(h["id"])
                    related.append((h, rel))
            # also include hypotheses whose blocked_by items block sub-goals
            for h in state.get("hypotheses", []):
                if h["status"] == "open" and h["id"] not in seen_ids:
                    for bid in h.get("blocked_by", []):
                        blocker = hyps.get(bid)
                        if blocker:
                            for target_id2 in [gid] + g.get("sub_goals", []):
                                if target_id2 in [x for x, _ in h_by_goal.get(bid, [])]:
                                    seen_ids.add(h["id"])
                                    related.append((h, "blocked_by:"+bid))

        # also pull open hypotheses that directly block sub-goals via blockers field
        for sgid in g.get("sub_goals", []):
            sg = next((x for x in goals if x["id"] == sgid), None)
            if sg:
                for bid in sg.get("blockers", []):
                    bh = hyps.get(bid)
                    if bh and bh["id"] not in seen_ids:
                        seen_ids.add(bh["id"])
                        related.append((bh, "blocks"))

        if not related:
            lines.append("")
            continue

        # sort: refuted → verified → open
        refuted  = [(h,r) for h,r in related if h["status"] == "refuted"]
        verified = [(h,r) for h,r in related if h["status"] == "verified"]
        opens    = [(h,r) for h,r in related if h["status"] == "open"]

        lines.append("     │")

        # ── REFUTED (dead ends) ──
        for h, rel in refuted:
            hid = h["id"]
            lines.append(f"     {co('refuted','✗─')} {co('refuted','['+hid+'] REFUTED')}")
            lines.append(f"     │  {co('refuted', trunc(h['claim'], 44))}")
            ev = h.get("evidence", [""])[0] if h.get("evidence") else ""
            if ev:
                lines.append(f"     │  └─ {trunc(ev, 42)}")

        # ── VERIFIED ──
        for h, rel in verified:
            hid = h["id"]
            lines.append(f"     {co('verified','✓─')} {co('verified','['+hid+'] VERIFIED')}")
            lines.append(f"     │  {co('verified', trunc(h['claim'], 44))}")

        # ── OPEN (uncertainties) ──
        for h, rel in opens:
            hid = h["id"]
            impact = h.get("impact", "?")
            lines.append(f"     {co('open','○─')} {co('open','['+hid+'] OPEN ['+impact+']')}")
            lines.append(f"     │  {co('open', trunc(h['claim'], 44))}")
            for bid in h.get("blocked_by", []):
                lines.append(f"     │  └─ need: {bid}")
            # show if this blocks any decisions
            for d in d_by_h.get(hid, []):
                lines.append(f"     │  └─ blocks decision {co(d['status'], '['+d['id']+'] '+d['name'])}")

        # ── Related decisions ──
        rel_decs = set()
        for h, rel in related:
            for d in d_by_h.get(h["id"], []):
                if d["id"] not in rel_decs:
                    rel_decs.add(d["id"])
                    ds = d["status"]
                    lines.append(f"     {co(ds,'◇─')} {co(ds,'['+d['id']+']')}  {co(ds, ds)}  {trunc(d['name'], 32)}")

        lines.append("")

    return "\n".join(lines)


def render_dead_ends(state):
    refuted = [h for h in state.get("hypotheses", []) if h["status"] == "refuted"]
    blocked = {}
    for h in refuted:
        for gid in h.get("blocks", []):
            blocked.setdefault(gid, []).append(h)

    if not blocked:
        return "  (no dead ends)"

    lines = ["  ╔══ DEAD ENDS ════════════════════════════════════════════╗"]
    for gid in sorted(blocked):
        goal = next((g for g in state.get("goals", []) if g["id"] == gid), None)
        if not goal:
            continue
        hids = ", ".join(h["id"] for h in blocked[gid])
        lines.append(f"  ║  {co('abandoned','✗')}  {trunc(goal['name'], 36)}  ← {hids}")
        for h in blocked[gid]:
            ev = h.get("evidence", [""])[0] if h.get("evidence") else "no evidence"
            lines.append(f"  ║     {h['id']}: {trunc(ev, 46)}")
    lines.append(f"  ╚════════════════════════════════════════════════════════╝")
    return "\n".join(lines)


def render_critical_path(state):
    hyps = {h["id"]: h for h in state.get("hypotheses", [])}
    lines = ["  ╔══ CRITICAL PATH ════════════════════════════════════════╗"]

    active = sorted(
        [g for g in state.get("goals", []) if g["status"] == "active"],
        key=lambda g: g.get("progress", 0),
    )

    if not active:
        lines.append("  ║  (no active goals)")
    else:
        for g in active[:3]:
            pct = f"{g.get('progress', 0):.0%}"
            lines.append(f"  ║  {co(g['status'], ic(g['status']))}  [{g['id']}]  {trunc(g['name'], 34)}  {co(g['status'], pct)}")

            # open hypotheses blocking sub-goals
            for sgid in g.get("sub_goals", []):
                sg = next((x for x in state.get("goals", []) if x["id"] == sgid), None)
                if not sg or sg.get("progress", 1) >= 1.0:
                    continue
                for bid in sg.get("blockers", []):
                    h = hyps.get(bid)
                    if h and h["status"] == "open":
                        impact = h.get("impact", "?")
                        lines.append(f"  ║     {co('open','○')}  [{bid}] {trunc(h['claim'], 32)}  [{impact}]")
                        for dep in h.get("blocked_by", []):
                            lines.append(f"  ║        └─ need: {dep}")

    lines.append(f"  ╚════════════════════════════════════════════════════════╝")
    return "\n".join(lines)


def main():
    mode = "full"
    if "--dead-ends" in sys.argv:
        mode = "dead-ends"
    elif "--critical-path" in sys.argv:
        mode = "critical-path"

    state = yaml.safe_load(STATE_FILE.read_text())
    meta = state.get("meta", {})

    print()
    print(f"  {'━' * 58}")
    print(f"  AIPK 状态图 — {meta.get('last_update', '?')}  (v{meta.get('state_version', '?')})")
    print(f"  {'━' * 58}")
    print()

    if mode == "dead-ends":
        print(render_dead_ends(state))
    elif mode == "critical-path":
        print(render_critical_path(state))
    else:
        print(build_graph(state))
        print()
        print(render_dead_ends(state))
        print()
        print(render_critical_path(state))

    print()


if __name__ == "__main__":
    main()
