from __future__ import annotations

from pathlib import Path

from ampkit_static.cross_validation import CrossValidationConfig, run_cross_validation
from ampkit_static.flowdroid_adapter import (
    path_matches_source_sink_model,
    source_sink_definition_inventory,
    write_source_sink_files,
)
from ampkit_static.full_validation import (
    ITEM_SCENARIOS,
    TAINT_REQUIRED_ITEMS,
    build_detection_matrix,
    configured_taint_engine_gaps,
)
from ampkit_static.pipeline import canonicalize_taint_paths, evaluate_guard, select_deep
from ampkit_static.scenario_pack import ScenarioPack
from ampkit_static.signature_discovery import (
    discover_scenario_source_signatures,
    soot_signature_for_anchor,
)
from ampkit_static.source_mapper import map_path_nodes_to_jadx
from ampkit_static.union_aggregator import union_merge


def test_all_taint_required_items_have_executable_source_sink_models() -> None:
    pack = ScenarioPack.load()
    assert configured_taint_engine_gaps() == []
    for item_id in TAINT_REQUIRED_ITEMS:
        scenario = pack.scenario(ITEM_SCENARIOS[item_id])
        assert scenario.requires_taint_analysis
        assert scenario.flowdroid_source_signatures
        assert scenario.flowdroid_sink_signatures


def test_taint_selector_does_not_use_semgrep_as_an_allow_list() -> None:
    scenario = ScenarioPack.load().scenario("android.injection-command")
    selector = select_deep(
        {"coverage": "complete", "facts": {}},
        {"coverage": "complete"},
        {"coverage": "complete"},
        [],
        False,
        scenario,
    )
    assert selector["selected"] is True
    assert selector["reason"] == "taint_model_full_scan"
    assert selector["semgrep_candidate_present"] is False


def test_shared_sink_is_routed_by_both_source_and_sink() -> None:
    path = {
        "position": "<app.Jump: void run()>",
        "source": [
            "i = staticinvoke <android.content.Intent: android.content.Intent parseUri(java.lang.String,int)>(s)",
            "<app.Jump: void run()>",
            "i",
        ],
        "sink": [
            "virtualinvoke c.<android.content.Context: void startActivity(android.content.Intent)>(i)",
            "<app.Jump: void run()>",
            "i",
        ],
        "source_statement": "i = staticinvoke <android.content.Intent: android.content.Intent parseUri(java.lang.String,int)>(s)",
        "sink_statement": "virtualinvoke c.<android.content.Context: void startActivity(android.content.Intent)>(i)",
        "path_nodes": [],
    }
    sink = ["<android.content.Context: void startActivity(android.content.Intent)>"]
    assert path_matches_source_sink_model(
        path,
        ["<android.content.Intent: android.content.Intent parseUri(java.lang.String,int)>"],
        sink,
    )
    assert not path_matches_source_sink_model(
        path,
        ["<android.app.Activity: android.content.Intent getIntent()>"],
        sink,
    )


def test_nested_source_paths_collapse_to_most_complete_witness() -> None:
    scenario = ScenarioPack.load().scenario("android.deeplink-webview")
    containing = "<app.Main: void run()>"
    sink_statement = "virtualinvoke w.<android.webkit.WebView: void loadUrl(java.lang.String)>(u)"
    query_statement = "u = virtualinvoke uri.<android.net.Uri: java.lang.String getQueryParameter(java.lang.String)>(\"url\")"
    data_statement = "uri = virtualinvoke i.<android.content.Intent: android.net.Uri getData()>()"
    parse_statement = "v = staticinvoke <android.net.Uri: android.net.Uri parse(java.lang.String)>(u)"
    paths = [
        {
            "position": containing,
            "source": [containing + "->$r1"],
            "sink": [containing + "->$r1"],
            "target": [containing + "->$r1"],
        },
        {
            "engine": "FlowDroid",
            "position": containing,
            "source": [query_statement, containing, "u"],
            "sink": [sink_statement, containing, "u"],
            "path_nodes": [
                {"statement": query_statement, "method": containing},
                {"statement": parse_statement, "method": containing},
                {"statement": sink_statement, "method": containing},
            ],
        },
        {
            "engine": "FlowDroid",
            "position": containing,
            "source": [data_statement, containing, "uri"],
            "sink": [sink_statement, containing, "u"],
            "path_nodes": [
                {"statement": data_statement, "method": containing},
                {"statement": query_statement, "method": containing},
                {"statement": sink_statement, "method": containing},
            ],
        },
    ]
    canonical = canonicalize_taint_paths(paths, scenario)
    assert len(canonical) == 1
    assert len(canonical[0]["path_nodes"]) == 3
    assert set(canonical[0]["corroborating_engines"]) == {"appshark", "flowdroid"}


def test_union_preserves_all_corroborating_engines_for_single_finding() -> None:
    finding = {
        "finding_id": "fnd-one",
        "scenario_id": "android.deeplink-webview",
        "evidence_level": "static_taint_path",
        "engines": ["flowdroid", "appshark"],
        "source": {
            "method_signature": "<android.content.Intent: android.net.Uri getData()>",
            "display": {"path": "app/Main.java", "line": 10},
        },
        "sink": {
            "method_signature": "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            "display": {"path": "app/Main.java", "line": 20},
        },
    }
    merged = union_merge([finding])
    assert merged[0]["engines"] == ["flowdroid", "appshark"]


def test_flowdroid_definition_writer_accepts_exact_source_inventory(tmp_path: Path) -> None:
    source = "<java.util.zip.ZipEntry: java.lang.String getName()>"
    sink = "<java.io.File: void <init>(java.io.File,java.lang.String)>"
    path, _ = write_source_sink_files(
        tmp_path,
        [sink],
        [source, source],
    )
    inventory = source_sink_definition_inventory(path)
    assert inventory["sources"] == [source]
    assert inventory["sinks"] == [sink]


def test_semgrep_anchor_becomes_traceable_application_soot_signature(tmp_path: Path) -> None:
    source = tmp_path / "com" / "example" / "Provider.java"
    source.parent.mkdir(parents=True)
    source.write_text(
        "\n".join([
            "package com.example;",
            "import android.database.Cursor;",
            "import android.net.Uri;",
            "class Provider {",
            "  public Cursor query(Uri uri, String[] projection, String selection, String[] args, String sortOrder) {",
            "    return null;",
            "  }",
            "}",
        ]),
        encoding="utf-8",
    )
    discovered = soot_signature_for_anchor(
        tmp_path,
        {"path": "com/example/Provider.java", "line": 5},
    )
    assert discovered is not None
    assert discovered["signature"] == (
        "<com.example.Provider: android.database.Cursor query("
        "android.net.Uri,java.lang.String[],java.lang.String,"
        "java.lang.String[],java.lang.String)>"
    )
    assert discovered["discovery"] == "semgrep_anchor_enclosing_method"


def test_only_method_declaration_anchor_becomes_application_source(tmp_path: Path) -> None:
    source = tmp_path / "com" / "example" / "Activity.java"
    source.parent.mkdir(parents=True)
    source.write_text(
        "\n".join([
            "package com.example;",
            "class Activity {",
            "  void onCreate() {",
            "    String value = getIntent().getStringExtra(\"value\");",
            "  }",
            "}",
        ]),
        encoding="utf-8",
    )
    facts = [
        {
            "fact_id": "body-api",
            "scenario_id": "android.test",
            "kind": "source",
            "rule_id": "test.source",
            "anchor": {"path": "com/example/Activity.java", "line": 4},
        }
    ]
    assert discover_scenario_source_signatures(
        tmp_path, facts, "android.test"
    ) == []


def test_path_mapper_handles_inner_class_and_overload_statement_location(tmp_path: Path) -> None:
    source = tmp_path / "p" / "Outer.java"
    source.parent.mkdir(parents=True)
    source.write_text(
        "\n".join([
            "package p;",
            "class Outer {",
            "  void work() {}",
            "  class Inner {",
            "    void work(String url) {",
            "      webView.loadUrl(url);",
            "    }",
            "  }",
            "}",
        ]),
        encoding="utf-8",
    )
    mapped = map_path_nodes_to_jadx(
        ["<p.Outer$Inner: void work(java.lang.String)>->$r1"],
        tmp_path,
        path_nodes=[{
            "method": "<p.Outer$Inner: void work(java.lang.String)>",
            "statement": "virtualinvoke $r0.<android.webkit.WebView: void loadUrl(java.lang.String)>($r1)",
            "access_path": "$r1",
        }],
    )
    assert mapped[0]["source_file"] == "p/Outer.java"
    assert mapped[0]["line_number"] == 6
    assert mapped[0]["precision"] == "statement"


def test_generic_guard_candidate_never_becomes_formal_proof() -> None:
    scenario = ScenarioPack.load().scenario("android.injection-command")
    guard = evaluate_guard(
        None,
        scenario,
        [{"kind": "guard", "rule_id": "x.guard", "anchor": {"path": "A.java", "line": 9}}],
    )
    assert guard["status"] == "seen_not_proven"
    assert guard["proven"] is False
    assert guard["formal_evaluator_available"] is False


def test_llm_origin_is_not_cross_validated_by_same_modality() -> None:
    finding = {
        "finding_id": "llm-only",
        "scenario_id": "android.injection-command",
        "evidence_level": "static_llm_analysis",
        "engines": ["llm"],
    }
    stage, findings = run_cross_validation(
        findings=[finding],
        sources=None,
        artifact_sha="a" * 64,
        config=CrossValidationConfig(enabled=True),
    )
    assert stage["validated_count"] == 0
    assert stage["excluded_llm_origin_count"] == 1
    assert findings[0]["cross_validation"]["judgment"] == "not_applicable"


def test_llm_worker_exception_is_isolated(monkeypatch) -> None:
    from ampkit_static import llm_adapter

    monkeypatch.setattr(
        llm_adapter,
        "run_llm_analysis",
        lambda **_kwargs: (_ for _ in ()).throw(RuntimeError("boom")),
    )

    class _Pack:
        def scenario(self, scenario_id: str):
            return type("Scenario", (), {"scenario_id": scenario_id})()

    stages, reviews = llm_adapter.run_llm_multi_scenario(
        sources=None,
        artifact_sha="c" * 64,
        scenario_pack=_Pack(),
        active_scenario_ids=["android.injection-command"],
        config=llm_adapter.LLMConfig(enabled=True, max_concurrency=1),
    )
    assert reviews == []
    assert stages["android.injection-command"]["status"] == "error"
    assert "isolated LLM worker failure" in stages["android.injection-command"]["errors"][0]


def test_full_taint_completion_is_required_even_without_semgrep_candidates() -> None:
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
    stage_coverage = {
        scenario_id + "/flowdroid": "complete"
        for scenario_id in set(ITEM_SCENARIOS[item] for item in TAINT_REQUIRED_ITEMS)
    }
    matrix = build_detection_matrix(
        artifact_sha="b" * 64,
        manifest_stage=manifest,
        semgrep_stage={"coverage": "complete"},
        facts=[],
        stage_coverage=stage_coverage,
    )
    assert matrix["coverage_contract_pass"] is True
    assert matrix["taint_evidence"]["status_counts"] == {"analyzed_no_path": 14}
    b01 = next(item for item in matrix["items"] if item["item_id"] == "B01")
    assert b01["required_detector_roles"] == ["semgrep", "flowdroid"]
    assert b01["corroborating_detector_roles"] == ["appshark"]
    assert b01["advisory_roles"] == ["llm_semantic_reviewer"]
