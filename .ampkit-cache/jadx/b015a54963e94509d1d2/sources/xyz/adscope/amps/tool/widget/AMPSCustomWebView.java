package xyz.adscope.amps.tool.widget;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSCustomWebView extends WebView {
    public AMPSCustomWebView(Context context) {
        super(context);
        init();
    }

    private void init() {
        try {
            setWebViewSettings();
            setAdScopeWebViewClient();
        } catch (Throwable th) {
            LogUtil.e(AMPSConstants.AMPS_LOG_TAG, "e : " + th);
        }
    }

    private void openNativeIntent(String str) {
        Uri uri = TextUtils.isEmpty(str) ? null : Uri.parse(str);
        if (uri == null) {
            LogUtil.i(AMPSConstants.AMPS_LOG_TAG, "Failed to launch custom protocol: " + str);
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(268435456);
        try {
            getContext().startActivity(intent);
            destroy();
            if (getContext() instanceof Activity) {
                ((Activity) getContext()).finish();
            }
        } catch (Exception e) {
            LogUtil.e(AMPSConstants.AMPS_LOG_TAG, "e : " + e);
        }
    }

    private void setAdScopeWebViewClient() {
        setWebViewClient(new WebViewClient() { // from class: xyz.adscope.amps.tool.widget.AMPSCustomWebView.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                LogUtil.i("AdscopeWebView_", "url : " + str);
                if (!TextUtils.isEmpty(str) && str.startsWith("http")) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                AMPSCustomWebView.this.showJumpPromptDialog(webView.getContext(), str);
                return true;
            }
        });
    }

    private void setWebViewSettings() {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setBuiltInZoomControls(false);
        settings.setEnableSmoothTransition(true);
        settings.setLightTouchEnabled(false);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setLoadsImagesAutomatically(true);
        settings.setSavePassword(false);
        settings.setSupportZoom(false);
        settings.setUseWideViewPort(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMixedContentMode(0);
        WebView.setWebContentsDebuggingEnabled(false);
        settings.setAppCachePath(getContext().getCacheDir().getAbsolutePath());
        settings.setAppCacheEnabled(true);
        settings.setCacheMode(-1);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        CookieManager cookieManager = CookieManager.getInstance();
        if (cookieManager != null) {
            cookieManager.setAcceptThirdPartyCookies(this, true);
        }
        setHorizontalScrollbarOverlay(false);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setScrollBarStyle(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showJumpPromptDialog(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context != null) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
            }
        } catch (Throwable th) {
            LogUtil.e(AMPSConstants.AMPS_LOG_TAG, "e : " + th);
        }
    }

    public AMPSCustomWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public AMPSCustomWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public AMPSCustomWebView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }
}
