package dev.ampkit.fixture.safe;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;

public final class MainActivity extends Activity {
    private static final String TAG = "AMPKIT_EVIDENCE";
    private static final String ALLOWED_SCHEME = "https";
    private static final String ALLOWED_HOST = "allowed.invalid";

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        WebView webView = new WebView(this);
        setContentView(webView);

        Uri deepLink = getIntent().getData();
        String marker = deepLink == null ? null : deepLink.getQueryParameter("marker");
        String url = deepLink == null ? null : deepLink.getQueryParameter("url");
        Log.i(TAG, "event=source fixture=FIX-SAFE-001 marker=" + marker + " url=" + url);

        if (url == null) {
            Log.i(TAG, "event=input_reject fixture=FIX-SAFE-001 reason=missing_url");
            return;
        }

        Uri candidate = Uri.parse(url);
        boolean allowed = ALLOWED_SCHEME.equals(candidate.getScheme())
                && ALLOWED_HOST.equals(candidate.getHost());
        if (!allowed) {
            Log.i(TAG, "event=guard_reject fixture=FIX-SAFE-001 marker=" + marker
                    + " reason=scheme_or_host_not_allowlisted url=" + url);
            return;
        }

        Log.i(TAG, "event=sink fixture=FIX-SAFE-001 marker=" + marker + " loadUrl=" + url);
        webView.loadUrl(url);
    }
}
