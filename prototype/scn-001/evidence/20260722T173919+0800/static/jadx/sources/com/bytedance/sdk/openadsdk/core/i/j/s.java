package com.bytedance.sdk.openadsdk.core.i.j;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class s extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private com.bytedance.sdk.openadsdk.core.ugeno.xt j;

    public s(com.bytedance.sdk.openadsdk.core.ugeno.xt xtVar) {
        this.j = xtVar;
    }

    public JSONObject cw() {
        return new JSONObject();
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, com.bytedance.sdk.openadsdk.core.ugeno.xt xtVar) {
        iVar.j("RendUgenDownloadDialogState", (com.bytedance.sdk.component.j.up<?, ?>) new s(xtVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        j(jSONObject);
        return cw();
    }

    private void j(JSONObject jSONObject) {
        if (jSONObject == null || this.j == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("code");
        if (iOptInt == 200) {
            this.j.j();
        } else {
            this.j.j(iOptInt, jSONObject.optString(MediationConstant.KEY_ERROR_MSG));
        }
    }
}
