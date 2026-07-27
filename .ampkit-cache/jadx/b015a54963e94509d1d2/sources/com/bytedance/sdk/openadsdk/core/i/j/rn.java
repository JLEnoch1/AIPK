package com.bytedance.sdk.openadsdk.core.i.j;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class rn extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private com.bytedance.sdk.openadsdk.core.rn j;

    public rn(com.bytedance.sdk.openadsdk.core.rn rnVar) {
        this.j = rnVar;
    }

    public JSONObject cw() {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.core.rn rnVar = this.j;
        if (rnVar != null) {
            return rnVar.qv();
        }
        try {
            jSONObject.put("code", -1);
            jSONObject.put("codeMsg", "JsObject is null");
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("ShowUgenDownloadDialog", (com.bytedance.sdk.component.j.up<?, ?>) new rn(rnVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        return cw();
    }
}
