package cn.sharesdk.framework.utils;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public class l {
    public static void a(WebView webView, boolean z) {
        if (webView == null) {
            return;
        }
        try {
            webView.getSettings().setAllowFileAccess(z);
            webView.getSettings().setAllowFileAccessFromFileURLs(z);
            webView.getSettings().setAllowUniversalAccessFromFileURLs(z);
        } catch (Throwable unused) {
        }
    }
}
