package com.bytedance.sdk.openadsdk.oq.j;

import com.bytedance.sdk.component.j.i;
import com.bytedance.sdk.openadsdk.core.rn;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private WeakReference<rn> j;

    public cw(rn rnVar) {
        this.j = new WeakReference<>(rnVar);
    }

    public static void j(i iVar, rn rnVar) {
        iVar.j("rewardPlayAgain", (com.bytedance.sdk.component.j.up<?, ?>) new cw(rnVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        rn rnVar;
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<rn> weakReference = this.j;
        if (weakReference == null || weakReference.get() == null || (rnVar = this.j.get()) == null) {
            return jSONObject2;
        }
        rnVar.i();
        return jSONObject2;
    }
}
