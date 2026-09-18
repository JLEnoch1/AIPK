#!/usr/bin/env python3
"""
AIPK Project Dashboard — three-dimensional progress visualization.
Reads project-state.yaml, renders Goal / Understanding / Uncertainty dimensions.

Usage:
    python scripts/dashboard.py                  # full dashboard
    python scripts/dashboard.py --compact        # compact (no evidence details)
    python scripts/dashboard.py --next-only      # just the top-3 next actions
"""

import sys
import yaml
from pathlib import Path
from datetime import date

STATE_FILE = Path(__file__).resolve().parent.parent / "project-state.yaml"

# ── helpers ──────────────────────────────────────────────────

def bar(fraction, width=20):
    """Render a Unicode progress bar."""
    filled = round(fraction * width)
    return "█" * filled + "░" * (width - filled)

def status_icon(status):
    return {
        "achieved": "✓", "verified": "✓", "committed": "✓",
        "active": "●", "open": "○", "proposed": "◎",
        "blocked": "✗", "abandoned": "✗", "refuted": "✗",
        "superseded": "→", "inconclusive": "?",
    }.get(status, "?")

def status_color(status):
    """ANSI color code (or empty string if no TTY)."""
    if not sys.stdout.isatty():
        return ""
    return {
        "achieved": "\033[32m", "verified": "\033[32m", "committed": "\033[32m",
        "active": "\033[36m", "open": "\033[33m", "proposed": "\033[35m",
        "blocked": "\033[31m", "abandoned": "\033[31m", "refuted": "\033[31m",
        "superseded": "\033[90m", "inconclusive": "\033[33m",
    }.get(status, "")

RESET = "\033[0m" if sys.stdout.isatty() else ""

def c(status, text):
    """Colorize text by status."""
    return f"{status_color(status)}{text}{RESET}"

# ── dimension calculators ────────────────────────────────────

def calc_goal_progress(goals):
    """Weighted average of active/achieved goals. Abandoned goals count as 0."""
    active = [g for g in goals if g["status"] in ("active", "achieved", "open")]
    if not active:
        return 0.0, goals
    total = sum(g.get("progress", 0) for g in active)
    return total / len(active), goals

def calc_understanding(state):
    """
    Understanding = verified_hypotheses / total_hypotheses.
    Counts verified + refuted as "understood". Open = not yet understood.
    """
    hypotheses = state.get("hypotheses", [])
    understood = [h for h in hypotheses if h["status"] in ("verified", "refuted")]
    total = len(hypotheses)
    if total == 0:
        return 0.0, len(understood), total
    return len(understood) / total, len(understood), total

def calc_uncertainty(state):
    """
    Uncertainty reduction = resolved / (resolved + open).
    Higher = more uncertainty eliminated.
    """
    hypotheses = state.get("hypotheses", [])
    open_h = [h for h in hypotheses if h["status"] == "open"]
    resolved = [h for h in hypotheses if h["status"] in ("verified", "refuted")]
    total = len(resolved) + len(open_h)
    if total == 0:
        return 1.0, len(open_h), len(resolved)
    return len(resolved) / total, len(open_h), len(resolved)

# ── next-action priority engine ──────────────────────────────

def rank_next_actions(state):
    """
    Priority = impact × path_viability × information_gain.
    Returns top-N sorted actions.
    """
    actions = []

    # 1. Open hypotheses → design experiments
    for h in state.get("hypotheses", []):
        if h["status"] != "open":
            continue
        impact = {"critical": 1.0, "high": 0.7, "medium": 0.4, "low": 0.2}.get(
            h.get("impact", "medium"), 0.4
        )
        # viability: fewer blockers = more viable
        blockers = h.get("blocked_by", [])
        viability = max(0.1, 1.0 - 0.3 * len(blockers))
        # info_gain: if this resolves, how many downstream items unblock?
        downstream = 0
        for h2 in state.get("hypotheses", []):
            if h.get("id") in h2.get("blocked_by", []):
                downstream += 1
        info_gain = 1.0 + 0.2 * downstream

        score = impact * viability * info_gain
        experiment = h.get("experiment_needed", h.get("note", "TBD"))
        actions.append({
            "action": f"Test: {h['claim']}",
            "detail": experiment,
            "score": score,
            "impact": h.get("impact", "medium"),
        })

    # 2. Active goals with low progress → push forward
    for g in state.get("goals", []):
        if g["status"] != "active":
            continue
        if g.get("progress", 1.0) >= 0.9:
            continue
        score = (1.0 - g.get("progress", 0.5)) * 0.8  # high urgency for stuck goals
        actions.append({
            "action": f"Push: {g['name']}",
            "detail": g.get("note", ""),
            "score": score,
            "impact": "high",
        })

    # 3. Proposed decisions → commit
    for d in state.get("decisions", []):
        if d["status"] != "proposed":
            continue
        score = 0.6
        actions.append({
            "action": f"Commit: {d['name']}",
            "detail": d.get("note", ""),
            "score": score,
            "impact": "medium",
        })

    actions.sort(key=lambda a: a["score"], reverse=True)
    return actions[:5]

# ── renderers ────────────────────────────────────────────────

def render_header(state):
    meta = state.get("meta", {})
    d = meta.get("last_update", date.today().isoformat())
    ver = meta.get("state_version", "?")
    print(f"{'═' * 58}")
    print(f"  AIPK 项目仪表盘 — {d}  (v{ver})")
    print(f"{'═' * 58}")

def render_goal_dimension(goals):
    progress, _ = calc_goal_progress(goals)
    print()
    print(f"  目标进度  {bar(progress)} {progress:.0%}")
    for g in goals:
        icon = status_icon(g["status"])
        p = g.get("progress", 0)
        if g["status"] in ("achieved", "abandoned", "superseded"):
            print(f"  {c(g['status'], icon)}  {g['name'][:44]:<44s} {icon}")
        else:
            print(f"  {c(g['status'], icon)}  {g['name'][:36]:<36s} {bar(p, 10)} {p:.0%}")

def render_understanding_dimension(state):
    ratio, understood, total = calc_understanding(state)
    print()
    print(f"  认知进度  {bar(ratio)} {ratio:.0%}  ({understood}/{total} hypotheses resolved)")
    # Show most recent verified/refuted
    recent = [h for h in state.get("hypotheses", [])
              if h["status"] in ("verified", "refuted")]
    for h in recent[:3]:
        short = h["claim"][:50]
        print(f"  {c(h['status'], status_icon(h['status']))}  {short}")

def render_uncertainty_dimension(state):
    ratio, open_count, resolved = calc_uncertainty(state)
    print()
    print(f"  不确定性  {bar(ratio)} {ratio:.0%} resolved  ({open_count} open, {resolved} resolved)")
    # Show open items ranked by impact
    open_h = sorted(
        [h for h in state.get("hypotheses", []) if h["status"] == "open"],
        key=lambda h: {"critical": 0, "high": 1, "medium": 2, "low": 3}.get(h.get("impact", "medium"), 2)
    )
    for h in open_h[:4]:
        impact_tag = f"[{h.get('impact', '?')}]"
        short = h["claim"][:44]
        print(f"  ○  {short:<44s} {impact_tag}")

def render_next_actions(state, compact=False):
    actions = rank_next_actions(state)
    print()
    print(f"  {'─' * 56}")
    print(f"  Top {min(len(actions), 3)} Next Actions")
    print(f"  {'─' * 56}")
    for i, a in enumerate(actions[:3], 1):
        score_bar = "●" * min(5, round(a["score"] * 5))
        print(f"  {i}. {a['action']}")
        if not compact and a.get("detail"):
            detail = a["detail"][:52]
            print(f"     → {detail}  {score_bar}")

def render_dead_ends(state):
    """Show refuted paths that block goals."""
    refuted = [h for h in state.get("hypotheses", []) if h["status"] == "refuted"]
    blocked_goals = set()
    for h in refuted:
        for gid in h.get("blocks", []):
            blocked_goals.add(gid)
    if not blocked_goals:
        return
    print()
    print(f"  死路 (dead ends):")
    for gid in sorted(blocked_goals):
        goal = next((g for g in state.get("goals", []) if g["id"] == gid), None)
        if goal:
            refs = [h["id"] for h in refuted if gid in h.get("blocks", [])]
            print(f"  ✗  {goal['name'][:40]:<40s} ← {', '.join(refs)}")

def render_deltas(state, n=1):
    """Show most recent delta."""
    deltas = state.get("deltas", [])
    if not deltas:
        return
    d = deltas[0]
    print()
    print(f"  最新变化 ({d['date']}):")
    for ev in d.get("events", []):
        print(f"  • {ev}")
    for con in d.get("conclusions", []):
        icon = status_icon(con.get("type", "open"))
        print(f"  {icon}  {con['claim'][:50]}")

# ── main ─────────────────────────────────────────────────────

def main():
    compact = "--compact" in sys.argv
    next_only = "--next-only" in sys.argv

    state = yaml.safe_load(STATE_FILE.read_text())

    if next_only:
        for i, a in enumerate(rank_next_actions(state)[:3], 1):
            print(f"{i}. {a['action']}")
            if a.get("detail"):
                print(f"   → {a['detail']}")
        return

    render_header(state)
    render_goal_dimension(state.get("goals", []))
    render_understanding_dimension(state)
    render_uncertainty_dimension(state)
    render_dead_ends(state)
    render_next_actions(state, compact=compact)
    render_deltas(state)

    print(f"\n{'═' * 58}")

if __name__ == "__main__":
    main()
