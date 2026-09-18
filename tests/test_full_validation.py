from __future__ import annotations

from pathlib import Path

from ampkit_static.full_validation import (
    TAINT_REQUIRED_ITEMS,
    build_detection_matrix,
    configured_detector_gaps,
    configured_taint_engine_gaps,
    load_taxonomy,
)


def _stages():
    manifest = {
        "coverage": "complete",
        "facts": {
            "exported_components": [],
            "allow_backup_risk": False,
            "debuggable": False,
            "uses_cleartext_traffic": False,
            "has_network_security_config": True,
            "nsc_allows_cleartext": False,
            "has_task_hijacking_risk": False,
            "has_normal_protection_permission": False,
            "uses_permissions": [],
        },
    }
    return manifest, {"coverage": "complete"}


def test_taxonomy_has_70_configured_items():
    items = load_taxonomy()
    assert len(items) == 70
    assert not configured_detector_gaps()
    assert len(TAINT_REQUIRED_ITEMS) == 14
    assert configured_taint_engine_gaps() == []


def test_taxonomy_falls_back_when_markdown_file_missing():
    # Regression: a stripped `09_coverage_taxonomy.md` used to raise
    # FileNotFoundError, which the pipeline swallowed → the 70-item matrix
    # silently collapsed into "0 命中 / 0 未发现 / 证据契约 未通过".
    items = load_taxonomy(Path("/nonexistent/09_coverage_taxonomy.md"))
    assert len(items) == 70
    assert len({item["item_id"] for item in items}) == 70


def test_taxonomy_fallback_matches_markdown_source():
    real = {item["item_id"]: item for item in load_taxonomy()}
    fallback = {
        item["item_id"]: item
        for item in load_taxonomy(Path("/nonexistent/09_coverage_taxonomy.md"))
    }
    assert real == fallback


def test_complete_negative_scan_resolves_all_70_items():
    manifest, semgrep = _stages()
    matrix = build_detection_matrix(
        artifact_sha="a" * 64,
        manifest_stage=manifest,
        semgrep_stage=semgrep,
        facts=[],
    )
    assert matrix["item_count"] == 70
    assert matrix["resolved_count"] == 70
    assert matrix["pass"] is True
    assert matrix["catalog_pass"] is True
    assert matrix["coverage_contract_pass"] is False
    assert matrix["taint_evidence"]["required_item_count"] == 14
    assert all(item["status"] in {"hit", "not_seen"} for item in matrix["items"])
    # Absence checks are risks when their protection marker is missing.
    assert next(item for item in matrix["items"] if item["item_id"] == "I03")["status"] == "hit"


def test_semgrep_and_manifest_hits_keep_required_evidence_fields():
    manifest, semgrep = _stages()
    manifest["facts"]["debuggable"] = True
    facts = [{
        "rule_id": "ampkit.android.crypto-ecb.ecb-mode",
        "anchor": {"path": "a/A.java", "line": 12},
    }]
    matrix = build_detection_matrix(
        artifact_sha="b" * 64,
        manifest_stage=manifest,
        semgrep_stage=semgrep,
        facts=facts,
    )
    by_id = {item["item_id"]: item for item in matrix["items"]}
    assert by_id["A06"]["status"] == "hit"
    assert by_id["E05"]["status"] == "hit"
    for item in matrix["items"]:
        assert item["scenario_id"]
        assert item["evidence_type"]
        assert item["confidence"]
        assert "location" in item


def test_incomplete_semgrep_does_not_claim_negative_results():
    manifest, _ = _stages()
    matrix = build_detection_matrix(
        artifact_sha="c" * 64,
        manifest_stage=manifest,
        semgrep_stage={"coverage": "degraded"},
        facts=[],
    )
    by_id = {item["item_id"]: item for item in matrix["items"]}
    assert by_id["E05"]["status"] == "inconclusive"
    assert matrix["pass"] is False


def test_taint_candidate_is_not_path_evidence_when_engine_did_not_run():
    manifest, semgrep = _stages()
    facts = [
        {
            "scenario_id": "android.injection-command",
            "kind": "source",
            "rule_id": "ampkit.android.injection-command.source",
            "anchor": {"path": "a/A.java", "line": 3},
        },
        {
            "scenario_id": "android.injection-command",
            "kind": "sink",
            "rule_id": "ampkit.android.injection-command.sink",
            "anchor": {"path": "a/A.java", "line": 8},
        },
    ]

    matrix = build_detection_matrix(
        artifact_sha="d" * 64,
        manifest_stage=manifest,
        semgrep_stage=semgrep,
        facts=facts,
        findings=[],
        stage_coverage={},
    )

    item = next(
        item for item in matrix["items"] if item["item_id"] == "H01"
    )
    assert item["status"] == "hit"
    assert item["analysis_requirement"] == "taint_required"
    assert item["evidence_type"] == "static_taint_path"
    assert item["evidence_status"] == "not_analyzed"
    assert matrix["taint_evidence"]["pass"] is False
    assert matrix["coverage_contract_pass"] is False


def test_taint_candidate_records_confirmed_machine_path():
    manifest, semgrep = _stages()
    facts = [{
        "scenario_id": "android.deeplink-webview",
        "kind": "sink",
        "rule_id": "ampkit.android.deeplink-webview.sink",
        "anchor": {"path": "a/MainActivity.java", "line": 12},
    }]
    findings = [{
        "scenario_id": "android.deeplink-webview",
        "evidence_type": "static_taint_path",
        "location": {},
        "source": {},
        "sink": {},
    }]

    matrix = build_detection_matrix(
        artifact_sha="e" * 64,
        manifest_stage=manifest,
        semgrep_stage=semgrep,
        facts=facts,
        findings=findings,
        stage_coverage={"android.deeplink-webview/flowdroid": "complete"},
    )

    item = next(
        item for item in matrix["items"] if item["item_id"] == "B01"
    )
    assert item["evidence_status"] == "path_confirmed"
