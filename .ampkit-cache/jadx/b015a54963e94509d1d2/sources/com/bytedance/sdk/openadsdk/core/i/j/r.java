package com.bytedance.sdk.openadsdk.core.i.j;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private com.bytedance.sdk.openadsdk.core.rn j;

    public r(com.bytedance.sdk.openadsdk.core.rn rnVar) {
        this.j = rnVar;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("businessStatusNotify", (com.bytedance.sdk.component.j.up<?, ?>) new r(rnVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    @Nullable
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        com.bytedance.sdk.openadsdk.core.rn rnVar;
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null && (rnVar = this.j) != null) {
            rnVar.rn();
        }
        return jSONObject2;
    }
}
