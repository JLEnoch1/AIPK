package com.bytedance.sdk.openadsdk.core.widget.j;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.l.ae;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private WeakReference<Context> j;
    private boolean xt = true;
    private boolean cw = true;
    private boolean r = true;
    private boolean up = true;
    private boolean m = true;
    private boolean ae = true;
    private boolean tl = true;

    private xt(Context context) {
        this.j = new WeakReference<>(context);
    }

    public static xt j(Context context) {
        return new xt(context);
    }

    public xt xt(boolean z) {
        this.cw = z;
        return this;
    }

    private void xt(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            vl.cw(th.toString());
        }
    }

    public xt j(boolean z) {
        this.tl = z;
        return this;
    }

    public void j(final com.bytedance.sdk.component.jy.cw cwVar) {
        ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.j.xt.1
            @Override // java.lang.Runnable
            public void run() {
                xt.this.j(cwVar.getWebView());
            }
        });
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void j(WebView webView) {
        if (webView == null || this.j.get() == null) {
            return;
        }
        xt(webView);
        WebSettings settings = webView.getSettings();
        j(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e) {
            vl.j(e);
        }
        try {
            if (this.cw) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(this.r);
        settings.setDomStorageEnabled(this.up);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(true ^ this.ae);
        settings.setDisplayZoomControls(false);
        if (Build.VERSION.SDK_INT < 28) {
            this.tl = false;
        }
        try {
            boolean z = this.tl;
            if (!z) {
                webView.setLayerType(0, null);
            } else if (z) {
                webView.setLayerType(2, null);
            }
        } catch (Throwable th2) {
            vl.j(th2);
        }
    }

    private void j(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            vl.cw(th.toString());
        }
    }

    public static String j(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || "0".equals(str2) || !str.contains("{{ad_id}}")) {
            return null;
        }
        return "javascript:(function () {    var JS_ACTLOG_URL = '" + str.replace("{{ad_id}}", str2) + "';    var head = document.getElementsByTagName('head')[0];    var script = document.createElement('script');    script.type = 'text/javascript';    script.src = JS_ACTLOG_URL;    head.appendChild(script);})();";
    }
}
