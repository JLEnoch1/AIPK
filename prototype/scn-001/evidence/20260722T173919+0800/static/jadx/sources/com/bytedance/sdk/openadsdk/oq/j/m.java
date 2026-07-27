package com.bytedance.sdk.openadsdk.oq.j;

import com.bytedance.sdk.component.j.i;
import com.bytedance.sdk.openadsdk.core.rn;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private WeakReference<rn> j;

    public m(rn rnVar) {
        this.j = new WeakReference<>(rnVar);
    }

    public static void j(i iVar, rn rnVar) {
        iVar.j("startVideoTransform", (com.bytedance.sdk.component.j.up<?, ?>) new m(rnVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        rn rnVar;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<rn> weakReference = this.j;
        if (weakReference == null || weakReference.get() == null || jSONObject == null || (rnVar = this.j.get()) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("videoInfo")) == null) {
            return jSONObject2;
        }
        rnVar.j((float) jSONObjectOptJSONObject.optDouble("toX"), (float) jSONObjectOptJSONObject.optDouble("toY"), (float) jSONObjectOptJSONObject.optDouble("pivotX"), (float) jSONObjectOptJSONObject.optDouble("pivotY"), jSONObject.optInt("duration"));
        return jSONObject2;
    }
}
