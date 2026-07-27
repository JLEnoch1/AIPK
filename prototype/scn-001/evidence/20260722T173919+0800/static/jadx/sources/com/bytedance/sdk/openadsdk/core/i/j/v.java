package com.bytedance.sdk.openadsdk.core.i.j;

import com.bytedance.sdk.component.widget.SSWebView;
import com.taobao.agoo.a.a.b;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class v extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private WeakReference<SSWebView> j;

    public v(SSWebView sSWebView) {
        this.j = new WeakReference<>(sSWebView);
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, SSWebView sSWebView) {
        iVar.j("preventTouchEvent", (com.bytedance.sdk.component.j.up<?, ?>) new v(sSWebView));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isPrevent", false);
            SSWebView sSWebView = this.j.get();
            if (sSWebView != null) {
                sSWebView.setIsPreventTouchEvent(zOptBoolean);
                jSONObject2.put(b.JSON_SUCCESS, true);
            } else {
                jSONObject2.put(b.JSON_SUCCESS, false);
            }
        } catch (Throwable unused) {
            jSONObject2.put(b.JSON_SUCCESS, false);
        }
        return jSONObject2;
    }
}
