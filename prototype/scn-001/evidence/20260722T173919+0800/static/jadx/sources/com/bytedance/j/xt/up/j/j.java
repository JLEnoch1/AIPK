package com.bytedance.j.xt.up.j;

import android.content.Context;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.qv;
import com.bytedance.pangle.provider.ContentProviderManager;

/* JADX INFO: loaded from: classes2.dex */
class j extends cw {
    j(Context context, xt xtVar, r rVar) {
        super(com.bytedance.j.xt.cw.ANR, context, xtVar, rVar);
    }

    @Override // com.bytedance.j.xt.up.j.cw
    public com.bytedance.j.xt.cw.j j(com.bytedance.j.xt.cw.j jVar) {
        com.bytedance.j.xt.cw.j jVarJ = super.j(jVar);
        com.bytedance.j.xt.cw.xt xtVarJ = com.bytedance.j.xt.cw.xt.j(this.xt);
        xtVarJ.j(tl.j().j());
        xtVarJ.j(tl.cw().j());
        xtVarJ.xt(this.cw.cw());
        jVarJ.j(xtVarJ);
        jVarJ.j(ContentProviderManager.PLUGIN_PROCESS_NAME, com.bytedance.j.xt.tl.j.r(this.xt));
        qv.j(jVarJ, xtVarJ, this.j);
        return jVarJ;
    }
}
