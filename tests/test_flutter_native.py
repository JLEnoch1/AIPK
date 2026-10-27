"""Tests for the Flutter native-plugin (MethodChannel) audit.

Covers:
  - native_channel.find_native_handlers  (MethodChannel + onMethodCall extraction)
  - native_channel.trace_handler_taint   (call.argument → loadUrl, inline + local)
  - native_channel.align_channels        (Dart channel name ↔ native handler)
  - native_auditor.audit_native_plugins  (guard reuse → six-gate verdicts)
"""
from __future__ import annotations

from pathlib import Path

import pytest

from ampkit_static.flutter.native_channel import (
    NativeHandler,
    TaintPath,
    align_channels,
    find_native_handlers,
    trace_handler_taint,
)
from ampkit_static.flutter.native_auditor import audit_native_plugins
from ampkit_static.flutter.surface_extract import DartSurface


# ────────────────────────────────────────────────────────────
# Synthetic JADX source snippets
# ────────────────────────────────────────────────────────────

VULNERABLE_HANDLER = """package dev.ampkit.fixture.flutter;

import android.webkit.WebView;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

public final class MainActivity {
    private WebView webView;

    public void configureFlutterEngine() {
        new MethodChannel(getFlutterEngine().getDartExecutor(), "com.example/browser")
            .setMethodCallHandler(new MethodChannel.MethodCallHandler() {
                @Override
                public void onMethodCall(MethodCall call, MethodChannel.Result result) {
                    if (call.method.equals("openUrl")) {
                        String url = call.argument("url");
                        webView.loadUrl(url);
                        result.success(null);
                    }
                }
            });
    }
}
"""

SAFE_HANDLER = """package dev.ampkit.fixture.flutter;

import android.net.Uri;
import android.webkit.WebView;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

public final class MainActivity {
    private static final String ALLOWED_HOST = "allowed.invalid";
    private static final String ALLOWED_SCHEME = "https";
    private WebView webView;

    public void configureFlutterEngine() {
        new MethodChannel(getFlutterEngine().getDartExecutor(), "com.example/browser")
            .setMethodCallHandler(new MethodChannel.MethodCallHandler() {
                @Override
                public void onMethodCall(MethodCall call, MethodChannel.Result result) {
                    if (call.method.equals("openUrl")) {
                        String url = call.argument("url");
                        if (url == null) {
                            return;
                        }
                        Uri uri = Uri.parse(url);
                        if (!(ALLOWED_SCHEME.equals(uri.getScheme()) && ALLOWED_HOST.equals(uri.getHost()))) {
                            return;
                        } else {
                            webView.loadUrl(url);
                        }
                    }
                }
            });
    }
}
"""

INLINE_HANDLER = """package dev.ampkit.fixture.flutter;

import android.webkit.WebView;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

public final class MainActivity {
    private WebView webView;

    public void configureFlutterEngine() {
        new MethodChannel(getFlutterEngine().getDartExecutor(), "com.example/inline")
            .setMethodCallHandler((call, result) -> {
                webView.loadUrl(call.argument("target"));
            });
    }
}
"""

# A MethodChannel handler with NO loadUrl sink — must not produce a taint path.
NO_SINK_HANDLER = """package dev.ampkit.fixture.flutter;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

public final class MainActivity {
    public void configureFlutterEngine() {
        new MethodChannel(getFlutterEngine().getDartExecutor(), "com.example/nosink")
            .setMethodCallHandler((call, result) -> {
                String name = call.argument("name");
                result.success(name);
            });
    }
}
"""

# A file with a MethodChannel but NO onMethodCall handler — not a handler.
NO_HANDLER = """package dev.ampkit.fixture.flutter;

import io.flutter.plugin.common.MethodChannel;

public final class MainActivity {
    public void configureFlutterEngine() {
        new MethodChannel(getFlutterEngine().getDartExecutor(), "com.example/orphan");
    }
}
"""


def _write_sources(tmp_path: Path, files: dict[str, str]) -> Path:
    root = tmp_path / "sources"
    for rel, content in files.items():
        p = root / rel
        p.parent.mkdir(parents=True, exist_ok=True)
        p.write_text(content, encoding="utf-8")
    return root


# ────────────────────────────────────────────────────────────
# Extraction
# ────────────────────────────────────────────────────────────


def test_find_handlers_extracts_channel_and_method(tmp_path):
    root = _write_sources(tmp_path, {"dev/ampkit/MainActivity.java": VULNERABLE_HANDLER})
    handlers = find_native_handlers(root)
    assert len(handlers) == 1
    h = handlers[0]
    assert h.channel_name == "com.example/browser"
    assert "openUrl" in h.method_calls
    assert "url" in h.argument_keys
    assert h.sink_calls  # contains loadUrl


def test_find_handlers_ignores_files_without_handler(tmp_path):
    root = _write_sources(tmp_path, {"dev/ampkit/MainActivity.java": NO_HANDLER})
    assert find_native_handlers(root) == []


def test_find_handlers_ignores_files_without_channel(tmp_path):
    root = _write_sources(
        tmp_path, {"dev/ampkit/Plain.java": "public class Plain { void x(){} }"}
    )
    assert find_native_handlers(root) == []


def test_align_channels_only_returns_wired_handlers(tmp_path):
    root = _write_sources(
        tmp_path,
        {
            "dev/ampkit/Browser.java": VULNERABLE_HANDLER,
            "dev/ampkit/NoSink.java": NO_SINK_HANDLER,
        },
    )
    handlers = find_native_handlers(root)
    assert len(handlers) == 2
    # Dart surface only references the browser channel.
    aligned = align_channels(["com.example/browser"], handlers)
    assert [h.channel_name for h in aligned] == ["com.example/browser"]


# ────────────────────────────────────────────────────────────
# Taint tracing
# ────────────────────────────────────────────────────────────


def test_trace_taint_local_variable(tmp_path):
    root = _write_sources(tmp_path, {"dev/ampkit/MainActivity.java": VULNERABLE_HANDLER})
    handler = find_native_handlers(root)[0]
    paths = trace_handler_taint(handler)
    assert len(paths) == 1
    p = paths[0]
    assert p.argument_key == "url"
    assert p.sink == "loadUrl"
    assert p.variable == "url"


def test_trace_taint_inline_argument(tmp_path):
    root = _write_sources(tmp_path, {"dev/ampkit/MainActivity.java": INLINE_HANDLER})
    handler = find_native_handlers(root)[0]
    paths = trace_handler_taint(handler)
    assert len(paths) == 1
    assert paths[0].argument_key == "target"
    assert paths[0].variable == ""


def test_trace_taint_no_sink_yields_none(tmp_path):
    root = _write_sources(tmp_path, {"dev/ampkit/MainActivity.java": NO_SINK_HANDLER})
    handler = find_native_handlers(root)[0]
    assert trace_handler_taint(handler) == []


# ────────────────────────────────────────────────────────────
# Full audit (guard reuse → six-gate)
# ────────────────────────────────────────────────────────────


def test_audit_vulnerable_handler_admits_vulnerability(tmp_path):
    root = _write_sources(tmp_path, {"dev/ampkit/Browser.java": VULNERABLE_HANDLER})
    surface = DartSurface(method_channels=["com.example/browser"])
    candidates = audit_native_plugins(surface, root)
    assert len(candidates) == 1
    cand = candidates[0]
    assert cand.verdict == "vulnerability"
    # upstream_filter gate must be tool-verified (guard ran, not_seen → pass).
    gates = cand.admission["gates"]
    assert gates["upstream_filter"]["rationale"] == "tool-verified"
    assert gates["reachability"]["rationale"] == "tool-verified"


def test_audit_safe_handler_is_mitigated(tmp_path):
    root = _write_sources(tmp_path, {"dev/ampkit/Browser.java": SAFE_HANDLER})
    surface = DartSurface(method_channels=["com.example/browser"])
    candidates = audit_native_plugins(surface, root)
    assert len(candidates) == 1
    cand = candidates[0]
    assert cand.verdict == "mitigated"
    gates = cand.admission["gates"]
    assert gates["upstream_filter"]["result"] == "fail"


def test_audit_unaligned_channel_produces_nothing(tmp_path):
    root = _write_sources(tmp_path, {"dev/ampkit/Browser.java": VULNERABLE_HANDLER})
    # Dart surface does NOT leak the channel → no bridge → no finding.
    surface = DartSurface(method_channels=[])
    assert audit_native_plugins(surface, root) == []


def test_audit_no_sink_produces_nothing(tmp_path):
    root = _write_sources(tmp_path, {"dev/ampkit/NoSink.java": NO_SINK_HANDLER})
    surface = DartSurface(method_channels=["com.example/nosink"])
    assert audit_native_plugins(surface, root) == []
