"""Baseline compliance track (DEC-034) — 37-item Android client security baseline.

This is a **separate product track** from the vulnerability scanner:

    ampkit scan <apk>       → vulnerability report    (scenario-pack.json, 25 security scenarios)
    ampkit baseline <apk>   → 37-item compliance matrix (baseline-pack.json, 37 records = 37 items, A12)

Independence contract (DEC-034):
  * `pipeline.py:1509-1515`'s `is_security` filter is **not** reversed. The three
    dormant scenarios (`android.sdk-risk`, `android.privacy-risk`,
    `android.runtime-protection`) stay out of the vulnerability report.
  * This package never goes through scenario-pack.
  * `flowdroid_adapter`, `flutter/pub_fetcher`, `flutter/surface_extract` and
    `flutter/flutter_detect` are **read-only** dependencies — do not modify them
    from here (IT-11 asserts this by git-diff over the baseline commit range).
  * `ampkit scan` output must stay byte-identical before and after this track
    lands (requirements doc §16 #9 / E2E-09).

Two judgment semantics differ from the vulnerability track and are easy to get
wrong:

  1. **Polarity is record-level (A14) and orthogonal to judgment basis.** 9
     records are `hit_is_safe` (finding the protection = safe): 3.1.1, 3.1.2,
     3.1.3, 3.1.4, 3.1.5, 3.1.6, 3.1.8, 3.1.9, 3.2.2. Rule of thumb: §3.1
     (except 3.1.7) is a *protection requirement*; §3.2.1/§3.2.3 and §3.3–3.7
     are *defect prohibitions* (3.2.3 = `hit_is_risk`, A13). Counter-example
     that breaks any basis→polarity inference: 3.1.3/3.1.5 have `artifact`
     basis but `hit_is_safe` polarity.

  2. **Asymmetric surface rule (§6.7/D16).** A negative conclusion ("safe" /
     "protection missing") requires every applicable surface to succeed; a
     positive hit needs only one. Surfaces are tri-state
     (`success | failed | not_applicable`) — `not_applicable` (e.g.
     `dart_surface` on a non-Flutter APK) does not count against completeness
     (§6.8; conflating it with `failed` would break C5). See
     `surfaces.SurfaceResult`.

Layout (design doc: `docs/design-baseline-compliance.md`):
    context.py    SampleContext — resolved once: tools/flutter/scan-cache/workdir
    pack.py       BaselinePack — 37 records, load-time schema validation
    surfaces/     evidence extraction (tri-state SurfaceResult, never verdicts)
    detectors.py  observation — pack criteria × surface facts → Hit
    matrix.py     adjudication — five tiers, polarity, witnesses, invariants
    report.py     presentation — two chapters × four formats
    runner.py     orchestration — run_baseline()

Naming: `compliance` is already taken in this codebase (`scenario_pack.py:115
is_compliance`, `domain: "compliance"`, the `fact` verdict comment in
`union_aggregator.py:32`). This track is always spelled **baseline**.
"""
from __future__ import annotations

from ampkit_static.baseline.context import BaselineError
from ampkit_static.baseline.runner import run_baseline

__all__ = [
    "run_baseline",
    "BaselineError",
    "context",
    "detectors",
    "find_tools",
    "matrix",
    "pack",
    "report",
    "runner",
    "surfaces",
]
