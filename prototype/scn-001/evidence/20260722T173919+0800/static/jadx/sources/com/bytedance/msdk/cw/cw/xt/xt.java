package com.bytedance.msdk.cw.cw.xt;

import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.cw.cw.xt.j;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements j {
    @Override // com.bytedance.msdk.cw.cw.xt.j
    public void j(j.InterfaceC0243j interfaceC0243j) {
        com.bytedance.msdk.cw.m.xt.xt xtVarJ = interfaceC0243j.j();
        com.bytedance.msdk.cw.m.j.xt xtVarXt = interfaceC0243j.xt();
        oq oqVarTl = xtVarJ.tl();
        if (oqVarTl != null) {
            interfaceC0243j.j(this);
            return;
        }
        com.bytedance.msdk.api.j jVar = new com.bytedance.msdk.api.j(840040, com.bytedance.msdk.api.j.j(840040));
        com.bytedance.msdk.up.m.j(oqVarTl, xtVarXt.mi(), "", xtVarJ.up(), 2, xtVarJ.cw(), xtVarJ.ae(), xtVarJ.m(), jVar, -1L, xtVarXt.wq().up, false);
        com.bytedance.msdk.up.m.j(jVar, xtVarXt.mi(), oqVarTl, xtVarJ.cw(), xtVarJ.ae(), xtVarJ.m(), "", 0L, (String) null, (String) null, (String) null, 0L);
        xtVarJ.j(jVar, oqVarTl);
    }
}
