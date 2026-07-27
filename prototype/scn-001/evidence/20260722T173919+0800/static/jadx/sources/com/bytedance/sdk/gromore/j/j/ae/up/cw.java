package com.bytedance.sdk.gromore.j.j.ae.up;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.msdk.cw.r.vl;
import com.bytedance.sdk.gromore.j.j.up;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.bytedance.sdk.openadsdk.tj.j.xt.j.ae;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements up {
    private ae cw;
    private vl j;
    private j r;
    private com.bytedance.sdk.openadsdk.mediation.xt.xt.j xt;

    public cw(Context context, com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar, ae aeVar) {
        this.xt = jVar;
        if (jVar != null) {
            this.j = new vl(context);
            this.cw = aeVar;
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.up
    public void j() {
        HashMap map = new HashMap();
        String strJy = this.xt.jy();
        if (!TextUtils.isEmpty(strJy)) {
            map.put(MediationConstant.ADN_GDT, strJy);
        }
        this.j.j(new com.bytedance.msdk.api.j.xt(7, this.xt.h()), new com.bytedance.msdk.api.r.j.tl.xt() { // from class: com.bytedance.sdk.gromore.j.j.ae.up.cw.1
            @Override // com.bytedance.msdk.api.r.j.tl.xt
            public void j(com.bytedance.msdk.api.j jVar) {
                if (jVar == null || cw.this.cw == null) {
                    return;
                }
                cw.this.cw.j(jVar.j, jVar.xt);
            }

            @Override // com.bytedance.msdk.api.r.j.tl.xt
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

            @Override // com.bytedance.msdk.api.r.j.tl.xt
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
