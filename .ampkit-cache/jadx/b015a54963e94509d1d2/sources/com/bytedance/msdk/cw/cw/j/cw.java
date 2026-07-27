package com.bytedance.msdk.cw.cw.j;

import com.bytedance.msdk.cw.cw.j.j;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements j {
    @Override // com.bytedance.msdk.cw.cw.j.j
    public void j(j.InterfaceC0242j interfaceC0242j) {
        com.bytedance.msdk.cw.m.j.xt xtVarJ = interfaceC0242j.j();
        com.bytedance.msdk.api.j.xt xtVarMi = xtVarJ.mi();
        com.bytedance.msdk.core.oq.xt xtVarVl = xtVarJ.vl();
        com.bytedance.msdk.core.oq.xt xtVarJ2 = com.bytedance.msdk.core.cw.cw.j(xtVarMi, xtVarVl);
        if (xtVarJ2 != null) {
            if (xtVarMi.cw() == 2 || xtVarMi.cw() == 4 || xtVarMi.cw() == 5) {
                com.bytedance.msdk.core.up.xt.r.j().j(xtVarMi.v(), xtVarMi);
            }
            xtVarVl = xtVarJ2;
        }
        if (xtVarVl.ol() == null || xtVarVl.ol().size() == 0) {
            com.bytedance.msdk.up.m.j(xtVarMi, xtVarJ.vl() != null ? xtVarJ.vl().hh() : null, !xtVarJ.v(), xtVarJ.wq().j, 810085, (Map<String, Object>) null);
            xtVarJ.j(new com.bytedance.msdk.api.j(810085, com.bytedance.msdk.api.j.j(810085)));
        } else {
            xtVarJ.j(xtVarVl);
            interfaceC0242j.j(interfaceC0242j.j());
        }
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void xt(j.InterfaceC0242j interfaceC0242j) {
        interfaceC0242j.j((String) null);
    }
}
