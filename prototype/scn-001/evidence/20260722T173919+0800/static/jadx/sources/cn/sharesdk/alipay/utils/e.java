package cn.sharesdk.alipay.utils;

import android.webkit.WebView;
import cn.sharesdk.framework.authorize.WebAuthorizeActivity;

/* JADX INFO: loaded from: classes.dex */
public class e extends cn.sharesdk.framework.authorize.b {
    public e(WebAuthorizeActivity webAuthorizeActivity) {
        super(webAuthorizeActivity);
    }

    protected void onComplete(String str) {
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!str.startsWith(this.redirectUri)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        webView.stopLoading();
        webView.postDelayed(new Runnable() { // from class: cn.sharesdk.alipay.utils.e.1
            @Override // java.lang.Runnable
            public void run() {
                e.this.activity.finish();
            }
        }, 500L);
        onComplete(str);
        return true;
    }
}
