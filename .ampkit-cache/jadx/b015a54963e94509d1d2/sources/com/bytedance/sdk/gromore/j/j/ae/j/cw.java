package com.bytedance.sdk.gromore.j.j.ae.j;

import android.content.Context;
import android.view.View;
import com.bytedance.msdk.api.r.j.j.r;
import com.bytedance.msdk.cw.r.qv;
import com.bytedance.sdk.gromore.j.j.up;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements up {
    private qv cw;
    private final com.bytedance.sdk.openadsdk.mediation.xt.xt.j j;
    private boolean r;
    private final com.bytedance.sdk.gromore.j.j.j.j xt;

    public cw(Context context, com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar, com.bytedance.sdk.gromore.j.j.j.j jVar2, boolean z) {
        this.j = jVar;
        this.xt = jVar2;
        this.r = z;
        if (jVar != null) {
            this.cw = new qv(context);
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.up
    public void j() {
        final com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.xt xtVarOq;
        com.bytedance.msdk.api.j.xt xtVar = new com.bytedance.msdk.api.j.xt(1, this.j.h());
        xtVar.j(this.r);
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVarL = this.j.l();
        if (xtVarL != null && (xtVarOq = xtVarL.oq()) != null) {
            this.cw.j(new r() { // from class: com.bytedance.sdk.gromore.j.j.ae.j.cw.1
                @Override // com.bytedance.msdk.api.r.j.j.r
                public View j(com.bytedance.msdk.api.r.j.j.cw cwVar) {
                    if (cwVar != null) {
                        return xtVarOq.j(new com.bytedance.sdk.gromore.j.j.j.r(cwVar));
                    }
                    return null;
                }
            });
        }
        this.cw.j(xtVar, new com.bytedance.msdk.api.r.j.j.xt() { // from class: com.bytedance.sdk.gromore.j.j.ae.j.cw.2
            @Override // com.bytedance.msdk.api.r.j.j.xt
            public void j(com.bytedance.msdk.api.j jVar) {
                if (cw.this.xt != null) {
                    cw.this.xt.j(jVar.j, jVar.xt);
                }
            }

            @Override // com.bytedance.msdk.api.r.j.j.xt
            public void j() {
                if (cw.this.xt != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new j(cw.this.cw));
                    cw.this.xt.j(arrayList);
                }
            }
        });
    }
}
