package com.bytedance.msdk.cw.cw.xt;

import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.up.xt.ae;
import com.bytedance.msdk.cw.cw.xt.j;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m implements j {
    @Override // com.bytedance.msdk.cw.cw.xt.j
    public void j(j.InterfaceC0243j interfaceC0243j) {
        List<ae> listJ;
        oq oqVarTl = interfaceC0243j.j().tl();
        com.bytedance.msdk.api.j.xt xtVarMi = interfaceC0243j.xt().mi();
        if (oqVarTl != null) {
            String strW = oqVarTl.w();
            if (oqVarTl.kt() && com.bytedance.msdk.core.up.j.j.j().r(xtVarMi.v(), strW, xtVarMi.up())) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==-- 广告复用，模式：" + com.bytedance.msdk.core.up.j.j.j().up(xtVarMi.v(), strW, xtVarMi.up()));
                int iJ = com.bytedance.msdk.core.up.j.j.j().j(strW, xtVarMi, true);
                interfaceC0243j.j().cw(iJ);
                if (iJ == 3) {
                    interfaceC0243j.j().j(2);
                    if (j(interfaceC0243j.xt(), interfaceC0243j.j(), xtVarMi, strW, oqVarTl, 2)) {
                        return;
                    }
                } else if (iJ == 2 && (listJ = com.bytedance.msdk.core.up.j.j.j().j(strW, xtVarMi, xtVarMi.up())) != null && listJ.size() > 0) {
                    interfaceC0243j.j().xt(listJ.get(0).j.tl(xtVarMi.j()));
                }
            }
        }
        interfaceC0243j.j(this);
    }

    private boolean j(com.bytedance.msdk.cw.m.j.xt xtVar, com.bytedance.msdk.cw.m.xt.xt xtVar2, com.bytedance.msdk.api.j.xt xtVar3, String str, oq oqVar, int i) {
        com.bytedance.msdk.core.up.j.j.j().j(xtVar3.v(), str, oqVar, i);
        List<ae> listJ = com.bytedance.msdk.core.up.j.j.j().j(str, xtVar3, xtVar3.up());
        if (listJ == null || listJ.size() <= 0) {
            return false;
        }
        int iTl = listJ.get(0).j.tl(xtVar3.j());
        com.bytedance.msdk.up.m.j(oqVar, xtVar3, com.bytedance.msdk.core.up.j.j.j().j(str), !xtVar.v(), 1, i, 3, iTl, (com.bytedance.msdk.api.j) null, -1L, false, false);
        ArrayList arrayList = new ArrayList();
        for (ae aeVar : listJ) {
            aeVar.j.g(3);
            aeVar.j.oq(iTl);
            aeVar.j.cw(false);
            aeVar.j.xt(false);
            com.bytedance.msdk.cw.tl.up.j(aeVar.j, xtVar3.v(), str);
            arrayList.add(aeVar.j);
        }
        com.bytedance.msdk.up.m.j(listJ.get(0).j, 0, "adn cache命中", 0L, xtVar3, i, arrayList.size(), 2, (String) null, 0L, -1L);
        xtVar2.j(arrayList, oqVar);
        return true;
    }
}
