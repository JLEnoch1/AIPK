#!/usr/bin/env python3
"""
AIPK Route Map — shows verified vs refuted implementation routes.
Each route = hypothesis → experiment → verdict.

Usage:
    python scripts/route-map.py                 # full route map
    python scripts/route-map.py --verified      # only confirmed routes
    python scripts/route-map.py --refuted       # only dead ends
"""

import sys
import yaml
from pathlib import Path

STATE_FILE = Path(__file__).resolve().parent.parent / "project-state.yaml"
USE_COLOR = "--no-color" not in sys.argv and sys.stdout.isatty()

RST = "\033[0m" if USE_COLOR else ""

def g(code, text):
    if not USE_COLOR: return text
    return f"\033[{code}m{text}{RST}"

GRN  = lambda t: g("32", t)   # verified / go
RED  = lambda t: g("31", t)   # refuted / no-go
YEL  = lambda t: g("33", t)   # open / pending
CYN  = lambda t: g("36", t)   # active goal
GRN2 = lambda t: g("92", t)   # bright green - achieved
GRY  = lambda t: g("90", t)   # gray - superseded
MAG  = lambda t: g("35", t)   # magenta - proposed decision
BLD  = lambda t: g("1", t)    # bold

def trunc(t, w):
    return t if len(t) <= w else t[:w-1] + "…"

# ── data extraction ─────────────────────────────────────────

def extract_routes(state):
    """
    Build route objects from state.
    A route = a hypothesis that was tested by an experiment, producing a verdict.
    Routes are grouped by the goal they serve.
    """
    hyps = {h["id"]: h for h in state.get("hypotheses", [])}
    exps = {e["id"]: e for e in state.get("experiments", [])}
    goals = state.get("goals", [])

    routes = []

    for h in state.get("hypotheses", []):
        if h["status"] not in ("verified", "refuted", "open"):
            continue

        # find experiments that tested this hypothesis
        tested_by = []
        for e in state.get("experiments", []):
            hids = e.get("hypothesis_tested", [])
            if isinstance(hids, str):
                hids = [hids]
            if h["id"] in hids:
                tested_by.append(e)

        # find goals this hypothesis enables or blocks
        goal_refs = []
        for gid in h.get("enables", []) + h.get("blocks", []):
            goal = next((g for g in goals if g["id"] == gid), None)
            if goal:
                rel = "enables" if gid in h.get("enables", []) else "blocks"
                goal_refs.append((goal, rel))

        # find decisions blocked by this hypothesis
        dec_refs = []
        for d in state.get("decisions", []):
            if h["id"] in d.get("blocked_by", []):
                dec_refs.append(d)

        route = {
            "hypothesis": h,
            "experiments": tested_by,
            "goal_refs": goal_refs,
            "dec_refs": dec_refs,
        }
        routes.append(route)

    return routes


# ── renderers ────────────────────────────────────────────────

def render_route(route, mode="full"):
    h = route["hypothesis"]
    status = h["status"]
    lines = []

    # ── Status header ──
    if status == "verified":
        tag = GRN("✓ VERIFIED")
        arrow = GRN("──✓──▶")
    elif status == "refuted":
        tag = RED("✗ REFUTED")
        arrow = RED("──✗──▶")
    else:  # open
        tag = YEL("○ OPEN")
        arrow = YEL("──?──▶")

    # ── Hypothesis line ──
    lines.append(f"  {BLD(h['id'])}  {trunc(h['claim'], 48)}")
    lines.append(f"  │")

    # ── Experiment chain ──
    if route["experiments"]:
        for i, exp in enumerate(route["experiments"]):
            is_last_exp = (i == len(route["experiments"]) - 1)
            prefix = "  └─" if is_last_exp else "  ├─"
            date = exp.get("date", "?")
            what = trunc(exp.get("what", "?"), 42)
            result = trunc(exp.get("result", "?"), 40)
            lines.append(f"  {prefix} {GRY(date)}  {what}")
            lines.append(f"  {'  │' if not is_last_exp else '   '}    result: {result}")
    else:
        if status == "open":
            needed = h.get("experiment_needed", "TBD")
            lines.append(f"  └─ {YEL('experiment needed:')}  {trunc(needed, 42)}")
        else:
            lines.append(f"  └─ {GRY('(no experiment recorded)')}")

    # ── Evidence (for verified/refuted) ──
    evidence = h.get("evidence", [])
    if evidence:
        lines.append(f"  │")
        for i, ev in enumerate(evidence[:2]):
            is_last = (i == min(len(evidence), 2) - 1)
            prefix = "  └─" if is_last else "  ├─"
            lines.append(f"  {prefix} {trunc(ev, 46)}")

    # ── Verdict arrow ──
    lines.append(f"  │")
    lines.append(f"  {arrow}  {tag}")

    # ── Impact on goals/decisions ──
    if route["goal_refs"]:
        for goal, rel in route["goal_refs"]:
            if rel == "enables":
                lines.append(f"       {GRN('enables')} → {CYN(goal['id']+':')} {trunc(goal['name'], 34)}")
            else:
                lines.append(f"       {RED('blocks')}  → {RED(goal['id']+':')} {trunc(goal['name'], 34)}")

    if route["dec_refs"]:
        for d in route["dec_refs"]:
            ds = d["status"]
            tag_d = MAG("proposed") if ds == "proposed" else GRN("committed")
            lines.append(f"       {YEL('blocks')} → {d['id']} ({tag_d})  {trunc(d['name'], 28)}")

    return "\n".join(lines)


def render_full_map(state, routes, filter_mode="all"):
    """Render the complete route map with verified and refuted sections."""

    verified = [r for r in routes if r["hypothesis"]["status"] == "verified"]
    refuted  = [r for r in routes if r["hypothesis"]["status"] == "refuted"]
    opens    = [r for r in routes if r["hypothesis"]["status"] == "open"]

    lines = []

    # ── HEADER ──
    total = len(verified) + len(refuted) + len(opens)
    lines.append(f"  {'━' * 58}")
    lines.append(f"  AIPK 路线图 — confirmed vs refuted routes")
    lines.append(f"  {GRN(str(len(verified)))} confirmed  {RED(str(len(refuted)))} refuted  {YEL(str(len(opens)))} open  / {total} total")
    lines.append(f"  {'━' * 58}")

    # ── VERIFIED ROUTES ──
    if filter_mode in ("all", "verified") and verified:
        lines.append("")
        lines.append(f"  {GRN(BLD('══ CONFIRMED ROUTES ══'))}")
        lines.append(f"  {GRN('These paths are verified — safe to build on.')}")
        lines.append("")
        for i, r in enumerate(verified):
            if i > 0:
                lines.append(f"  {'─' * 58}")
            lines.append(render_route(r))
        lines.append("")

    # ── REFUTED ROUTES ──
    if filter_mode in ("all", "refuted") and refuted:
        lines.append(f"  {RED(BLD('══ REFUTED ROUTES ══'))}")
        lines.append(f"  {RED('These paths are dead — do not pursue.')}")
        lines.append("")
        for i, r in enumerate(refuted):
            if i > 0:
                lines.append(f"  {'─' * 58}")
            lines.append(render_route(r))
        lines.append("")

    # ── OPEN ROUTES ──
    if filter_mode == "all" and opens:
        # Sort open by impact
        impact_order = {"critical": 0, "high": 1, "medium": 2, "low": 3}
        opens.sort(key=lambda r: impact_order.get(r["hypothesis"].get("impact", "medium"), 2))

        lines.append(f"  {YEL(BLD('══ OPEN ROUTES (uncertainties) ══'))}")
        lines.append(f"  {YEL('These need experiments — ranked by impact.')}")
        lines.append("")
        for i, r in enumerate(opens):
            if i > 0:
                lines.append(f"  {'─' * 58}")
            lines.append(render_route(r))
        lines.append("")

    # ── IMPLEMENTATION ROADMAP ──
    if filter_mode == "all":
        lines.append(f"  {BLD('══ IMPLEMENTATION ROADMAP ══')}")
        lines.append("")
        lines.append(f"  Based on confirmed routes and open uncertainties:")
        lines.append("")

        # Phase 1: confirmed foundation (verified routes that enable goals)
        lines.append(f"  {GRN(BLD('Phase 1 — CONFIRMED FOUNDATION'))}  (ready to build)")
        for r in verified:
            h = r["hypothesis"]
            for goal, rel in r["goal_refs"]:
                if rel == "enables":
                    lines.append(f"  {GRN('✓')}  {h['id']}: {trunc(h['claim'], 42)}")
                    lines.append(f"     → enables {goal['id']}: {trunc(goal['name'], 36)}")
        lines.append("")

        # Phase 2: critical experiments (open with critical/high impact)
        critical_open = [r for r in opens
                         if r["hypothesis"].get("impact") in ("critical", "high")]
        if critical_open:
            lines.append(f"  {YEL(BLD('Phase 2 — CRITICAL EXPERIMENTS'))}  (must resolve)")
            for r in critical_open:
                h = r["hypothesis"]
                impact = h.get("impact", "?")
                blocked_by = h.get("blocked_by", [])
                dep_str = f" (need: {', '.join(blocked_by)})" if blocked_by else ""
                lines.append(f"  {YEL('○')}  {h['id']} [{impact}]{dep_str}")
                lines.append(f"     → {trunc(h['claim'], 46)}")
                needed = h.get("experiment_needed", "")
                if needed:
                    lines.append(f"     → experiment: {trunc(needed, 42)}")
            lines.append("")

        # Phase 3: dead ends (for reference)
        lines.append(f"  {RED(BLD('Phase ✗ — DEAD ENDS'))}  (do not revisit)")
        for r in refuted:
            h = r["hypothesis"]
            ev = h.get("evidence", ["no evidence"])[0] if h.get("evidence") else "no evidence"
            lines.append(f"  {RED('✗')}  {h['id']}: {trunc(h['claim'], 40)}")
            lines.append(f"     → {trunc(ev, 46)}")
        lines.append("")

    return "\n".join(lines)


# ── main ─────────────────────────────────────────────────────

def main():
    state = yaml.safe_load(STATE_FILE.read_text())
    routes = extract_routes(state)

    filter_mode = "all"
    if "--verified" in sys.argv:
        filter_mode = "verified"
    elif "--refuted" in sys.argv:
        filter_mode = "refuted"

    print()
    print(render_full_map(state, routes, filter_mode))
    print()

if __name__ == "__main__":
    main()
