from __future__ import annotations

from ampkit_static.scenario_pack import ScenarioPack, REQUIREMENT_VALUES
from ampkit_static.pipeline import judge_heuristic
from ampkit_static.evidence_chain import (
    build_evidence_chain,
    compute_evidence_dimensions,
    grade_verdict,
    NON_TAINT_EVIDENCE_LEVELS,
)


def _fact(scenario_id: str, kind: str, rule_id: str, path: str = "src/X.java", purpose: str = "") -> dict:
    return {
        "schema_version": "fact/v1",
        "fact_id": f"fact_{scenario_id}_{kind}",
        "kind": kind,
        "purpose": purpose,
        "rule_id": rule_id,
        "scenario_id": scenario_id,
        "anchor": {
            "engine": "semgrep",
            "rule_id": rule_id,
            "path": path,
            "line": 10,
            "column": 3,
        },
    }


# ─── Scenario pack classification ───


def test_requirement_enum_has_five_values():
    assert set(REQUIREMENT_VALUES) == {
        "taint_required",
        "structural",
        "manifest",
        "absence",
        "pattern_or_configuration",
    }


def test_structural_scenarios_are_not_taint_required():
    pack = ScenarioPack.load()
    structural = {
        "android.pending-intent",
        "android.sticky-broadcast",
        "android.provider-call-abuse",
        "android.provider-grant-uri",
    }
    for sid in structural:
        sc = pack.scenario(sid)
        assert sc.analysis_requirement == "structural", sid
        assert sc.is_structural, sid
        assert not sc.requires_taint_analysis, sid


def test_manifest_scenarios_classified_manifest():
    pack = ScenarioPack.load()
    for sid in ("android.permission-risk", "android.manifest-attack"):
        sc = pack.scenario(sid)
        assert sc.analysis_requirement == "manifest", sid
        assert sc.is_manifest, sid


def test_pattern_scenarios_classified_pattern_or_config():
    pack = ScenarioPack.load()
    pattern = {
        "android.code-security",
        "android.config-risk",
        "android.webview-risk",
        "android.crypto-risk",
        "android.network-risk",
        "android.storage-risk",
        "android.runtime-protection",
        "android.sdk-risk",
        "android.privacy-risk",
    }
    for sid in pattern:
        sc = pack.scenario(sid)
        assert sc.analysis_requirement == "pattern_or_configuration", sid
        assert sc.is_pattern_or_config, sid


def test_taint_scenarios_still_require_taint():
    pack = ScenarioPack.load()
    taint = {
        "android.deeplink-webview",
        "android.intent-redirect",
        "android.implicit-intent",
        "android.intent-parse-uri",
        "android.provider-risk",
        "android.provider-sql",
        "android.provider-path-traversal",
        "android.injection-command",
        "android.injection-reflection",
        "android.injection-deserialization",
        "android.injection-xxe",
        "android.injection-zipslip",
        "android.injection-sql",
    }
    for sid in taint:
        sc = pack.scenario(sid)
        assert sc.requires_taint_analysis, sid


# ─── judge_heuristic evidence_level mapping ───


def test_judge_pattern_scenario_emits_static_pattern():
    pack = ScenarioPack.load()
    sc = pack.scenario("android.crypto-risk")
    facts = [
        _fact(
            "android.crypto-risk",
            "ecb-mode",
            "rules.semgrep.ampkit.android.crypto-risk.ecb-mode",
        )
    ]
    findings = judge_heuristic("sha", "pkg", {"facts": {}}, facts, sc)
    assert findings, "expected at least one pattern finding"
    assert all(f["evidence_level"] == "static_pattern" for f in findings)


def test_judge_manifest_scenario_emits_static_manifest():
    pack = ScenarioPack.load()
    sc = pack.scenario("android.permission-risk")
    facts = [
        _fact(
            "android.permission-risk",
            "unprotected-export",
            "rules.semgrep.ampkit.android.permission-risk.unprotected-export",
        )
    ]
    findings = judge_heuristic("sha", "pkg", {"facts": {}}, facts, sc)
    assert findings
    assert all(f["evidence_level"] == "static_manifest" for f in findings)


def test_judge_structural_scenario_emits_static_structural():
    pack = ScenarioPack.load()
    sc = pack.scenario("android.pending-intent")
    facts = [
        _fact(
            "android.pending-intent",
            "sink",
            "rules.semgrep.ampkit.android.pending-intent.sink",
        )
    ]
    findings = judge_heuristic("sha", "pkg", {"facts": {}}, facts, sc)
    assert findings
    assert all(f["evidence_level"] == "static_structural" for f in findings)


# ─── judge_heuristic purpose-split grading ───


def test_judge_md5_checksum_downgrades_to_info():
    pack = ScenarioPack.load()
    sc = pack.scenario("android.crypto-risk")
    facts = [
        _fact(
            "android.crypto-risk",
            "weak-algorithm",
            "rules.semgrep.ampkit.android.crypto-weak-algo.md5-checksum",
            purpose="md5-checksum",
        )
    ]
    findings = judge_heuristic("sha", "pkg", {"facts": {}}, facts, sc)
    assert findings
    assert findings[0]["verdict"] == "info"
    assert findings[0]["kind"] == "weak-algorithm.md5-checksum"


def test_judge_md5_password_stays_actionable():
    pack = ScenarioPack.load()
    sc = pack.scenario("android.crypto-risk")
    facts = [
        _fact(
            "android.crypto-risk",
            "weak-algorithm",
            "rules.semgrep.ampkit.android.crypto-weak-algo.md5-password",
            purpose="md5-password",
        )
    ]
    findings = judge_heuristic("sha", "pkg", {"facts": {}}, facts, sc)
    assert findings
    assert findings[0]["verdict"] == "actionable_static"
    assert findings[0]["kind"] == "weak-algorithm.md5-password"


def test_judge_purpose_split_produces_distinct_findings():
    """checksum and password must yield two separate findings (not deduped)."""
    pack = ScenarioPack.load()
    sc = pack.scenario("android.crypto-risk")
    facts = [
        _fact(
            "android.crypto-risk",
            "weak-algorithm",
            "rules.semgrep.ampkit.android.crypto-weak-algo.md5-checksum",
            path="src/A.java",
            purpose="md5-checksum",
        ),
        _fact(
            "android.crypto-risk",
            "weak-algorithm",
            "rules.semgrep.ampkit.android.crypto-weak-algo.md5-password",
            path="src/B.java",
            purpose="md5-password",
        ),
    ]
    findings = judge_heuristic("sha", "pkg", {"facts": {}}, facts, sc)
    kinds = sorted(f["kind"] for f in findings)
    assert kinds == ["weak-algorithm.md5-checksum", "weak-algorithm.md5-password"]
    assert len({f["finding_id"] for f in findings}) == 2


def test_judge_random_non_security_downgrades_to_info():
    pack = ScenarioPack.load()
    sc = pack.scenario("android.crypto-risk")
    facts = [
        _fact(
            "android.crypto-risk",
            "insecure-random",
            "rules.semgrep.ampkit.android.crypto-insecure-random.random-non-security",
            purpose="random-non-security",
        )
    ]
    findings = judge_heuristic("sha", "pkg", {"facts": {}}, facts, sc)
    assert findings
    assert findings[0]["verdict"] == "info"
    assert findings[0]["kind"] == "insecure-random.random-non-security"


def test_judge_no_purpose_falls_back_to_parent_verdict():
    """A fact without purpose still grades by the parent kind (back-compat)."""
    pack = ScenarioPack.load()
    sc = pack.scenario("android.crypto-risk")
    facts = [
        _fact(
            "android.crypto-risk",
            "weak-algorithm",
            "rules.semgrep.ampkit.android.crypto-weak-algo.weak-algorithm",
        )
    ]
    findings = judge_heuristic("sha", "pkg", {"facts": {}}, facts, sc)
    assert findings
    assert findings[0]["verdict"] == "actionable_static"
    assert findings[0]["kind"] == "weak-algorithm"


# ─── evidence_chain non-taint steps + dimensions ───


def _pattern_finding() -> dict:
    return {
        "evidence_level": "static_pattern",
        "verdict": "actionable_static",
        "engines": ["semgrep"],
        "source": {
            "engine_anchor": None,
            "display": {
                "rule_id": "rules.semgrep.ampkit.android.crypto-risk.ecb-mode",
                "path": "src/X.java",
                "line": 10,
            },
        },
        "sink": {
            "method_signature": "",
            "engine_anchor": None,
            "display": {
                "rule_id": "rules.semgrep.ampkit.android.crypto-risk.ecb-mode",
                "path": "src/X.java",
                "line": 10,
            },
        },
        "guard": {"status": "heuristic", "policy": "android.crypto-risk"},
        "cross_validation": {},
    }


def test_build_evidence_chain_pattern_uses_config_and_review_steps():
    chained = build_evidence_chain(_pattern_finding())
    steps = [s["step"] for s in chained["evidence_chain"]]
    assert steps == [
        "discovery",
        "config_precondition",
        "code_review",
        "guard",
        "cross_validation",
    ]
    assert "taint_propagation" not in steps
    assert "source" not in steps


def test_build_evidence_chain_taint_steps_unchanged():
    finding = {
        "evidence_level": "static_taint_path",
        "verdict": "needs_review",
        "engines": ["flowdroid"],
        "source": {},
        "sink": {},
        "guard": {"status": "not_seen"},
        "cross_validation": {},
        "taint_path": [1, 2, 3],
    }
    chained = build_evidence_chain(finding)
    steps = [s["step"] for s in chained["evidence_chain"]]
    assert steps == [
        "discovery",
        "source",
        "taint_propagation",
        "sink",
        "guard",
        "cross_validation",
    ]


def test_compute_dimensions_pattern_uses_config_and_review_keys():
    dims = compute_evidence_dimensions(_pattern_finding())
    assert set(dims["dimensions"].keys()) == {
        "config_precondition",
        "code_review",
        "guard",
        "completeness",
    }
    assert dims["max_score"] == 8


def test_compute_dimensions_taint_uses_dataflow_keys():
    finding = {
        "evidence_level": "static_taint_path",
        "verdict": "needs_review",
        "engines": ["flowdroid"],
        "source": {},
        "sink": {},
        "guard": {"status": "not_seen"},
        "cross_validation": {},
        "taint_path": [1, 2, 3],
    }
    dims = compute_evidence_dimensions(finding)
    assert set(dims["dimensions"].keys()) == {
        "exposure",
        "dataflow",
        "guard",
        "completeness",
    }


def test_config_precondition_scores_manifest_anchor():
    finding = _pattern_finding()
    finding["evidence_level"] = "static_manifest"
    finding["source"]["engine_anchor"] = "manifest:task_hijacking_risk"
    dims = compute_evidence_dimensions(finding)
    assert dims["dimensions"]["config_precondition"]["score"] == 2


def test_code_review_scores_semgrep_hit():
    dims = compute_evidence_dimensions(_pattern_finding())
    assert dims["dimensions"]["code_review"]["score"] == 1


# ─── verdict grading preserves domain verdicts ───


def test_pattern_actionable_static_preserved():
    graded = grade_verdict(_pattern_finding())
    assert graded["verdict"] == "actionable_static"


def test_manifest_actionable_static_preserved():
    finding = _pattern_finding()
    finding["evidence_level"] = "static_manifest"
    finding["source"]["engine_anchor"] = "manifest:task_hijacking_risk"
    graded = grade_verdict(finding)
    assert graded["verdict"] == "actionable_static"


def test_manifest_unknown_verdict_downgrades_to_heuristic_only():
    finding = _pattern_finding()
    finding["evidence_level"] = "static_manifest"
    finding["verdict"] = "needs_review"
    graded = grade_verdict(finding)
    assert graded["verdict"] == "heuristic_only"


def test_non_taint_levels_enum():
    assert NON_TAINT_EVIDENCE_LEVELS == {
        "static_pattern",
        "static_structural",
        "static_manifest",
        "static_absence",
    }
