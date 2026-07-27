package com.bytedance.sdk.openadsdk.core.i.j;

import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qv extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.openadsdk.core.rn> j;

    public qv(com.bytedance.sdk.openadsdk.core.rn rnVar) {
        this.j = new WeakReference<>(rnVar);
    }

    public JSONObject cw() {
        com.bytedance.sdk.openadsdk.core.rn rnVar;
        JSONObject jSONObject = new JSONObject();
        try {
            WeakReference<com.bytedance.sdk.openadsdk.core.rn> weakReference = this.j;
            return (weakReference == null || (rnVar = weakReference.get()) == null) ? jSONObject : rnVar.x();
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("getAppManage", (com.bytedance.sdk.component.j.up<?, ?>) new qv(rnVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        return cw();
    }
}
