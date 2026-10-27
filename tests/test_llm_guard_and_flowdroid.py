from __future__ import annotations

import json
from pathlib import Path

from ampkit_static.flowdroid_adapter import (
    _fallback_policy,
    _classify_flowdroid_result,
    _parse_aioobe_stack_traces,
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
    assert "semantic hypotheses only" in prompt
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
    # 密闭性隔离（2026-09-20 CI run 35495614355 实证）：run_flowdroid 内联探测
    # ROOT/.tools/appshark/config/tools/platforms（缺位→「Android platforms
    # directory not found」早退，calls==0）。CI 的 .tools 只有 jadx；本机靠
    # mac dev 树碰巧过测。ROOT 指向 tmp_path 后 soot-patches.jar 缺位=None
    # 优雅降级（flowdroid_adapter.py:1925-1926），不影响本组回退逻辑契约。
    (tmp_path / ".tools/appshark/config/tools/platforms").mkdir(parents=True, exist_ok=True)
    monkeypatch.setattr(adapter, "ROOT", tmp_path)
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
    # 密闭性隔离（2026-09-20 CI run 35495614355 实证）：run_flowdroid 内联探测
    # ROOT/.tools/appshark/config/tools/platforms（缺位→「Android platforms
    # directory not found」早退，calls==0）。CI 的 .tools 只有 jadx；本机靠
    # mac dev 树碰巧过测。ROOT 指向 tmp_path 后 soot-patches.jar 缺位=None
    # 优雅降级（flowdroid_adapter.py:1925-1926），不影响本组回退逻辑契约。
    (tmp_path / ".tools/appshark/config/tools/platforms").mkdir(parents=True, exist_ok=True)
    monkeypatch.setattr(adapter, "ROOT", tmp_path)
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


def test_local_splitter_aioobe_skips_same_cha_and_nocallbacks_fallback(
    tmp_path: Path,
    monkeypatch,
) -> None:
    """A LocalSplitter failure is deterministic across the old retries."""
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
    # 密闭性隔离（2026-09-20 CI run 35495614355 实证）：run_flowdroid 内联探测
    # ROOT/.tools/appshark/config/tools/platforms（缺位→「Android platforms
    # directory not found」早退，calls==0）。CI 的 .tools 只有 jadx；本机靠
    # mac dev 树碰巧过测。ROOT 指向 tmp_path 后 soot-patches.jar 缺位=None
    # 优雅降级（flowdroid_adapter.py:1925-1926），不影响本组回退逻辑契约。
    (tmp_path / ".tools/appshark/config/tools/platforms").mkdir(parents=True, exist_ok=True)
    monkeypatch.setattr(adapter, "ROOT", tmp_path)
    calls: list[list[str]] = []

    def fake_run_process(command, cwd, timeout_seconds):
        calls.append(command)
        return {
            "stdout": "",
            "stderr": "\n".join([
                "Exception during data flow analysis",
                "java.lang.ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0",
                "at soot.toolkits.scalar.SimpleLocalDefs.init(SimpleLocalDefs.java:589)",
                "at soot.toolkits.scalar.LocalSplitter.internalTransform(LocalSplitter.java:116)",
                "at soot.jimple.infoflow.AbstractInfoflow.constructCallgraph(AbstractInfoflow.java:504)",
            ]),
            "timed_out": False,
            "exit_code": 0,
            "elapsed_ms": 100,
            "peak_rss_kb": 1024,
        }

    monkeypatch.setattr(pipeline, "run_process", fake_run_process)
    result, paths = run_flowdroid(
        apk=apk,
        artifact_sha="f" * 64,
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
    assert paths == []
    assert result["status"] == "error"
    assert result["diagnostics"]["failure_phase"] == "callgraph_local_splitter"
    assert result["diagnostics"]["attempts"][0]["fallback_policy"] == {
        "retry_same_cha": False,
        "use_nocallbacks": False,
    }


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


# ── _classify_flowdroid_result tests ──


def test_classify_complete_success() -> None:
    """TerminationState=Success with paths → complete."""
    paths = [{"source": "a", "sink": "b"}]
    diagnostics = {"solver_exception": False, "oom": False, "timed_out": False}
    status, coverage = _classify_flowdroid_result(paths, "Success", diagnostics)
    assert status == "complete"
    assert coverage == "complete"


def test_classify_partial_oom_with_paths() -> None:
    """TerminationState=DataFlowOutOfMemory with paths → partial, not complete."""
    paths = [{"source": "a", "sink": "b"}]
    diagnostics = {"solver_exception": False, "oom": True, "timed_out": False}
    status, coverage = _classify_flowdroid_result(paths, "DataFlowOutOfMemory", diagnostics)
    assert status == "partial"
    assert coverage == "incomplete"


def test_classify_partial_timeout_with_paths() -> None:
    """TerminationState=DataFlowTimeout with paths → partial."""
    paths = [{"source": "a", "sink": "b"}]
    diagnostics = {"solver_exception": False, "oom": False, "timed_out": True}
    status, coverage = _classify_flowdroid_result(paths, "DataFlowTimeout", diagnostics)
    assert status == "partial"
    assert coverage == "incomplete"


def test_classify_partial_solver_exception_with_paths() -> None:
    """solver_exception=True with paths → partial, not complete."""
    paths = [{"source": "a", "sink": "b"}]
    diagnostics = {"solver_exception": True, "oom": False, "timed_out": False}
    status, coverage = _classify_flowdroid_result(paths, "Success", diagnostics)
    assert status == "partial"
    assert coverage == "incomplete"


def test_classify_error_no_paths_no_success() -> None:
    """No paths, TerminationState != Success → error."""
    diagnostics = {"solver_exception": True, "oom": False, "timed_out": False}
    status, coverage = _classify_flowdroid_result([], "DataFlowOutOfMemory", diagnostics)
    assert status == "error"
    assert coverage == "incomplete"


def test_classify_error_no_paths_solver_exception() -> None:
    """No paths, solver_exception → error."""
    diagnostics = {"solver_exception": True, "oom": False, "timed_out": False}
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "error"
    assert coverage == "incomplete"


def test_classify_error_no_paths_timeout() -> None:
    """No paths, timed out → error."""
    diagnostics = {"solver_exception": False, "oom": False, "timed_out": True}
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "error"
    assert coverage == "incomplete"


def test_classify_complete_no_paths_no_termination_state() -> None:
    """No paths, no TerminationState, no issues → complete (can't confirm failure)."""
    diagnostics = {"solver_exception": False, "oom": False, "timed_out": False}
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "complete"
    assert coverage == "complete"


def test_classify_error_exit_code_nonzero() -> None:
    """exit_code=1 + result_reliability='error' + no TerminationState → error, not complete.

    This was the P0 bug: _classify_flowdroid_result() only checked
    solver/OOM/timeout but ignored result_reliability and exit_code.
    When FlowDroid exits with code 1 (e.g., bad JVM flag), the
    classification should be ("error", "incomplete").
    """
    diagnostics = {
        "solver_exception": False,
        "oom": False,
        "timed_out": False,
        "result_reliability": "error",
    }
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "error"
    assert coverage == "incomplete"


def test_classify_partial_result_reliability_with_paths() -> None:
    """result_reliability='partial' + paths found → partial, not complete.

    Even if term_state is None, a 'partial' reliability means the
    analysis was interrupted — paths may be incomplete.
    """
    paths = [{"source": "a", "sink": "b"}]
    diagnostics = {
        "solver_exception": False,
        "oom": False,
        "timed_out": False,
        "result_reliability": "partial",
    }
    status, coverage = _classify_flowdroid_result(paths, None, diagnostics)
    assert status == "partial"
    assert coverage == "incomplete"


def test_classify_error_result_reliability_no_paths() -> None:
    """result_reliability='error' + no paths → error."""
    diagnostics = {
        "solver_exception": False,
        "oom": False,
        "timed_out": False,
        "result_reliability": "error",
    }
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "error"
    assert coverage == "incomplete"


def test_classify_callgraph_only_normal() -> None:
    """Callgraph-only with exit 0, no issues → complete (same as taint path)."""
    diagnostics = {
        "solver_exception": False,
        "oom": False,
        "timed_out": False,
        "result_reliability": "complete",
        "callgraph_only": True,
    }
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "complete"
    assert coverage == "complete"


def test_classify_callgraph_only_jvm_crash() -> None:
    """Callgraph-only with exit_code=1 (JVM crash) → error, not complete.

    This was the P0 bug: the callgraph-only branch hardcoded
    status="complete" regardless of process outcome.
    """
    diagnostics = {
        "solver_exception": False,
        "oom": False,
        "timed_out": False,
        "result_reliability": "error",
        "callgraph_only": True,
    }
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "error"
    assert coverage == "incomplete"


def test_classify_callgraph_only_oom() -> None:
    """Callgraph-only with OOM → error."""
    diagnostics = {
        "solver_exception": False,
        "oom": True,
        "timed_out": False,
        "result_reliability": "partial",
        "callgraph_only": True,
    }
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "error"
    assert coverage == "incomplete"


# ── _parse_aioobe_stack_traces tests ──


def test_aioobe_parser_real_jdk17_stack() -> None:
    """Real JDK 17 stack: ArrayList.add frames between exception and Soot frame."""
    log = """\
Starting Taint Analysis
Source lookup done, found 116 sources and 1 sinks.
java.lang.ArrayIndexOutOfBoundsException
        at java.util.ArrayList.add(ArrayList.java:489)
        at java.util.ArrayList.add(ArrayList.java:471)
        at soot.tagkit.AbstractHost.getOrComputeTag(AbstractHost.java:186)
        at soot.jimple.infoflow.data.pathBuilders.DefaultPathBuilder.getZeroFact(DefaultPathBuilder.java:234)
Found 0 leaks for component com.example.MainActivity
"""
    results = _parse_aioobe_stack_traces(log)
    assert len(results) >= 1
    # The first result should be the AbstractHost site
    site = results[0]
    assert site["method"] == "getOrComputeTag"
    assert site["file"] == "AbstractHost.java"
    assert site["line"] == 186
    assert site["text_occurrence_count"] == 1


def test_aioobe_parser_exception_in_thread_form() -> None:
    """'Exception in thread' form with intervening ArrayList frames."""
    log = """\
Exception in thread "FlowDroid" java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
        at java.util.ArrayList.add(ArrayList.java:489)
        at java.util.ArrayList.add(ArrayList.java:471)
        at soot.tagkit.AbstractHost.getOrComputeTag(AbstractHost.java:186)
"""
    results = _parse_aioobe_stack_traces(log)
    assert len(results) >= 1
    site = results[0]
    assert site["method"] == "getOrComputeTag"
    assert site["line"] == 186
    assert site["text_occurrence_count"] == 1


def test_aioobe_parser_no_double_counting() -> None:
    """Same AIOOBE in both plain and 'Exception in thread' form counts once."""
    log = """\
Exception in thread "FlowDroid" java.lang.ArrayIndexOutOfBoundsException
        at soot.tagkit.AbstractHost.getOrComputeTag(AbstractHost.java:186)
"""
    results = _parse_aioobe_stack_traces(log)
    # The "Exception in thread" form is matched by the unified header regex.
    # Only one AIOOBE header → only one count.
    total_count = sum(r["text_occurrence_count"] for r in results)
    assert total_count == 1


def test_aioobe_parser_multiple_sites() -> None:
    """Multiple AIOOBE sites at different locations."""
    log = """\
java.lang.ArrayIndexOutOfBoundsException
        at java.util.ArrayList.add(ArrayList.java:489)
        at soot.tagkit.AbstractHost.getOrComputeTag(AbstractHost.java:186)
java.lang.ArrayIndexOutOfBoundsException
        at java.util.ArrayList.add(ArrayList.java:489)
        at soot.toolkits.scalar.SimpleLocalDefs.init(SimpleLocalDefs.java:589)
"""
    results = _parse_aioobe_stack_traces(log)
    sites = {r["site"] for r in results}
    assert "tagkit.AbstractHost.getOrComputeTag:186" in sites
    assert "toolkits.scalar.SimpleLocalDefs.init:589" in sites


def test_aioobe_parser_no_soot_frame() -> None:
    """AIOOBE with no Soot frame in the stack → recorded as _unknown_."""
    log = """\
java.lang.ArrayIndexOutOfBoundsException: Index 5
        at java.util.ArrayList.add(ArrayList.java:489)
        at java.util.ArrayList.add(ArrayList.java:471)
        at java.util.Arrays$ArrayList.get(Arrays.java:4239)
"""
    results = _parse_aioobe_stack_traces(log)
    assert len(results) >= 1
    assert results[0]["site"] == "_unknown_"
    assert results[0]["text_occurrence_count"] == 1


def test_aioobe_parser_empty_log() -> None:
    """No AIOOBE in log → empty list."""
    results = _parse_aioobe_stack_traces("Starting Taint Analysis\nFound 0 leaks\n")
    assert results == []


def test_aioobe_parser_stops_at_next_exception_boundary() -> None:
    """Parser must not cross into next exception header.

    Without boundary detection, a second exception's Soot frame could be
    misattributed as a wrapper of the first AIOOBE.
    """
    log = """\
java.lang.ArrayIndexOutOfBoundsException
        at soot.tagkit.AbstractHost.getOrComputeTag(AbstractHost.java:186)
java.lang.NullPointerException
        at soot.toolkits.scalar.SimpleLocalDefs.init(SimpleLocalDefs.java:589)
"""
    results = _parse_aioobe_stack_traces(log)
    # Only one AIOOBE site (AbstractHost), not SimpleLocalDefs
    assert len(results) == 1
    assert results[0]["site"] == "tagkit.AbstractHost.getOrComputeTag:186"
    # SimpleLocalDefs belongs to NPE, not AIOOBE — should not appear as wrapper
    assert "toolkits.scalar.SimpleLocalDefs.init:589" not in (
        results[0].get("wrapper_sites") or []
    )


def test_aioobe_parser_wrapper_sites() -> None:
    """Root cause is first Soot frame; subsequent Soot frames are wrappers."""
    log = """\
java.lang.ArrayIndexOutOfBoundsException
        at java.util.ArrayList.add(ArrayList.java:489)
        at soot.tagkit.AbstractHost.getOrComputeTag(AbstractHost.java:186)
        at soot.jimple.infoflow.data.pathBuilders.DefaultPathBuilder.getZeroFact(DefaultPathBuilder.java:234)
        at soot.jimple.infoflow.solver.IFDSSolver$1.processFinalPathElement(IFDSSolver.java:456)
"""
    results = _parse_aioobe_stack_traces(log)
    assert len(results) == 1
    site = results[0]
    assert site["site"] == "tagkit.AbstractHost.getOrComputeTag:186"
    # DefaultPathBuilder and IFDSSolver are wrappers, not root cause
    wrappers = site.get("wrapper_sites") or []
    assert "jimple.infoflow.data.pathBuilders.DefaultPathBuilder.getZeroFact:234" in wrappers
    assert "jimple.infoflow.solver.IFDSSolver$1.processFinalPathElement:456" in wrappers


def test_aioobe_local_splitter_phase_disables_ineffective_fallbacks() -> None:
    """LocalSplitter is before solver propagation; identical retries cannot bypass it."""
    log = """\
java.lang.ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0
        at soot.toolkits.scalar.SimpleLocalDefs.init(SimpleLocalDefs.java:589)
        at soot.toolkits.scalar.LocalSplitter.internalTransform(LocalSplitter.java:116)
        at soot.jimple.infoflow.FlowDroidLocalSplitter.internalTransform(FlowDroidLocalSplitter.java:66)
        at soot.jimple.infoflow.AbstractInfoflow.constructCallgraph(AbstractInfoflow.java:504)
"""
    diagnostics = flowdroid_runtime_diagnostics(
        {"stdout": "", "stderr": log, "timed_out": False, "exit_code": 0},
        path_count=0,
    )
    assert diagnostics["failure_phase"] == "callgraph_local_splitter"
    assert diagnostics["aioobe_diagnostics"][0]["failure_phase"] == "callgraph_local_splitter"
    assert _fallback_policy(diagnostics) == {
        "retry_same_cha": False,
        "use_nocallbacks": False,
    }


def test_aioobe_callback_phase_keeps_nocallbacks_only() -> None:
    log = """\
java.lang.ArrayIndexOutOfBoundsException
        at soot.jimple.infoflow.android.callbacks.DefaultCallbackAnalyzer.collectCallbackMethods(DefaultCallbackAnalyzer.java:100)
"""
    diagnostics = flowdroid_runtime_diagnostics(
        {"stdout": "", "stderr": log, "timed_out": False, "exit_code": 0},
        path_count=0,
    )
    assert diagnostics["failure_phase"] == "callback"
    assert _fallback_policy(diagnostics) == {
        "retry_same_cha": False,
        "use_nocallbacks": True,
    }


def test_aioobe_solver_worker_phase_keeps_retry() -> None:
    log = """\
java.lang.ArrayIndexOutOfBoundsException
        at soot.tagkit.AbstractHost.getOrComputeTag(AbstractHost.java:186)
        at soot.jimple.infoflow.solver.fastSolver.IFDSSolver.processCall(IFDSSolver.java:352)
"""
    diagnostics = flowdroid_runtime_diagnostics(
        {"stdout": "", "stderr": log, "timed_out": False, "exit_code": 0},
        path_count=0,
    )
    assert diagnostics["failure_phase"] == "solver_worker"
    assert _fallback_policy(diagnostics)["retry_same_cha"] is True


def test_exit_137_without_memory_evidence_is_process_failure_not_oom() -> None:
    diagnostics = flowdroid_runtime_diagnostics(
        {
            "stdout": "",
            "stderr": "",
            "timed_out": False,
            "exit_code": 137,
            "peak_rss_kb": 1024,
        },
        path_count=0,
    )
    assert diagnostics["exit_code"] == 137
    assert diagnostics["signal"] is None
    assert diagnostics["exit_137_only"] is True
    assert diagnostics["oom"] is False
    assert diagnostics["oom_confirmed"] is False
    assert diagnostics["zero_path_reason"] == "flowdroid_process_failed"


def test_exit_137_with_oom_text_is_confirmed_oom() -> None:
    diagnostics = flowdroid_runtime_diagnostics(
        {
            "stdout": "",
            "stderr": "java.lang.OutOfMemoryError: Java heap space",
            "timed_out": False,
            "exit_code": 137,
            "peak_rss_kb": 9_900,
            "memory_limit_kb": 10_000,
        },
        path_count=0,
    )
    assert diagnostics["exit_137_only"] is False
    assert diagnostics["oom"] is True
    assert diagnostics["oom_confirmed"] is True
    assert diagnostics["oom_evidence"] == {
        "text": True,
        "termination_state": False,
        "external_oom_kill": False,
        "near_memory_limit": True,
    }


def test_negative_return_code_records_signal_separately() -> None:
    diagnostics = flowdroid_runtime_diagnostics(
        {"stdout": "", "stderr": "", "timed_out": False, "exit_code": -9},
        path_count=0,
    )
    assert diagnostics["exit_code"] == -9
    assert diagnostics["signal"] == 9
    assert diagnostics["oom_confirmed"] is False


def test_non_aioobe_worker_failure_gets_solver_worker_phase() -> None:
    log = """\
[Thread-0] ERROR heros.solver.CountingThreadPoolExecutor - Worker thread execution failed
java.lang.RuntimeException: no active body present
        at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
[main] ERROR soot.jimple.infoflow.android.SetupApplication$InPlaceInfoflow - Exception during data flow analysis
"""
    diagnostics = flowdroid_runtime_diagnostics(
        {"stdout": "", "stderr": log, "timed_out": False, "exit_code": 0},
        path_count=0,
    )
    assert diagnostics["failure_phase"] == "solver_worker"


def test_aioobe_parser_text_occurrence_count_multiple_headers() -> None:
    """Multiple AIOOBE headers at the same site = text_occurrence_count > 1.

    Same exception can appear as 'Exception in thread', worker exception,
    and 'Caused by' — these are text occurrences, not distinct instances.
    """
    log = """\
java.lang.ArrayIndexOutOfBoundsException
        at soot.tagkit.AbstractHost.getOrComputeTag(AbstractHost.java:186)
Worker thread execution failed:
java.lang.ArrayIndexOutOfBoundsException
        at soot.tagkit.AbstractHost.getOrComputeTag(AbstractHost.java:186)
"""
    results = _parse_aioobe_stack_traces(log)
    assert len(results) == 1
    assert results[0]["text_occurrence_count"] == 2


# ── Real-command smoke tests ──
# These tests verify that _classify_flowdroid_result and flowdroid_runtime_diagnostics
# handle real process execution outcomes correctly, not just constructed dicts.


def test_smoke_classify_bad_jvm_flag() -> None:
    """Real command: java with invalid flag → exit_code=1, result_reliability='error'.

    This is the exact scenario from the P0 bug report:
    exit_code=1, stderr="Unrecognized option: --bad", result_reliability="error",
    but the old classifier returned ("complete", "complete").
    """
    import subprocess
    # Run java with an invalid flag — guaranteed exit_code=1 on any JVM
    proc = subprocess.run(
        ["java", "--bad-flag-that-does-not-exist"],
        capture_output=True, text=True, timeout=10, check=False,
    )
    assert proc.returncode != 0, "Expected non-zero exit code for bad JVM flag"
    result = {
        "exit_code": proc.returncode,
        "stdout": proc.stdout,
        "stderr": proc.stderr,
        "timed_out": False,
        "elapsed_ms": 100,
        "peak_rss_kb": None,
    }
    diagnostics = flowdroid_runtime_diagnostics(result, path_count=0)
    # Must classify as error, not complete
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "error", f"Expected error, got {status} for exit_code={proc.returncode}"
    assert coverage == "incomplete"
    assert diagnostics["result_reliability"] == "error"


def test_smoke_classify_java_version() -> None:
    """Real command: java -version → exit_code=0, result_reliability='complete'.

    A successful JVM invocation should classify as complete (zero paths, no errors).
    """
    import subprocess
    proc = subprocess.run(
        ["java", "-version"],
        capture_output=True, text=True, timeout=10, check=False,
    )
    assert proc.returncode == 0, "java -version should succeed"
    result = {
        "exit_code": proc.returncode,
        "stdout": proc.stdout,
        "stderr": proc.stderr,
        "timed_out": False,
        "elapsed_ms": 100,
        "peak_rss_kb": None,
    }
    diagnostics = flowdroid_runtime_diagnostics(result, path_count=0)
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "complete"
    assert coverage == "complete"


def test_smoke_classify_nonzero_exit_command() -> None:
    """Real command: bash -c 'exit 42' → exit_code=42, result_reliability='error'."""
    import subprocess
    proc = subprocess.run(
        ["bash", "-c", "exit 42"],
        capture_output=True, text=True, timeout=10, check=False,
    )
    assert proc.returncode == 42
    result = {
        "exit_code": proc.returncode,
        "stdout": proc.stdout,
        "stderr": proc.stderr,
        "timed_out": False,
        "elapsed_ms": 100,
        "peak_rss_kb": None,
    }
    diagnostics = flowdroid_runtime_diagnostics(result, path_count=0)
    status, coverage = _classify_flowdroid_result([], None, diagnostics)
    assert status == "error"
    assert coverage == "incomplete"
