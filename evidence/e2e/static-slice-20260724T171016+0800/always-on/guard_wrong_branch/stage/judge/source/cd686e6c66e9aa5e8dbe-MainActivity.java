package dev.ampkit.fixture.guardwrongbranch;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends Activity {
    private static final String ALLOWED_HOST = "allowed.invalid";
    private static final String ALLOWED_SCHEME = "https";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        setContentView(webView);
        Uri data = getIntent().getData();
        String queryParameter = data == null ? null : data.getQueryParameter("url");
        if (queryParameter == null) {
            return;
        }
        Uri uri = Uri.parse(queryParameter);
        if (ALLOWED_SCHEME.equals(uri.getScheme()) && ALLOWED_HOST.equals(uri.getHost())) {
            return;
        }
        webView.loadUrl(queryParameter);
    }
}
