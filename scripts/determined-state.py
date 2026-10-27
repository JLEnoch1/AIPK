#!/usr/bin/env python3
"""
AIPK Determined State — 五视角「已确定/已否决/待定」报告.

黑箱 → 概念 → 架构 → 算法 → 建设

直接回答: 做了哪些尝试、确定了哪些路径、当前状态、接下来往哪里。

Usage:
    python scripts/determined-state.py                 # 完整五视角
    python scripts/determined-state.py --view arch      # 单视角 (blackbox/concepts/architecture/algorithms/construction)
    python scripts/determined-state.py --next           # 只看「接下来往哪里」
"""

import sys
import yaml
from pathlib import Path

STATE_FILE = Path(__file__).resolve().parent.parent / "project-state.yaml"
USE_COLOR = "--no-color" not in sys.argv and sys.stdout.isatty()
RST = "\033[0m" if USE_COLOR else ""

def c(code, t):
    return f"\033[{code}m{t}{RST}" if USE_COLOR else t

GRN = lambda t: c("32", t)   # 已确定
RED = lambda t: c("31", t)   # 已否决
YEL = lambda t: c("33", t)   # 待定
CYN = lambda t: c("36", t)   # 标题
MAG = lambda t: c("35", t)   # 下一步
GRY = lambda t: c("90", t)   # 辅助
BLD = lambda t: c("1", t)

def trunc(t, w=70):
    return t if len(t) <= w else t[:w-1] + "…"

VIEW_ORDER = ["blackbox", "concepts", "architecture", "algorithms", "construction"]

def render_view(key, det):
    title = det.get("title", key)
    determined = det.get("determined", [])
    refuted = det.get("refuted", [])
    open_items = det.get("open", [])

    lines = []
    lines.append(f"  {CYN(BLD('▍'+title))}")
    lines.append("")

    if determined:
        lines.append(f"  {GRN('✓ 已确定')}  ({len(determined)})")
        for item in determined:
            lines.append(f"    {GRN('✓')} {trunc(item)}")
        lines.append("")

    if refuted:
        lines.append(f"  {RED('✗ 已否决')}  ({len(refuted)})")
        for item in refuted:
            lines.append(f"    {RED('✗')} {trunc(item)}")
        lines.append("")

    if open_items:
        lines.append(f"  {YEL('○ 待定/待验证')}  ({len(open_items)})")
        for item in open_items:
            lines.append(f"    {YEL('○')} {trunc(item)}")
        lines.append("")

    return "\n".join(lines)


def render_next_actions(state):
    """从 open hypotheses 推导「接下来往哪里」."""
    hyps = state.get("hypotheses", [])
    opens = [h for h in hyps if h["status"] == "open"]
    impact_order = {"critical": 0, "high": 1, "medium": 2, "low": 3}
    opens.sort(key=lambda h: impact_order.get(h.get("impact", "medium"), 2))

    lines = []
    lines.append(f"  {MAG(BLD('▍接下来往哪里'))}")
    lines.append("")

    # critical chain
    critical = [h for h in opens if h.get("impact") == "critical"]
    if critical:
        lines.append(f"  {MAG('关键链 (critical):')}")
        for h in critical:
            label = state.get("labels", {}).get(h["id"], h["id"])
            deps = h.get("blocked_by", [])
            dep_str = f"  ← 先解 {'、'.join(deps)}" if deps else ""
            lines.append(f"    {MAG('①')} {label}{dep_str}")
            needed = h.get("experiment_needed", "")
            if needed:
                lines.append(f"      {GRY('实验:')} {trunc(needed, 60)}")
        lines.append("")

    high = [h for h in opens if h.get("impact") == "high"]
    if high:
        lines.append(f"  {YEL('高价值 (high):')}")
        for h in high:
            label = state.get("labels", {}).get(h["id"], h["id"])
            deps = h.get("blocked_by", [])
            dep_str = f"  ← 先解 {'、'.join(deps)}" if deps else ""
            lines.append(f"    {YEL('②')} {label}{dep_str}")
        lines.append("")

    # 关键结论: 解开 U4 → U3 → U8 → commit DEC-028
    lines.append(f"  {MAG(BLD('最短路径:'))}")
    lines.append(f"    {MAG('U4(JADX双源) → U3(callgraph验证) + U8(LLM签名) → commit DEC-028 → G2b闭环')}")
    lines.append("")

    return "\n".join(lines)


def render_summary(state):
    """顶部概览条."""
    goals = state.get("goals", [])
    hyps = state.get("hypotheses", [])
    determined = sum(1 for h in hyps if h["status"] == "verified")
    refuted = sum(1 for h in hyps if h["status"] == "refuted")
    open_ = sum(1 for h in hyps if h["status"] == "open")
    active_goals = [g for g in goals if g["status"] == "active"]
    achieved_goals = [g for g in goals if g["status"] in ("achieved",)]

    lines = []
    lines.append(f"  {GRN(str(determined))} 已确定 · {RED(str(refuted))} 已否决 · {YEL(str(open_))} 待定")
    lines.append(f"  目标: {CYN(str(len(active_goals)))} 进行中 · {GRN(str(len(achieved_goals)))} 已完成")
    return "\n".join(lines)


def main():
    state = yaml.safe_load(STATE_FILE.read_text())
    dets = state.get("determinations", {})
    labels = state.get("labels", {})

    view = None
    for i, a in enumerate(sys.argv):
        if a == "--view" and i + 1 < len(sys.argv):
            view = sys.argv[i + 1]
        elif a == "--next":
            view = "__next__"

    meta = state.get("meta", {})

    print()
    print(f"  {'━' * 62}")
    print(f"  AIPK 已确定状态 — {meta.get('last_update', '?')}")
    print(f"  {'━' * 62}")
    print()
    print(render_summary(state))
    print()

    if view == "__next__":
        print(render_next_actions(state))
    elif view and view in VIEW_ORDER:
        print(render_view(view, dets[view]))
    else:
        for key in VIEW_ORDER:
            if key in dets:
                print(render_view(key, dets[key]))
                print(f"  {GRY('─' * 62)}")
                print()
        print(render_next_actions(state))

    print()

if __name__ == "__main__":
    main()
