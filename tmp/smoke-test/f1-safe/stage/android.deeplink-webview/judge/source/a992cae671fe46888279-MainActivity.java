package dev.ampkit.fixture.safe;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends Activity {
    private static final String ALLOWED_HOST = "allowed.invalid";
    private static final String ALLOWED_SCHEME = "https";
    private static final String TAG = "AMPKIT_EVIDENCE";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        setContentView(webView);
        Uri data = getIntent().getData();
        String queryParameter = data == null ? null : data.getQueryParameter("marker");
        String queryParameter2 = data != null ? data.getQueryParameter("url") : null;
        Log.i(TAG, "event=source fixture=FIX-SAFE-001 marker=" + queryParameter + " url=" + queryParameter2);
        if (queryParameter2 == null) {
            Log.i(TAG, "event=input_reject fixture=FIX-SAFE-001 reason=missing_url");
            return;
        }
        Uri uri = Uri.parse(queryParameter2);
        if (!(ALLOWED_SCHEME.equals(uri.getScheme()) && ALLOWED_HOST.equals(uri.getHost()))) {
            Log.i(TAG, "event=guard_reject fixture=FIX-SAFE-001 marker=" + queryParameter + " reason=scheme_or_host_not_allowlisted url=" + queryParameter2);
        } else {
            Log.i(TAG, "event=sink fixture=FIX-SAFE-001 marker=" + queryParameter + " loadUrl=" + queryParameter2);
            webView.loadUrl(queryParameter2);
        }
    }
}
