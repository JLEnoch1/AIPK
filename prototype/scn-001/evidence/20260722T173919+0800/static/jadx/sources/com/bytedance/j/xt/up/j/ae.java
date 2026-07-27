package com.bytedance.j.xt.up.j;

import android.content.Context;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.qv;

/* JADX INFO: loaded from: classes2.dex */
class ae extends cw {
    ae(Context context, xt xtVar, r rVar) {
        super(com.bytedance.j.xt.cw.JAVA, context, xtVar, rVar);
    }

    @Override // com.bytedance.j.xt.up.j.cw
    public com.bytedance.j.xt.cw.j j(com.bytedance.j.xt.cw.j jVar) {
        com.bytedance.j.xt.cw.j jVarJ = super.j(jVar);
        jVarJ.j("app_count", (Object) 1);
        jVarJ.j("magic_tag", "ss_app_log");
        cw(jVarJ);
        com.bytedance.j.xt.cw.xt xtVarJ = com.bytedance.j.xt.cw.xt.j(this.xt);
        xtVarJ.j(tl.j().j());
        xtVarJ.j(tl.cw().j());
        xtVarJ.xt(this.cw.cw());
        jVarJ.j(xtVarJ);
        qv.j(jVarJ, xtVarJ, this.j);
        return jVarJ;
    }
}
