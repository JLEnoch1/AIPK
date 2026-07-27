package com.bytedance.sdk.openadsdk.core.i.j;

import com.bytedance.sdk.component.widget.SSWebView;
import com.taobao.agoo.a.a.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private SSWebView j;
    private String xt;

    public cw(SSWebView sSWebView, String str) {
        this.j = sSWebView;
        this.xt = str;
    }

    public JSONObject cw() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.bytedance.sdk.openadsdk.core.oq.i().j(com.bytedance.sdk.openadsdk.core.v.getContext()) && this.j != null) {
                jSONObject.put("code", 0);
                jSONObject.put("codeMsg", b.JSON_SUCCESS);
                this.j.j(1, com.bytedance.sdk.openadsdk.core.oq.i().up());
                return jSONObject;
            }
            jSONObject.put("code", -1);
            jSONObject.put("codeMsg", "unavailable");
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, SSWebView sSWebView, String str) {
        iVar.j("start_wobble_observer", (com.bytedance.sdk.component.j.up<?, ?>) new cw(sSWebView, str));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        return cw();
    }
}
