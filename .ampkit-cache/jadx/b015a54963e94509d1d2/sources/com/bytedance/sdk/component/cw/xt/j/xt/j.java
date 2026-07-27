package com.bytedance.sdk.component.cw.xt.j.xt;

import com.bytedance.sdk.component.cw.xt.kt;
import com.bytedance.sdk.component.cw.xt.l;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.s;
import com.bytedance.sdk.component.cw.xt.v;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements kt {
    public final v j;

    public j(v vVar) {
        this.j = vVar;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt
    public p j(kt.j jVar) throws IOException {
        l lVar;
        com.bytedance.sdk.component.cw.xt.j.cw.ae aeVar = (com.bytedance.sdk.component.cw.xt.j.cw.ae) jVar;
        s sVarJ = aeVar.j();
        if (sVarJ != null && (lVar = sVarJ.m) != null) {
            lVar.xt();
        }
        ae aeVarM = aeVar.m();
        com.bytedance.sdk.component.cw.xt.j.cw.cw cwVarJ = aeVarM.j(this.j, jVar, !sVarJ.xt().equals("GET"));
        cw cwVarXt = aeVarM.xt();
        l lVar2 = sVarJ.m;
        if (lVar2 != null) {
            lVar2.cw();
        }
        return aeVar.j(sVarJ, aeVarM, cwVarJ, cwVarXt);
    }
}
