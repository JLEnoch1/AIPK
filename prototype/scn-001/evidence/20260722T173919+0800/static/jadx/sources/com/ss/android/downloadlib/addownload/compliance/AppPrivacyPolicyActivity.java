package com.ss.android.downloadlib.addownload.compliance;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import com.bytedance.gromore.R;
import defpackage.bf5;
import defpackage.ij5;
import defpackage.pl5;
import defpackage.wy4;

/* JADX INFO: loaded from: classes5.dex */
public class AppPrivacyPolicyActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f17748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebView f17749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f17750c;
    private long d;
    private String e;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.ss.android.downloadlib.addownload.compliance.a.c("lp_app_privacy_click_close", AppPrivacyPolicyActivity.this.d);
            AppPrivacyPolicyActivity.this.finish();
        }
    }

    class b extends WebViewClient {
        b() {
        }

        private boolean a(Uri uri) {
            String scheme = uri.getScheme();
            return ("http".equals(scheme) || "https".equals(scheme)) ? false : true;
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (Build.VERSION.SDK_INT < 26) {
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            }
            if (renderProcessGoneDetail.didCrash()) {
                bf5.b("The WebView rendering process crashed!");
                if (webView != null) {
                    ((ViewGroup) webView.getParent()).removeView(webView);
                    webView.destroy();
                }
                return true;
            }
            bf5.b("System killed the WebView rendering process to reclaim memory. Recreating...");
            if (webView != null) {
                ((ViewGroup) webView.getParent()).removeView(webView);
                webView.destroy();
            }
            return true;
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return a(webResourceRequest.getUrl());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return a(Uri.parse(str));
        }
    }

    public static void b(Activity activity, long j) {
        Intent intent = new Intent(activity, (Class<?>) AppPrivacyPolicyActivity.class);
        intent.putExtra("app_info_id", j);
        activity.startActivity(intent);
    }

    private void c(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    private boolean d() {
        this.f17750c = getIntent().getLongExtra("app_info_id", 0L);
        pl5 pl5VarJ = cw.j().j(this.f17750c);
        if (pl5VarJ == null) {
            return false;
        }
        this.d = pl5VarJ.f25278b;
        String str = pl5VarJ.i;
        this.e = str;
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        this.e = ij5.f().optString("ad_privacy_backup_url", "https://sf6-ttcdn-tos.pstatp.com/obj/ad-tetris-site/personal-privacy-page.html");
        return true;
    }

    private void e() {
        this.f17748a = (ImageView) findViewById(R.id.iv_privacy_back);
        this.f17749b = (WebView) findViewById(R.id.privacy_webview);
        this.f17748a.setOnClickListener(new a());
        WebSettings settings = this.f17749b.getSettings();
        settings.setDefaultFontSize(16);
        settings.setCacheMode(-1);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMixedContentMode(0);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setSavePassword(false);
        settings.setAllowFileAccess(false);
        this.f17749b.setWebViewClient(new b());
        c(this.f17749b);
        this.f17749b.setScrollBarStyle(0);
        this.f17749b.loadUrl(this.e);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.ss.android.downloadlib.addownload.compliance.a.c("lp_app_privacy_click_close", this.d);
        super.onBackPressed();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.ttdownloader_activity_app_privacy_policy);
        if (d()) {
            e();
        } else {
            wy4.u(this);
        }
    }
}
