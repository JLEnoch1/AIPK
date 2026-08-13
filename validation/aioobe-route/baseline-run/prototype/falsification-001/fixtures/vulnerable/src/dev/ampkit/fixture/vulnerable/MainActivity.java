package dev.ampkit.fixture.vulnerable;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;

public final class MainActivity extends Activity {
    private static final String TAG = "AMPKIT_EVIDENCE";

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        WebView webView = new WebView(this);
        setContentView(webView);

        Uri deepLink = getIntent().getData();
        String marker = deepLink == null ? null : deepLink.getQueryParameter("marker");
        String url = deepLink == null ? null : deepLink.getQueryParameter("url");
        Log.i(TAG, "event=source fixture=FIX-VULN-001 marker=" + marker + " url=" + url);

        if (url == null) {
            Log.i(TAG, "event=input_reject fixture=FIX-VULN-001 reason=missing_url");
            return;
        }

        Log.i(TAG, "event=sink fixture=FIX-VULN-001 marker=" + marker + " loadUrl=" + url);
        webView.loadUrl(url);
    }
}
