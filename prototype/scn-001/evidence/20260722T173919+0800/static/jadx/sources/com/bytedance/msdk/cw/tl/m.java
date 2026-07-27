package com.bytedance.msdk.cw.tl;

import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.tl.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    public static List<oq> cw(List<oq> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (oq oqVar : list) {
            if (oqVar != null && (oqVar.mi() == 1 || oqVar.mi() == 3)) {
                arrayList.add(oqVar);
            }
        }
        return arrayList;
    }

    public static boolean cw(int i) {
        return i == -100;
    }

    public static boolean j(int i) {
        return i >= -299 && i < -100;
    }

    public static boolean j(int i, List<Integer> list) {
        if (p.j(list) || i >= list.size() || list.get(i).intValue() <= 0) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2).intValue() > 0) {
                return false;
            }
        }
        return true;
    }

    public static List<oq> xt(List<oq> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (oq oqVar : list) {
            if (oqVar != null && oqVar.mi() == 0) {
                arrayList.add(oqVar);
            }
        }
        return arrayList;
    }

    public static boolean xt(int i) {
        return i == 0;
    }

    public static int j(com.bytedance.msdk.core.oq.xt xtVar, oq oqVar) {
        if (xtVar == null || oqVar == null) {
            return -999;
        }
        if (xtVar.qv() && oqVar.uf()) {
            return oqVar.ch();
        }
        return oqVar.x();
    }

    public static int j(com.bytedance.msdk.core.oq.xt xtVar, com.bytedance.msdk.xt.cw cwVar) {
        if (xtVar == null || cwVar == null) {
            return -999;
        }
        if (xtVar.qv() && cwVar.qe()) {
            return cwVar.d();
        }
        return cwVar.wi();
    }

    public static Map<Integer, List<oq>> j(List<oq> list, boolean z) {
        int iX;
        HashMap map = new HashMap();
        if (p.j(list)) {
            return map;
        }
        for (int i = 0; i < list.size(); i++) {
            oq oqVar = list.get(i);
            if (oqVar != null) {
                if (z && oqVar.uf()) {
                    iX = oqVar.ch();
                } else {
                    iX = oqVar.x();
                }
                List arrayList = (List) map.get(Integer.valueOf(iX));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(oqVar);
                map.put(Integer.valueOf(iX), arrayList);
            }
        }
        return map;
    }

    public static List<oq> j(List<oq> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (oq oqVar : list) {
            if (oqVar != null && oqVar.mi() == 100) {
                arrayList.add(oqVar);
            }
        }
        return arrayList;
    }
}
