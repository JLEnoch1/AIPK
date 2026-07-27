package com.bytedance.sdk.openadsdk.core.i.j;

import com.bytedance.sdk.component.j.r;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class p extends com.bytedance.sdk.component.j.r<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.openadsdk.core.rn> j;

    public p(com.bytedance.sdk.openadsdk.core.rn rnVar) {
        this.j = new WeakReference<>(rnVar);
    }

    @Override // com.bytedance.sdk.component.j.r
    protected void r() {
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, final com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("commonConvert", new r.xt() { // from class: com.bytedance.sdk.openadsdk.core.i.j.p.1
            @Override // com.bytedance.sdk.component.j.r.xt
            public com.bytedance.sdk.component.j.r j() {
                return new p(rnVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.j.r
    public void j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        com.bytedance.sdk.openadsdk.core.ugeno.g.j jVarH;
        JSONObject jSONObjectXt;
        com.bytedance.sdk.openadsdk.core.oq.i().z();
        JSONObject jSONObject2 = new JSONObject();
        try {
            WeakReference<com.bytedance.sdk.openadsdk.core.rn> weakReference = this.j;
            if (weakReference == null) {
                com.bytedance.sdk.openadsdk.core.kt.ws.j().j("commonConvert", "js", 1, jSONObject2);
                com.bytedance.sdk.openadsdk.core.live.xt.j().r(null);
                return;
            }
            com.bytedance.sdk.openadsdk.core.rn rnVar = weakReference.get();
            if (rnVar == null) {
                cw();
                com.bytedance.sdk.openadsdk.core.kt.ws.j().j("commonConvert", "js", 2, jSONObject2);
                com.bytedance.sdk.openadsdk.core.live.xt.j().r(null);
                return;
            }
            if (jSONObject == null) {
                com.bytedance.sdk.openadsdk.core.kt.ws.j().j("commonConvert", "js", 3, jSONObject2);
                com.bytedance.sdk.openadsdk.core.live.xt.j().r(null);
                return;
            }
            n nVarJ = com.bytedance.sdk.openadsdk.core.j.j(jSONObject);
            int iOptInt = jSONObject.optInt("j_live_saas_param_interaction_type", -1);
            if (nVarJ == null) {
                com.bytedance.sdk.openadsdk.core.kt.ws.j().j("commonConvert", "js", 4, jSONObject2);
                com.bytedance.sdk.openadsdk.core.live.xt.j().r(nVarJ);
                return;
            }
            nVarJ.j(true);
            jSONObject2.putOpt("live_interaction_type", Integer.valueOf(nVarJ.ww()));
            jSONObject2.putOpt("ext", nVarJ.os());
            if (nVarJ.ml() == null && (jVarH = nVarJ.h()) != null && (jSONObjectXt = jVarH.xt()) != null) {
                nVarJ.j(com.bytedance.sdk.openadsdk.core.tj.ws.j(jSONObjectXt));
            }
            rnVar.j(nVarJ, iOptInt);
            com.bytedance.sdk.openadsdk.core.kt.ws.j().j("commonConvert", "js", 0, jSONObject2);
            com.bytedance.sdk.openadsdk.core.live.xt.j().r(nVarJ);
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 200);
                j(jSONObject3);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j("xeasy", e.getMessage());
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.core.kt.ws.j().j("commonConvert", "js", 0, jSONObject2);
            com.bytedance.sdk.openadsdk.core.live.xt.j().r(null);
            throw th;
        }
    }
}
