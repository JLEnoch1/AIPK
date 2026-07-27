package com.bytedance.sdk.component.widget.web;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.jy.xt;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.sun.jna.Callback;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BaseWebView extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Boolean f8106a;
    protected Boolean ae;
    protected String av;
    protected Integer az;
    protected Integer ch;
    protected WebChromeClient cw;
    protected Boolean f;
    protected Boolean g;
    protected Boolean i;
    protected Map<String, j> j;
    protected Boolean jy;
    protected Boolean kt;
    protected Boolean l;
    protected View.OnScrollChangeListener m;
    protected Boolean mi;
    protected Boolean oq;
    protected xt.j p;
    protected Boolean qv;
    protected DownloadListener r;
    protected Boolean s;
    protected Boolean tj;
    protected Boolean tl;
    protected Integer up;
    protected Boolean v;
    protected Boolean vl;
    protected WebSettings.LayoutAlgorithm w;
    protected Integer ws;
    protected Boolean x;
    protected com.bytedance.sdk.component.widget.xt xt;

    public BaseWebView(Context context) {
        super(context);
        this.m = null;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        xt();
        super.destroy();
    }

    public Boolean getAllowFileAccess() {
        return this.vl;
    }

    public Boolean getAllowFileAccessFromFileURLs() {
        return this.oq;
    }

    public Boolean getAllowUniversalAccessFromFileURLs() {
        return this.g;
    }

    public Boolean getAppCacheEnabled() {
        return this.x;
    }

    public Integer getBackgroundColor() {
        return this.up;
    }

    public Boolean getBlockNetworkImage() {
        return this.qv;
    }

    public Boolean getBuiltInZoomControls() {
        return this.mi;
    }

    public Integer getCacheMode() {
        return this.ch;
    }

    public WebChromeClient getChromeClient() {
        return this.cw;
    }

    public com.bytedance.sdk.component.widget.xt getClient() {
        return this.xt;
    }

    public Boolean getDatabaseEnabled() {
        return this.jy;
    }

    public Integer getDefaultFontSize() {
        return this.az;
    }

    public String getDefaultTextEncodingName() {
        return this.av;
    }

    public Boolean getDisplayZoomControls() {
        return this.s;
    }

    public Boolean getDomStorageEnabled() {
        return this.kt;
    }

    public DownloadListener getDownloadListener() {
        return this.r;
    }

    public Boolean getJavaScriptCanOpenWindowsAutomatically() {
        return this.tj;
    }

    public Boolean getJavaScriptEnabled() {
        return this.f8106a;
    }

    public Map<String, j> getJavascriptInterfaces() {
        return this.j;
    }

    public WebSettings.LayoutAlgorithm getLayoutAlgorithm() {
        return this.w;
    }

    public Boolean getLoadWithOverviewMod() {
        return this.i;
    }

    public Boolean getMediaPlaybackRequiresUserGesture() {
        return this.ae;
    }

    public Integer getMixedContentMode() {
        return this.ws;
    }

    public Boolean getNetworkAvailable() {
        return this.l;
    }

    public View.OnScrollChangeListener getOnScrollChangeListener() {
        return this.m;
    }

    public xt.j getOnTouchEventListener() {
        return this.p;
    }

    public Boolean getSavePassword() {
        return this.tl;
    }

    public Boolean getSupportZoom() {
        return this.f;
    }

    public Boolean getUseWideViewPort() {
        return this.v;
    }

    protected void j(Runnable runnable) {
        if (j()) {
            runnable.run();
        } else {
            tl.xt().post(runnable);
        }
    }

    public void xt() {
        this.j = null;
        this.xt = null;
        this.cw = null;
        this.r = null;
        this.m = null;
        this.up = null;
        this.ae = null;
        this.tl = null;
        this.g = null;
        this.oq = null;
        this.qv = null;
        this.vl = null;
        this.jy = null;
        this.ws = null;
        this.az = null;
        this.av = null;
        this.i = null;
        this.w = null;
        this.mi = null;
        this.kt = null;
        this.tj = null;
        this.f = null;
        this.v = null;
        this.x = null;
        this.ch = null;
        this.s = null;
        this.f8106a = null;
        this.l = null;
        this.p = null;
    }

    public BaseWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m = null;
    }

    protected boolean j() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public BaseWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = null;
    }

    public void j(String str, String str2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("__msg_type", Callback.METHOD_NAME);
            jSONObject2.putOpt("__callback_id", str2);
            jSONObject2.putOpt("__params", jSONObject);
            j(str, jSONObject2);
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    private void j(String str, JSONObject jSONObject) {
        evaluateJavascript(HXBridgeUtil.JAVASCRIPT_STR + str + "._handleMessageFromToutiao(" + jSONObject + ")", null);
    }

    public void xt(String str, String str2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("__msg_type", NotificationCompat.CATEGORY_EVENT);
            jSONObject2.putOpt("__event_id", str2);
            jSONObject2.putOpt("__params", jSONObject);
            j(str, jSONObject2);
        } catch (Throwable th) {
            vl.j(th);
        }
    }
}
