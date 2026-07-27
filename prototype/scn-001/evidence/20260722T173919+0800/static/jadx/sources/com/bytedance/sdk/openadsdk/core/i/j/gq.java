package com.bytedance.sdk.openadsdk.core.i.j;

import com.bytedance.sdk.component.j.r;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class gq extends com.bytedance.sdk.component.j.r<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.openadsdk.core.rn> j;

    public gq(com.bytedance.sdk.openadsdk.core.rn rnVar) {
        this.j = new WeakReference<>(rnVar);
    }

    @Override // com.bytedance.sdk.component.j.r
    protected void r() {
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, final com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("showAppDetailOrPrivacyDialog", new r.xt() { // from class: com.bytedance.sdk.openadsdk.core.i.j.gq.1
            @Override // com.bytedance.sdk.component.j.r.xt
            public com.bytedance.sdk.component.j.r j() {
                return new gq(rnVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.j.r
    public void j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        com.bytedance.sdk.openadsdk.core.oq.i().z();
        WeakReference<com.bytedance.sdk.openadsdk.core.rn> weakReference = this.j;
        if (weakReference == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn rnVar = weakReference.get();
        if (rnVar == null) {
            cw();
            return;
        }
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("show_dialog_style");
        if (iOptInt == 1) {
            rnVar.v();
        } else if (iOptInt == 2) {
            rnVar.f();
        }
    }
}
