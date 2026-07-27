package com.bytedance.sdk.gromore.j.j.ae.cw;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class ae implements com.bytedance.sdk.gromore.j.j.up {
    private com.bytedance.sdk.openadsdk.tj.j.xt.j.r cw;
    private com.bytedance.msdk.cw.r.j j;
    private up r;
    private com.bytedance.sdk.openadsdk.mediation.xt.xt.j xt;

    public ae(Context context, com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar, com.bytedance.sdk.openadsdk.tj.j.xt.j.r rVar) {
        this.xt = jVar;
        if (jVar != null) {
            this.j = new com.bytedance.msdk.cw.r.j(context);
            this.cw = rVar;
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.up
    public void j() {
        this.j.j(new com.bytedance.msdk.api.j.xt(10, this.xt.h()), new com.bytedance.msdk.api.r.j.m.xt() { // from class: com.bytedance.sdk.gromore.j.j.ae.cw.ae.1
            @Override // com.bytedance.msdk.api.r.j.m.xt
            public void j(com.bytedance.msdk.api.j jVar) {
                if (jVar == null || ae.this.cw == null) {
                    return;
                }
                ae.this.cw.j(jVar.j, jVar.xt);
            }

            @Override // com.bytedance.msdk.api.r.j.m.xt
            public void xt() {
                if (ae.this.cw != null) {
                    ae.this.cw.j();
                    if (ae.this.r == null) {
                        ae aeVar = ae.this;
                        aeVar.r = new up(aeVar.j);
                    }
                    ae.this.cw.xt(ae.this.r);
                }
            }

            @Override // com.bytedance.msdk.api.r.j.m.xt
            public void j() {
                if (ae.this.cw != null) {
                    if (ae.this.r == null) {
                        ae aeVar = ae.this;
                        aeVar.r = new up(aeVar.j);
                    }
                    ae.this.cw.j(ae.this.r);
                }
            }
        });
    }
}
