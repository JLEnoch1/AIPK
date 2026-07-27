package com.bytedance.sdk.openadsdk.core.i.j;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.agoo.a.a.b;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class l extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private com.bytedance.sdk.openadsdk.core.rn j;
    private WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.ae.xt> xt;

    public l(com.bytedance.sdk.openadsdk.core.rn rnVar, WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.ae.xt> weakReference) {
        this.j = rnVar;
        this.xt = weakReference;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, com.bytedance.sdk.openadsdk.core.rn rnVar, WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.ae.xt> weakReference) {
        iVar.j("resumeRewardCountDown", (com.bytedance.sdk.component.j.up<?, ?>) new l(rnVar, weakReference));
    }

    @Override // com.bytedance.sdk.component.j.up
    @Nullable
    public JSONObject j(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.j.m mVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.ae.xt> weakReference = this.xt;
        if (weakReference != null && weakReference.get() != null) {
            this.xt.get().xt();
            jSONObject2.put(b.JSON_SUCCESS, true);
        } else {
            jSONObject2.put(b.JSON_SUCCESS, false);
        }
        return jSONObject2;
    }
}
