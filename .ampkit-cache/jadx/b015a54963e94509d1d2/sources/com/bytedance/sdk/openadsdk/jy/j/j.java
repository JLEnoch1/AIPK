package com.bytedance.sdk.openadsdk.jy.j;

import android.content.Context;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    protected String ae;
    protected String cw;
    public com.bytedance.sdk.openadsdk.jy.j j;
    protected JSONObject m;
    public AtomicBoolean r = new AtomicBoolean(false);
    public AtomicBoolean up = new AtomicBoolean(false);
    protected String xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.jy.j.j$j, reason: collision with other inner class name */
    public interface InterfaceC0379j {
        void j(boolean z, Map<String, Object> map);
    }

    public j(com.bytedance.sdk.openadsdk.jy.j jVar, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        this.j = jVar;
        this.xt = str;
        this.ae = str4;
        this.cw = str2;
        JSONObject jSONObject2 = new JSONObject();
        this.m = jSONObject2;
        try {
            if (this instanceof xt) {
                jSONObject2.putOpt(MediationConstant.EXTRA_LOG_EXTRA, str3);
                this.m.putOpt("resource_type", "union");
                this.m.putOpt("ts", Long.valueOf(System.currentTimeMillis() / 1000));
            } else if (this instanceof cw) {
                jSONObject2.putOpt("timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
                this.m.putOpt(MediationConstant.EXTRA_ADID, jSONObject.optString(MediationConstant.EXTRA_ADID));
                this.m.putOpt("customer_id", jSONObject.optString("customer_id"));
            }
            this.m.putOpt("cid", str);
            this.m.putOpt("ac", Integer.valueOf(ws.cw(v.getContext())));
            this.m.putOpt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, oq.i().v());
            this.m.putOpt("app_id", oq.i().f());
            this.m.putOpt("app_version", com.bytedance.sdk.openadsdk.core.tl.j.r());
            this.m.putOpt("sdk_version", h.cw);
            this.m.putOpt(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
            this.m.putOpt(DispatchConstants.PLATFORM, AnalyticsConstants.SDK_TYPE);
            this.m.putOpt("device_id", kt.cw());
            this.m.putOpt("web_url", str4);
        } catch (JSONException e) {
            vl.j(e);
        }
        j(str, str2);
    }

    public abstract void cw();

    public abstract void j();

    public abstract void j(Context context, String str, com.bytedance.sdk.openadsdk.jy.xt xtVar, WebResourceResponse webResourceResponse, com.bytedance.sdk.component.xt.j.oq oqVar, Map<String, Object> map);

    public abstract void j(com.bytedance.sdk.openadsdk.jy.xt xtVar, WebResourceResponse webResourceResponse, com.bytedance.sdk.component.xt.j.oq oqVar, InterfaceC0379j interfaceC0379j);

    public abstract void j(String str);

    public abstract void j(String str, String str2);

    protected abstract void j(JSONObject jSONObject, String str, com.bytedance.sdk.component.xt.j.oq oqVar, String str2, String str3, Map<String, String> map, Map<String, Object> map2);

    public abstract boolean j(WebView webView);

    public abstract boolean j(com.bytedance.sdk.component.xt.j.oq oqVar);

    public void xt() {
        j();
    }

    public abstract void xt(Context context, String str, com.bytedance.sdk.openadsdk.jy.xt xtVar, WebResourceResponse webResourceResponse, com.bytedance.sdk.component.xt.j.oq oqVar, Map<String, Object> map);
}
