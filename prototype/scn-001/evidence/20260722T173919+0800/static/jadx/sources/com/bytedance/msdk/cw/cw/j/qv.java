package com.bytedance.msdk.cw.cw.j;

import com.bytedance.msdk.cw.cw.j.j;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class qv implements j {
    @Override // com.bytedance.msdk.cw.cw.j.j
    public void j(j.InterfaceC0242j interfaceC0242j) {
        com.bytedance.msdk.cw.m.j.xt xtVarJ = interfaceC0242j.j();
        com.bytedance.msdk.api.j.xt xtVarMi = xtVarJ.mi();
        xtVarMi.v();
        if (!xtVarMi.sm()) {
            interfaceC0242j.j(interfaceC0242j.j());
            return;
        }
        String str = com.bytedance.msdk.j.up.up.j(xtVarMi.v()) + "V2 公共缓存池广告请求......";
        String str2 = MediationConstant.TAG;
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, str);
        String strHh = xtVarJ.vl() != null ? xtVarJ.vl().hh() : null;
        boolean z = !xtVarJ.v();
        if (!com.bytedance.msdk.core.xt.xt().m()) {
            com.bytedance.msdk.cw.up.j.j(xtVarMi, "-2");
            com.bytedance.msdk.api.xt.j jVar = new com.bytedance.msdk.api.xt.j(41007, com.bytedance.msdk.api.j.j(41007));
            com.bytedance.msdk.up.m.j(xtVarMi, strHh, z, xtVarJ.wq().j, jVar.j, (Map<String, Object>) null);
            xtVarJ.j(jVar);
            return;
        }
        List<com.bytedance.msdk.core.up.xt.ae> listJ = com.bytedance.msdk.cw.up.j.j().j(xtVarMi);
        if (listJ == null || listJ.isEmpty()) {
            com.bytedance.msdk.cw.up.j.j(xtVarMi, "-1");
            com.bytedance.msdk.api.xt.j jVar2 = new com.bytedance.msdk.api.xt.j(41008, com.bytedance.msdk.api.j.j(41008));
            com.bytedance.msdk.up.m.j(xtVarMi, strHh, z, xtVarJ.wq().j, jVar2.j, (Map<String, Object>) null);
            xtVarJ.j(jVar2);
            return;
        }
        com.bytedance.msdk.up.m.j(listJ.get(0).j, xtVarMi, xtVarJ.vl(), 0L, xtVarJ.wq().j, z, listJ.size(), xtVarJ.wq().up, false);
        int size = listJ.size() - 1;
        String strM = null;
        while (size >= 0) {
            com.bytedance.msdk.core.up.xt.ae aeVar = listJ.get(size);
            com.bytedance.msdk.xt.cw cwVar = aeVar.j;
            cwVar.j(aeVar.m());
            cwVar.xt(aeVar.r() != null ? aeVar.r().j() : null);
            if (size == 0) {
                strM = aeVar.m();
            }
            String str3 = strM;
            ArrayList arrayList = new ArrayList();
            arrayList.add(cwVar);
            com.bytedance.msdk.cw.up.j.j(xtVarMi, aeVar.m());
            com.bytedance.msdk.up.m.j(com.bytedance.msdk.core.xt.xt().j(aeVar.m(), xtVarMi.f(), 102).m(cwVar.qa()), xtVarMi, com.bytedance.msdk.core.up.j.j.j().j(cwVar.qa()), true, 1, 0, 3, 3, null, -1L, false, false, aeVar.r() != null ? aeVar.r().j() : null);
            xtVarJ.j(arrayList);
            com.bytedance.msdk.up.m.j(cwVar, 0, "adn cache命中", 0L, xtVarMi, 0, arrayList.size(), 2, (String) null, 0L, -1L);
            size--;
            strM = str3;
            listJ = listJ;
            str2 = str2;
        }
        com.bytedance.msdk.cw.up.j.j(xtVarMi, strM);
        com.bytedance.msdk.j.up.cw.xt(str2, com.bytedance.msdk.j.up.up.j(xtVarMi.v()) + "V2 resetAdLinkInfo......");
        com.bytedance.msdk.up.m.j(xtVarMi, strHh, z, xtVarJ.wq().j, 0, (Map<String, Object>) null);
        xtVarJ.r();
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void xt(j.InterfaceC0242j interfaceC0242j) {
        interfaceC0242j.j((String) null);
    }
}
