from __future__ import annotations

import json
from pathlib import Path

from ampkit_static.flowdroid_adapter import (
    flowdroid_runtime_diagnostics,
    run_flowdroid,
    source_sink_definition_inventory,
    write_source_sink_files,
)
from ampkit_static.llm_adapter import (
    LLM_GUARD_OBLIGATIONS,
    build_scenario_prompt,
    collect_source_files,
    parse_llm_response,
    validate_llm_finding_locations,
)
from ampkit_static.scenario_pack import ScenarioPack


def _scenario(scenario_id: str):
    return ScenarioPack.load().scenario(scenario_id)


def _base_llm_finding() -> dict:
    return {
        "vulnerability_type": "intent_redirect",
        "severity": "high",
        "confidence": "high",
        "description": "External Intent reaches startActivity",
        "source_location": {
            "file": "a/JumpActivity.java",
            "line": 10,
            "method": "onCreate",
        },
        "sink_location": {
            "file": "a/JumpActivity.java",
            "line": 20,
            "method": "startActivity",
        },
        "taint_flow_description": "intent -> startActivity",
        "remediation": "Constrain the target.",
    }


def test_legacy_guard_found_never_suppresses_or_proves() -> None:
    item = _base_llm_finding()
    item["guard_found"] = True
    item["guard_description"] = "setPackage appears before the sink"

    findings = parse_llm_response(
        json.dumps({"findings": [item]}),
        "a" * 64,
        _scenario("android.intent-redirect"),
    )

    assert len(findings) == 1
    finding = findings[0]
    assert finding["verdict"] == "llm_actionable"
    assert finding["guard"]["status"] == "seen_not_proven"
    assert finding["guard"]["proven"] is False
    assert finding["guard"]["formal_evaluator_required"] is True
    assert not any(finding["guard"]["proof_obligations"].values())


def test_structured_llm_obligations_remain_seen_not_proven() -> None:
    scenario_id = "android.intent-redirect"
    item = _base_llm_finding()
    item["guard_analysis"] = {
        "guard_seen": True,
        "description": "The allow branch appears to reach the sink.",
        "proof_obligations": {
            name: {
                "satisfied": True,
                "evidence": f"evidence for {name}",
            }
            for name in LLM_GUARD_OBLIGATIONS[scenario_id]
        },
        "limitations": ["No formal CFG dominance calculation."],
    }

    finding = parse_llm_response(
        json.dumps({"findings": [item]}),
        "b" * 64,
        _scenario(scenario_id),
    )[0]

    assert finding["verdict"] != "suppressed"
    # LLM semantic assessment: even when all obligations are satisfied with
    # evidence, the status is seen_not_proven — LLM cannot formally prove a guard.
    # Only the structural guard_evaluator can produce "proven" status.
    assert finding["guard"]["status"] == "seen_not_proven"
    assert finding["guard"]["proven"] is False
    assert finding["guard"]["llm_semantic_proven"] is True
    assert all(finding["guard"]["proof_obligations"].values())
    analysis = finding["extensions"]["llm_analysis"]["guard_analysis"]
    assert analysis["all_obligations_claimed_satisfied"] is True
    # Formal evaluator is ALWAYS required — LLM cannot substitute for it
    assert analysis["formal_evaluator_required"] is True


def test_guard_prompt_names_all_scenario_obligations() -> None:
    scenario_id = "android.deeplink-webview"
    prompt = build_scenario_prompt(
        _scenario(scenario_id),
        [{
            "relative_path": "a/MainActivity.java",
            "content": "webView.loadUrl(url);",
        }],
    )

    for obligation in LLM_GUARD_OBLIGATIONS[scenario_id]:
        assert obligation in prompt
    assert "never formal proof" in prompt


def test_prompt_injects_intermediate_evidence_without_machine_path() -> None:
    prompt = build_scenario_prompt(
        _scenario("android.intent-redirect"),
        [{
            "relative_path": "a/JumpActivity.java",
            "content": "startActivity(getIntent());",
        }],
        manifest_facts={
            "has_exported_activity": True,
            "exported_components": [{
                "type": "Activity",
                "name": "a.JumpActivity",
                "exported": True,
            }],
        },
        taint_paths=[],
        intermediate_context={
            "analysis_requirement": "taint_required",
            "selector": {
                "selected": True,
                "reason": "fast_gate_match",
                "required_semgrep_kinds": ["source", "sink"],
            },
            "semgrep_facts": [
                {
                    "kind": "source",
                    "rule_id": "ampkit.android.intent-redirect.source",
                    "anchor": {
                        "path": "a/JumpActivity.java",
                        "line": 10,
                    },
                },
                {
                    "kind": "sink",
                    "rule_id": "ampkit.android.intent-redirect.sink",
                    "anchor": {
                        "path": "a/JumpActivity.java",
                        "line": 20,
                    },
                },
            ],
            "flowdroid": {
                "ran_for_scenario": True,
                "status": "inconclusive",
                "scenario_path_count": 0,
                "zero_path_reason": "taint_solver_exception",
                "diagnostics": {
                    "runtime_source_count": 123,
                    "runtime_sink_count": 1,
                    "solver_exception": True,
                },
            },
            "appshark": {
                "ran_for_scenario": True,
                "status": "complete",
                "scenario_path_count": 0,
                "rule_processed": True,
            },
        },
    )

    assert "Intermediate deterministic analysis evidence" in prompt
    assert "ampkit.android.intent-redirect.source" in prompt
    assert "ampkit.android.intent-redirect.sink" in prompt
    assert "taint_solver_exception" in prompt
    assert '"runtime_source_count": 123' in prompt
    assert "source/sink/guard facts are independent observations" in prompt
    assert "semantic hypothesis only" in prompt
    assert "Taint analysis paths" not in prompt


def test_intermediate_fact_anchor_prioritizes_source_context(
    tmp_path: Path,
) -> None:
    sources = tmp_path / "sources"
    sources.mkdir()
    (sources / "A.java").write_text(
        "class A { void unrelated() {} }",
        encoding="utf-8",
    )
    nested = sources / "target"
    nested.mkdir()
    (nested / "JumpActivity.java").write_text(
        "class JumpActivity { void run() { startActivity(getIntent()); } }",
        encoding="utf-8",
    )

    files = collect_source_files(
        sources,
        _scenario("android.intent-redirect"),
        intermediate_context={
            "semgrep_facts": [{
                "kind": "sink",
                "anchor": {"path": "target/JumpActivity.java", "line": 1},
            }],
        },
    )

    assert files[0]["relative_path"] == "target/JumpActivity.java"


def test_exported_component_prioritizes_source_context(
    tmp_path: Path,
) -> None:
    sources = tmp_path / "sources"
    unrelated = sources / "a" / "Unrelated.java"
    target = sources / "dev" / "example" / "ExportedActivity.java"
    unrelated.parent.mkdir(parents=True)
    target.parent.mkdir(parents=True)
    unrelated.write_text("class Unrelated {}", encoding="utf-8")
    target.write_text("class ExportedActivity {}", encoding="utf-8")

    files = collect_source_files(
        sources,
        _scenario("android.intent-redirect"),
        manifest_facts={
            "package": "dev.example",
            "exported_components": [{
                "type": "Activity",
                "name": ".ExportedActivity",
                "exported": True,
            }],
        },
    )

    assert files[0]["relative_path"] == (
        "dev/example/ExportedActivity.java"
    )


def test_llm_locations_are_verified_against_jadx_sources(
    tmp_path: Path,
) -> None:
    source_root = tmp_path / "sources"
    source_file = source_root / "a" / "JumpActivity.java"
    source_file.parent.mkdir(parents=True)
    source_file.write_text(
        "\n".join(f"// line {line}" for line in range(1, 26)),
        encoding="utf-8",
    )
    findings = parse_llm_response(
        json.dumps({"findings": [_base_llm_finding()]}),
        "c" * 64,
        _scenario("android.intent-redirect"),
    )

    validate_llm_finding_locations(findings, source_root)

    finding = findings[0]
    validation = finding["extensions"]["llm_analysis"]["location_validation"]
    assert validation["source"]["verified"] is True
    assert validation["sink"]["verified"] is True
    assert validation["all_required_locations_verified"] is True
    assert validation["semantic_accuracy_proven"] is False
    assert finding["source"]["display"]["path"] == "a/JumpActivity.java"
    assert finding["sink"]["display"]["line"] == 20
    assert finding["extensions"]["llm_analysis"]["confidence"] == "high"


def test_invalid_llm_location_is_downgraded(
    tmp_path: Path,
) -> None:
    source_root = tmp_path / "sources"
    source_file = source_root / "a" / "JumpActivity.java"
    source_file.parent.mkdir(parents=True)
    source_file.write_text("// only one line\n", encoding="utf-8")
    findings = parse_llm_response(
        json.dumps({"findings": [_base_llm_finding()]}),
        "d" * 64,
        _scenario("android.intent-redirect"),
    )

    validate_llm_finding_locations(findings, source_root)

    finding = findings[0]
    validation = finding["extensions"]["llm_analysis"]["location_validation"]
    assert validation["source"]["status"] == "line_out_of_range"
    assert validation["sink"]["status"] == "line_out_of_range"
    assert validation["all_required_locations_verified"] is False
    assert validation["semantic_accuracy_proven"] is False
    assert finding["confidence"] == "low"
    assert finding["extensions"]["llm_analysis"]["confidence"] == "low"
    assert finding["coverage_gaps"] == [
        "LLM source/sink location was not fully verified against JADX"
    ]


def test_scenario_sink_selection_reduces_flowdroid_cross_product(
    tmp_path: Path,
) -> None:
    selected_sink = (
        "<android.content.Context: void "
        "startActivity(android.content.Intent)>"
    )
    ss_path, _ = write_source_sink_files(
        tmp_path,
        [selected_sink, selected_sink],
    )
    inventory = source_sink_definition_inventory(ss_path)

    assert inventory["source_count"] == 16
    assert inventory["sink_count"] == 1
    assert inventory["custom_source_count"] == 0
    assert inventory["custom_sink_count"] == 0
    assert inventory["sinks"] == [selected_sink]


def test_flowdroid_diagnostics_distinguish_lookup_from_propagation_timeout() -> None:
    result = {
        "stdout": "",
        "stderr": "\n".join([
            "Creating Android entry point for 215 components...",
            "Created a SourceSinkManager with 16 sources, 3 sinks, and 236 callback methods.",
            "Callgraph has 30195 edges",
            "Starting Taint Analysis",
            "Source lookup done, found 90 sources and 7 sinks.",
        ]),
        "timed_out": True,
        "exit_code": None,
    }

    diagnostics = flowdroid_runtime_diagnostics(result, path_count=0)

    assert diagnostics["configured_source_count"] == 16
    assert diagnostics["configured_sink_count"] == 3
    assert diagnostics["runtime_source_count"] == 90
    assert diagnostics["runtime_sink_count"] == 7
    assert diagnostics["callgraph_edge_count"] == 30195
    assert diagnostics["zero_path_reason"] == "taint_propagation_timeout"


def test_flowdroid_diagnostics_detect_exit_zero_solver_failure() -> None:
    result = {
        "stdout": "",
        "stderr": "\n".join([
            "Starting Taint Analysis",
            "Source lookup done, found 123 sources and 1 sinks.",
            "Worker thread execution failed: targetVal is null",
            "FlowDroid timeout watcher terminated",
            "Exception during data flow analysis",
            "There were exceptions during IFDS analysis. Exiting.",
            "Found 0 leaks from 0 sources",
        ]),
        "timed_out": False,
        "exit_code": 0,
    }

    diagnostics = flowdroid_runtime_diagnostics(result, path_count=0)

    assert diagnostics["timed_out"] is False
    assert diagnostics["solver_exception"] is True
    assert diagnostics["zero_path_reason"] == "taint_solver_exception"


def test_flowdroid_diagnostics_classify_pre_analysis_timeout() -> None:
    diagnostics = flowdroid_runtime_diagnostics(
        {
            "stdout": "",
            "stderr": "Creating Android entry point for 119 components...",
            "timed_out": True,
            "exit_code": None,
        },
        path_count=0,
    )

    assert diagnostics["zero_path_reason"] == "callgraph_construction_timeout"


def test_completed_cha_zero_is_terminal_and_complete(
    tmp_path: Path,
    monkeypatch,
) -> None:
    import ampkit_static.flowdroid_adapter as adapter
    import ampkit_static.pipeline as pipeline

    home = tmp_path / "flowdroid-home"
    home.mkdir()
    jar = home / "flowdroid.jar"
    java = tmp_path / "java"
    apk = tmp_path / "app.apk"
    for path in (jar, java, apk):
        path.write_bytes(b"fixture")

    monkeypatch.setattr(adapter, "find_flowdroid", lambda: (home, jar, java))
    calls: list[list[str]] = []

    def fake_run_process(command, cwd, timeout_seconds):
        calls.append(command)
        output_path = Path(command[command.index("-o") + 1])
        output_path.write_text(
            '<?xml version="1.0"?><DataFlowResults></DataFlowResults>',
            encoding="utf-8",
        )
        return {
            "stdout": "",
            "stderr": "\n".join([
                "Created a SourceSinkManager with 16 sources, 1 sinks, and 3 callback methods.",
                "Starting Taint Analysis",
                "Source lookup done, found 12 sources and 1 sinks.",
            ]),
            "timed_out": False,
            "exit_code": 0,
            "elapsed_ms": 100,
            "peak_rss_kb": 1024,
        }

    monkeypatch.setattr(pipeline, "run_process", fake_run_process)

    result, paths = run_flowdroid(
        apk=apk,
        artifact_sha="c" * 64,
        expected_package=None,
        stage_dir=tmp_path / "stage",
        cache_dir=tmp_path / "cache",
        use_cache=False,
        selected=True,
        timeout_seconds=600,
        inject_fault=None,
        scenario_sink_signatures=[
            "<android.webkit.WebView: void loadUrl(java.lang.String)>"
        ],
        scenario_id="android.deeplink-webview",
    )

    assert len(calls) == 1
    assert "--cgalgo" in calls[0]
    assert calls[0][calls[0].index("--cgalgo") + 1] == "CHA"
    assert paths == []
    assert result["status"] == "complete"
    assert result["coverage"] == "complete"
    assert result["diagnostics"]["zero_path_reason"] == "no_source_to_sink_flow_found"
    assert result["diagnostics"]["attempts"][0]["outcome"] == "complete_no_paths"
    assert result["errors"] == []


def test_solver_exception_triggers_nocallbacks_fallback(
    tmp_path: Path,
    monkeypatch,
) -> None:
    """When CHA hits a solver NPE, the adapter should fall back to
    CHA+NoCallbacks+OneComponent before giving up."""
    import ampkit_static.flowdroid_adapter as adapter
    import ampkit_static.pipeline as pipeline

    home = tmp_path / "flowdroid-home"
    home.mkdir()
    jar = home / "flowdroid.jar"
    java = tmp_path / "java"
    apk = tmp_path / "app.apk"
    for path in (jar, java, apk):
        path.write_bytes(b"fixture")

    monkeypatch.setattr(adapter, "find_flowdroid", lambda: (home, jar, java))
    calls: list[list[str]] = []

    def fake_run_process(command, cwd, timeout_seconds):
        calls.append(command)
        has_nocallbacks = "--nocallbacks" in command
        has_onecomponent = "--onecomponentatatime" in command
        output_path = Path(command[command.index("-o") + 1])
        call_count = len(calls)

        if not has_nocallbacks and call_count <= 2:
            # First CHA attempt or CHA-retry: solver exception
            return {
                "stdout": "",
                "stderr": "\n".join([
                    "Created a SourceSinkManager with 16 sources, 1 sinks, and 0 callback methods.",
                    "Callgraph has 246153 edges",
                    "Starting Taint Analysis",
                    "Source lookup done, found 116 sources and 1 sinks.",
                    "Worker thread execution failed: targetVal is null",
                    "Exception during data flow analysis",
                    "There were exceptions during IFDS analysis. Exiting.",
                    "Found 0 leaks from 0 sources",
                ]),
                "timed_out": False,
                "exit_code": 0,
                "elapsed_ms": 100,
                "peak_rss_kb": 1024,
            }
        else:
            # Fallback CHA+NoCallbacks+OneComponent: complete with no paths
            output_path.write_text(
                '<?xml version="1.0"?><DataFlowResults></DataFlowResults>',
                encoding="utf-8",
            )
            return {
                "stdout": "",
                "stderr": "\n".join([
                    "Created a SourceSinkManager with 16 sources, 1 sinks, and 0 callback methods.",
                    "Callgraph has 246153 edges",
                    "Starting Taint Analysis",
                    "Source lookup done, found 116 sources and 1 sinks.",
                    "Found 0 leaks for component com.example.MainActivity",
                ]),
                "timed_out": False,
                "exit_code": 0,
                "elapsed_ms": 200,
                "peak_rss_kb": 1024,
            }

    monkeypatch.setattr(pipeline, "run_process", fake_run_process)

    result, paths = run_flowdroid(
        apk=apk,
        artifact_sha="d" * 64,
        expected_package=None,
        stage_dir=tmp_path / "stage",
        cache_dir=tmp_path / "cache",
        use_cache=False,
        selected=True,
        timeout_seconds=600,
        inject_fault=None,
        scenario_sink_signatures=[
            "<android.webkit.WebView: void loadUrl(java.lang.String)>"
        ],
        scenario_id="android.deeplink-webview",
    )

    # Should have tried CHA first, then CHA-retry, then CHA+NoCallbacks+OneComponent
    assert len(calls) == 3
    assert "--nocallbacks" not in calls[0]  # CHA
    assert "--nocallbacks" not in calls[1]  # CHA-retry
    assert "--nocallbacks" in calls[2]      # CHA+NoCallbacks+OneComponent
    assert "--onecomponentatatime" in calls[2]
    assert result["diagnostics"]["attempts"][0]["outcome"] == "solver_exception"
    assert result["diagnostics"]["attempts"][1]["algorithm"] == "CHA-retry"
    assert result["diagnostics"]["attempts"][2]["algorithm"] == "CHA+NoCallbacks+OneComponent"
    assert result["status"] == "complete"
    assert result["diagnostics"]["zero_path_reason"] == "no_source_to_sink_flow_found"


def test_array_index_out_of_bounds_detected_as_solver_exception() -> None:
    """ArrayIndexOutOfBoundsException in the IFDS solver is a solver failure."""
    result = {
        "stdout": "",
        "stderr": "\n".join([
            "Starting Taint Analysis",
            "Source lookup done, found 116 sources and 1 sinks.",
            "Exception during data flow analysis",
            "java.lang.ArrayIndexOutOfBoundsException",
            "Found 0 leaks for component com.example.MainActivity",
        ]),
        "timed_out": False,
        "exit_code": 0,
    }

    diagnostics = flowdroid_runtime_diagnostics(result, path_count=0)

    assert diagnostics["solver_exception"] is True
    assert diagnostics["zero_path_reason"] == "taint_solver_exception"
