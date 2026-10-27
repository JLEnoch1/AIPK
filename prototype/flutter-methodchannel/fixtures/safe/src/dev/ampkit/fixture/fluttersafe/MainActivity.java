package dev.ampkit.fixture.fluttersafe;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/**
 * Flutter MethodChannel native handler, safe variant.
 *
 * Ground truth: `call.argument("url")` reaches `WebView.loadUrl` only after a
 * fail-closed https+host allowlist guard. The reused DeeplinkWebViewGuardEvaluator
 * must mark the upstream_filter gate as FAIL → verdict *mitigated* (a note, not
 * a vulnerability).
 *
 * NOTE on guard shape: the reject branch is deliberately a `Log.i(...)` with no
 * bare `return;`, mirroring the falsification-001 safe fixture. JADX inverts a
 * symmetric `if (!A) { x } else { sink }` into `if (A) { sink } else { x }`,
 * erasing the fail-closed structure that the guard evaluator's control-flow
 * proof depends on. The falsification-001 shape survives decompilation and is
 * what this fixture intentionally reuses.
 */
public final class MainActivity extends Activity {
    private static final String ALLOWED_HOST = "allowed.invalid";
    private static final String ALLOWED_SCHEME = "https";
    private static final String TAG = "AMPKIT_FLUTTER_SAFE";
    private WebView webView;

    @Override
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        webView = new WebView(this);
        setContentView(webView);
        new MethodChannel(null, "com.example/browser")
            .setMethodCallHandler(new MethodChannel.MethodCallHandler() {
                @Override
                public void onMethodCall(MethodCall call, MethodChannel.Result result) {
                    if (call.method.equals("openUrl")) {
                        String url = call.argument("url");
                        if (url == null) {
                            Log.i(TAG, "event=input_reject reason=missing_url");
                            return;
                        }
                        Uri uri = Uri.parse(url);
                        if (!(ALLOWED_SCHEME.equals(uri.getScheme()) && ALLOWED_HOST.equals(uri.getHost()))) {
                            Log.i(TAG, "event=guard_reject reason=scheme_or_host_not_allowlisted url=" + url);
                        } else {
                            Log.i(TAG, "event=sink loadUrl=" + url);
                            webView.loadUrl(url);
                        }
                    }
                }
            });
    }
}
