"""Tests for manifest.py — including the androguard fallback path.

The aapt2 path requires the Android SDK binary and is exercised elsewhere via
the integration suite. These tests focus on the pure-Python androguard fallback
and its helpers, which is what runs in Linux containers without aapt2.
"""
from __future__ import annotations

import xml.etree.ElementTree as ET
from pathlib import Path

import pytest

from ampkit_static.stages import manifest as M


# ── pure helpers (no androguard / no APK needed) ──────────────────────

def test_xml_attr_namespaced_and_plain():
    ns = "{http://schemas.android.com/apk/res/android}"
    elem = ET.fromstring(
        f'<activity xmlns:android="{M._ANDROID_NS}" android:name="Foo" '
        f'android:exported="true"/>'
    )
    assert M._xml_attr(elem, "name") == "Foo"
    assert M._xml_attr(elem, "exported") == "true"
    assert M._xml_attr(elem, "missing") is None


def test_component_exported_explicit_true():
    ns = f'xmlns:android="{M._ANDROID_NS}"'
    elem = ET.fromstring(f'<activity {ns} android:exported="true"/>')
    is_exp, explicit, has_if, has_perm = M._component_exported(elem, "Activity")
    assert (is_exp, explicit, has_if, has_perm) == (True, True, False, False)


def test_component_exported_intent_filter_no_explicit():
    ns = f'xmlns:android="{M._ANDROID_NS}"'
    elem = ET.fromstring(f'<activity {ns}><intent-filter/></activity>')
    is_exp, explicit, has_if, has_perm = M._component_exported(elem, "Activity")
    assert (is_exp, explicit, has_if, has_perm) == (True, False, True, False)


def test_component_exported_intent_filter_explicit_false():
    ns = f'xmlns:android="{M._ANDROID_NS}"'
    elem = ET.fromstring(f'<activity {ns} android:exported="false"><intent-filter/></activity>')
    is_exp, explicit, has_if, has_perm = M._component_exported(elem, "Activity")
    assert (is_exp, explicit, has_if, has_perm) == (False, True, True, False)


# ── full fallback path (requires androguard + a real APK) ─────────────

def _find_test_apk() -> Path | None:
    repo = Path(__file__).resolve().parent.parent
    for pattern in (
        ".tools/flowdroid/**/testAPKs/*.apk",
        "prototype/**/apks/*.apk",
    ):
        hits = sorted(repo.glob(pattern))
        if hits:
            return hits[0]
    return None


def test_inspect_manifest_falls_back_to_androguard(tmp_path, monkeypatch):
    androguard = pytest.importorskip("androguard")
    apk = _find_test_apk()
    if apk is None:
        pytest.skip("no test APK fixture available")

    # Force the aapt2-unavailable path.
    monkeypatch.setattr(M, "find_aapt2", lambda: None)

    result = M.inspect_manifest(apk, tmp_path, inject_fault=None)
    assert result["stage"] == "manifest"
    assert result["status"] in ("complete", "degraded")
    assert result["producer"]["name"] == "androguard"
    facts = result["facts"]
    assert facts.get("package")  # a real APK must have a package
    assert isinstance(facts.get("exported_components"), list)
    # The manifest XML text must be materialized for evidence.
    assert (tmp_path / "manifest_xml.txt").is_file()
