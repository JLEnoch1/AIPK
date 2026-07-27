package com.bytedance.sdk.openadsdk.core.i.j;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class vl extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private JSONObject j;

    public vl(JSONObject jSONObject) {
        this.j = jSONObject;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, JSONObject jSONObject) {
        iVar.j("getData", (com.bytedance.sdk.component.j.up<?, ?>) new vl(jSONObject));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        return com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.j(this.j, jSONObject);
    }
}
