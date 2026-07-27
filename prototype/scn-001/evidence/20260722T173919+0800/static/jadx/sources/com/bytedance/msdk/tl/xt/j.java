package com.bytedance.msdk.tl.xt;

import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.oq.xt;
import com.bytedance.msdk.core.up.xt.ae;
import com.bytedance.msdk.j.up.cw;
import com.bytedance.msdk.j.up.up;
import com.bytedance.msdk.up.m;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static boolean j(xt xtVar) {
        if (xtVar == null) {
            return false;
        }
        int iWq = xtVar.wq();
        Map<String, Integer> mapQ = com.bytedance.msdk.core.xt.xt().q();
        if (mapQ == null) {
            return false;
        }
        Integer num = mapQ.get(String.valueOf(iWq));
        if (num != null) {
            return num.intValue() == 1;
        }
        Integer num2 = mapQ.get("-1");
        return num2 != null && num2.intValue() == 1;
    }

    public static boolean xt(xt xtVar) {
        if (xtVar == null) {
            return false;
        }
        int iWq = xtVar.wq();
        Map<String, Integer> mapQb = com.bytedance.msdk.core.xt.xt().qb();
        if (mapQb == null) {
            return false;
        }
        Integer num = mapQb.get(String.valueOf(iWq));
        if (num != null) {
            return num.intValue() == 1;
        }
        Integer num2 = mapQb.get("-1");
        return num2 != null && num2.intValue() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x012f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0054 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean j(com.bytedance.msdk.cw.m.j.xt r10, java.util.List<java.lang.Integer> r11, java.util.Map<java.lang.Integer, java.util.List<com.bytedance.msdk.core.oq.oq>> r12) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.msdk.tl.xt.j.j(com.bytedance.msdk.cw.m.j.xt, java.util.List, java.util.Map):boolean");
    }

    public static void j(com.bytedance.msdk.cw.m.j.xt xtVar, oq oqVar, int i) {
        if (xtVar == null || xtVar.mi() == null || oqVar == null) {
            return;
        }
        com.bytedance.msdk.api.j.xt xtVarMi = xtVar.mi();
        String strV = xtVarMi.v();
        cw.xt(MediationConstant.TAG, up.j(strV) + "----------总超时后尝试从复用池中查找广告：id:" + oqVar.w() + "   loadSort:" + oqVar.x() + "  showSort:" + oqVar.ch() + "   adnName:" + oqVar.az());
        String strW = oqVar.w();
        if (oqVar.kt() && com.bytedance.msdk.core.up.j.j.j().r(strV, strW, xtVarMi.up()) && com.bytedance.msdk.core.up.j.j.j().j(strW, xtVarMi, true) == 3) {
            cw.xt(MediationConstant.TAG, up.j(strV) + "----------可复用：id:" + oqVar.w() + "   loadSort:" + oqVar.x() + "  showSort:" + oqVar.ch() + "   adnName:" + oqVar.az());
            com.bytedance.msdk.core.up.j.j.j().j(strV, strW, oqVar, i);
            List<ae> listJ = com.bytedance.msdk.core.up.j.j.j().j(strW, xtVarMi, xtVarMi.up());
            if (listJ == null || listJ.size() <= 0) {
                return;
            }
            int iTl = listJ.get(0).j.tl(xtVarMi.j());
            m.j(oqVar, xtVarMi, com.bytedance.msdk.core.up.j.j.j().j(strW), !xtVar.v(), 4, i, 3, iTl, (com.bytedance.msdk.api.j) null, -1L, xtVar.xt(), true);
            ArrayList arrayList = new ArrayList();
            for (ae aeVar : listJ) {
                aeVar.j.g(3);
                aeVar.j.oq(iTl);
                aeVar.j.cw(xtVar.xt());
                aeVar.j.xt(true);
                j(strV, aeVar.j, strW);
                arrayList.add(aeVar.j);
            }
            m.j(listJ.get(0).j, 0, "adn cache命中", 0L, xtVarMi, i, arrayList.size(), 4, (String) null, 0L, -1L);
            com.bytedance.msdk.cw.tl.j.j(xtVar, arrayList, true);
            com.bytedance.msdk.xt.cw cwVar = arrayList.get(0);
            if (cwVar.px()) {
                xtVar.j(arrayList);
                for (com.bytedance.msdk.xt.cw cwVar2 : arrayList) {
                    cw.j(MediationConstant.TAG, up.j(strV) + "复用池回溯成功...........回溯到了P层广告_当前P层广告缓存池数量：" + xtVar.ae().size() + ",slotId：" + cwVar2.qa() + ",广告类型：" + cwVar2.ff() + ",loadSort=" + cwVar2.wi() + ",showSort=" + cwVar2.d() + ",CPM=" + cwVar2.t());
                }
                return;
            }
            if (cwVar.qe()) {
                xtVar.j(arrayList);
                for (com.bytedance.msdk.xt.cw cwVar3 : arrayList) {
                    cw.j(MediationConstant.TAG, up.j(strV) + "复用池回溯成功...........回溯到了普通层广告_当前普通广告缓存池数量：" + xtVar.tl().size() + ",slotId：" + cwVar3.qa() + ",广告类型：" + cwVar3.ff() + ",loadSort=" + cwVar3.wi() + ",showSort=" + cwVar3.d() + ",CPM=" + cwVar3.t());
                }
            }
        }
    }

    private static void j(String str, com.bytedance.msdk.xt.cw cwVar, String str2) {
        oq oqVarUp = com.bytedance.msdk.core.up.j.j.j().up(str, str2);
        if (cwVar == null || oqVarUp == null) {
            return;
        }
        cwVar.i(oqVarUp.x());
        cwVar.av(oqVarUp.ch());
        cwVar.az(oqVarUp.ws());
        cwVar.az(oqVarUp.mi());
        cwVar.j(oqVarUp.v());
        cwVar.up(oqVarUp.m());
    }
}
