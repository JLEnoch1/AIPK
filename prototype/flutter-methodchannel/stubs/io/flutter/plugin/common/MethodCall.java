package io.flutter.plugin.common;

/**
 * Minimal stub of io.flutter.plugin.common.MethodCall.
 *
 * Provides the two members the fixture handler uses: the {@code method} field
 * (dispatched on via {@code call.method.equals(...)}) and the generic
 * {@code <T> T argument(String key)} accessor (so {@code String url = call.argument("url")}
 * type-checks). Generic erasure in the compiled bytecode does not affect
 * native_channel.py — it matches the JADX source text, not the bytecode.
 */
public class MethodCall {
    public String method;

    public <T> T argument(String key) {
        return null;
    }
}
