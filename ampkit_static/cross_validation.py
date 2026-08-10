"""Cross-validation module for ampkit_static (Spec-006).

Cross-validation uses different-modalities to validate findings:
  - Tool ↔ Tool: AppShark and FlowDroid both report the same finding
    → judgment = "corroborated"
  - LLM → Tool: LLM finding has a tool-confirmed taint path
    → judgment = "tool_confirmed"
  - Tool findings: NOT validated by LLM (LLM is less precise than tools)
  - LLM findings without tool confirmation: judgment = "unconfirmed"

Key constraints:
  - Cross-validation does NOT delete findings (Judge iron rule)
  - LLM-origin findings are never sent back to the same modality for review
  - Each finding gets a cross_validation field, marked advisory_only
  - The pipeline implements tool↔tool cross-validation directly (not here)
  - This module provides the schema and compatibility layer for LLM-based
    advisory review (disabled by default, kept for backward compatibility)

Judgment values:
  - "corroborated": Multiple tools agree on the same finding
  - "tool_confirmed": LLM finding confirmed by tool-confirmed taint path
  - "unconfirmed": LLM finding without tool confirmation
  - "single_engine": Only one engine reports this finding
  - "agree": (legacy) LLM agrees the finding is real
  - "disagree": (legacy) LLM believes the finding is a false positive
  - "needs_context": (legacy) LLM needs more context to determine
"""
from __future__ import annotations

import json
import os
import re
import time
from pathlib import Path
from typing import Any

FINDING_SCHEMA_VERSION = "finding/v1"


def _stable_hash(*parts: str, length: int = 20) -> str:
    """Stable hash — same algorithm as pipeline.py."""
    import hashlib
    return hashlib.sha256("\0".join(parts).encode()).hexdigest()[:length]


# ─── Configuration ───


class CrossValidationConfig:
    """Configuration for cross-validation."""

    def __init__(
        self,
        *,
        enabled: bool = True,
        api: str = "anthropic",
        model: str = "glm-5.1",
        api_key: str | None = None,
        api_base: str | None = None,
        timeout_per_batch: int = 30,
        max_findings_per_batch: int = 5,
    ) -> None:
        self.enabled = enabled
        self.api = api
        self.model = model
        self.api_key = api_key
        self.api_base = api_base
        self.timeout_per_batch = timeout_per_batch
        self.max_findings_per_batch = max_findings_per_batch

    @classmethod
    def from_env(cls) -> CrossValidationConfig:
        # Auto-load .env (delegates to LLMConfig._load_dotenv)
        from ampkit_static.llm_adapter import LLMConfig
        LLMConfig._load_dotenv()
        return cls(
            enabled=os.environ.get("AMPKIT_CROSS_VALIDATION_ENABLED", "").lower() != "false",
            api=os.environ.get("AMPKIT_LLM_API", "anthropic"),
            model=os.environ.get("AMPKIT_LLM_MODEL") or os.environ.get("ANTHROPIC_DEFAULT_SONNET_MODEL") or os.environ.get("ANTHROPIC_DEFAULT_HAIKU_MODEL") or "glm-5.1",
            api_key=os.environ.get("AMPKIT_LLM_API_KEY") or os.environ.get("ANTHROPIC_API_KEY") or os.environ.get("ANTHROPIC_AUTH_TOKEN") or None,
            api_base=os.environ.get("AMPKIT_LLM_API_BASE") or os.environ.get("ANTHROPIC_BASE_URL") or None,
            timeout_per_batch=int(os.environ.get("AMPKIT_CROSS_VALIDATION_TIMEOUT", "30")),
            max_findings_per_batch=int(os.environ.get("AMPKIT_CROSS_VALIDATION_MAX_PER_BATCH", "5")),
        )


# ─── Prompt builders ───


def build_cross_validation_system_prompt() -> str:
    """System prompt for cross-validation."""
    return """You are an expert Android security reviewer performing cross-validation.
You are reviewing findings produced by automated analysis tools (semgrep/AppShark/FlowDroid/heuristic).
Your job is to provide a semantic opinion about whether each finding appears
consistent with the supplied evidence. Your opinion is advisory: it cannot
change the tool-owned verdict, confidence, source, sink, or data-flow witness.

For each finding, provide:
1. judgment: "agree" | "disagree" | "needs_context"
2. reasoning: brief explanation of your judgment
3. confidence: "high" | "medium" | "low"

Judgment criteria:
- "agree": The finding describes a real vulnerability with correct source/sink
- "disagree": The finding is a false positive (no real vulnerability, incorrect flow)
- "needs_context": You need more context (deeper source code) to determine

Respond with valid JSON:
```json
{
  "validations": [
    {
      "finding_id": "...",
      "judgment": "agree|disagree|needs_context",
      "reasoning": "...",
      "confidence": "high|medium|low"
    }
  ]
}
```
Do NOT include explanations outside the JSON."""


def build_cross_validation_prompt(
    findings_batch: list[dict[str, Any]],
    source_snippets: dict[str, str] | None = None,
) -> str:
    """Build user prompt for cross-validating a batch of findings."""
    parts = ["Review these security findings and determine if each is real or a false positive:\n"]

    for i, f in enumerate(findings_batch, 1):
        finding_summary = f"Finding {i}:\n"
        finding_summary += f"  - ID: {f.get('finding_id', '?')}\n"
        finding_summary += f"  - Scenario: {f.get('scenario_id', '?')}\n"
        finding_summary += f"  - Verdict: {f.get('verdict', '?')}\n"
        finding_summary += f"  - Evidence: {f.get('evidence_level', '?')}\n"
        finding_summary += f"  - Title: {f.get('title', '?')}\n"

        # Source location
        source = f.get("source") or {}
        display = source.get("display") or {}
        if isinstance(display, dict) and display.get("path"):
            finding_summary += f"  - Source: {display.get('path')}:{display.get('line')}\n"

        # Sink location
        sink = f.get("sink") or {}
        sink_display = sink.get("display") or {}
        if isinstance(sink_display, dict) and sink_display.get("path"):
            finding_summary += f"  - Sink: {sink_display.get('path')}:{sink_display.get('line')}\n"
        sink_method = sink.get("method_signature") or ""
        if sink_method:
            finding_summary += f"  - Sink method: {sink_method}\n"

        # Guard status
        guard = f.get("guard") or {}
        guard_status = guard.get("status") or ""
        finding_summary += f"  - Guard: {guard_status}\n"

        # Engines
        engines = f.get("engines") or []
        if engines:
            finding_summary += f"  - Engines: {engines}\n"

        # Source code snippet if available
        if source_snippets and isinstance(display, dict) and display.get("path"):
            snippet = source_snippets.get(display.get("path"), "")
            if snippet:
                # Extract relevant lines around the source
                lines = snippet.split("\n")
                src_line = display.get("line", 0)
                start = max(0, src_line - 5)
                end = min(len(lines), src_line + 10)
                snippet_text = "\n".join(f"    {j+1}: {l}" for j, l in enumerate(lines[start:end], start+1))
                finding_summary += f"  - Source snippet:\n{snippet_text}\n"

        parts.append(finding_summary)

    parts.append("\nFor each finding, provide your judgment (agree/disagree/needs_context).")
    return "\n".join(parts)


# ─── Response parsing ───


def parse_cross_validation_response(raw_response: str | None) -> list[dict[str, Any]]:
    """Parse cross-validation response into structured validations."""
    if not raw_response:
        return []

    # Strip markdown fences
    json_text = raw_response
    fence_match = re.search(r"```(?:json)?\s*\n(.*?)\n```", raw_response, re.S)
    if fence_match:
        json_text = fence_match.group(1)

    try:
        data = json.loads(json_text)
    except json.JSONDecodeError:
        brace_match = re.search(r"\{[\s\S]*\}", raw_response)
        if brace_match:
            try:
                data = json.loads(brace_match.group())
            except json.JSONDecodeError:
                return []
        else:
            return []

    validations = data.get("validations") or []
    if not isinstance(validations, list):
        return []

    result = []
    for v in validations:
        if not isinstance(v, dict):
            continue
        judgment = v.get("judgment", "needs_context")
        if judgment not in ("agree", "disagree", "needs_context"):
            judgment = "needs_context"
        result.append({
            "finding_id": v.get("finding_id", ""),
            "judgment": judgment,
            "reasoning": v.get("reasoning", ""),
            "confidence": v.get("confidence", "medium"),
        })
    return result


# ─── Main cross-validation orchestration ───


def apply_cross_validation(
    findings: list[dict[str, Any]],
    validations: list[dict[str, Any]],
) -> list[dict[str, Any]]:
    """Apply cross-validation results to findings.

    Rules (Spec-006):
      - Cross-validation does NOT delete findings
      - Each finding gets a cross_validation field
      - LLM opinion is advisory and never mutates finding confidence/verdict
    """
    # Build a map of finding_id → validation
    validation_map: dict[str, dict[str, Any]] = {}
    for v in validations:
        fid = v.get("finding_id", "")
        if fid:
            validation_map[fid] = v

    for f in findings:
        fid = f.get("finding_id", "")
        v = validation_map.get(fid)

        if v:
            judgment = v.get("judgment", "needs_context")
            reasoning = v.get("reasoning", "")
            llm_confidence = v.get("confidence", "medium")

            f["cross_validation"] = {
                "judgment": judgment,
                "reasoning": reasoning,
                "confidence": llm_confidence,
                "model_used": "",  # filled by caller
                "advisory_only": True,
            }
        else:
            # No validation for this finding — mark as not validated
            f["cross_validation"] = {
                "judgment": "not_validated",
                "reasoning": "Not included in cross-validation batch",
                "confidence": "n/a",
                "advisory_only": True,
            }

    return findings


def collect_source_snippets(
    sources: Path | None,
    findings: list[dict[str, Any]],
    *,
    max_bytes: int = 100_000,
) -> dict[str, str]:
    """Collect source code snippets relevant to findings for cross-validation.

    Returns dict of relative_path → full file content.
    """
    if not sources or not sources.is_dir():
        return {}

    # Collect unique file paths from findings
    file_paths: set[str] = set()
    for f in findings:
        source = f.get("source") or {}
        display = source.get("display") or {}
        if isinstance(display, dict) and display.get("path"):
            file_paths.add(display.get("path"))
        sink = f.get("sink") or {}
        sink_display = sink.get("display") or {}
        if isinstance(sink_display, dict) and sink_display.get("path"):
            file_paths.add(sink_display.get("path"))

    snippets: dict[str, str] = {}
    total_bytes = 0
    for rel_path in sorted(file_paths):
        full_path = sources / rel_path
        if not full_path.is_file():
            continue
        try:
            content = full_path.read_text(encoding="utf-8", errors="replace")
        except OSError:
            continue
        if total_bytes + len(content) > max_bytes:
            content = content[:max_bytes - total_bytes] + "\n// truncated"
            snippets[rel_path] = content
            break
        snippets[rel_path] = content
        total_bytes += len(content)

    return snippets


def run_cross_validation(
    *,
    findings: list[dict[str, Any]],
    sources: Path | None,
    artifact_sha: str,
    config: CrossValidationConfig | None = None,
    llm_adapter_config: Any | None = None,
    stage_dir: Path | None = None,
) -> tuple[dict[str, Any], list[dict[str, Any]]]:
    """Run cross-validation on a batch of findings.

    Returns:
      (stage_result, validated_findings) — validated_findings are the same
      findings with cross_validation fields added.
    """
    if config is None:
        config = CrossValidationConfig.from_env()

    started = time.monotonic()

    if not config.enabled:
        # Mark all findings as not validated
        for f in findings:
            f["cross_validation"] = {
                "judgment": "disabled",
                "reasoning": "Cross-validation disabled",
                "confidence": "n/a",
                "advisory_only": True,
            }
        return (
            {"stage": "cross_validation", "status": "disabled", "coverage": "not_applicable",
             "elapsed_ms": 0, "errors": [], "validated_count": len(findings),
             "producer": {"name": "cross_validation", "model": config.model, "api": config.api}},
            findings,
        )

    if not findings:
        return (
            {"stage": "cross_validation", "status": "complete", "coverage": "complete",
             "elapsed_ms": 0, "errors": [], "validated_count": 0,
             "producer": {"name": "cross_validation", "model": config.model, "api": config.api}},
            findings,
        )

    llm_evidence_levels = {"static_llm_analysis", "llm_gap_analysis"}
    eligible_findings = [
        finding
        for finding in findings
        if finding.get("evidence_level") not in llm_evidence_levels
        and not set(finding.get("engines") or []).issubset({"llm", "llm_gap"})
    ]
    excluded_findings = [
        finding for finding in findings if finding not in eligible_findings
    ]
    for finding in excluded_findings:
        finding["cross_validation"] = {
            "judgment": "not_applicable",
            "reasoning": "LLM-origin evidence cannot be independently validated by the same LLM modality",
            "confidence": "n/a",
            "advisory_only": True,
        }
    if not eligible_findings:
        return (
            {"stage": "cross_validation", "status": "complete", "coverage": "not_applicable",
             "elapsed_ms": round((time.monotonic() - started) * 1000), "errors": [],
             "validated_count": 0, "excluded_llm_origin_count": len(excluded_findings),
             "producer": {"name": "cross_validation", "model": config.model, "api": config.api}},
            findings,
        )

    # Import LLM adapter for calling the LLM
    from ampkit_static.llm_adapter import LLMConfig, call_llm

    llm_config = llm_adapter_config or LLMConfig(
        enabled=True, api=config.api, model=config.model,
        api_key=config.api_key, api_base=config.api_base,
        timeout=config.timeout_per_batch,
    )

    # Collect source snippets for validation context
    source_snippets = collect_source_snippets(sources, eligible_findings)

    # Process findings in batches
    all_validations: list[dict[str, Any]] = []
    batch_size = config.max_findings_per_batch
    batches = [
        eligible_findings[i:i + batch_size]
        for i in range(0, len(eligible_findings), batch_size)
    ]

    batch_count = 0
    for batch in batches:
        system_prompt = build_cross_validation_system_prompt()
        user_prompt = build_cross_validation_prompt(batch, source_snippets)

        llm_result = call_llm(
            user_prompt, llm_config,
            system_prompt=system_prompt,
            timeout_seconds=config.timeout_per_batch,
        )

        if llm_result["status"] == "complete":
            raw_response = llm_result.get("response")
            validations = parse_cross_validation_response(raw_response)
            all_validations.extend(validations)
            batch_count += 1
        elif llm_result["status"] in ("error", "timeout"):
            # Skip this batch — mark findings as not validated
            for f in batch:
                f["cross_validation"] = {
                    "judgment": "needs_context",
                    "reasoning": f"Cross-validation LLM call failed: {llm_result.get('error', 'unknown')}",
                    "confidence": "n/a",
                    "advisory_only": True,
                }
        else:
            for f in batch:
                f["cross_validation"] = {
                    "judgment": "needs_context",
                    "reasoning": "Cross-validation unavailable",
                    "confidence": "n/a",
                    "advisory_only": True,
                }

    elapsed_ms = round((time.monotonic() - started) * 1000)

    # Apply validations to findings
    apply_cross_validation(eligible_findings, all_validations)
    validated = findings

    # Fill model_used in cross_validation fields
    for f in validated:
        cv = f.get("cross_validation") or {}
        cv["model_used"] = config.model

    # Calculate coverage stats
    agree_count = sum(1 for f in validated if f.get("cross_validation", {}).get("judgment") == "agree")
    disagree_count = sum(1 for f in validated if f.get("cross_validation", {}).get("judgment") == "disagree")
    coverage_pct = len(all_validations) / max(1, len(eligible_findings)) * 100

    # Write stage artifacts
    if stage_dir:
        stage_dir.mkdir(parents=True, exist_ok=True)
        (stage_dir / "validations.json").write_text(
            json.dumps(all_validations, ensure_ascii=False, indent=2),
            encoding="utf-8",
        )

    return (
        {"stage": "cross_validation", "status": "complete",
         "coverage": "complete" if coverage_pct >= 80 else "degraded",
         "elapsed_ms": elapsed_ms, "errors": [],
         "validated_count": len(all_validations),
         "eligible_count": len(eligible_findings),
         "excluded_llm_origin_count": len(excluded_findings),
         "agree_count": agree_count, "disagree_count": disagree_count,
         "coverage_pct": round(coverage_pct, 1),
         "producer": {"name": "cross_validation", "model": config.model, "api": config.api}},
        validated,
    )
