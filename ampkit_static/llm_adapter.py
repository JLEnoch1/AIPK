"""LLM engine adapter for ampkit_static.

Integrates an LLM (Claude, GPT, or OpenAI-compatible API) as a bounded
semantic reviewer of deterministic source/sink/path evidence.

The adapter:
  - Accepts the JADX decompiled source tree and scenario config
  - Calls an LLM per scenario with structured prompts
  - Parses LLM JSON responses into FindingEnvelope-compatible findings
  - Runs independently: failures do not block other engines
  - Has configurable timeout (default 60s per scenario)
  - Produces review records in the legacy finding envelope; pipeline.py keeps
    them outside the finding UNION and attaches them as non-authoritative review

Configuration (env vars / CLI flags):
  - AMPKIT_LLM_API:  "anthropic" | "openai" | "openai-compatible" (default: anthropic)
  - AMPKIT_LLM_MODEL: model string (default: glm-5.1)
  - AMPKIT_LLM_API_KEY: API key (or provider-specific env var)
  - AMPKIT_LLM_TIMEOUT: per-scenario timeout seconds (default: 60)
  - AMPKIT_LLM_MAX_CONCURRENCY: max parallel scenario calls (default: 3)
  - AMPKIT_LLM_ENABLED: "true" | "false" (default: true when adapter is invoked)
"""
from __future__ import annotations

import json
import os
import re
import sys
import time
from collections.abc import Callable
from pathlib import Path
from typing import Any

# finding_id 的稳定哈希——单一事实源 = stages/infra.stable_hash（2026-10-28
# 去重轮：原本地副本与 infra 算法逐字节一致，finding_id 进 findings.json 且被
# golden 钉住，去重以算法恒等为前提，零行为变化）。infra 是纯 stdlib 叶子
# 模块，顶层导入无环。
from ampkit_static.stages.infra import stable_hash as _stable_hash


def _log_llm_progress(message: str) -> None:
    """Print a progress message to stderr for LLM analysis stages."""
    print(f"[ampkit:llm] {message}", file=sys.stderr, flush=True)

ROOT = Path(__file__).resolve().parent.parent

# ─── Schema version shared with pipeline.py ───
FINDING_SCHEMA_VERSION = "finding/v1"

# LLM guard review mirrors the scenario-specific obligations used by the
# deterministic guard evaluators.  The LLM may assess these obligations, but it
# cannot prove them: downstream code must keep the result at seen_not_proven
# until a structural/control-flow evaluator succeeds.
LLM_GUARD_OBLIGATIONS: dict[str, tuple[str, ...]] = {
    "android.deeplink-webview": (
        "same_tainted_value",
        "https_allowlist",
        "host_allowlist",
        "fail_closed",
        "dominates_sink",
        "not_reassigned",
    ),
    "android.intent-redirect": (
        "same_tainted_value",
        "guard_seen",
        "guard_result_controls_branch",
        "fail_closed",
        "allowlist_not_attacker_controlled",
        "guard_dominates_sink",
    ),
    "android.provider-risk": (
        "same_tainted_value",
        "guard_seen",
        "guard_result_controls_branch",
        "fail_closed",
        "authorization_not_attacker_controlled",
        "guard_dominates_sink",
    ),
}


def _guard_obligation_prompt(scenario_id: str) -> str:
    """Return the exact proof obligations the LLM must assess."""
    obligations = LLM_GUARD_OBLIGATIONS.get(scenario_id, ())
    if not obligations:
        return (
            "This scenario has no configured formal guard policy. Do not claim "
            "that a guard is proven; report guard_seen and limitations only."
        )
    return (
        "Assess every configured guard proof obligation independently: "
        + ", ".join(obligations)
        + ". For each one return {\"satisfied\": true|false, "
        "\"evidence\": \"exact code/control-flow reason\"}. Missing or uncertain "
        "obligations must be false. An LLM assessment is never formal proof."
    )


def _normalize_llm_guard_analysis(
    item: dict[str, Any],
    scenario_id: str,
) -> dict[str, Any]:
    """Normalize structured and legacy LLM guard output.

    v2: LLM guard assessment is now a first-class evidence source.
    When the LLM evaluates all proof obligations as satisfied and provides
    evidence for each, the guard assessment is marked as proven at the
    `llm_semantic` authority level. This is lower than `formal_evaluator`
    (regex-based guard_evaluator) but higher than `regex_heuristic`.

    The assessment_method hierarchy:
      - formal_evaluator: regex guard_evaluator (highest authority)
      - llm_semantic: LLM semantic guard assessment (second authority)
      - regex_heuristic: regex pattern matching (lowest authority)

    Legacy responses only contain guard_found. They remain accepted for
    compatibility, but can never satisfy any proof obligation or suppress
    a finding.
    """
    analysis = item.get("guard_analysis")
    if not isinstance(analysis, dict):
        analysis = {}
    raw_obligations = analysis.get("proof_obligations")
    if not isinstance(raw_obligations, dict):
        raw_obligations = {}

    guard_seen = analysis.get("guard_seen")
    if not isinstance(guard_seen, bool):
        guard_seen = item.get("guard_found") is True

    normalized: dict[str, bool] = {}
    evidence: dict[str, str] = {}
    for name in LLM_GUARD_OBLIGATIONS.get(scenario_id, ()):
        raw = raw_obligations.get(name)
        if isinstance(raw, dict):
            # Require the literal JSON boolean true. Truthy strings such as
            # "yes" are intentionally not accepted as evidence.
            normalized[name] = raw.get("satisfied") is True
            evidence[name] = str(raw.get("evidence") or "")
        else:
            normalized[name] = raw is True
            evidence[name] = ""

    all_claimed_satisfied = bool(normalized) and all(normalized.values())
    # LLM semantic assessment: all obligations claimed satisfied with evidence.
    # This is a semantic opinion, NOT a formal proof. It must never bypass the
    # structural guard_evaluator (which uses regex/control-flow analysis).
    # The `llm_proven` field is retained for auditability, but it does NOT
    # satisfy the formal_evaluator_required gate — that must always be True
    # until the deterministic guard_evaluator succeeds.
    has_evidence_for_all = bool(normalized) and all(
        evidence.get(name, "").strip() for name in normalized
    )
    llm_proven = all_claimed_satisfied and has_evidence_for_all

    description = (
        analysis.get("description")
        or item.get("guard_description")
        or ""
    )
    limitations = analysis.get("limitations") or []
    if isinstance(limitations, str):
        limitations = [limitations]
    elif not isinstance(limitations, list):
        limitations = []

    # Determine status based on LLM assessment.
    # Even when LLM claims all obligations are satisfied (llm_proven), the
    # status is seen_not_proven — LLM's assessment is a semantic opinion,
    # not a formal control-flow proof. The formal_evaluator must independently
    # confirm before a finding can be suppressed.
    if llm_proven:
        status = "seen_not_proven"  # LLM thinks guard is effective, but not formally proven
    elif guard_seen:
        status = "seen_not_proven"
    else:
        status = "not_seen"

    return {
        "status": status,
        "guard_seen": guard_seen,
        "proof_obligations": normalized,
        "obligation_evidence": evidence,
        "all_obligations_claimed_satisfied": all_claimed_satisfied,
        "description": str(description),
        "limitations": [str(value) for value in limitations],
        "proven": False,  # LLM can never formally prove a guard — only the structural evaluator can
        "llm_semantic_proven": llm_proven,  # retained for audit: LLM's semantic opinion
        "assessment_method": "llm_semantic",
        "formal_evaluator_required": True,  # ALWAYS True — LLM cannot substitute for formal evaluator
    }


def _extract_guard_assessment(item: dict[str, Any]) -> dict[str, Any]:
    """Extract the guard_assessment field from LLM output (REQ-015).

    The guard_assessment is an advisory-only field:
      - source = "llm_advisory" (never "formal_evaluator")
      - assessment: "fail_closed" | "bypassable" | "not_seen"
      - reasoning: human-readable explanation
      - confidence: "high" | "medium" | "low"

    This field appears in finding.extensions.llm_analysis.guard_assessment.
    It does NOT participate in verdict computation (DEC-027, REQ-015).
    The formal_evaluator in guard_evaluators.py is the only authority for
    guard suppression.

    If the LLM doesn't provide guard_assessment, we derive it from
    the legacy guard_analysis field as a fallback.
    """
    ga = item.get("guard_assessment")
    if isinstance(ga, dict) and ga.get("assessment"):
        # Direct extraction from new-style LLM output
        return {
            "source": "llm_advisory",
            "assessment": ga.get("assessment", "not_seen"),
            "reasoning": str(ga.get("reasoning", "")),
            "confidence": ga.get("confidence", "low"),
        }

    # Fallback: derive from legacy guard_analysis
    guard_analysis = item.get("guard_analysis") or {}
    guard_seen = guard_analysis.get("guard_seen")
    if not isinstance(guard_seen, bool):
        guard_seen = item.get("guard_found") is True

    if guard_seen:
        # Check if obligations are satisfied
        obligations = guard_analysis.get("proof_obligations") or {}
        all_satisfied = all(
            isinstance(v, dict) and v.get("satisfied") is True
            for v in obligations.values()
        ) if obligations else False

        assessment = "fail_closed" if all_satisfied else "bypassable"
        confidence = "medium" if all_satisfied else "low"
        reasoning = guard_analysis.get("description", "derived from legacy guard_analysis")
    else:
        assessment = "not_seen"
        confidence = "low"
        reasoning = "no guard detected in LLM analysis"

    return {
        "source": "llm_advisory",
        "assessment": assessment,
        "reasoning": str(reasoning),
        "confidence": confidence,
    }


# ─── Configuration ───


class LLMConfig:
    """Configuration for the LLM engine adapter."""

    def __init__(
        self,
        *,
        enabled: bool = True,
        api: str = "anthropic",
        model: str = "glm-5.1",
        api_key: str | None = None,
        api_base: str | None = None,
        timeout: int = 60,
        max_concurrency: int = 3,
        max_source_bytes: int = 512_000,
    ) -> None:
        self.enabled = enabled
        self.api = api
        self.model = model
        self.api_key = api_key
        self.api_base = api_base
        self.timeout = timeout
        self.max_concurrency = max_concurrency
        self.max_source_bytes = max_source_bytes

    @classmethod
    def _load_dotenv(cls) -> None:
        """Load .env file from project root if python-dotenv is available.

        Searches upward from this file's directory until a .env file is found.
        Does NOT override existing environment variables (dotenv default behaviour).
        """
        try:
            from dotenv import load_dotenv
            project_root = Path(__file__).resolve().parent.parent
            env_path = project_root / ".env"
            if env_path.is_file():
                load_dotenv(env_path, override=False)
        except ImportError:
            pass  # python-dotenv not installed — rely on env vars only

    @classmethod
    def from_env(cls) -> LLMConfig:
        """Load config from environment variables (auto-loads .env first)."""
        cls._load_dotenv()
        enabled = os.environ.get("AMPKIT_LLM_ENABLED", "").lower() != "false"
        api = os.environ.get("AMPKIT_LLM_API", "anthropic")
        model = (
            os.environ.get("AMPKIT_LLM_MODEL")
            or os.environ.get("ANTHROPIC_DEFAULT_SONNET_MODEL")
            or os.environ.get("ANTHROPIC_DEFAULT_HAIKU_MODEL")
            or "glm-5.1"
        )
        timeout = int(os.environ.get("AMPKIT_LLM_TIMEOUT", "60"))
        concurrency = int(os.environ.get("AMPKIT_LLM_MAX_CONCURRENCY", "3"))
        # Provider-specific API key env vars (fallback chain)
        api_key = (
            os.environ.get("AMPKIT_LLM_API_KEY")
            or os.environ.get("ANTHROPIC_API_KEY")
            or os.environ.get("ANTHROPIC_AUTH_TOKEN")
            or os.environ.get("OPENAI_API_KEY")
            or None
        )
        api_base = (
            os.environ.get("AMPKIT_LLM_API_BASE")
            or os.environ.get("OPENAI_API_BASE")
            or os.environ.get("ANTHROPIC_BASE_URL")
            or None
        )
        return cls(
            enabled=enabled,
            api=api,
            model=model,
            api_key=api_key,
            api_base=api_base,
            timeout=timeout,
            max_concurrency=concurrency,
        )


# ─── Source code collection ───


def collect_source_files(
    sources: Path | None,
    scenario: Any,
    *,
    max_bytes: int = 512_000,
    intermediate_context: dict[str, Any] | None = None,
    manifest_facts: dict[str, Any] | None = None,
) -> list[dict[str, Any]]:
    """Collect relevant Java source files for a scenario's LLM analysis.

    Strategy:
      - If scenario has semgrep_required_kinds, find files matching those patterns
      - If scenario is heuristic-only, find files matching heuristic patterns
      - If no specific patterns, collect all .java files (truncated to max_bytes)

    Returns a list of dicts: {path, content, relative_path}
    """
    if not sources or not sources.is_dir():
        return []

    all_java = sorted(sources.rglob("*.java"))
    if not all_java:
        return []

    # Determine which source files are relevant based on scenario config
    semgrep_kinds = scenario.selector_semgrep_required_kinds if hasattr(scenario, "selector_semgrep_required_kinds") else []
    guard_config = scenario.guard_config if hasattr(scenario, "guard_config") else {}
    sink_sig = guard_config.get("sink_method_signature", "")

    # Priority patterns from scenario config
    priority_patterns: list[str] = []
    if "source" in semgrep_kinds:
        # Patterns for source entry points
        priority_patterns.extend([
            r"getIntent\(\)", r"getExtras\(\)", r"getData\(\)",
            r"getStringExtra\(", r"getDataString\(",
            r"Uri\.parse\(", r"getIntent\(\)\.getData\(\)",
        ])
    if "sink" in semgrep_kinds:
        # Patterns for sink API calls
        priority_patterns.extend([
            r"loadUrl\(", r"startActivity\(",
            r"evaluateJavascript\(", r"loadData\(",
        ])
    if sink_sig:
        # Extract method name from Jimple signature
        method_match = re.search(r"\b(\w+)\(", sink_sig)
        if method_match:
            priority_patterns.append(method_match.group(1) + r"\(")

    # Heuristic patterns for code-security scenarios
    heuristic_kinds = []
    if hasattr(scenario, "heuristic_verdict_map"):
        heuristic_kinds = list(scenario.heuristic_verdict_map.keys())
    for kind in heuristic_kinds:
        if kind in ("hardcoded-key", "hardcoded-aes-key"):
            priority_patterns.extend([r"AES_KEY|SECRET_KEY|PRIVATE_KEY", r"SecretKeySpec\("])
        elif kind == "hardcoded-rsa-key":
            priority_patterns.extend([r"KeyFactory\.getInstance\(\"RSA\"\)", r"X509EncodedKeySpec\(", r"PKCS8EncodedKeySpec\("])
        elif kind == "plaintext-credential":
            priority_patterns.extend([r"password\s*=", r"Password\("])
        elif kind == "sql-concat":
            priority_patterns.extend([r"rawQuery\(", r"execSQL\("])
        elif kind == "log-sensitive":
            priority_patterns.extend([r"Log\.\w+\(", r" Timber\.\w+\("])
        elif kind == "http-communication":
            priority_patterns.extend([r"HttpURLConnection", r"OkHttpClient"])
        elif kind == "weak-algorithm":
            priority_patterns.extend([r"MessageDigest\.getInstance\(", r"Cipher\.getInstance\(", r"KeyGenerator\.getInstance\("])
        elif kind == "ecb-mode":
            priority_patterns.extend([r"ECB"])
        elif kind == "hardcoded-iv":
            priority_patterns.extend([r"IvParameterSpec\("])
        elif kind == "insecure-random":
            priority_patterns.extend([r"new Random\(\)", r"java\.util\.Random"])
        elif kind == "weak-key-derivation":
            priority_patterns.extend([r"PBEKeySpec\(", r"PBKDF2"])
        elif kind == "trust-all-certs":
            priority_patterns.extend([r"checkServerTrusted", r"X509TrustManager", r"getAcceptedIssuers"])
        elif kind == "allow-all-hostname":
            priority_patterns.extend([r"HostnameVerifier", r"ALLOW_ALL"])
        elif kind == "hardcoded-http-endpoint":
            priority_patterns.extend([r"http://"])
        elif kind in ("world-readable", "world-writable"):
            priority_patterns.extend([r"MODE_WORLD_READABLE", r"MODE_WORLD_WRITEABLE"])
        elif kind == "external-storage-write":
            priority_patterns.extend([r"getExternalStorageDirectory", r"getExternalFilesDir"])
        elif kind == "external-storage-sensitive":
            priority_patterns.extend([r"getExternalStorageDirectory", r"password|token|secret"])
        elif kind == "external-database":
            priority_patterns.extend([r"openOrCreateDatabase", r"SQLiteDatabase"])
        elif kind == "db-hardcoded-password":
            priority_patterns.extend([r"openOrCreateDatabase", r"openDatabase"])
        elif kind == "crash-report-sensitive":
            priority_patterns.extend([r"ACRA", r"FirebaseCrashlytics", r"CrashReport"])
        elif kind == "network-security-config":
            priority_patterns.extend([r"NetworkSecurityConfig", r"cleartextTrafficPermitted"])
        elif kind == "task_hijacking_risk":
            priority_patterns.extend([r"launchMode", r"taskAffinity", r"singleTask"])
        elif kind == "normal_protection_permission":
            priority_patterns.extend([r"protectionLevel", r"normal"])
        elif kind == "unprotected-export":
            priority_patterns.extend([r"exported", r"onBind"])
        elif kind in ("file-access", "universal-file-access"):
            priority_patterns.extend([r"setAllowFileAccess", r"setAllowUniversalAccessFromFileURLs"])
        elif kind == "url-bypass":
            priority_patterns.extend([r"loadUrl", r"contains\(", r"indexOf\("])
        elif kind == "mixed-content":
            priority_patterns.extend([r"setMixedContentMode", r"MIXED_CONTENT"])
        elif kind == "device-fingerprint":
            priority_patterns.extend([r"getDeviceId", r"android_id", r"getIMEI", r"getOAID"])
        elif kind == "excessive-data-collection":
            priority_patterns.extend([r"getLastKnownLocation", r"getConnectionInfo", r"CONTENT_URI"])
        elif kind == "contacts-access":
            priority_patterns.extend([r"ContactsContract"])
        elif kind == "sms-access":
            priority_patterns.extend([r"Telephony\.Sms", r"SmsManager"])
        elif kind == "location-access":
            priority_patterns.extend([r"requestLocationUpdates", r"FusedLocationProviderClient"])
        elif kind == "sdk-fingerprint":
            priority_patterns.extend([r"com\.umeng", r"com\.tencent\.bugly", r"com\.bytedance\.sdk"])
        elif kind == "sdk-data-collection":
            priority_patterns.extend([r"trackEvent", r"logEvent", r"collectDeviceId", r"getOAID"])
        elif kind == "sdk-hardcoded-key":
            priority_patterns.extend([r"setApiKey\(", r"setAppKey\(", r"setAppSecret\("])
        elif kind == "root-detection":
            priority_patterns.extend([r"Superuser\.apk", r"/su\b", r"RootBeer", r"SafetyNet", r"PlayIntegrity"])
        elif kind == "debug-detection":
            priority_patterns.extend([r"isDebuggerConnected", r"FLAG_DEBUGGABLE"])
        elif kind == "flag-secure":
            priority_patterns.extend([r"FLAG_SECURE"])
        elif kind == "biometric-fallback":
            priority_patterns.extend([r"setDeviceCredentialAllowed", r"BiometricPrompt"])
        elif kind == "emulator-detection":
            priority_patterns.extend([r"goldfish", r"ranchu", r"generic", r"Emulator"])

    # Exact files already identified by deterministic engines must win over
    # regex-based discovery.  This is especially important when FlowDroid has
    # no path: the Semgrep anchors are then the only bounded source context.
    context_anchor_paths: set[str] = set()
    for fact in (intermediate_context or {}).get("semgrep_facts") or []:
        anchor = fact.get("anchor") or {}
        path = str(anchor.get("path") or anchor.get("file") or "").strip()
        if path:
            context_anchor_paths.add(path.replace("\\", "/").lstrip("./"))
    manifest_package = str((manifest_facts or {}).get("package") or "").strip()
    for component in (
        (manifest_facts or {}).get("exported_components") or []
    )[:50]:
        if component.get("exported") is False:
            continue
        class_name = str(component.get("name") or "").strip()
        if not class_name:
            continue
        if class_name.startswith(".") and manifest_package:
            class_name = manifest_package + class_name
        elif "." not in class_name and manifest_package:
            class_name = manifest_package + "." + class_name
        outer_class = class_name.split("$", 1)[0]
        context_anchor_paths.add(outer_class.replace(".", "/") + ".java")

    # Read and classify files in a single pass (avoid double I/O)
    anchored: list[tuple[Path, str, str]] = []
    relevant: list[tuple[Path, str, str]] = []  # (path, content, relative_path)
    other: list[tuple[Path, str, str]] = []

    for java_file in all_java:
        try:
            text = java_file.read_text(encoding="utf-8", errors="replace")
        except OSError:
            continue
        rel_path = str(java_file.relative_to(sources)) if sources else str(java_file)
        normalized_rel = rel_path.replace("\\", "/")
        is_context_anchor = any(
            normalized_rel == anchor_path
            or normalized_rel.endswith("/" + anchor_path)
            or anchor_path.endswith("/" + normalized_rel)
            for anchor_path in context_anchor_paths
        )
        if is_context_anchor:
            anchored.append((java_file, text, rel_path))
        elif priority_patterns and any(re.search(p, text) for p in priority_patterns):
            relevant.append((java_file, text, rel_path))
        else:
            other.append((java_file, text, rel_path))

    # Build output, prioritizing relevant files
    total_bytes = 0
    result: list[dict[str, Any]] = []
    for java_file, content, rel_path in anchored + relevant + other[:20]:  # limit non-relevant to 20 files
        # Truncate very large files
        if len(content) > 64_000:
            content = content[:64_000] + "\n// ... truncated"
        if total_bytes + len(content) > max_bytes:
            # Remaining budget
            remaining = max_bytes - total_bytes
            if remaining > 2000:
                content = content[:remaining] + "\n// ... truncated due to budget"
                result.append({"path": str(java_file), "content": content, "relative_path": rel_path})
            break
        total_bytes += len(content)
        result.append({"path": str(java_file), "content": content, "relative_path": rel_path})

    return result


# ─── Merged view construction (CHA + JADX path slice) ───


def build_merged_view(
    sources: Path | None,
    scenario: Any,
    *,
    callgraph_edges_path: Path | None = None,
    callgraph_edges: dict[str, set[str]] | None = None,
    manifest_facts: dict[str, Any] | None = None,
    intermediate_context: dict[str, Any] | None = None,
    max_bytes: int = 15_000,
    method_names_by_class: dict[str, frozenset[str]] | None = None,
    source_by_class: dict[str, Path] | None = None,
) -> dict[str, Any]:
    """Build a text merged view for LLM: callgraph edge annotations + JADX method bodies.

    This replaces collect_structured_context() as the primary LLM input format
    for the new default pipeline (CHA + LLM + verify). The merged view provides:
    1. Callgraph method list with edge annotations (~3-8KB) — which methods
       call which, sourced from cha_exporter JSONL
    2. JADX per-method code snippets (~5-10KB) — Java source for methods
       that appear in the callgraph or are guard-relevant

    The merged view is more compact and focused than the old approach of
    feeding 512KB of raw Java source or 50KB of Jimple IR. It gives the
    LLM exactly the structural (callgraph) + semantic (Java source) context
    it needs to:
    - Trace source→sink reachability via the callgraph
    - Assess guard semantics from the actual Java source
    - Produce structured method signatures for callgraph verification

    Token budget: max_bytes defaults to 15,000 bytes (~4K tokens).

    Args:
        sources: JADX decompiled source tree root.
        scenario: ScenarioConfig for the current scenario.
        callgraph_edges_path: Path to callgraph_edges.jsonl from cha_exporter.
            Ignored when callgraph_edges is provided (pre-loaded).
        callgraph_edges: Pre-loaded callgraph adjacency dict. When provided,
            skips JSONL loading (avoids redundant 1.1GB reads per scenario).
        manifest_facts: Manifest analysis results.
        intermediate_context: Semgrep/selector facts.
        max_bytes: Maximum output size in bytes.
        method_names_by_class: Pre-built class→method-names index from
            _build_method_names_by_class(). When provided, enables O(1) class-
            scoped method lookup in _extract_java_methods instead of the legacy
            O(N*M) scan. Built once in run_llm_multi_scenario and shared.
        source_by_class: Pre-built class→Path index from _build_source_by_class().
            When provided, avoids rglob("*.java") per scenario.

    Returns:
        Dict with:
          - merged_text: The assembled merged view text
          - jadx_methods: Set of method signatures extracted from JADX
          - merged_bytes: Actual output size
          - source: "merged_view" (for downstream routing)
    """
    # ── 1. Load or reuse callgraph edges ──
    _t_bmv = time.monotonic()
    _log_llm_progress(
        f"merged_view: {_get_scenario_id(scenario)} — start "
        f"(preloaded={callgraph_edges is not None}, path={callgraph_edges_path}, "
        f"idx={method_names_by_class is not None}, src_idx={source_by_class is not None})"
    )
    if callgraph_edges is None and callgraph_edges_path and callgraph_edges_path.is_file():
        _log_llm_progress(f"merged_view: {_get_scenario_id(scenario)} — loading JSONL (preloaded was None)")
        from ampkit_static.cha_exporter import load_callgraph_edges_jsonl
        callgraph_edges = load_callgraph_edges_jsonl(callgraph_edges_path)
    if callgraph_edges is None:
        callgraph_edges = {}

    # Build or reuse method_names_by_class index.
    # When pre-built by run_llm_multi_scenario, this is O(1) shared across
    # all scenarios. When not provided (standalone call), build it once here.
    if method_names_by_class is None and callgraph_edges:
        _log_llm_progress(
            f"merged_view: {_get_scenario_id(scenario)} — building method_names_by_class index"
        )
        method_names_by_class = _build_method_names_by_class(callgraph_edges)

    _t1 = time.monotonic()

    # ── 2. Determine relevant classes/methods from scenario ──
    # Only use semgrep anchors + manifest components as seed classes.
    # Do NOT add all callgraph method classes — that would make 25K+
    # classes "relevant" and defeat the purpose of filtering.
    relevant_classes: set[str] = set()
    for fact in (intermediate_context or {}).get("semgrep_facts") or []:
        anchor = fact.get("anchor") or {}
        path = str(anchor.get("path") or anchor.get("file") or "").strip()
        if path:
            class_name = path.replace("/", ".").replace("\\", ".").removesuffix(".java")
            relevant_classes.add(class_name)

    # Add manifest exported components
    for comp in (manifest_facts or {}).get("exported_components") or [][:20]:
        name = str(comp.get("name") or "").strip()
        if name:
            pkg = str((manifest_facts or {}).get("package") or "").strip()
            if name.startswith(".") and pkg:
                name = pkg + name
            elif "." not in name and pkg:
                name = pkg + "." + name
            relevant_classes.add(name.split("$")[0])

    # Expand to 1-hop callgraph neighbors of seed classes only
    # (not all 25K classes from the full callgraph)
    _expand_relevant_1hop(relevant_classes, callgraph_edges)
    _t2 = time.monotonic()

    # ── 3. Extract JADX code snippets for relevant classes ──
    jadx_snippets: list[tuple[str, str]] = []  # (class_name, method_code)
    jadx_bytes = 0

    if sources and sources.is_dir():
        class_name_set = relevant_classes  # already a set[str] with dot-notation

        # Guard-related patterns
        guard_config = scenario.guard_config if hasattr(scenario, "guard_config") else {}
        guard_patterns = [
            r"\bif\s*\(", r"\.equals\(", r"\.contains\(",
            r"\.startsWith\(", r"getScheme\(\)", r"getHost\(\)",
            r"setPackage\(", r"enforcePermission|checkPermission",
        ]
        non_relevant_scanned = 0

        # When source_by_class is available, use it for direct path lookup
        # instead of rglob. This avoids traversing 27K+ files per scenario.
        if source_by_class is not None:
            # Collect files for relevant classes via index lookup (O(|relevant|))
            files_to_scan: list[tuple[Path, str, bool]] = []  # (path, class_name, is_relevant)
            seen_paths: set[str] = set()
            for cls in class_name_set:
                java_path = source_by_class.get(cls)
                if java_path and str(java_path) not in seen_paths:
                    seen_paths.add(str(java_path))
                    files_to_scan.append((java_path, cls, True))
                # Also check inner classes that share the outer class file
                inner_prefix = cls + "$"
                for icls, ipath in source_by_class.items():
                    if icls.startswith(inner_prefix) and str(ipath) not in seen_paths:
                        seen_paths.add(str(ipath))
                        files_to_scan.append((ipath, icls, True))

            # Process relevant files first
            for java_path, class_name_from_path, _ in files_to_scan:
                try:
                    content = java_path.read_text(encoding="utf-8", errors="replace")
                except OSError:
                    continue
                extracted = _extract_java_methods(
                    content, class_name_from_path, set(),
                    method_names_by_class=method_names_by_class,
                )
                for method_name, method_body in extracted:
                    if jadx_bytes + len(method_body) > max_bytes * 0.6:
                        break
                    jadx_snippets.append((method_name, method_body))
                    jadx_bytes += len(method_body)
                if jadx_bytes >= max_bytes * 0.6:
                    break
        else:
            # Legacy path: rglob the source tree (used when source_by_class
            # is not pre-built, e.g. standalone build_merged_view call)
            for java_file in sources.rglob("*.java"):
                rel_path = str(java_file.relative_to(sources)).replace("\\", "/")

                # O(1) relevance check: derive class name from path and set-lookup
                class_name_from_path = rel_path.removesuffix(".java").replace("/", ".")
                is_relevant = (
                    class_name_from_path in class_name_set
                    or (class_name_from_path.find("$") > 0
                        and class_name_from_path[:class_name_from_path.find("$")] in class_name_set)
                )

                if not is_relevant and guard_patterns:
                    # Skip framework/generated files from guard pattern scan
                    if any(class_name_from_path.startswith(p) for p in
                           ("android.", "androidx.", "java.", "javax.", "kotlin.",
                            "dalvik.", "com.google.", "R", "R$", "BuildConfig")):
                        continue
                    if len(rel_path) > 150:
                        continue
                    non_relevant_scanned += 1
                    if non_relevant_scanned > 500:
                        continue
                    if jadx_bytes >= max_bytes * 0.6:
                        break
                    try:
                        content = java_file.read_text(encoding="utf-8", errors="replace")
                    except OSError:
                        continue
                    if not any(re.search(p, content) for p in guard_patterns):
                        continue
                else:
                    try:
                        content = java_file.read_text(encoding="utf-8", errors="replace")
                    except OSError:
                        continue

                # Extract method bodies from Java source
                class_name = rel_path.replace("/", ".").removesuffix(".java")
                extracted = _extract_java_methods(
                    content, class_name, set(),
                    method_names_by_class=method_names_by_class,
                )
                for method_name, method_body in extracted:
                    if jadx_bytes + len(method_body) > max_bytes * 0.6:
                        break
                    jadx_snippets.append((method_name, method_body))
                    jadx_bytes += len(method_body)
                if jadx_bytes >= max_bytes * 0.6:
                    break

    _t3 = time.monotonic()

    # ── 4. Build callgraph annotation section ──
    # Only include edges involving relevant classes
    cg_section_lines: list[str] = []
    cg_bytes = 0
    relevant_edges: dict[str, set[str]] = {}

    for caller, callees in callgraph_edges.items():
        caller_class = _sig_class(caller)
        if _is_relevant_class(caller_class, relevant_classes):
            relevant_edges[caller] = callees
        else:
            # Check if any callee is relevant
            for callee in callees:
                callee_class = _sig_class(callee)
                if _is_relevant_class(callee_class, relevant_classes):
                    relevant_edges.setdefault(caller, set()).add(callee)
                    break

    for caller, callees in sorted(relevant_edges.items()):
        for callee in sorted(callees):
            line = f"  {_short_sig_safe(caller)} → {_short_sig_safe(callee)}"
            cg_section_lines.append(line)
            cg_bytes += len(line) + 1
            if cg_bytes > max_bytes * 0.3:  # 30% budget for callgraph
                break
        if cg_bytes > max_bytes * 0.3:
            break

    # ── 5. Assemble merged view ──
    _t4 = time.monotonic()
    _log_llm_progress(
        f"merged_view: {_get_scenario_id(scenario)} — "
        f"step1={_t1-_t_bmv:.1f}s step2={_t2-_t1:.1f}s "
        f"step3={_t3-_t2:.1f}s step4={_t4-_t3:.1f}s "
        f"relevant_cls={len(relevant_classes)} snippets={len(jadx_snippets)}"
    )
    merged_parts: list[str] = []

    # Callgraph section
    if cg_section_lines:
        merged_parts.append(
            "## Callgraph (method call relationships)\n"
            "Arrow (→) means 'calls'. Trace source→sink paths through this graph.\n"
        )
        merged_parts.append("\n".join(cg_section_lines))
        merged_parts.append("")

    # JADX method body section
    if jadx_snippets:
        merged_parts.append(
            "## Java source (method bodies)\n"
            "Method bodies from JADX decompilation. Use these to assess\n"
            "guard semantics and data flow within each method.\n"
        )
        for method_name, method_body in jadx_snippets:
            merged_parts.append(f"### {method_name}")
            merged_parts.append(method_body)
            merged_parts.append("")

    # Guard assessment instruction
    merged_parts.append(
        "## Guard Assessment\n"
        "Based on the callgraph and source code above, evaluate whether\n"
        "each guard check is fail-closed (blocks the dangerous path) or\n"
        "bypassable (attacker can circumvent). Include guard_assessment\n"
        "in your JSON output.\n"
    )

    merged_text = "\n".join(merged_parts)

    # Truncate if over budget
    if len(merged_text) > max_bytes:
        merged_text = merged_text[:max_bytes - 20] + "\n// ... truncated"

    return {
        "merged_text": merged_text,
        "jadx_methods": {name for name, _ in jadx_snippets},
        "merged_bytes": len(merged_text),
        "source": "merged_view",
        "callgraph_edge_count": len(callgraph_edges),
        "jadx_snippet_count": len(jadx_snippets),
    }


def _expand_relevant_1hop(
    relevant_classes: set[str],
    callgraph_edges: dict[str, set[str]],
    max_expand: int = 500,
) -> None:
    """Expand relevant_classes with 1-hop callgraph neighbors.

    Only adds classes whose methods are called by methods of seed classes.
    Caps expansion at max_expand to prevent the set from becoming too
    large (e.g. 25K classes from full CHA).

    Single pass over callgraph_edges: O(E) where E = total edge count.
    The inner check against relevant_classes is O(1) set lookup.

    Modifies relevant_classes in-place.
    """
    _FRAMEWORK_PREFIXES = ("android.", "java.", "javax.", "kotlin.", "dalvik.")
    expanded: set[str] = set()

    # Single pass: for each caller, check if its class is a seed class
    for caller_sig, callees in callgraph_edges.items():
        if len(expanded) >= max_expand:
            break
        caller_cls = _sig_class(caller_sig)
        if not caller_cls:
            continue
        # Check if caller class is relevant (exact or inner class)
        is_seed = (
            caller_cls in relevant_classes
            or (caller_cls.find("$") > 0 and caller_cls[:caller_cls.find("$")] in relevant_classes)
        )
        if not is_seed:
            continue
        for callee in callees:
            callee_cls = _sig_class(callee)
            if callee_cls and not callee_cls.startswith(_FRAMEWORK_PREFIXES):
                expanded.add(callee_cls.split("$")[0])
                if len(expanded) >= max_expand:
                    break

    relevant_classes.update(expanded)


def _build_source_by_class(sources: Path) -> dict[str, Path]:
    """Build a class-name→Path index from the JADX source tree.

    Walks the source tree once and maps each .java file's relative path
    to a dot-notation class name:
        "com/example/Foo.java" → "com.example.Foo" → Path(".../com/example/Foo.java")

    Inner classes map to their own entry AND their outer class gets a
    separate entry pointing to the same file:
        "com/example/Foo$Inner.java" → "com.example.Foo$Inner" AND "com.example.Foo"

    This index is built once per scan and shared across all scenarios,
    replacing the per-scenario rglob("*.java") that traversed 27K+ files
    each time.
    """
    index: dict[str, Path] = {}
    for java_file in sources.rglob("*.java"):
        rel_path = str(java_file.relative_to(sources)).replace("\\", "/")
        class_name = rel_path.removesuffix(".java").replace("/", ".")
        index[class_name] = java_file
        # Also map inner class outer class to the same file
        # (JADX puts inner classes in the outer class file or separate files)
        dollar = class_name.find("$")
        if dollar > 0:
            outer = class_name[:dollar]
            if outer not in index:
                index[outer] = java_file
    return index


def _sig_class(sig: str) -> str:
    """Extract class name from Jimple method signature."""
    if not sig or not sig.startswith("<"):
        return ""
    colon_idx = sig.find(":")
    if colon_idx > 1:
        return sig[1:colon_idx].strip()
    return ""


def _is_relevant_class(class_name: str, relevant_classes: set[str]) -> bool:
    """Check if a class is relevant (in our relevant set or an inner class of one)."""
    if not class_name:
        return False
    if class_name in relevant_classes:
        return True
    # Inner class: com.example.A$Inner → check com.example.A
    dollar_idx = class_name.find("$")
    if dollar_idx > 0:
        base = class_name[:dollar_idx]
        if base in relevant_classes:
            return True
    return False


def _short_sig_safe(sig: str) -> str:
    """Safe short signature that handles edge cases."""
    if not sig or not sig.startswith("<"):
        return sig or "?"
    m = re.match(r"<([^:]+):\s+[\w$\[\].]+\s+(\w+)\s*\(", sig)
    if m:
        return f"{m.group(1)}.{m.group(2)}"
    colon_idx = sig.find(":")
    if colon_idx > 1:
        return sig[1:colon_idx].strip()
    return sig


def _build_method_names_by_class(
    callgraph_edges: dict[str, set[str]],
) -> dict[str, frozenset[str]]:
    """Build a class→method-names index from callgraph edges.

    Parses every caller and callee signature in the callgraph to produce:
        {class_name: frozenset(method_name, ...)}

    For example, given:
        <com.example.A: void onCreate(Bundle)> → <com.example.B: int open(String)>
    The index contains:
        {"com.example.A": frozenset({"onCreate"}), "com.example.B": frozenset({"open"})}

    This is built once per scan and shared across all scenarios, replacing
    the O(N*M) loop in the old _extract_java_methods that scanned every
    callgraph_methods signature for each Java method name.

    Inner classes are collapsed to their outer class: com.example.A$Inner
    methods are added to both "com.example.A$Inner" and "com.example.A".

    Performance: Uses string find/rfind instead of regex for ~10x speedup
    on large callgraphs (6.8M edges).
    """
    raw: dict[str, set[str]] = {}
    for caller in callgraph_edges:
        cls = _sig_class(caller)
        if not cls:
            continue
        # Fast method name extraction (no regex): find last space before '('
        # Format: <class: retType methodName(params)>
        paren = caller.find("(")
        if paren > 0:
            space = caller.rfind(" ", 0, paren)
            if space > 0:
                name = caller[space + 1:paren]
                raw.setdefault(cls, set()).add(name)
                dollar = cls.find("$")
                if dollar > 0:
                    raw.setdefault(cls[:dollar], set()).add(name)
    for callees in callgraph_edges.values():
        for callee in callees:
            cls = _sig_class(callee)
            if not cls:
                continue
            paren = callee.find("(")
            if paren > 0:
                space = callee.rfind(" ", 0, paren)
                if space > 0:
                    name = callee[space + 1:paren]
                    raw.setdefault(cls, set()).add(name)
                    dollar = cls.find("$")
                    if dollar > 0:
                        raw.setdefault(cls[:dollar], set()).add(name)
    return {cls: frozenset(names) for cls, names in raw.items()}


def _extract_java_methods(
    content: str,
    class_name: str,
    callgraph_methods: set[str],
    method_names_by_class: dict[str, frozenset[str]] | None = None,
) -> list[tuple[str, str]]:
    """Extract method bodies from Java source that appear in the callgraph.

    Returns list of (method_identifier, method_body) pairs.
    Only extracts methods whose names appear in the callgraph method set.

    When method_names_by_class is provided (recommended), uses O(1) class-scoped
    lookup instead of the legacy O(N*M) scan of all callgraph_methods signatures.
    This eliminates the quadratic bottleneck where each Java method name was
    checked against every callgraph signature via string containment.
    """
    # Determine allowed method names for this class (O(1) lookup)
    if method_names_by_class is not None:
        allowed = (
            method_names_by_class.get(class_name)
            or method_names_by_class.get(class_name.split("$", 1)[0])
            or frozenset()
        )
        use_index = True
    else:
        allowed = frozenset()
        use_index = False

    methods: list[tuple[str, str]] = []
    lines = content.splitlines()

    # Simple method detection: look for method declarations
    # This is a heuristic extractor, not a full Java parser
    i = 0
    while i < len(lines):
        line = lines[i].strip()

        # Detect method declarations
        # Pattern: [modifiers] ReturnType methodName(params) [throws ...] {
        method_match = re.match(
            r"^((?:public|private|protected|static|final|synchronized|abstract|native|void|int|boolean|byte|char|short|long|float|double|[A-Z]\w*(?:<[^>]+>)?)\s+)+"
            r"(\w+)\s*\([^)]*\)",
            line,
        )
        if not method_match:
            # Try simpler pattern for constructors
            method_match = re.match(
                r"^\s*(?:public|private|protected)\s+\w+\s*\([^)]*\)",
                line,
            )
            if not method_match:
                i += 1
                continue

        # Extract method name
        name_match = re.search(r"(\w+)\s*\(", line)
        if not name_match:
            i += 1
            continue

        method_name = name_match.group(1)

        # Check if this method is relevant using the class-scoped index
        if use_index:
            is_relevant = method_name in allowed
        else:
            # Legacy fallback: O(N) scan of all callgraph_methods
            is_relevant = False
            for cg_sig in callgraph_methods:
                if f".{method_name}(" in cg_sig or f" {method_name}(" in cg_sig:
                    is_relevant = True
                    break

        # Collect method body
        method_start = i
        brace_depth = 0
        found_open = False
        method_lines = [line]

        j = i
        while j < len(lines):
            for ch in lines[j]:
                if ch == "{":
                    brace_depth += 1
                    found_open = True
                elif ch == "}":
                    brace_depth -= 1
            if j > i:
                method_lines.append(lines[j])
            j += 1
            if found_open and brace_depth <= 0:
                break

        if is_relevant and found_open:
            method_id = f"{class_name}.{method_name}"
            method_body = "\n".join(method_lines[:50])  # Cap at 50 lines per method
            if len(method_body) > 2000:
                method_body = method_body[:2000] + "\n  // ... truncated"
            methods.append((method_id, method_body))

        i = j if j > i + 1 else i + 1

    return methods


# ─── Structured context collection (Jimple + Callgraph) ───


def collect_structured_context(
    sources: Path | None,
    scenario: Any,
    *,
    jimple_dir: Path | None = None,
    callgraph_dir: Path | None = None,
    flowdroid_stderr: str | None = None,
    manifest_facts: dict[str, Any] | None = None,
    intermediate_context: dict[str, Any] | None = None,
    max_bytes: int = 64_000,
) -> dict[str, Any]:
    """Collect structured context for LLM: Jimple + Callgraph + guard source snippets.

    This replaces the old collect_source_files() approach of feeding 512KB
    of raw Java source to the LLM. Instead, we provide:
    1. Jimple IR summary (~10-50KB) — Soot's intermediate representation
       showing data flow directly
    2. Callgraph summary (~5-20KB) — call relationships as adjacency list
    3. Guard-related source snippets (~5-15KB) — only the Java source code
       around guard checks, since LLM needs to understand guard semantics

    Returns dict with keys: jimple_summary, callgraph_summary, guard_snippets,
    source_file_count, jimple_bytes, callgraph_bytes, guard_bytes.
    """
    from ampkit_static.flowdroid_adapter import (
        export_jimple_summary,
        export_callgraph_summary,
        extract_callgraph_from_stdout,
    )

    # Determine relevant classes from semgrep facts and scenario config
    relevant_classes: set[str] = set()
    for fact in (intermediate_context or {}).get("semgrep_facts") or []:
        anchor = fact.get("anchor") or {}
        path = str(anchor.get("path") or anchor.get("file") or "").strip()
        if path:
            # Convert path to class name: com/example/Activity.java → com.example.Activity
            class_name = path.replace("/", ".").replace("\\", ".").removesuffix(".java")
            relevant_classes.add(class_name)

    # Add manifest exported components
    for comp in (manifest_facts or {}).get("exported_components") or [][:20]:
        name = str(comp.get("name") or "").strip()
        if name:
            pkg = str((manifest_facts or {}).get("package") or "").strip()
            if name.startswith(".") and pkg:
                name = pkg + name
            elif "." not in name and pkg:
                name = pkg + "." + name
            relevant_classes.add(name.split("$")[0])

    # 1. Jimple summary
    jimple_summary = ""
    if jimple_dir and jimple_dir.is_dir():
        jimple_summary = export_jimple_summary(
            jimple_dir,
            relevant_classes=relevant_classes if relevant_classes else None,
            max_bytes=40_000,
        )

    # 2. Callgraph summary
    callgraph_summary = ""
    if callgraph_dir and callgraph_dir.is_dir():
        callgraph_summary = export_callgraph_summary(callgraph_dir, max_bytes=20_000)
    if not callgraph_summary and flowdroid_stderr:
        callgraph_summary = extract_callgraph_from_stdout(flowdroid_stderr, max_bytes=20_000)

    # 3. Guard-related source snippets
    guard_snippets: list[dict[str, Any]] = []
    guard_bytes = 0
    if sources and sources.is_dir():
        guard_config = scenario.guard_config if hasattr(scenario, "guard_config") else {}
        sink_sig = guard_config.get("sink_method_signature", "")

        # Collect guard-related patterns from scenario config
        guard_patterns = []
        if "scheme_check_pattern" in guard_config:
            guard_patterns.append(r"getScheme\(\)")
        if "host_check_pattern" in guard_config:
            guard_patterns.append(r"getHost\(\)")
        if "set_package_pattern" in guard_config:
            guard_patterns.append(r"setPackage\(")
        if "set_component_pattern" in guard_config:
            guard_patterns.append(r"setComponent\(")
        if "permission_check_pattern" in guard_config:
            guard_patterns.append(r"enforcePermission|checkPermission")
        # Always include if-block patterns for guard evaluation
        guard_patterns.extend([r"\bif\s*\(", r"\.equals\(", r"\.contains\(", r"\.startsWith\("])

        # Find files with guard patterns
        anchor_files = set()
        for fact in (intermediate_context or {}).get("semgrep_facts") or []:
            anchor = fact.get("anchor") or {}
            path = str(anchor.get("path") or anchor.get("file") or "").strip()
            if path:
                anchor_files.add(path.replace("\\", "/").lstrip("./"))

        for java_file in sorted(sources.rglob("*.java")):
            rel_path = str(java_file.relative_to(sources)).replace("\\", "/")
            # Only include anchor files or files with guard patterns
            is_anchor = any(
                rel_path == a or rel_path.endswith("/" + a) or a.endswith("/" + rel_path)
                for a in anchor_files
            )
            if not is_anchor and guard_patterns:
                try:
                    content = java_file.read_text(encoding="utf-8", errors="replace")
                except OSError:
                    continue
                if not any(re.search(p, content) for p in guard_patterns):
                    continue
            else:
                try:
                    content = java_file.read_text(encoding="utf-8", errors="replace")
                except OSError:
                    continue

            # Extract only the guard-relevant region (if-blocks and surrounding context)
            if guard_bytes + len(content) > 15_000:
                # Truncate to fit budget
                remaining = 15_000 - guard_bytes
                if remaining > 500:
                    content = content[:remaining] + "\n// ... truncated"
                    guard_snippets.append({"path": str(java_file), "content": content, "relative_path": rel_path})
                    guard_bytes += len(content)
                break
            guard_snippets.append({"path": str(java_file), "content": content, "relative_path": rel_path})
            guard_bytes += len(content)

    return {
        "jimple_summary": jimple_summary,
        "callgraph_summary": callgraph_summary,
        "guard_snippets": guard_snippets,
        "source_file_count": len(guard_snippets),
        "jimple_bytes": len(jimple_summary),
        "callgraph_bytes": len(callgraph_summary),
        "guard_bytes": guard_bytes,
    }


# ─── LLM API clients ───


def _call_anthropic(
    prompt: str,
    config: LLMConfig,
    *,
    system_prompt: str = "",
    timeout_seconds: int = 60,
) -> dict[str, Any]:
    """Call Anthropic Claude API.

    When a custom base URL is configured (e.g. a corporate proxy), delegates
    to ``_call_anthropic_httpx`` which uses Bearer auth and streaming —
    compatible with most Anthropic-compatible proxies.
    """
    # If a custom base URL is set, use httpx with Bearer auth instead of
    # the anthropic SDK which forces x-api-key header.
    base_url = config.api_base or os.environ.get("ANTHROPIC_BASE_URL")
    if base_url:
        return _call_anthropic_httpx(
            prompt, config, system_prompt=system_prompt, timeout_seconds=timeout_seconds,
        )

    try:
        import anthropic
    except ImportError:
        return {"status": "error", "error": "anthropic package not installed; pip install anthropic", "response": None}

    api_key = config.api_key or os.environ.get("ANTHROPIC_API_KEY") or os.environ.get("ANTHROPIC_AUTH_TOKEN")
    if not api_key:
        return {"status": "error", "error": "ANTHROPIC_API_KEY / ANTHROPIC_AUTH_TOKEN not set", "response": None}

    try:
        client = anthropic.Anthropic(api_key=api_key, timeout=timeout_seconds)
        response = client.messages.create(
            model=config.model,
            max_tokens=4096,
            system=system_prompt,
            messages=[{"role": "user", "content": prompt}],
        )
        text = response.content[0].text if response.content else ""
        return {"status": "complete", "response": text, "model": config.model, "usage": {
            "input_tokens": response.usage.input_tokens,
            "output_tokens": response.usage.output_tokens,
        }}
    except anthropic.APIError as exc:
        return {"status": "error", "error": str(exc), "response": None}
    except Exception as exc:
        return {"status": "error", "error": f"unexpected: {exc}", "response": None}


def _call_anthropic_httpx(
    prompt: str,
    config: LLMConfig,
    *,
    system_prompt: str = "",
    timeout_seconds: int = 60,
) -> dict[str, Any]:
    """Call Anthropic-compatible API using httpx with Bearer auth and streaming.

    Designed for custom proxies (e.g. corporate relay endpoints) that:
      - Accept ``Authorization: Bearer <token>`` instead of ``x-api-key``
      - Require ``stream: true`` for certain models
      - May use non-standard model names (e.g. ``glm-5.1``)
      - May return ``thinking`` content blocks before ``text`` blocks
    """
    try:
        import httpx
    except ImportError:
        return {"status": "error", "error": "httpx not installed; pip install httpx", "response": None}

    api_key = (
        config.api_key
        or os.environ.get("AMPKIT_LLM_API_KEY")
        or os.environ.get("ANTHROPIC_API_KEY")
        or os.environ.get("ANTHROPIC_AUTH_TOKEN")
        or None
    )
    if not api_key:
        return {"status": "error", "error": "API key not set (checked AMPKIT_LLM_API_KEY, ANTHROPIC_API_KEY, ANTHROPIC_AUTH_TOKEN)", "response": None}

    base_url = config.api_base or os.environ.get("ANTHROPIC_BASE_URL")
    if not base_url:
        base_url = "https://api.anthropic.com"
    url = f"{base_url.rstrip('/')}/v1/messages"

    payload: dict[str, Any] = {
        "model": config.model,
        "max_tokens": 4096,
        "stream": True,
        "messages": [{"role": "user", "content": prompt}],
    }
    if system_prompt:
        payload["system"] = system_prompt

    headers = {
        "Content-Type": "application/json",
        "Authorization": f"Bearer {api_key}",
        "anthropic-version": "2023-06-01",
    }

    try:
        import ssl as _ssl
        _ctx = _ssl.create_default_context()
        _transport = httpx.HTTPTransport(verify=_ctx)
        with httpx.Client(timeout=timeout_seconds, transport=_transport) as http_client:
            with http_client.stream("POST", url, json=payload, headers=headers) as resp:
                if resp.status_code != 200:
                    body = resp.read().decode("utf-8", errors="replace")
                    return {"status": "error", "error": f"HTTP {resp.status_code}: {body[:500]}", "response": None}

                text_parts: list[str] = []
                thinking_parts: list[str] = []
                usage_info: dict[str, Any] = {}
                for line in resp.iter_lines():
                    # SSE: handle both "data: {...}" and "data:{...}" (no space)
                    if not line.startswith("data:"):
                        continue
                    data_str = line.split(":", 1)[1].strip()
                    if data_str == "[DONE]":
                        break
                    try:
                        import json as _json
                        data = _json.loads(data_str)
                    except Exception:
                        continue
                    evt_type = data.get("type", "")
                    if evt_type == "content_block_delta":
                        delta = data.get("delta", {})
                        delta_type = delta.get("type", "")
                        if delta_type == "text_delta":
                            text_parts.append(delta.get("text", ""))
                        elif delta_type == "thinking_delta":
                            thinking_parts.append(delta.get("thinking", ""))
                    elif evt_type == "message_delta" and data.get("usage"):
                        usage_info["output_tokens"] = data["usage"].get("output_tokens", 0)
                    elif evt_type == "message_start" and data.get("message", {}).get("usage"):
                        msg_usage = data["message"]["usage"]
                        usage_info["input_tokens"] = msg_usage.get("input_tokens", 0)

                text = "".join(text_parts)
                thinking = "".join(thinking_parts) if thinking_parts else ""
                result: dict[str, Any] = {"status": "complete", "response": text, "model": config.model, "usage": usage_info}
                if thinking:
                    result["thinking"] = thinking
                return result
    except httpx.TimeoutException:
        return {"status": "timeout", "error": "request timed out", "response": None}
    except httpx.HTTPStatusError as exc:
        return {"status": "error", "error": f"HTTP {exc.response.status_code}: {exc.response.text[:500]}", "response": None}
    except Exception as exc:
        return {"status": "error", "error": f"unexpected: {exc}", "response": None}


def _call_openai(
    prompt: str,
    config: LLMConfig,
    *,
    system_prompt: str = "",
    timeout_seconds: int = 60,
) -> dict[str, Any]:
    """Call OpenAI GPT API or OpenAI-compatible endpoint."""
    try:
        import openai
    except ImportError:
        # Fall back to httpx-based call for OpenAI-compatible APIs
        return _call_openai_httpx(prompt, config, system_prompt=system_prompt, timeout_seconds=timeout_seconds)

    api_key = config.api_key or os.environ.get("OPENAI_API_KEY") or os.environ.get("ANTHROPIC_AUTH_TOKEN")
    if not api_key:
        return {"status": "error", "error": "OPENAI_API_KEY not set", "response": None}

    try:
        base_url = config.api_base or os.environ.get("ANTHROPIC_BASE_URL")
        client = openai.OpenAI(
            api_key=api_key,
            base_url=base_url,
            timeout=timeout_seconds,
        )
        response = client.chat.completions.create(
            model=config.model,
            max_tokens=4096,
            messages=[
                {"role": "system", "content": system_prompt},
                {"role": "user", "content": prompt},
            ],
        )
        text = response.choices[0].message.content if response.choices else ""
        return {"status": "complete", "response": text, "model": config.model, "usage": {
            "input_tokens": response.usage.prompt_tokens if response.usage else 0,
            "output_tokens": response.usage.completion_tokens if response.usage else 0,
        }}
    except openai.APIError as exc:
        return {"status": "error", "error": str(exc), "response": None}
    except Exception as exc:
        return {"status": "error", "error": f"unexpected: {exc}", "response": None}


def _call_openai_httpx(
    prompt: str,
    config: LLMConfig,
    *,
    system_prompt: str = "",
    timeout_seconds: int = 60,
) -> dict[str, Any]:
    """Call OpenAI-compatible API using httpx (no SDK dependency)."""
    try:
        import httpx
    except ImportError:
        return {"status": "error", "error": "httpx not installed; pip install httpx", "response": None}

    api_key = config.api_key or os.environ.get("OPENAI_API_KEY") or os.environ.get("AMPKIT_LLM_API_KEY") or os.environ.get("ANTHROPIC_AUTH_TOKEN")
    if not api_key:
        return {"status": "error", "error": "API key not set", "response": None}

    base_url = config.api_base or os.environ.get("ANTHROPIC_BASE_URL") or "https://api.openai.com/v1"
    url = f"{base_url.rstrip('/')}/chat/completions"

    payload = {
        "model": config.model,
        "max_tokens": 4096,
        "messages": [
            {"role": "system", "content": system_prompt},
            {"role": "user", "content": prompt},
        ],
    }
    headers = {
        "Content-Type": "application/json",
        "Authorization": f"Bearer {api_key}",
    }

    try:
        with httpx.Client(timeout=timeout_seconds) as client:
            resp = client.post(url, json=payload, headers=headers)
            resp.raise_for_status()
            data = resp.json()
            text = data["choices"][0]["message"]["content"] if data.get("choices") else ""
            return {"status": "complete", "response": text, "model": config.model, "usage": data.get("usage", {})}
    except httpx.TimeoutException:
        return {"status": "timeout", "error": "request timed out", "response": None}
    except httpx.HTTPStatusError as exc:
        return {"status": "error", "error": f"HTTP {exc.response.status_code}: {exc.response.text[:500]}", "response": None}
    except Exception as exc:
        return {"status": "error", "error": f"unexpected: {exc}", "response": None}


def call_llm(
    prompt: str,
    config: LLMConfig,
    *,
    system_prompt: str = "",
    timeout_seconds: int | None = None,
) -> dict[str, Any]:
    """Call LLM API based on config.api selection.

    Returns dict with keys: status, response (str | None), error (str | None),
    model, usage.
    """
    timeout = timeout_seconds or config.timeout
    dispatch: dict[str, Callable[..., dict[str, Any]]] = {
        "anthropic": _call_anthropic,
        "openai": _call_openai,
        "openai-compatible": _call_openai_httpx,
    }
    caller = dispatch.get(config.api)
    if not caller:
        return {"status": "error", "error": f"unsupported API: {config.api}", "response": None}
    return caller(prompt, config, system_prompt=system_prompt, timeout_seconds=timeout)


# ─── Response parsing ───

# Module-level storage for discovered source/sink from last LLM response.
# These are populated by parse_llm_response() and consumed by the pipeline.
_last_discovered_sources: list[dict[str, Any]] = []
_last_discovered_sinks: list[dict[str, Any]] = []


def get_last_discovered_sources() -> list[dict[str, Any]]:
    """Get discovered sources from the last LLM response."""
    return _last_discovered_sources


def get_last_discovered_sinks() -> list[dict[str, Any]]:
    """Get discovered sinks from the last LLM response."""
    return _last_discovered_sinks


def parse_llm_response(
    raw_response: str | None,
    artifact_sha: str,
    scenario: Any,
) -> list[dict[str, Any]]:
    """Parse LLM response text into structured findings.

    The LLM is prompted to return JSON with a list of findings and
    optionally discovered_sources/discovered_sinks.

    Discovered sources/sinks are stored in a module-level variable
    `_last_discovered_sources` / `_last_discovered_sinks` so that
    the caller can retrieve them after parsing.

    Each finding maps to FindingEnvelope v1 format.

    Expected LLM response format:
    {
      "findings": [
        {
          "vulnerability_type": "string",
          "severity": "high|medium|low",
          "confidence": "high|medium|low",
          "description": "string",
          "source_location": {"file": "path", "line": 27, "method": "..."},
          "sink_location": {"file": "path", "line": 42, "method": "..."},
          "guard_analysis": {
            "guard_seen": true/false,
            "description": "string",
            "proof_obligations": {
              "obligation_name": {
                "satisfied": true/false,
                "evidence": "exact code/control-flow reason"
              }
            },
            "limitations": ["string"]
          },
          "taint_flow_description": "string",
          "remediation": "string"
        }
      ]
    }
    """
    if not raw_response:
        return []

    # Try to extract JSON from response (LLM may wrap it in markdown)
    json_text = raw_response

    # Strip markdown code fences if present
    fence_match = re.search(r"```(?:json)?\s*\n(.*?)\n```", raw_response, re.S)
    if fence_match:
        json_text = fence_match.group(1)

    # Try direct JSON parse
    try:
        data = json.loads(json_text)
    except json.JSONDecodeError:
        # Try to find the first { ... } block
        brace_match = re.search(r"\{[\s\S]*\}", raw_response)
        if brace_match:
            try:
                data = json.loads(brace_match.group())
            except json.JSONDecodeError:
                return []
        else:
            return []

    findings_list = data.get("findings") or []
    if not isinstance(findings_list, list):
        # Maybe the whole response is one finding
        if isinstance(data, dict) and "vulnerability_type" in data:
            findings_list = [data]
        else:
            return []

    # Parse discovered sources/sinks (for LLM→FlowDroid feedback loop)
    global _last_discovered_sources, _last_discovered_sinks
    _last_discovered_sources = []
    _last_discovered_sinks = []

    raw_sources = data.get("discovered_sources") or []
    if isinstance(raw_sources, list):
        for src in raw_sources:
            if isinstance(src, dict) and src.get("method_signature"):
                _last_discovered_sources.append({
                    "method_signature": src["method_signature"],
                    "evidence": src.get("evidence", ""),
                    "scenario_id": scenario.scenario_id if hasattr(scenario, "scenario_id") else "unknown",
                })

    raw_sinks = data.get("discovered_sinks") or []
    if isinstance(raw_sinks, list):
        for snk in raw_sinks:
            if isinstance(snk, dict) and snk.get("method_signature"):
                _last_discovered_sinks.append({
                    "method_signature": snk["method_signature"],
                    "evidence": snk.get("evidence", ""),
                    "scenario_id": scenario.scenario_id if hasattr(scenario, "scenario_id") else "unknown",
                })

    scenario_id = scenario.scenario_id if hasattr(scenario, "scenario_id") else "unknown"
    result: list[dict[str, Any]] = []

    for item in findings_list:
        if not isinstance(item, dict):
            continue

        # Build finding_id from LLM finding identity
        vuln_type = item.get("vulnerability_type", "unknown")
        source_loc = item.get("source_location") or {}
        sink_loc = item.get("sink_location") or {}
        source_file = source_loc.get("file", "")
        source_line = str(source_loc.get("line", ""))
        sink_file = sink_loc.get("file", "")
        sink_line = str(sink_loc.get("line", ""))

        finding_id = "fnd_" + _stable_hash(
            artifact_sha, scenario_id, "llm",
            vuln_type, source_file, source_line, sink_file, sink_line,
        )

        # Map LLM severity to verdict
        severity = item.get("severity", "medium")
        confidence = item.get("confidence", "medium")
        guard_analysis = _normalize_llm_guard_analysis(item, scenario_id)

        # Verdict logic (v2 — LLM produces its own verdict tier):
        # LLM findings use a separate verdict tier from tool findings.
        # LLM never produces actionable_static (that's a tool-level verdict
        # requiring a taint path). LLM verdicts are:
        #   - llm_actionable: LLM is confident this is a real vulnerability
        #   - needs_review: LLM found evidence but isn't fully confident
        # This separation prevents LLM verdicts from being confused with
        # tool-level verdicts in the UNION merge.
        if severity == "high" and confidence in ("high", "medium"):
            verdict = "llm_actionable"
        elif severity in ("medium", "low") or confidence == "low":
            verdict = "needs_review"
        else:
            verdict = "needs_review"

        # Build source/sink display from LLM location
        source_display = None
        if source_loc:
            source_display = {
                "path": source_loc.get("file", ""),
                "line": source_loc.get("line"),
                "method_signature": source_loc.get("method", ""),
            }

        sink_display = None
        if sink_loc:
            sink_display = {
                "path": sink_loc.get("file", ""),
                "line": sink_loc.get("line"),
                "method_signature": sink_loc.get("method", ""),
            }

        finding = {
            "schema_version": FINDING_SCHEMA_VERSION,
            "finding_id": finding_id,
            "scenario_id": scenario_id,
            "verdict": verdict,
            "evidence_level": "llm_semantic_analysis",
            "artifact_sha256": artifact_sha,
            "entry": {},
            "source": {
                "engine_anchor": "llm:" + vuln_type,
                "display": source_display,
            },
            "sink": {
                "method_signature": sink_loc.get("method", ""),
                "engine_anchor": "llm:" + vuln_type if sink_loc else None,
                "display": sink_display,
            },
            "taint_path": None,
            "guard": {
                "status": guard_analysis["status"],
                "policy": scenario_id,
                "proven": guard_analysis["proven"],
                "llm_semantic_proven": guard_analysis["llm_semantic_proven"],
                "proof_obligations": guard_analysis["proof_obligations"],
                "llm_obligation_evidence": guard_analysis["obligation_evidence"],
                "llm_description": guard_analysis["description"],
                "assessment_method": guard_analysis["assessment_method"],
                "formal_evaluator_required": guard_analysis["formal_evaluator_required"],
            },
            "coverage_gaps": [],
            "evidence_refs": [
                f"stage/{scenario_id}/llm/response.json",
                f"stage/{scenario_id}/llm/intermediate-context.json",
            ],
            "title": item.get("description", f"{scenario_id}: {vuln_type} detected by LLM"),
            "remediation": item.get("remediation", scenario.remediation if hasattr(scenario, "remediation") else ""),
            # LLM-specific extensions
            "extensions": {
                "llm_analysis": {
                    "vulnerability_type": vuln_type,
                    "confidence": confidence,
                    "severity": severity,
                    "taint_flow_description": item.get("taint_flow_description", ""),
                    "guard_analysis": guard_analysis,
                    "guard_assessment": _extract_guard_assessment(item),
                    "model_used": "",  # filled by run_llm_analysis
                }
            },
            # DEC-028: LLM trace for callgraph verification
            # Structured method signatures from the LLM's taint trace.
            # Used by callgraph_verifier.py to verify the LLM's claimed
            # method reachability against the exported CallGraph.
            "llm_trace": {
                "source_method_signature": item.get("source_method_signature", ""),
                "sink_method_signature": item.get("sink_method_signature", ""),
                "intermediate_method_signatures": item.get("intermediate_method_signatures") or [],
            },
        }
        result.append(finding)

    return result


def validate_llm_finding_locations(
    findings: list[dict[str, Any]],
    sources: Path | None,
) -> list[dict[str, Any]]:
    """Validate model-provided file/line anchors against the JADX source tree.

    This proves only coordinate existence, not vulnerability semantics.  Invalid
    or ambiguous anchors remain in the finding for auditability, but confidence
    is lowered and the location cannot be presented as verified evidence.
    """
    source_root = sources.resolve() if sources and sources.is_dir() else None
    java_files = sorted(source_root.rglob("*.java")) if source_root else []

    def resolve_display(display: dict[str, Any]) -> dict[str, Any]:
        raw_path = str(display.get("path") or "").strip()
        line = display.get("line")
        result: dict[str, Any] = {
            "provided_path": raw_path or None,
            "provided_line": line,
            "status": "not_provided",
            "verified": False,
        }
        if source_root is None:
            result["status"] = "source_tree_unavailable"
            return result
        if not raw_path:
            return result

        normalized = raw_path.replace("\\", "/").lstrip("./")
        raw_candidate = Path(raw_path)
        candidates: list[Path] = []
        if raw_candidate.is_absolute():
            candidate = raw_candidate.resolve()
            try:
                candidate.relative_to(source_root)
            except ValueError:
                candidate = Path()
            if candidate.is_file():
                candidates = [candidate]
        else:
            candidate = (source_root / normalized).resolve()
            try:
                candidate.relative_to(source_root)
            except ValueError:
                candidate = Path()
            if candidate.is_file():
                candidates = [candidate]
        if not candidates:
            candidates = [
                path
                for path in java_files
                if str(path.relative_to(source_root)).replace("\\", "/").endswith(
                    normalized
                )
                or normalized.endswith(
                    str(path.relative_to(source_root)).replace("\\", "/")
                )
            ][:2]
        if not candidates:
            result["status"] = "file_not_found"
            return result
        if len(candidates) > 1:
            result["status"] = "ambiguous_path"
            result["candidate_count"] = len(candidates)
            return result

        source_file = candidates[0]
        relative_path = str(source_file.relative_to(source_root))
        source_lines = source_file.read_text(
            encoding="utf-8", errors="replace"
        ).splitlines()
        try:
            line_number = int(line)
        except (TypeError, ValueError):
            result.update({
                "status": "line_not_provided",
                "resolved_path": relative_path,
            })
            return result
        if not 1 <= line_number <= len(source_lines):
            result.update({
                "status": "line_out_of_range",
                "resolved_path": relative_path,
                "source_line_count": len(source_lines),
            })
            return result
        display["path"] = relative_path
        display["line"] = line_number
        result.update({
            "status": "verified",
            "verified": True,
            "resolved_path": relative_path,
            "line_text": source_lines[line_number - 1].strip(),
        })
        return result

    for finding in findings:
        validation: dict[str, Any] = {}
        for role in ("source", "sink"):
            anchor = finding.get(role) or {}
            display = anchor.get("display")
            if not isinstance(display, dict):
                display = {}
            validation[role] = resolve_display(display)
        validation["all_required_locations_verified"] = all(
            validation[role]["verified"] for role in ("source", "sink")
        )
        validation["semantic_accuracy_proven"] = False
        llm_extension = (
            finding.setdefault("extensions", {})
            .setdefault("llm_analysis", {})
        )
        llm_extension["location_validation"] = validation
        if not validation["all_required_locations_verified"]:
            finding["confidence"] = "low"
            llm_extension["confidence"] = "low"
            gaps = finding.setdefault("coverage_gaps", [])
            gap = "LLM source/sink location was not fully verified against JADX"
            if gap not in gaps:
                gaps.append(gap)
    return findings


# ─── Scenario prompts ───


def build_system_prompt() -> str:
    """Build the system prompt for LLM security analysis."""
    return """You are an expert Android security analyst reviewing bounded,
deterministic static-analysis evidence. You are not a taint engine and you do
not create scanner findings. The JSON `findings` array below is a compatibility
container for semantic review records only.

For each supplied machine path or source/sink no-path candidate, provide:
1. The exact vulnerability type (matching the requested pattern)
2. Severity (high/medium/low)
3. Confidence in your finding (high/medium/low)
4. Description of the vulnerability
5. Source location (file path and line number where attacker data enters)
6. Sink location (file path and line number where dangerous API is called)
7. A structured guard assessment with every requested proof obligation
8. Exact code/control-flow evidence for each guard obligation
9. Whether the supplied machine path supports the claimed source-to-sink flow,
   or why a no-path candidate remains unknown/contradicted
10. Remediation suggestion

If you discover source or sink methods that the static analysis tools did not
cover (e.g., third-party SDK wrappers, custom subclasses, reflection-based
dispatch), report them in the `discovered_sources` and `discovered_sinks`
arrays. These will be fed back to the taint engine for re-analysis.

Guard assessment: You may mark individual proof obligations as satisfied when
you can provide concrete evidence. Missing, ambiguous, non-dominating,
attacker-controlled, or fail-open checks must be reported as unsatisfied.
When you mark all obligations as satisfied with evidence, this is recorded
as a semantic opinion ("llm_semantic_proven") but it is NOT a formal proof —
the structural guard evaluator must independently confirm before a finding
can be suppressed. Your assessment is supplementary evidence, not a verdict.

Semgrep source/sink facts are independent local observations, not proof that
the same value propagates between them. A FlowDroid/AppShark zero-path result
is negative evidence only when diagnostics say the analysis completed; timeout,
OOM, solver failure, missing definitions, or an unexecuted engine mean unknown.
Your semantic reachability opinion never becomes a formal taint path, never
changes the deterministic verdict, and never increases confidence. Do not scan
unrelated source files for additional vulnerabilities.

You MUST respond with valid JSON in this exact format:
```json
{
  "findings": [
    {
      "vulnerability_type": "...",
      "severity": "high|medium|low",
      "confidence": "high|medium|low",
      "description": "...",
      "source_location": {"file": "...", "line": N, "method": "..."},
      "sink_location": {"file": "...", "line": N, "method": "..."},
      "source_method_signature": "<package.Class: ReturnType method(Args)>",
      "sink_method_signature": "<package.Class: ReturnType method(Args)>",
      "intermediate_method_signatures": ["<package.Class: ReturnType method(Args)>", "..."],
      "guard_analysis": {
        "guard_seen": true/false,
        "description": "...",
        "proof_obligations": {
          "obligation_name": {
            "satisfied": true/false,
            "evidence": "exact code/control-flow reason"
          }
        },
        "limitations": ["..."]
      },
      "guard_assessment": {
        "source": "llm_advisory",
        "assessment": "fail_closed|bypassable|not_seen",
        "reasoning": "explanation of why the guard blocks or fails to block the dangerous path",
        "confidence": "high|medium|low"
      },
      "taint_flow_description": "...",
      "remediation": "..."
    }
  ],
  "discovered_sources": [
    {"method_signature": "<package.Class: ReturnType method(Args)>", "evidence": "why this is a source"}
  ],
  "discovered_sinks": [
    {"method_signature": "<package.Class: ReturnType method(Args)>", "evidence": "why this is a sink"}
  ]
}
```

Method signature fields (DEC-028 — callgraph verification):
  - source_method_signature: The Jimple method signature where attacker-controlled
    data enters (e.g., <com.example.A: void onCreate(android.os.Bundle)>).
    Use the exact Jimple signature format from the Jimple IR section.
  - sink_method_signature: The Jimple method signature where the dangerous API
    is called (e.g., <com.example.A: void loadUrl(android.webkit.WebView,java.lang.String)>).
  - intermediate_method_signatures: The Jimple method signatures of intermediate
    methods in the call chain from source to sink, in order. For example, if
    source_method A calls B which calls C which calls sink D, this would be
    ["<...B>", "<...C>"]. If the source and sink are in the same method, this
    can be an empty array.

These signatures are used to verify the taint trace against the structural
callgraph. If you provide them, the callgraph can confirm whether the claimed
method calls are structurally possible. If you are uncertain about the exact
signature, omit the field rather than guessing — an omitted field is treated
as unverified, while a wrong signature is a false claim.

When the merged analysis view (callgraph edges + Java source) is provided, it
constitutes a reviewable candidate even without formal taint engine paths. Trace
source-to-sink flows through the callgraph edges, validate against the Java
source bodies, and produce findings with method signatures for structural
verification. These callgraph-traced findings are semantic hypotheses — they
will be independently verified against the structural callgraph.

If neither a merged view nor a machine taint path is available, return:
{"findings": []}
If you found no new source/sink methods, omit the discovered_sources/discovered_sinks arrays.
Do NOT include explanations outside the JSON structure."""


def build_scenario_prompt(
    scenario: Any,
    source_files: list[dict[str, Any]],
    manifest_facts: dict[str, Any] | None = None,
    taint_paths: list[dict[str, Any]] | None = None,
    intermediate_context: dict[str, Any] | None = None,
    structured_context: dict[str, Any] | None = None,
    merged_view: dict[str, Any] | None = None,
) -> str:
    """Build the user prompt for a specific scenario analysis.

    The prompt describes the vulnerability pattern and provides evidence
    for the LLM to analyze. Context priority:
      1. merged_view (CHA callgraph + JADX path slice) — new default
      2. structured_context (Jimple IR + Callgraph) — legacy fallback
      3. source_files (raw Java source) — last resort

    When taint_paths are available, the prompt includes the taint
    propagation path with per-node source context, giving the LLM
    concrete data-flow evidence to ground its guard analysis.
    """
    scenario_id = scenario.scenario_id if hasattr(scenario, "scenario_id") else "unknown"
    title = scenario.title if hasattr(scenario, "title") else scenario_id
    remediation = scenario.remediation if hasattr(scenario, "remediation") else ""
    guard_config = scenario.guard_config if hasattr(scenario, "guard_config") else {}

    # Build scenario-specific vulnerability pattern description
    pattern_desc = _vulnerability_pattern_description(scenario_id, title, guard_config)

    # Build source code section — only used as fallback when no structured context
    source_section = ""
    for sf in source_files[:30]:  # limit to 30 files per prompt
        source_section += f"\n--- File: {sf['relative_path']} ---\n{sf['content']}\n"

    # Build manifest facts section
    manifest_section = ""
    if manifest_facts:
        relevant_keys = [
            "package", "exported_true", "browsable", "view_action",
            "has_intent_filter", "exported_browsable", "exported_activity",
            "has_exported_activity", "has_exported_service",
            "has_exported_provider", "has_exported_receiver",
            "debuggable", "allow_backup_risk", "uses_cleartext_traffic",
            "has_network_security_config", "nsc_allows_cleartext",
            "has_task_hijacking_risk", "has_normal_protection_permission",
            "uses_permissions",
        ]
        for key in relevant_keys:
            if key in manifest_facts:
                manifest_section += f"- {key}: {manifest_facts[key]}\n"
        # Add exported component details
        exported_components = manifest_facts.get("exported_components") or []
        if exported_components:
            manifest_section += "\nExported components:\n"
            for comp in exported_components[:10]:
                component_evidence = {
                    key: comp.get(key)
                    for key in (
                        "type",
                        "name",
                        "exported",
                        "permission",
                        "read_permission",
                        "write_permission",
                        "actions",
                        "categories",
                        "browsable",
                    )
                    if comp.get(key) not in (None, [], "")
                }
                manifest_section += (
                    "- "
                    + json.dumps(
                        component_evidence,
                        ensure_ascii=False,
                        sort_keys=True,
                    )
                    + "\n"
                )

    prompt_parts = [
        f"Review the deterministic evidence for this Android vulnerability pattern:\n",
        f"**Pattern**: {title}",
        f"\n{pattern_desc}",
        f"\n**Sink method**: {guard_config.get('sink_method_signature', 'N/A')}",
        f"\n**Guard proof obligations**: {_guard_obligation_prompt(scenario_id)}",
    ]

    if manifest_section:
        prompt_parts.append(f"\n**Manifest facts**:\n{manifest_section}")

    intermediate_section = _build_intermediate_analysis_section(
        intermediate_context
    )
    if intermediate_section:
        prompt_parts.append(intermediate_section)

    # Build taint path section — concrete data-flow evidence from static analysis
    taint_section = _build_taint_path_section(taint_paths)
    if taint_section:
        prompt_parts.append(taint_section)

    # ── Context priority: merged_view > structured_context > raw source ──
    if merged_view:
        merged_text = merged_view.get("merged_text", "")
        if merged_text:
            prompt_parts.append(
                "\n**Merged analysis view (Callgraph + Java source)**:\n"
                "This combined view shows: (1) callgraph edges (method call relationships) "
                "and (2) relevant Java method bodies from JADX decompilation.\n"
                "Trace source→sink paths through the callgraph. Assess guard semantics "
                "from the Java source. Include guard_assessment in your JSON output.\n"
                f"{merged_text}"
            )
    elif structured_context:
        jimple_summary = structured_context.get("jimple_summary", "")
        callgraph_summary = structured_context.get("callgraph_summary", "")
        guard_snippets = structured_context.get("guard_snippets", [])

        if jimple_summary:
            prompt_parts.append(
                "\n**Jimple IR (Soot intermediate representation — data flow)**:\n"
                "This is Soot's 3-address intermediate representation of the app's bytecode. "
                "Each statement shows exact data flow: assignments, method calls, field accesses, "
                "and control flow. `virtualinvoke`/`staticinvoke` show method dispatch. "
                "This is more precise than decompiled Java source for understanding data flow.\n"
                f"```\n{jimple_summary}\n```"
            )

        if callgraph_summary:
            prompt_parts.append(
                "\n**Callgraph (method call relationships)**:\n"
                "This shows which methods call which other methods. "
                "Use this to trace the call chain from source entry point to sink.\n"
                f"```\n{callgraph_summary}\n```"
            )

        if guard_snippets:
            guard_section = ""
            for sf in guard_snippets[:10]:
                guard_section += f"\n--- File: {sf['relative_path']} ---\n{sf['content']}\n"
            prompt_parts.append(
                "\n**Guard-related source code** (for guard semantic analysis):\n"
                "These are the Java source code snippets containing guard checks "
                "(if-blocks, equals/contains/startsWith calls). Use these to evaluate "
                "whether each guard is fail-closed or bypassable.\n"
                f"{guard_section}"
            )
        else:
            # Fallback: use full source code if no structured context available
            prompt_parts.append(f"\n**Decompiled source code**:\n{source_section}")
    else:
        # No structured context — fall back to full source code
        prompt_parts.append(f"\n**Decompiled source code**:\n{source_section}")

    prompt_parts.append(
        f"\nReview only the supplied machine paths or explicit no-path candidate."
        f" Check endpoint semantics and each guard obligation against the bounded code."
        f" Do not invent additional source/sink paths."
    )

    return "\n".join(prompt_parts)


def _build_intermediate_analysis_section(
    intermediate_context: dict[str, Any] | None,
) -> str:
    """Render bounded deterministic facts even when taint engines find no path.

    The context is intentionally evidence-oriented: selector decision, exact
    Semgrep anchors, and per-engine completion diagnostics.  It tells the model
    what is known without promoting co-located facts or a failed zero-path run
    into a data-flow witness.

    When all taint engines are ``not_run`` (default CHA path), emit a compact
    summary instead of verbose semgrep facts — the merged view is the primary
    analysis context and the full fact dump overwhelms the model.
    """
    if not intermediate_context:
        return ""

    flowdroid_ctx = intermediate_context.get("flowdroid") or {}
    appshark_ctx = intermediate_context.get("appshark") or {}
    engines_not_run = (
        flowdroid_ctx.get("status") == "not_run"
        and appshark_ctx.get("status") == "not_run"
    )

    if engines_not_run:
        # Compact mode: fact counts + configured source/sink signatures
        semgrep_facts = intermediate_context.get("semgrep_facts") or []
        fact_counts = {}
        for f in semgrep_facts:
            kind = f.get("kind", "unknown")
            fact_counts[kind] = fact_counts.get(kind, 0) + 1

        compact = {
            "analysis_requirement": intermediate_context.get("analysis_requirement"),
            "taint_engines": "not_run (use merged view for callgraph-based analysis)",
            "semgrep_fact_counts": fact_counts,
            "configured_sources": flowdroid_ctx.get("configured_sources") or [],
            "configured_sinks": flowdroid_ctx.get("configured_sinks") or [],
        }
        return "\n".join(
            [
                "\n**Analysis context**:",
                "IFDS taint engines did not run. Analyze the merged view (callgraph + source)",
                "to trace source→sink flows. Configured source/sink signatures below define",
                "what to look for in the callgraph.",
                "```json",
                json.dumps(compact, ensure_ascii=False, indent=2, sort_keys=True),
                "```",
            ]
        )

    bounded = {
        "analysis_requirement": intermediate_context.get(
            "analysis_requirement"
        ),
        "selector": intermediate_context.get("selector") or {},
        "semgrep_facts": (
            intermediate_context.get("semgrep_facts") or []
        )[:40],
        "flowdroid": intermediate_context.get("flowdroid") or {},
        "appshark": intermediate_context.get("appshark") or {},
    }
    return "\n".join(
        [
            "\n**Intermediate deterministic analysis evidence**:",
            "Interpretation rules:",
            "- source/sink/guard facts are independent observations; they do not prove propagation.",
            "- a machine path is a witness, but still requires exposure and guard review.",
            "- complete_no_paths is bounded negative evidence for the configured model.",
            "- timeout, OOM, solver/type error, missing definitions, or not-run means unknown —",
            "  it is NOT negative evidence. Do not treat engine-not-run as absence of vulnerability.",
            "- when the merged view (callgraph + source) is available, trace source→sink flows",
            "  through the callgraph. Your findings with method signatures will be structurally",
            "  verified. This is the primary analysis path when IFDS taint engines did not run.",
            "- without any evidence (no merged view, no machine path), reachability conclusions",
            "  are semantic hypotheses only.",
            "```json",
            json.dumps(bounded, ensure_ascii=False, indent=2, sort_keys=True),
            "```",
        ]
    )


def _build_taint_path_section(
    taint_paths: list[dict[str, Any]] | None,
) -> str:
    """Build a taint path section for the LLM prompt.

    When taint paths are available from static analysis (FlowDroid or AppShark),
    this section provides the LLM with concrete data-flow evidence. Each path
    shows the source → propagation steps → sink with per-node source context
    (class name, method name, source file, line number, and a short label).

    This helps the LLM:
    1. Focus on the exact data-flow chain rather than searching blindly
    2. Validate guard obligations against the actual propagation path
    3. Avoid false positives from unrelated code patterns
    """
    if not taint_paths:
        return ""

    sections = []
    sections.append("\n**Taint analysis paths** (from static analysis):")
    sections.append(
        "The following data-flow paths were identified by taint analysis. "
        "Each path shows how attacker-controlled data flows from source to sink. "
        "Use these paths to ground your analysis of guard effectiveness.\n"
    )

    for i, path in enumerate(taint_paths[:10]):  # limit to 10 paths
        engine = path.get("engine", "unknown")
        source = path.get("source", [])
        sink = path.get("sink", [])
        target = path.get("target") or []
        path_nodes = path.get("path_nodes") or []
        mapped = path.get("taint_path_mapped") or []

        # Source description
        source_desc = ""
        if isinstance(source, list) and source:
            source_desc = source[0] if source[0] else (source[1] if len(source) > 1 else "")
        elif isinstance(source, str):
            source_desc = source

        # Sink description
        sink_desc = ""
        if isinstance(sink, list) and sink:
            sink_desc = sink[0] if sink[0] else (sink[1] if len(sink) > 1 else "")
        elif isinstance(sink, str):
            sink_desc = sink

        sections.append(f"Path {i + 1} (engine: {engine}):")
        if source_desc:
            sections.append(f"Source: {source_desc}")
        if sink_desc:
            sections.append(f"Sink: {sink_desc}")

        # Build the propagation chain from mapped nodes
        if mapped:
            chain_labels = []
            for node in mapped:
                cls = node.get("class_name") or "?"
                method = node.get("method_name") or "?"
                line = node.get("line_number")
                label = node.get("access_path") or "?"
                src_file = node.get("source_file") or ""
                # Use the statement to derive a short operation label
                stmt = node.get("statement") or ""
                op_label = _short_operation_label(stmt)
                if line and src_file:
                    chain_labels.append(f"  → {cls}.{method}():{line} ({src_file}) [taint: {label}] {op_label}")
                elif method != "?":
                    chain_labels.append(f"  → {cls}.{method}() [taint: {label}] {op_label}")
                else:
                    chain_labels.append(f"  → {label} {op_label}")
            sections.append("Propagation chain:")
            sections.append("\n".join(chain_labels))
        elif target:
            # Fallback: use raw target strings
            sections.append("Propagation steps:")
            for step in target:
                sections.append(f"  → {step}")

        sections.append("")  # blank line between paths

    return "\n".join(sections)


def _short_operation_label(statement: str) -> str:
    """Derive a short human-readable label from a Jimple statement.

    Examples:
      "$r0 = virtualinvoke this.<...Activity: Intent getIntent()>()"
        → "← Activity.getIntent()"
      "virtualinvoke this.<...Activity: void startActivity(Intent)>($r0)"
        → "→ Activity.startActivity()"
      "$r6 = virtualinvoke $r4.<android.net.Uri: String getQueryParameter(String)>($r5)"
        → "← Uri.getQueryParameter()"
      "if $r4 == null goto ..."
        → "[branch]"
    """
    if not statement:
        return ""

    # Assignment: $var = virtualinvoke ...
    assign_match = re.match(
        r"\$\w+\s*=\s*virtualinvoke\s+\S+\.<([\w.]+):\s+\S+\s+(\w+)\(",
        statement,
    )
    if assign_match:
        cls = assign_match.group(1).rsplit(".", 1)[-1]
        method = assign_match.group(2)
        return f"← {cls}.{method}()"

    # Static invoke assignment
    assign_static_match = re.match(
        r"\$\w+\s*=\s*staticinvoke\s+<([\w.]+):\s+\S+\s+(\w+)\(",
        statement,
    )
    if assign_static_match:
        cls = assign_static_match.group(1).rsplit(".", 1)[-1]
        method = assign_static_match.group(2)
        return f"← {cls}.{method}()"

    # Virtual invoke (no assignment — sink call)
    invoke_match = re.match(
        r"virtualinvoke\s+\S+\.<([\w.]+):\s+\S+\s+(\w+)\(",
        statement,
    )
    if invoke_match:
        cls = invoke_match.group(1).rsplit(".", 1)[-1]
        method = invoke_match.group(2)
        return f"→ {cls}.{method}()"

    # Branch
    if statement.startswith("if "):
        return "[branch]"

    # Goto
    if "goto" in statement:
        return "[goto]"

    # New object
    if "new " in statement:
        return "[alloc]"

    return ""


def _vulnerability_pattern_description(scenario_id: str, title: str, guard_config: dict[str, Any]) -> str:
    """Generate a scenario-specific vulnerability pattern description."""
    descriptions = {
        "android.deeplink-webview": (
            "An exported Activity with BROWSABLE intent-filter receives external data via "
            "DeepLink URI, which flows to WebView.loadUrl() without proper validation. "
            "The vulnerability exists when: (1) an Activity is exported with BROWSABLE category, "
            "(2) getIntent().getData() or similar extracts the URI, "
            "(3) the URI data (or derived string) reaches WebView.loadUrl(). "
            "A valid guard would be a fail-closed allowlist checking https scheme + specific host."
        ),
        "android.intent-redirect": (
            "An exported Activity receives an external Intent object and forwards it to "
            "startActivity() without constraining the target. The vulnerability exists when: "
            "(1) an Activity is exported, (2) getIntent() or getIntent().getParcelableExtra() "
            "retrieves an Intent object, (3) that Intent is passed to startActivity() "
            "without setPackage/setComponent/permission protection. "
            "A valid guard would be setPackage/setComponent with compile-time constant argument "
            "or a signature-level permission check that is fail-closed."
        ),
        "android.code-security": (
            "Code-level security risks including: "
            "(1) Hardcoded cryptographic keys (AES/RSA keys as string literals in source), "
            "(2) Plaintext credentials (passwords in source or config), "
            "(3) SQL injection via string concatenation in rawQuery/execSQL, "
            "(4) Sensitive data logging (Log.d/Log.i with sensitive data), "
            "(5) HTTP communication without TLS. "
            "For each finding, identify the specific vulnerability type and location."
        ),
        # ─── Layer A: Manifest Attack Surface ───
        "android.manifest-attack": (
            "Manifest attack surface risks: "
            "(1) Missing or insecure networkSecurityConfig — no cleartext traffic restriction, "
            "(2) Task hijacking — launchMode=singleTask + taskAffinity combination allows "
            "a malicious app to hijack the task stack, "
            "(3) Custom permission with protectionLevel=normal — any app can declare and obtain it. "
            "Check AndroidManifest.xml for these patterns. A valid guard would be: "
            "networkSecurityConfig with cleartextTrafficPermitted=false, "
            "default launchMode or empty taskAffinity, "
            "signature protectionLevel for custom permissions."
        ),
        "android.permission-risk": (
            "Exported component without signature-level permission protection. "
            "Any app can access the exported Activity/Service/Provider/Receiver. "
            "A valid guard would be a signature-level permission protecting the component."
        ),
        # ─── Layer B: ICC ───
        "android.implicit-intent": (
            "Implicit Intent data leakage: sensitive data sent via implicit Intent can be "
            "intercepted by any app that declares a matching intent-filter. "
            "The vulnerability exists when: (1) an Intent is created with an action string "
            "without setPackage, (2) putExtra() adds sensitive data, "
            "(3) sendBroadcast/startActivity sends the Intent. "
            "A valid guard would be setPackage() or LocalBroadcastManager."
        ),
        "android.pending-intent": (
            "PendingIntent forgery: a PendingIntent created with an empty or implicit Intent "
            "can be intercepted and modified by a malicious app. "
            "The vulnerability exists when: (1) PendingIntent.getActivity/getService/getBroadcast "
            "is called with new Intent() or an implicit Intent, "
            "(2) FLAG_IMMUTABLE is not set, "
            "(3) the PendingIntent is handed to another app. "
            "A valid guard would be explicit Intent + FLAG_IMMUTABLE."
        ),
        "android.intent-parse-uri": (
            "Intent.parseUri() injection: constructing an Intent from an untrusted string "
            "allows loading arbitrary components. "
            "The vulnerability exists when: (1) Intent.parseUri() is called with user input, "
            "(2) the resulting Intent is passed to startActivity without setPackage. "
            "A valid guard would be setPackage() after parseUri()."
        ),
        "android.sticky-broadcast": (
            "Sticky broadcast abuse: data sent via sendStickyBroadcast persists and can be "
            "read by any app. The vulnerability exists when: (1) sendStickyBroadcast is called, "
            "(2) the Intent contains sensitive data. "
            "A valid guard would be using regular broadcast or LocalBroadcastManager."
        ),
        # ─── Layer C: Content Provider ───
        "android.provider-risk": (
            "Exported Content Provider SQL injection and data leakage. "
            "The vulnerability exists when: (1) a ContentProvider is exported, "
            "(2) query() uses selection/projection/sortOrder without validation, "
            "(3) rawQuery uses string concatenation. "
            "A valid guard would be parameterized queries + signature permission."
        ),
        "android.provider-sql": (
            "Content Provider SQL injection via projection and sortOrder parameters. "
            "The vulnerability exists when: (1) query() receives projection/sortOrder, "
            "(2) these are used directly in rawQuery without validation. "
            "A valid guard would be whitelist validation for projection columns and "
            "parameterized queries for sortOrder."
        ),
        "android.provider-path-traversal": (
            "Content Provider path traversal via openFile(). "
            "The vulnerability exists when: (1) openFile() is implemented, "
            "(2) URI path is used to construct a file path without validation, "
            "(3) '../' in the path allows reading files outside the intended directory. "
            "A valid guard would be checking for '..' and using getCanonicalPath()."
        ),
        "android.provider-call-abuse": (
            "Content Provider call() method abuse. "
            "The vulnerability exists when: (1) call() method is implemented, "
            "(2) the method name parameter is used to invoke arbitrary operations. "
            "A valid guard would be a method name whitelist."
        ),
        "android.provider-grant-uri": (
            "grantUriPermission abuse — URI access permissions granted too broadly. "
            "The vulnerability exists when: (1) grantUriPermission is called, "
            "(2) FLAG_GRANT_READ_URI_PERMISSION is set on an Intent, "
            "(3) the URI points to sensitive content. "
            "A valid guard would be minimal permissions + non-sensitive URI content."
        ),
        # ─── Layer D: WebView Security ───
        "android.webview-risk": (
            "WebView security risks: "
            "(1) setAllowFileAccess(true) — local files accessible via file:// URLs, "
            "(2) setAllowUniversalAccessFromFileURLs(true) — JS can read any local file, "
            "(3) URL validation using contains/substring — can be bypassed, "
            "(4) setMixedContentMode(ALWAYS_ALLOW) — HTTP resources on HTTPS pages. "
            "A valid guard would be: setAllowFileAccess(false), "
            "setAllowUniversalAccessFromFileURLs(false), "
            "equals/startsWith for URL validation, "
            "MIXED_CONTENT_NEVER_ALLOW."
        ),
        "android.config-risk": (
            "Configuration-level security risks: "
            "(1) allowBackup=true — adb backup can extract app data, "
            "(2) debuggable=true — app can be debugged on non-rooted devices, "
            "(3) WebView SSL bypass — handler.proceed() in onReceivedSslError, "
            "(4) HTTP communication — using http:// URLs, "
            "(5) addJavascriptInterface — exposing Java objects to JS. "
            "A valid guard would be: allowBackup=false, debuggable removed, "
            "handler.cancel() for SSL errors, HTTPS only, @JavascriptInterface."
        ),
        # ─── Layer E: Cryptography ───
        "android.crypto-risk": (
            "Cryptographic security risks: "
            "(1) Hardcoded RSA key — RSA key material in source code, "
            "(2) Weak algorithms — DES/MD5/SHA1/RC4, "
            "(3) ECB mode — identical plaintext blocks produce identical ciphertext, "
            "(4) Hardcoded IV — initialization vector should be random, "
            "(5) Insecure random — java.util.Random used for security, "
            "(6) Weak key derivation — low PBKDF2 iteration count or hardcoded salt. "
            "A valid guard would be: Android Keystore, AES-GCM, SecureRandom, "
            "PBKDF2 with ≥600000 iterations."
        ),
        # ─── Layer F: Network Security ───
        "android.network-risk": (
            "Network security risks: "
            "(1) Custom TrustManager that trusts all certificates — MITM attack possible, "
            "(2) ALLOW_ALL_HOSTNAME_VERIFIER — accepts any hostname, "
            "(3) Hardcoded HTTP endpoint — should use HTTPS. "
            "A valid guard would be: system default TrustManager, "
            "StrictHostnameVerifier, HTTPS for all endpoints."
        ),
        # ─── Layer G: Data Storage ───
        "android.storage-risk": (
            "Data storage security risks: "
            "(1) MODE_WORLD_READABLE/WRITEABLE — deprecated, any app can read/write, "
            "(2) Sensitive data on external storage — any app with storage permission can read, "
            "(3) SQLite database on external storage — any app can read/modify, "
            "(4) Database password hardcoded in source, "
            "(5) Crash report may contain sensitive data. "
            "A valid guard would be: MODE_PRIVATE, internal storage, "
            "SQLCipher, EncryptedSharedPreferences, data scrubbing."
        ),
        # ─── Layer H: Code Injection ───
        "android.injection-command": (
            "Command injection via Runtime.exec / ProcessBuilder. "
            "The vulnerability exists when: (1) external data (Intent extras, URI params) "
            "is used to construct a command, (2) Runtime.exec() or ProcessBuilder executes it. "
            "A valid guard would be whitelist validation of command arguments."
        ),
        "android.injection-reflection": (
            "Reflection injection via Class.forName / Method.invoke. "
            "The vulnerability exists when: (1) user-controlled data determines the class "
            "or method name, (2) Class.forName() loads arbitrary classes, "
            "(3) Method.invoke() calls arbitrary methods. "
            "A valid guard would be a class/method name whitelist."
        ),
        "android.injection-deserialization": (
            "Deserialization vulnerability via ObjectInputStream.readObject. "
            "The vulnerability exists when: (1) external data is deserialized, "
            "(2) ObjectInputStream.readObject() instantiates arbitrary objects, "
            "(3) getSerializableExtra() passes untrusted data. "
            "A valid guard would be type validation or JSON serialization."
        ),
        "android.injection-xxe": (
            "XXE vulnerability — XML parsing without disabling external entities. "
            "The vulnerability exists when: (1) DocumentBuilderFactory or SAXParserFactory "
            "is used, (2) external entities are not disabled via setFeature(). "
            "A valid guard would be: setFeature('disallow-doctype-decl', true)."
        ),
        "android.injection-zipslip": (
            "Zip Slip vulnerability — file extraction path traversal. "
            "The vulnerability exists when: (1) ZIP entries are extracted, "
            "(2) entry.getName() is used to construct the output file path, "
            "(3) '../' in the entry name allows writing outside the target directory. "
            "A valid guard would be: checking for '..' and using getCanonicalPath()."
        ),
        # ─── Layer I: Runtime Protection ───
        "android.runtime-protection": (
            "Runtime protection checks (absence detection): "
            "(1) Root detection — check for su binary, Superuser.apk, SafetyNet, "
            "(2) Debug detection — Debug.isDebuggerConnected(), FLAG_DEBUGGABLE, "
            "(3) Screenshot protection — FLAG_SECURE prevents screenshots, "
            "(4) Biometric bypass — setDeviceCredentialAllowed(true) allows fallback, "
            "(5) Emulator detection — Build.FINGERPRINT, Build.HARDWARE checks. "
            "Report which protections are present or absent."
        ),
        # ─── Layer J: Third-Party SDK ───
        "android.sdk-risk": (
            "Third-party SDK security risks: "
            "(1) Known vulnerable SDK version — check for CVEs in detected SDKs, "
            "(2) SDK data collection — tracking APIs, advertising IDs, "
            "(3) SDK hardcoded key — API keys in source code. "
            "Identify SDKs by their package names and check for known vulnerabilities."
        ),
        # ─── Layer K: Privacy Compliance ───
        "android.privacy-risk": (
            "Privacy compliance risks: "
            "(1) Device fingerprinting — collecting IMEI, Android ID, advertising ID, "
            "(2) Excessive data collection — location, contacts, SMS, call logs, "
            "(3) Sensitive API access — contacts, SMS, location without clear purpose. "
            "Check for data collection that exceeds the app's stated purpose."
        ),
    }
    return descriptions.get(scenario_id, f"Look for: {title}")


# ─── Main analysis orchestration ───


def run_llm_analysis(
    *,
    sources: Path | None,
    artifact_sha: str,
    scenario: Any,
    manifest_facts: dict[str, Any] | None = None,
    config: LLMConfig | None = None,
    stage_dir: Path | None = None,
    taint_paths: list[dict[str, Any]] | None = None,
    intermediate_context: dict[str, Any] | None = None,
    jimple_dir: Path | None = None,
    callgraph_dir: Path | None = None,
    callgraph_edges_path: Path | None = None,
    callgraph_edges: dict[str, set[str]] | None = None,
    flowdroid_stderr: str | None = None,
    method_names_by_class: dict[str, frozenset[str]] | None = None,
    source_by_class: dict[str, Path] | None = None,
    merged_view_prebuilt: dict[str, Any] | None = None,
) -> tuple[dict[str, Any], list[dict[str, Any]]]:
    """Run LLM analysis for a single scenario.

    Returns:
      (stage_result_dict, findings_list) — same pattern as run_semgrep/run_appshark

    The stage_result_dict contains:
      - stage: "llm"
      - status: "complete" | "timeout" | "error" | "unavailable" | "disabled"
      - coverage: "complete" | "degraded" | "not_applicable"
      - elapsed_ms: int
      - errors: list of error strings
      - findings_count: int
      - model: str
      - producer: {name, model, api}

    Input strategy (v3 — PLAN-005):
      Priority order for LLM context:
        1. merged_view (CHA callgraph + JADX path slice) — new default
        2. structured_context (Jimple IR + Callgraph) — legacy
        3. source_files (raw Java source) — last resort
      The merged_view is used when callgraph_edges (pre-loaded) or
      callgraph_edges_path (from cha_exporter) is available. When
      callgraph_edges is provided, it skips the 1.1GB JSONL read.

    Performance indexes (v4 — algorithm fix):
      When method_names_by_class and source_by_class are provided (built once
      in run_llm_multi_scenario), the merged view construction uses O(1) class-
      scoped lookups instead of O(N*M) string scans. When merged_view_prebuilt
      is provided, the entire build_merged_view call is skipped (merged view
      was built in the main thread before dispatching to workers).
    """
    if config is None:
        config = LLMConfig.from_env()

    started = time.monotonic()

    # ── Disabled: skip entirely ──
    if not config.enabled:
        return (
            {
                "stage": "llm",
                "status": "disabled",
                "coverage": "not_applicable",
                "elapsed_ms": 0,
                "errors": [],
                "findings_count": 0,
                "producer": {"name": "llm", "model": config.model, "api": config.api},
            },
            [],
        )

    # ── No source tree: unavailable ──
    if not sources or not sources.is_dir():
        return (
            {
                "stage": "llm",
                "status": "unavailable",
                "coverage": "degraded",
                "elapsed_ms": 0,
                "errors": ["JADX source tree unavailable for LLM analysis"],
                "findings_count": 0,
                "producer": {"name": "llm", "model": config.model, "api": config.api},
            },
            [],
        )

    # ── Collect context: merged_view > structured_context > raw source ──
    merged_view = merged_view_prebuilt  # Use pre-built if available (CPU phase done)
    structured_context = None
    source_files = []

    # Priority 1: merged view (CHA callgraph + JADX path slice) — new default
    if not merged_view and (callgraph_edges or (callgraph_edges_path and callgraph_edges_path.is_file())):
        merged_view = build_merged_view(
            sources,
            scenario,
            callgraph_edges_path=callgraph_edges_path,
            callgraph_edges=callgraph_edges,
            manifest_facts=manifest_facts,
            intermediate_context=intermediate_context,
            max_bytes=15_000,
            method_names_by_class=method_names_by_class,
            source_by_class=source_by_class,
        )
        if not merged_view.get("merged_text"):
            merged_view = None  # Fall through to structured context

    # Priority 2: structured context (Jimple IR + Callgraph) — legacy
    if not merged_view and (jimple_dir or callgraph_dir):
        structured_context = collect_structured_context(
            sources,
            scenario,
            jimple_dir=jimple_dir,
            callgraph_dir=callgraph_dir,
            flowdroid_stderr=flowdroid_stderr,
            manifest_facts=manifest_facts,
            intermediate_context=intermediate_context,
            max_bytes=64_000,
        )
        # Only use structured context if we actually got Jimple or Callgraph data
        if not structured_context.get("jimple_summary") and not structured_context.get("callgraph_summary"):
            structured_context = None  # Fall back to source files

    # Priority 3: raw Java source collection — last resort
    if not merged_view and not structured_context:
        source_files = collect_source_files(
            sources,
            scenario,
            max_bytes=config.max_source_bytes,
            intermediate_context=intermediate_context,
            manifest_facts=manifest_facts,
        )

    if not source_files and not structured_context and not merged_view:
        return (
            {
                "stage": "llm",
                "status": "complete",
                "coverage": "degraded",
                "elapsed_ms": round((time.monotonic() - started) * 1000),
                "errors": ["No relevant source files or structured context found for LLM analysis"],
                "findings_count": 0,
                "producer": {"name": "llm", "model": config.model, "api": config.api},
            },
            [],
        )

    # ── Build prompts ──
    system_prompt = build_system_prompt()
    user_prompt = build_scenario_prompt(
        scenario,
        source_files,
        manifest_facts,
        taint_paths=taint_paths,
        intermediate_context=intermediate_context,
        structured_context=structured_context,
        merged_view=merged_view,
    )
    if stage_dir and intermediate_context:
        stage_dir.mkdir(parents=True, exist_ok=True)
        (stage_dir / "intermediate-context.json").write_text(
            json.dumps(
                intermediate_context,
                ensure_ascii=False,
                indent=2,
                sort_keys=True,
            )
            + "\n",
            encoding="utf-8",
        )

    # ── Call LLM ──
    _log_llm_progress(f"llm: {_get_scenario_id(scenario)} — calling API")
    llm_result = call_llm(
        user_prompt,
        config,
        system_prompt=system_prompt,
        timeout_seconds=config.timeout,
    )

    elapsed_ms = round((time.monotonic() - started) * 1000)

    # ── Handle LLM call failures ──
    if llm_result["status"] in ("error", "timeout"):
        errors = [llm_result.get("error", "LLM call failed")]
        if stage_dir:
            stage_dir.mkdir(parents=True, exist_ok=True)
            (stage_dir / "error.txt").write_text(errors[0], encoding="utf-8")
        return (
            {
                "stage": "llm",
                "status": llm_result["status"],
                "coverage": "degraded",
                "elapsed_ms": elapsed_ms,
                "errors": errors,
                "findings_count": 0,
                "producer": {"name": "llm", "model": config.model, "api": config.api},
            },
            [],
        )

    # ── Parse response ──
    raw_response = llm_result.get("response")
    findings = parse_llm_response(raw_response, artifact_sha, scenario)
    validate_llm_finding_locations(findings, sources)

    # Fill model_used in extensions
    for f in findings:
        ext = f.get("extensions") or {}
        llm_ext = ext.get("llm_analysis") or {}
        llm_ext["model_used"] = config.model

    # ── Write stage artifacts ──
    if stage_dir:
        stage_dir.mkdir(parents=True, exist_ok=True)
        # Save raw LLM response for evidence
        if raw_response:
            (stage_dir / "response.json").write_text(
                json.dumps({
                    "scenario_id": scenario.scenario_id if hasattr(scenario, "scenario_id") else "unknown",
                    "model": config.model,
                    "api": config.api,
                    "raw_response": raw_response,
                    "thinking": llm_result.get("thinking", "")[:5000],
                    "usage": llm_result.get("usage", {}),
                    "findings_parsed": len(findings),
                }, ensure_ascii=False, indent=2),
                encoding="utf-8",
            )
        # Save parsed findings
        if findings:
            (stage_dir / "llm-findings.json").write_text(
                json.dumps(findings, ensure_ascii=False, indent=2),
                encoding="utf-8",
            )

    _log_llm_progress(f"llm: {_get_scenario_id(scenario)} — done (findings={len(findings)})")
    return (
        {
            "stage": "llm",
            "status": "complete",
            # LLM completed successfully — coverage is "complete" even when 0 findings.
            # "degraded" is reserved for LLM call failures (error/timeout/no-source).
            # Returning 0 findings is a valid analytical result, not a coverage gap.
            "coverage": "complete",
            "elapsed_ms": elapsed_ms,
            "errors": [],
            "findings_count": len(findings),
            "producer": {"name": "llm", "model": config.model, "api": config.api},
            "usage": llm_result.get("usage", {}),
            "analysis_scope": {
                "mode": "bounded_intermediate_context",
                "source_file_count": len(source_files),
                "machine_path_count": len(taint_paths or []),
                "semgrep_fact_count": len(
                    (intermediate_context or {}).get("semgrep_facts") or []
                ),
            },
        },
        findings,
    )


def _get_scenario_id(scenario: Any) -> str:
    """Extract scenario_id from a scenario object."""
    return scenario.scenario_id if hasattr(scenario, "scenario_id") else "unknown"


def run_llm_multi_scenario(
    *,
    sources: Path | None,
    artifact_sha: str,
    scenario_pack: Any,
    active_scenario_ids: list[str],
    manifest_facts: dict[str, Any] | None = None,
    config: LLMConfig | None = None,
    stage_base_dir: Path | None = None,
    taint_paths_per_scenario: dict[str, list[dict[str, Any]]] | None = None,
    intermediate_contexts: dict[str, dict[str, Any]] | None = None,
    jimple_dir: Path | None = None,
    callgraph_dir: Path | None = None,
    callgraph_edges_path: Path | None = None,
    flowdroid_stderr_per_scenario: dict[str, str] | None = None,
) -> tuple[dict[str, dict[str, Any]], list[dict[str, Any]]]:
    """Run LLM analysis for all active scenarios in parallel.

    Architecture (v4 — CPU/API phase separation):
      Phase 1 (main thread): Build shared indexes and merged views.
        - Load callgraph edges once (avoid 15× 1.1GB JSONL reads)
        - Build method_names_by_class index once (O(E) single pass)
        - Build source_by_class index once (single rglob of source tree)
        - Build merged views for all scenarios (O(|relevant|) per scenario)
      Phase 2 (ThreadPoolExecutor): LLM API calls only.
        - Workers receive pre-built merged views (no Python dict traversal)
        - Concurrency limited by config.max_concurrency (default: 3)
        - Workers are I/O-bound (network), not CPU-bound

    This separation eliminates the three main bottlenecks:
      1. _extract_java_methods O(N*M) string scan → O(1) class-scoped index
      2. Per-scenario callgraph_methods set rebuild → shared once-built index
      3. Three threads simultaneously traversing 6.8M-edge dicts →
         single-threaded index build + parallel I/O

    Returns:
      (per_scenario_results, all_findings)

    per_scenario_results maps scenario_id → stage_result_dict
    all_findings is the combined list of findings from all scenarios
    """
    if config is None:
        config = LLMConfig.from_env()

    if not config.enabled:
        # Return disabled for all scenarios
        disabled_result = {
            "stage": "llm",
            "status": "disabled",
            "coverage": "not_applicable",
            "elapsed_ms": 0,
            "errors": [],
            "findings_count": 0,
            "producer": {"name": "llm", "model": config.model, "api": config.api},
        }
        return {sid: disabled_result for sid in active_scenario_ids}, []

    # ═══════════════════════════════════════════════════════════
    # Phase 1: CPU-intensive index build (main thread, no GIL contention)
    # ═══════════════════════════════════════════════════════════
    preloaded_edges: dict[str, set[str]] | None = None
    method_names_by_class: dict[str, frozenset[str]] | None = None
    source_by_class: dict[str, Path] | None = None

    if callgraph_edges_path and callgraph_edges_path.is_file():
        _log_llm_progress(f"llm: loading CHA callgraph from {callgraph_edges_path.name} ...")
        from ampkit_static.cha_exporter import load_callgraph_edges_jsonl
        t0 = time.monotonic()
        preloaded_edges = load_callgraph_edges_jsonl(callgraph_edges_path)
        elapsed_load = time.monotonic() - t0
        _log_llm_progress(
            f"llm: CHA callgraph loaded ({len(preloaded_edges)} callers, {elapsed_load:.1f}s)"
        )

        # Build method_names_by_class index once (shared across all scenarios)
        t1 = time.monotonic()
        method_names_by_class = _build_method_names_by_class(preloaded_edges)
        elapsed_idx = time.monotonic() - t1
        _log_llm_progress(
            f"llm: method_names_by_class index built "
            f"({len(method_names_by_class)} classes, {elapsed_idx:.1f}s)"
        )

    # Build source_by_class index once (single rglob of source tree)
    if sources and sources.is_dir():
        t2 = time.monotonic()
        source_by_class = _build_source_by_class(sources)
        elapsed_src = time.monotonic() - t2
        _log_llm_progress(
            f"llm: source_by_class index built "
            f"({len(source_by_class)} classes, {elapsed_src:.1f}s)"
        )

    # Build merged views for all scenarios (main thread, single-threaded)
    # This is the CPU-bound part — no benefit from threading due to GIL.
    # Each merged view uses the shared indexes for O(|relevant|) lookup.
    merged_views: dict[str, dict[str, Any] | None] = {}
    if preloaded_edges and sources and sources.is_dir():
        t3 = time.monotonic()
        for sid in active_scenario_ids:
            scenario = scenario_pack.scenario(sid)
            scenario_intermediate_context = (
                (intermediate_contexts or {}).get(sid)
            )
            mv = build_merged_view(
                sources,
                scenario,
                callgraph_edges=preloaded_edges,
                manifest_facts=manifest_facts,
                intermediate_context=scenario_intermediate_context,
                max_bytes=15_000,
                method_names_by_class=method_names_by_class,
                source_by_class=source_by_class,
            )
            merged_views[sid] = mv if mv.get("merged_text") else None
        elapsed_mv = time.monotonic() - t3
        _log_llm_progress(
            f"llm: merged views built for {len(active_scenario_ids)} scenarios ({elapsed_mv:.1f}s)"
        )

    # ═══════════════════════════════════════════════════════════
    # Phase 2: I/O-bound LLM API calls (ThreadPoolExecutor)
    # ═══════════════════════════════════════════════════════════
    import concurrent.futures

    per_scenario: dict[str, dict[str, Any]] = {}
    all_findings: list[dict[str, Any]] = []

    def _run_one(scenario_id: str) -> tuple[str, dict[str, Any], list[dict[str, Any]]]:
        """Run LLM analysis for a single scenario — designed for ThreadPoolExecutor.

        In v4, this worker receives a pre-built merged view and does NOT
        traverse callgraph_edges or source tree. It only builds the prompt
        and calls the LLM API — pure I/O.
        """
        scenario = scenario_pack.scenario(scenario_id)
        sc_dir = stage_base_dir / scenario_id / "llm" if stage_base_dir else None
        # Get taint paths for this scenario
        scenario_taint_paths = None
        if taint_paths_per_scenario:
            scenario_taint_paths = taint_paths_per_scenario.get(scenario_id)
        scenario_intermediate_context = (
            (intermediate_contexts or {}).get(scenario_id)
        )

        stage_result, findings = run_llm_analysis(
            sources=sources,
            artifact_sha=artifact_sha,
            scenario=scenario,
            manifest_facts=manifest_facts,
            config=config,
            stage_dir=sc_dir,
            taint_paths=scenario_taint_paths,
            intermediate_context=scenario_intermediate_context,
            jimple_dir=jimple_dir,
            callgraph_dir=callgraph_dir,
            callgraph_edges_path=callgraph_edges_path,
            callgraph_edges=preloaded_edges,
            flowdroid_stderr=(
                (flowdroid_stderr_per_scenario or {}).get(scenario_id)
            ),
            method_names_by_class=method_names_by_class,
            source_by_class=source_by_class,
            merged_view_prebuilt=merged_views.get(scenario_id),
        )
        return scenario_id, stage_result, findings

    max_workers = min(config.max_concurrency, len(active_scenario_ids))
    with concurrent.futures.ThreadPoolExecutor(max_workers=max_workers) as executor:
        futures = {
            executor.submit(_run_one, sid): sid
            for sid in active_scenario_ids
        }
        for future in concurrent.futures.as_completed(futures):
            submitted_scenario_id = futures[future]
            try:
                scenario_id, stage_result, findings = future.result()
            except Exception as exc:
                scenario_id = submitted_scenario_id
                stage_result = {
                    "stage": "llm",
                    "status": "error",
                    "coverage": "degraded",
                    "elapsed_ms": 0,
                    "errors": [f"isolated LLM worker failure: {exc}"],
                    "findings_count": 0,
                    "producer": {"name": "llm", "model": config.model, "api": config.api},
                }
                findings = []
            per_scenario[scenario_id] = stage_result
            all_findings.extend(findings)

    return per_scenario, all_findings


# ─── Gap analysis (Spec-005) ───


def build_gap_system_prompt() -> str:
    """System prompt for LLM Gap analysis — second pass looking for missed vulnerabilities."""
    return """You are an expert Android security analyst performing a Gap analysis.
Your task is to review the decompiled source code and identify vulnerabilities
that may have been missed by the initial automated analysis (semgrep/AppShark/FlowDroid).

Focus on:
1. Vulnerabilities that pattern-based tools might miss (complex data flows, implicit calls)
2. Misconfigured guards or sanitizers that don't actually prevent the attack
3. Vulnerability patterns not covered by the initial scan's rules
4. Code patterns that look safe but have subtle bypass possibilities

For each vulnerability found, provide:
1. The exact vulnerability type
2. Severity (high/medium/low)
3. Confidence (high/medium/low)
4. Description of why this might have been missed by other tools
5. Source location (file, line, method)
6. Sink location (file, line, method)
7. A structured, per-obligation guard assessment
8. How the data flows from source to sink
9. Remediation

Guard-like code is not proof. Never mark a finding safe or suppressed based on
an LLM assessment. Every requested obligation needs exact code/control-flow
evidence; missing or uncertain obligations are false.

Respond with valid JSON:
```json
{
  "findings": [
    {
      "vulnerability_type": "...",
      "severity": "high|medium|low",
      "confidence": "high|medium|low",
      "description": "...",
      "gap_reason": "why this was missed by other engines",
      "source_location": {"file": "...", "line": N, "method": "..."},
      "sink_location": {"file": "...", "line": N, "method": "..."},
      "guard_analysis": {
        "guard_seen": true/false,
        "description": "...",
        "proof_obligations": {
          "obligation_name": {
            "satisfied": true/false,
            "evidence": "exact code/control-flow reason"
          }
        },
        "limitations": ["..."]
      },
      "guard_assessment": {
        "source": "llm_advisory",
        "assessment": "fail_closed|bypassable|not_seen",
        "reasoning": "explanation of why the guard blocks or fails to block the dangerous path",
        "confidence": "high|medium|low"
      },
      "taint_flow_description": "...",
      "remediation": "..."
    }
  ]
}
```

If no gaps found, return: {"findings": []}
Do NOT include explanations outside the JSON."""


def build_gap_prompt(
    scenario: Any,
    source_files: list[dict[str, Any]],
    existing_findings_summary: str | None = None,
    manifest_facts: dict[str, Any] | None = None,
    *,
    structured_context: dict[str, Any] | None = None,
    tool_blind_spots: dict[str, Any] | None = None,
) -> str:
    """Build the user prompt for Gap analysis — focused on finding missed vulnerabilities.

    Gap analysis is a tool blind-spot supplement, not a second LLM scan. It
    receives information about what the tools already know (source/sink definitions,
    rule coverage) and focuses on what they missed.
    """
    scenario_id = scenario.scenario_id if hasattr(scenario, "scenario_id") else "unknown"
    title = scenario.title if hasattr(scenario, "title") else scenario_id

    # Source code section — only used as fallback when no structured context
    source_section = ""
    for sf in source_files[:20]:
        source_section += f"\n--- File: {sf['relative_path']} ---\n{sf['content']}\n"

    # Existing findings summary
    findings_section = ""
    if existing_findings_summary:
        findings_section = f"\n**Already found by other engines**:\n{existing_findings_summary}\n"

    # Manifest facts
    manifest_section = ""
    if manifest_facts:
        for key in ("package", "exported_browsable", "exported_activity", "debuggable"):
            if key in manifest_facts:
                manifest_section += f"- {key}: {manifest_facts[key]}\n"

    parts = [
        f"This is a Gap analysis pass for the scenario: **{title}** ({scenario_id})",
        f"\nThe initial scan has already found some vulnerabilities. Now look for ones that may have been missed.",
        f"\nFocus on: complex data flows, implicit calls, misconfigured guards, subtle bypasses.",
        f"\nGuard proof obligations: {_guard_obligation_prompt(scenario_id)}",
    ]
    if findings_section:
        parts.append(findings_section)

    # ── Tool blind spots: what tools didn't cover ──
    if tool_blind_spots:
        blind_section = "\n**Tool blind spots** (what the tools did NOT cover):\n"
        known_sources = tool_blind_spots.get("known_sources", [])
        known_sinks = tool_blind_spots.get("known_sinks", [])
        if known_sources:
            blind_section += f"FlowDroid known sources ({len(known_sources)}): These are already covered.\n"
            for src in known_sources[:20]:
                blind_section += f"  - {src}\n"
            blind_section += "Look for OTHER source methods not in this list (e.g., third-party SDK wrappers, custom getIntent() wrappers).\n"
        if known_sinks:
            blind_section += f"FlowDroid known sinks ({len(known_sinks)}): These are already covered.\n"
            for snk in known_sinks[:20]:
                blind_section += f"  - {snk}\n"
            blind_section += "Look for OTHER sink methods not in this list (e.g., custom WebView subclasses, reflection-based startActivity).\n"
        parts.append(blind_section)

    if manifest_section:
        parts.append(f"\n**Manifest facts**:\n{manifest_section}")

    # ── Structured context: Jimple + Callgraph (preferred) ──
    if structured_context:
        jimple_summary = structured_context.get("jimple_summary", "")
        callgraph_summary = structured_context.get("callgraph_summary", "")
        guard_snippets = structured_context.get("guard_snippets", [])

        if jimple_summary:
            parts.append(
                "\n**Jimple IR (data flow)**:\n"
                "Soot's intermediate representation. Focus on data flows that bypass "
                "the known source/sink definitions above.\n"
                f"```\n{jimple_summary}\n```"
            )
        if callgraph_summary:
            parts.append(
                "\n**Callgraph (call relations)**:\n"
                "Look for call chains that reach dangerous APIs through "
                "indirect/wrapper methods not in the known sink list.\n"
                f"```\n{callgraph_summary}\n```"
            )
        if guard_snippets:
            guard_section = ""
            for sf in guard_snippets[:10]:
                guard_section += f"\n--- File: {sf['relative_path']} ---\n{sf['content']}\n"
            parts.append(
                "\n**Guard-related source code**:\n"
                "Check if these guards are fail-closed or bypassable.\n"
                f"{guard_section}"
            )
        else:
            parts.append(f"\n**Source code**:\n{source_section}")
    else:
        parts.append(f"\n**Source code**:\n{source_section}")

    parts.append(f"\nFind vulnerabilities that the initial scan might have missed.")

    return "\n".join(parts)


def parse_gap_response(
    raw_response: str | None,
    artifact_sha: str,
    scenario: Any,
) -> list[dict[str, Any]]:
    """Parse Gap analysis response into findings with evidence_level = llm_gap_analysis."""
    # Use same parsing as normal LLM analysis, but override evidence_level
    base_findings = parse_llm_response(raw_response, artifact_sha, scenario)

    # Override evidence_level and add gap_reason to extensions
    for f in base_findings:
        f["evidence_level"] = "llm_gap_analysis"
        ext = f.get("extensions") or {}
        llm_ext = ext.get("llm_analysis") or {}
        # Extract gap_reason from the raw item (if present)
        llm_ext["analysis_type"] = "gap"
        f["extensions"] = ext

    return base_findings


def summarize_existing_findings(findings: list[dict[str, Any]]) -> str:
    """Create a concise summary of existing findings for the Gap analysis prompt."""
    lines = []
    for f in findings[:10]:  # limit to top 10
        scenario_id = f.get("scenario_id", "?")
        verdict = f.get("verdict", "?")
        evidence = f.get("evidence_level", "?")
        title = f.get("title", "?")[:60]
        source = f.get("source") or {}
        display = source.get("display") or {}
        if isinstance(display, dict):
            loc = f"{display.get('path', '?')}:{display.get('line', '?')}"
        else:
            loc = "unknown"
        lines.append(f"- [{scenario_id}] {verdict} ({evidence}): {title} @ {loc}")
    if len(findings) > 10:
        lines.append(f"... and {len(findings) - 10} more findings")
    return "\n".join(lines)


def run_gap_analysis(
    *,
    sources: Path | None,
    artifact_sha: str,
    scenario: Any,
    existing_findings: list[dict[str, Any]] | None = None,
    manifest_facts: dict[str, Any] | None = None,
    config: LLMConfig | None = None,
    stage_dir: Path | None = None,
) -> tuple[dict[str, Any], list[dict[str, Any]]]:
    """Run LLM Gap analysis for a single scenario.

    Gap analysis is a second-pass LLM review that looks for vulnerabilities
    missed by the initial automated analysis. It runs after UNION merge,
    so it knows what has already been found.

    Returns:
      (stage_result_dict, findings_list) — same pattern as run_llm_analysis
      Gap findings have evidence_level = "llm_gap_analysis"
    """
    if config is None:
        config = LLMConfig.from_env()

    started = time.monotonic()

    if not config.enabled:
        return (
            {"stage": "llm_gap", "status": "disabled", "coverage": "not_applicable",
             "elapsed_ms": 0, "errors": [], "findings_count": 0,
             "producer": {"name": "llm_gap", "model": config.model, "api": config.api}},
            [],
        )

    if not sources or not sources.is_dir():
        return (
            {"stage": "llm_gap", "status": "unavailable", "coverage": "degraded",
             "elapsed_ms": 0, "errors": ["JADX source tree unavailable"], "findings_count": 0,
             "producer": {"name": "llm_gap", "model": config.model, "api": config.api}},
            [],
        )

    # Collect source files
    source_files = collect_source_files(sources, scenario, max_bytes=config.max_source_bytes // 2)  # smaller budget for gap
    if not source_files:
        return (
            {"stage": "llm_gap", "status": "complete", "coverage": "degraded",
             "elapsed_ms": round((time.monotonic() - started) * 1000),
             "errors": ["No relevant source files"], "findings_count": 0,
             "producer": {"name": "llm_gap", "model": config.model, "api": config.api}},
            [],
        )

    # Build prompt with existing findings summary
    findings_summary = summarize_existing_findings(existing_findings or []) if existing_findings else None
    system_prompt = build_gap_system_prompt()
    user_prompt = build_gap_prompt(scenario, source_files, findings_summary, manifest_facts)

    # Call LLM
    _log_llm_progress(f"gap: {_get_scenario_id(scenario)} — calling API")
    llm_result = call_llm(user_prompt, config, system_prompt=system_prompt, timeout_seconds=config.timeout)
    elapsed_ms = round((time.monotonic() - started) * 1000)

    if llm_result["status"] in ("error", "timeout"):
        errors = [llm_result.get("error", "LLM call failed")]
        if stage_dir:
            stage_dir.mkdir(parents=True, exist_ok=True)
            (stage_dir / "error.txt").write_text(errors[0], encoding="utf-8")
        return (
            {"stage": "llm_gap", "status": llm_result["status"], "coverage": "degraded",
             "elapsed_ms": elapsed_ms, "errors": errors, "findings_count": 0,
             "producer": {"name": "llm_gap", "model": config.model, "api": config.api}},
            [],
        )

    # Parse response with gap-specific handler
    raw_response = llm_result.get("response")
    findings = parse_gap_response(raw_response, artifact_sha, scenario)

    # Fill model_used
    for f in findings:
        ext = f.get("extensions") or {}
        llm_ext = ext.get("llm_analysis") or {}
        llm_ext["model_used"] = config.model

    # Write stage artifacts
    if stage_dir:
        stage_dir.mkdir(parents=True, exist_ok=True)
        if raw_response:
            (stage_dir / "gap-response.json").write_text(
                json.dumps({
                    "scenario_id": scenario.scenario_id if hasattr(scenario, "scenario_id") else "unknown",
                    "model": config.model, "analysis_type": "gap",
                    "raw_response": raw_response,
                    "usage": llm_result.get("usage", {}),
                    "findings_parsed": len(findings),
                    "existing_findings_count": len(existing_findings or []),
                }, ensure_ascii=False, indent=2),
                encoding="utf-8",
            )
        if findings:
            (stage_dir / "gap-findings.json").write_text(
                json.dumps(findings, ensure_ascii=False, indent=2),
                encoding="utf-8",
            )

    _log_llm_progress(f"gap: {_get_scenario_id(scenario)} — done (findings={len(findings)})")
    return (
        {"stage": "llm_gap", "status": "complete",
         # Same as run_llm_analysis: 0 findings is a valid result, not a coverage gap.
         "coverage": "complete",
         "elapsed_ms": elapsed_ms, "errors": [],
         "findings_count": len(findings),
         "producer": {"name": "llm_gap", "model": config.model, "api": config.api},
         "usage": llm_result.get("usage", {})},
        findings,
    )


def run_gap_multi_scenario(
    *,
    sources: Path | None,
    artifact_sha: str,
    scenario_pack: Any,
    active_scenario_ids: list[str],
    existing_findings: list[dict[str, Any]] | None = None,
    manifest_facts: dict[str, Any] | None = None,
    config: LLMConfig | None = None,
    stage_base_dir: Path | None = None,
) -> tuple[dict[str, dict[str, Any]], list[dict[str, Any]]]:
    """Run Gap analysis for all active scenarios in parallel.

    Uses ThreadPoolExecutor to run gap analysis concurrently across scenarios.
    Concurrency is limited by config.max_concurrency (default: 3).
    """
    if config is None:
        config = LLMConfig.from_env()

    if not config.enabled:
        disabled = {"stage": "llm_gap", "status": "disabled", "coverage": "not_applicable",
                     "elapsed_ms": 0, "errors": [], "findings_count": 0,
                     "producer": {"name": "llm_gap", "model": config.model, "api": config.api}}
        return {sid: disabled for sid in active_scenario_ids}, []

    import concurrent.futures

    per_scenario: dict[str, dict[str, Any]] = {}
    all_gap_findings: list[dict[str, Any]] = []

    def _run_one(scenario_id: str) -> tuple[str, dict[str, Any], list[dict[str, Any]]]:
        """Run gap analysis for a single scenario — designed for ThreadPoolExecutor."""
        scenario = scenario_pack.scenario(scenario_id)
        sc_dir = stage_base_dir / scenario_id / "llm-gap" if stage_base_dir else None
        # Filter existing findings for this scenario
        scenario_existing = [f for f in (existing_findings or []) if f.get("scenario_id") == scenario_id]

        stage_result, findings = run_gap_analysis(
            sources=sources, artifact_sha=artifact_sha,
            scenario=scenario, existing_findings=scenario_existing,
            manifest_facts=manifest_facts, config=config, stage_dir=sc_dir,
        )
        return scenario_id, stage_result, findings

    max_workers = min(config.max_concurrency, len(active_scenario_ids))
    with concurrent.futures.ThreadPoolExecutor(max_workers=max_workers) as executor:
        futures = {
            executor.submit(_run_one, sid): sid
            for sid in active_scenario_ids
        }
        for future in concurrent.futures.as_completed(futures):
            scenario_id, stage_result, findings = future.result()
            per_scenario[scenario_id] = stage_result
            all_gap_findings.extend(findings)

    return per_scenario, all_gap_findings
