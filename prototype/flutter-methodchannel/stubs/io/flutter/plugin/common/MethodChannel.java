package io.flutter.plugin.common;

/**
 * Minimal stub of io.flutter.plugin.common.MethodChannel.
 *
 * Flutter's real MethodChannel lives in the Flutter engine's flutter.jar,
 * which is not on the local javac classpath. This stub provides just enough
 * surface for the fixture's native handler to compile. It is *not* a faithful
 * reimplementation — it exists so `new MethodChannel(..., "channel").setMethodCallHandler(...)`
 * compiles and so d8/JADX can round-trip the handler structure that
 * native_channel.py scans for.
 */
public class MethodChannel {
    public interface MethodCallHandler {
        void onMethodCall(MethodCall call, Result result);
    }

    public interface Result {
        void success(Object result);
        void error(String code, String message, Object details);
    }

    public MethodChannel(Object messenger, String name) {}

    public void setMethodCallHandler(MethodCallHandler handler) {}
}
