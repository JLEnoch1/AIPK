package com.bytedance.sdk.component.utils;

import android.annotation.TargetApi;
import android.os.Looper;
import android.webkit.WebView;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes2.dex */
public class qv {
    private static final j j = new xt();

    private static class j {
        private j() {
        }

        public void j(final WebView webView, final String str) {
            if (webView == null) {
                return;
            }
            qv.xt(new Runnable() { // from class: com.bytedance.sdk.component.utils.qv.j.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        webView.loadUrl(str);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    @TargetApi(19)
    private static class xt extends j {
        private xt() {
            super();
        }

        @Override // com.bytedance.sdk.component.utils.qv.j
        public void j(final WebView webView, final String str) {
            if (webView == null) {
                return;
            }
            qv.xt(new Runnable() { // from class: com.bytedance.sdk.component.utils.qv.xt.1
                @Override // java.lang.Runnable
                public void run() {
                    String str2 = str;
                    boolean z = false;
                    if (str2 != null && str2.startsWith(HXBridgeUtil.JAVASCRIPT_STR)) {
                        try {
                            webView.evaluateJavascript(str, null);
                            z = true;
                        } catch (Throwable th) {
                            boolean z2 = th instanceof IllegalStateException;
                        }
                    }
                    if (z) {
                        return;
                    }
                    try {
                        webView.loadUrl(str);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            tl.xt().post(runnable);
        }
    }

    @Deprecated
    public static void j(WebView webView, String str) {
        j.j(webView, str);
    }

    public static void j(com.bytedance.sdk.component.jy.cw cwVar, String str) {
        j.j(cwVar.getWebView(), str);
    }
}
