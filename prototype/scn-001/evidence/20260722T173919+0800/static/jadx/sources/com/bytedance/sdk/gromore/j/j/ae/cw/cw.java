package com.bytedance.sdk.gromore.j.j.ae.cw;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements com.bytedance.sdk.gromore.j.j.up {
    private com.bytedance.sdk.openadsdk.tj.j.xt.j.r cw;
    private com.bytedance.msdk.cw.r.tl j;
    private j r;
    private com.bytedance.sdk.openadsdk.mediation.xt.xt.j xt;

    public cw(Context context, com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar, com.bytedance.sdk.openadsdk.tj.j.xt.j.r rVar) {
        this.xt = jVar;
        if (jVar != null) {
            this.j = new com.bytedance.msdk.cw.r.tl(context);
            this.cw = rVar;
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.up
    public void j() {
        this.j.j(new com.bytedance.msdk.api.j.xt(8, this.xt.h()), new com.bytedance.msdk.api.r.j.r.xt() { // from class: com.bytedance.sdk.gromore.j.j.ae.cw.cw.1
            @Override // com.bytedance.msdk.api.r.j.r.xt
            public void j(com.bytedance.msdk.api.j jVar) {
                if (jVar == null || cw.this.cw == null) {
                    return;
                }
                cw.this.cw.j(jVar.j, jVar.xt);
            }

            @Override // com.bytedance.msdk.api.r.j.r.xt
            public void xt() {
                if (cw.this.cw != null) {
                    cw.this.cw.j();
                    if (cw.this.r == null) {
                        cw cwVar = cw.this;
                        cwVar.r = new j(cwVar.j);
                    }
                    cw.this.cw.xt(cw.this.r);
                }
            }

            @Override // com.bytedance.msdk.api.r.j.r.xt
            public void j() {
                if (cw.this.cw != null) {
                    if (cw.this.r == null) {
                        cw cwVar = cw.this;
                        cwVar.r = new j(cwVar.j);
                    }
                    cw.this.cw.j(cw.this.r);
                }
            }
        });
    }
}
