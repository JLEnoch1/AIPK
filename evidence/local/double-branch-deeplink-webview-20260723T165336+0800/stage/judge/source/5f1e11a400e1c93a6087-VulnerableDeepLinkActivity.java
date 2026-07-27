package com.ampkit.sample;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class VulnerableDeepLinkActivity extends Activity {
    private static final String SINK_TAG = "AMPKIT_SINK";
    private static final String SOURCE_TAG = "AMPKIT_SOURCE";
    private WebView webView;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.webView = createWebView();
        setContentView(this.webView);
        handleIntent(getIntent());
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIntent(intent);
    }

    private WebView createWebView() {
        WebView webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        return webView;
    }

    private void handleIntent(Intent intent) {
        Uri data = intent == null ? null : intent.getData();
        String queryParameter = data != null ? data.getQueryParameter("url") : null;
        Log.i(SOURCE_TAG, "branch=vulnerable url=" + queryParameter);
        if (queryParameter == null || queryParameter.length() == 0) {
            showMessage("Missing url query parameter");
        } else {
            Log.w(SINK_TAG, "branch=vulnerable loadUrl=" + queryParameter);
            this.webView.loadUrl(queryParameter);
        }
    }

    private void showMessage(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setPadding(48, 48, 48, 48);
        setContentView(textView);
    }
}
