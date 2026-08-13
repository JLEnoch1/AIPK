package dev.ampkit.fixture.guardwrongbranch;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;

public final class MainActivity extends Activity {
    private static final String ALLOWED_SCHEME = "https";
    private static final String ALLOWED_HOST = "allowed.invalid";

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        WebView webView = new WebView(this);
        setContentView(webView);
        Uri deepLink = getIntent().getData();
        String url = deepLink == null ? null : deepLink.getQueryParameter("url");
        if (url == null) {
            return;
        }
        Uri candidate = Uri.parse(url);
        boolean allowed = ALLOWED_SCHEME.equals(candidate.getScheme())
                && ALLOWED_HOST.equals(candidate.getHost());
        if (allowed) {
            return;
        }
        webView.loadUrl(url);
    }
}
