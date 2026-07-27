package com.bytedance.sdk.openadsdk.core.i.j;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.j.r;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a extends com.bytedance.sdk.component.j.r<JSONObject, JSONObject> {
    private com.bytedance.sdk.openadsdk.core.w.up cw;
    private WeakReference<com.bytedance.sdk.openadsdk.core.rn> j;
    private long r;
    private n xt;

    public a(com.bytedance.sdk.openadsdk.core.rn rnVar, n nVar) {
        this.j = new WeakReference<>(rnVar);
        this.xt = nVar;
    }

    @Override // com.bytedance.sdk.component.j.r
    protected void r() {
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, final com.bytedance.sdk.openadsdk.core.rn rnVar, final n nVar) {
        iVar.j("requestVideoDelayCallback", new r.xt() { // from class: com.bytedance.sdk.openadsdk.core.i.j.a.1
            @Override // com.bytedance.sdk.component.j.r.xt
            public com.bytedance.sdk.component.j.r j() {
                return new a(rnVar, nVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.j.r
    public void j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        com.bytedance.sdk.openadsdk.core.rn rnVar = this.j.get();
        if (rnVar != null && jSONObject != null) {
            this.cw = new com.bytedance.sdk.openadsdk.core.w.up() { // from class: com.bytedance.sdk.openadsdk.core.i.j.a.2
                @Override // com.bytedance.sdk.openadsdk.core.w.up
                public void j() {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.i.j.a.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                a.this.j(new JSONObject());
                            } catch (Exception e) {
                                com.bytedance.sdk.component.utils.vl.r("requestVideoDelay", e.getMessage());
                            }
                        }
                    }, a.this.r);
                }
            };
            int iOptInt = jSONObject.optInt("delay", -1);
            if (iOptInt < 0) {
                return;
            }
            this.r = iOptInt;
            if (rnVar.cw() != null && rnVar.cw().E_()) {
                this.cw.j();
                return;
            } else {
                rnVar.j(this.cw);
                return;
            }
        }
        cw();
    }
}
