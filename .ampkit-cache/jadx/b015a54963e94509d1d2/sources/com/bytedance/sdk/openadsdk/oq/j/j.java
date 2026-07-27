package com.bytedance.sdk.openadsdk.oq.j;

import com.bytedance.sdk.component.j.i;
import com.bytedance.sdk.component.j.r;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j extends com.bytedance.sdk.component.j.r<JSONObject, JSONObject> {
    private WeakReference<rn> j;

    public j(rn rnVar) {
        this.j = new WeakReference<>(rnVar);
    }

    @Override // com.bytedance.sdk.component.j.r
    protected void r() {
    }

    public static void j(i iVar, final rn rnVar) {
        iVar.j("interstitial_webview_close", new r.xt() { // from class: com.bytedance.sdk.openadsdk.oq.j.j.1
            @Override // com.bytedance.sdk.component.j.r.xt
            public com.bytedance.sdk.component.j.r j() {
                return new j(rnVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.j.r
    public void j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        oq.i().z();
        vl.r("DoInterstitialWebViewCloseMethod", "DoInterstitialWebViewCloseMethod invoke ");
        rn rnVar = this.j.get();
        if (rnVar == null) {
            vl.r("DoInterstitialWebViewCloseMethod", "invoke error");
            cw();
        } else {
            rnVar.ws();
        }
    }
}
