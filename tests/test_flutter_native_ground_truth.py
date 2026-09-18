"""Ground-truth end-to-end test for the Flutter native-plugin (MethodChannel) audit.

These tests run the *real* pipeline path against two pre-built Flutter
MethodChannel fixture APKs (built by ``prototype/flutter-methodchannel/
build_flutter_fixtures.sh``):

    APK → detect_flutter → build_surface → run_jadx → audit_native_plugins → verdict

and assert the verdict matches the source-level ground truth:

    vulnerable.apk — call.argument("url") → loadUrl, no guard  → vulnerability
    safe.apk       — same, but fail-closed https+host allowlist → mitigated

They differ from ``test_flutter_native.py`` (synthetic source strings) in that
the handler source is the *actual JADX output* of a compiled ``classes.dex``,
which surfaces real decompilation shapes the synthetic tests cannot: JADX's
``methodCall`` parameter naming, its De Morgan rewrite ``!(A && B) → !A || !B``,
and the anonymous-inner-class wrapper around the guard. Each of those shapes
broke the analysis during development; these tests pin them so they cannot
regress silently.

The tests are skipped when the fixture APKs are absent (they are git-tracked but
large) or when ``jadx`` is not installed.
"""
from __future__ import annotations

import hashlib
import shutil
import subprocess
import tempfile
from pathlib import Path

import pytest

ROOT = Path(__file__).resolve().parent.parent
FIXTURE_DIR = ROOT / "prototype" / "flutter-methodchannel"

# Ground truth, keyed by fixture name. Each maps the expected six-gate verdict
# and the expected upstream_filter gate result.
GROUND_TRUTH = {
    "vulnerable": {
        "channel": "com.example/browser",
        "expected_verdict": "vulnerability",
        "expected_upstream_filter": "pass",
    },
    "safe": {
        "channel": "com.example/browser",
        "expected_verdict": "mitigated",
        "expected_upstream_filter": "fail",
    },
}


def _jadx_available() -> bool:
    return shutil.which("jadx") is not None


def _fixture_apk(name: str) -> Path:
    return FIXTURE_DIR / "apks" / f"{name}.apk"


requires_fixture = pytest.mark.skipif(
    not _jadx_available(),
    reason="jadx not installed",
)


@requires_fixture
@pytest.mark.parametrize("fixture_name", list(GROUND_TRUTH.keys()))
def test_native_plugin_ground_truth(fixture_name: str, tmp_path: Path):
    """The native-plugin audit must match the fixture's source-level ground truth."""
    from ampkit_static.flutter.flutter_detect import detect_flutter
    from ampkit_static.flutter.native_auditor import audit_native_plugins
    from ampkit_static.flutter.orchestrate import build_surface
    from ampkit_static.flutter.surface_extract import DartSurface
    from ampkit_static.stages.jadx import run_jadx

    apk = _fixture_apk(fixture_name)
    if not apk.is_file():
        pytest.skip(f"Fixture APK not found: {apk} (run prototype/flutter-methodchannel/build_flutter_fixtures.sh)")

    gt = GROUND_TRUTH[fixture_name]

    # 1. detect Flutter AOT + extract the Dart surface (which leaks the channel).
    target = detect_flutter(apk)
    assert target.analyzable, "fixture must be a Flutter AOT APK"
    surface = build_surface(apk, target)
    assert gt["channel"] in surface.method_channels, (
        f"libapp.so must leak the channel name {gt['channel']!r}; "
        f"got {surface.method_channels!r}"
    )

    # 2. decompile classes.dex with JADX (real, cached).
    artifact_sha = hashlib.sha256(apk.read_bytes()).hexdigest()
    stage_dir = tmp_path / "stage" / "jadx"
    cache_dir = tmp_path / "cache"
    jadx, sources = run_jadx(
        apk, artifact_sha, stage_dir, cache_dir, use_cache=True, inject_fault=None
    )
    assert sources is not None and sources.is_dir(), "JADX must produce a source tree"

    # 3. audit the native plugin layer.
    candidates = audit_native_plugins(surface, sources)

    # Exactly one candidate must be admitted, with the ground-truth verdict.
    assert len(candidates) == 1, (
        f"expected exactly 1 candidate for {fixture_name}, got {len(candidates)}"
    )
    candidate = candidates[0]
    assert candidate.verdict == gt["expected_verdict"], (
        f"{fixture_name}: expected verdict {gt['expected_verdict']!r}, "
        f"got {candidate.verdict!r}"
    )

    gates = candidate.admission["gates"]
    assert gates["upstream_filter"]["result"] == gt["expected_upstream_filter"], (
        f"{fixture_name}: upstream_filter gate expected "
        f"{gt['expected_upstream_filter']!r}, got {gates['upstream_filter']['result']!r}"
    )


@requires_fixture
def test_native_plugin_channel_alignment_required(tmp_path: Path):
    """Without the Dart-side channel leak, the native handler must NOT be reported.

    The channel name is the cross-language anchor; if the Dart surface does not
    leak it, there is no bridge evidence and no finding. This is the negative
    control that proves the alignment step is doing real work, not just
    reporting every native handler it finds.
    """
    from ampkit_static.flutter.flutter_detect import detect_flutter
    from ampkit_static.flutter.native_auditor import audit_native_plugins
    from ampkit_static.flutter.orchestrate import build_surface
    from ampkit_static.flutter.surface_extract import DartSurface
    from ampkit_static.stages.jadx import run_jadx

    apk = _fixture_apk("vulnerable")
    if not apk.is_file():
        pytest.skip(f"Fixture APK not found: {apk}")

    target = detect_flutter(apk)
    surface = build_surface(apk, target)

    # Empty the channel set to simulate a Dart side that does not leak it.
    surface = DartSurface(method_channels=[])

    artifact_sha = hashlib.sha256(apk.read_bytes()).hexdigest()
    _, sources = run_jadx(
        apk, artifact_sha, tmp_path / "stage", tmp_path / "cache",
        use_cache=True, inject_fault=None,
    )
    assert sources is not None

    assert audit_native_plugins(surface, sources) == []
