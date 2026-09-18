package dev.ampkit.fixture.fluttervuln;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/**
 * Flutter MethodChannel native handler, vulnerable variant.
 *
 * Ground truth: `call.argument("url")` reaches `WebView.loadUrl` with NO
 * upstream allowlist guard. native_channel.py must align the Dart channel name
 * "com.example/browser" (leaked into libapp.so) with this handler and classify
 * the candidate as a *vulnerability* (all six gates pass).
 */
public final class MainActivity extends Activity {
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
                        webView.loadUrl(url);
                        result.success(null);
                    }
                }
            });
    }
}
