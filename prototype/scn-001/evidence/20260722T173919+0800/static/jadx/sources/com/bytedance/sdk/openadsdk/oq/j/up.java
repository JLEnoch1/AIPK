package com.bytedance.sdk.openadsdk.oq.j;

import com.bytedance.sdk.component.j.i;
import com.bytedance.sdk.component.j.r;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up extends com.bytedance.sdk.component.j.r<JSONObject, JSONObject> {
    private WeakReference<rn> j;

    public up(rn rnVar) {
        this.j = new WeakReference<>(rnVar);
    }

    @Override // com.bytedance.sdk.component.j.r
    protected void r() {
    }

    public static void j(i iVar, final rn rnVar) {
        iVar.j("openPrivacy", new r.xt() { // from class: com.bytedance.sdk.openadsdk.oq.j.up.1
            @Override // com.bytedance.sdk.component.j.r.xt
            public com.bytedance.sdk.component.j.r j() {
                return new up(rnVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.j.r
    public void j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        rn rnVar;
        n nVarTl;
        WeakReference<rn> weakReference = this.j;
        if (weakReference == null || (rnVar = weakReference.get()) == null || (nVarTl = rnVar.tl()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.j(mVar.getContext(), nVarTl);
        rnVar.gq();
    }
}
