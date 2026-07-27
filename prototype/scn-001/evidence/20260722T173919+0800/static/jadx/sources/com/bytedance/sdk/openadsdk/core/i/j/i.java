package com.bytedance.sdk.openadsdk.core.i.j;

import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class i extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.openadsdk.core.rn> j;

    public i(com.bytedance.sdk.openadsdk.core.rn rnVar) {
        this.j = new WeakReference<>(rnVar);
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("getSendRewardStatus", (com.bytedance.sdk.component.j.up<?, ?>) new i(rnVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        com.bytedance.sdk.openadsdk.core.rn rnVar;
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<com.bytedance.sdk.openadsdk.core.rn> weakReference = this.j;
        if (weakReference != null && weakReference.get() != null && (rnVar = this.j.get()) != null) {
            jSONObject2.put("isReward", rnVar.ae());
        }
        return jSONObject2;
    }
}
