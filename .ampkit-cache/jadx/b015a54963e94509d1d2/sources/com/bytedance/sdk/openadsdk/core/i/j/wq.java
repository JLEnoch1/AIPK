package com.bytedance.sdk.openadsdk.core.i.j;

import com.bytedance.sdk.openadsdk.core.widget.ae;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class wq extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private ae.j j;

    public wq(ae.j jVar) {
        this.j = jVar;
    }

    public JSONObject cw() {
        return new JSONObject();
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, ae.j jVar) {
        iVar.j("UgenDownloadDialogInteraction", (com.bytedance.sdk.component.j.up<?, ?>) new wq(jVar));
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
        int iOptInt = jSONObject.optInt("InteractionType");
        if (iOptInt == 1) {
            this.j.cw(null);
            return;
        }
        if (iOptInt == 2) {
            this.j.j(null);
            return;
        }
        if (iOptInt == 3) {
            this.j.j();
        } else if (iOptInt == 4) {
            this.j.xt(null);
        } else {
            if (iOptInt != 5) {
                return;
            }
            this.j.r(null);
        }
    }
}
