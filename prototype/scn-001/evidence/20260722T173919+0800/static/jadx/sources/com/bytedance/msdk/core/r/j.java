package com.bytedance.msdk.core.r;

import android.text.TextUtils;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static Map<String, C0237j> j = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.bytedance.msdk.core.r.j$j, reason: collision with other inner class name */
    static class C0237j {
        double cw;
        String j;
        Map<String, String> r;
        String xt;

        public C0237j(String str, String str2, double d, Map<String, String> map) {
            this.j = str2;
            this.cw = d;
            this.r = map;
            this.xt = str;
        }
    }

    public static void j(com.bytedance.msdk.api.j.xt xtVar, oq oqVar, Map<String, Object> map) {
        C0237j c0237j;
        if (xtVar == null || oqVar == null || map == null || !oqVar.la() || !MediationConstant.ADN_BAIDU.equals(oqVar.az()) || (c0237j = j.get(xtVar.v())) == null) {
            return;
        }
        map.put(MediationConstant.BIDDING_WIN_ADN, c0237j.j);
        map.put(MediationConstant.BIDDING_WIN_PRICE, Double.valueOf(c0237j.cw));
        Boolean boolValueOf = Boolean.valueOf(com.bytedance.msdk.core.xt.xt().xq());
        map.put(MediationConstant.BIDDING_IS_OPEN_ECPM, boolValueOf);
        if (boolValueOf.booleanValue()) {
            map.put(MediationConstant.BIDDING_REQUEST_ID_MAP, c0237j.r);
            map.put(MediationConstant.BIDDING_WIN_ADN_ID, c0237j.xt);
        }
    }

    public static void j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.core.oq.xt xtVar2, List<com.bytedance.msdk.xt.cw> list, List<com.bytedance.msdk.xt.cw> list2) {
        HashMap map;
        com.bytedance.msdk.xt.cw next;
        if (xtVar == null || xtVar2 == null || list == null || list.size() == 0 || !xtVar.ed() || !j(xtVar2)) {
            return;
        }
        Iterator<com.bytedance.msdk.xt.cw> it = list.iterator();
        while (true) {
            map = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != null && MediationConstant.ADN_BAIDU.equals(next.ff())) {
                break;
            }
        }
        if (next == null) {
            next = list.get(0);
        }
        if (next != null) {
            if (com.bytedance.msdk.core.xt.xt().xq() && (list2 != null || list2.size() != 0)) {
                map = new HashMap();
                for (com.bytedance.msdk.xt.cw cwVar : list2) {
                    map.put(cwVar.qa(), cwVar.o());
                }
            }
            j.put(xtVar2.rn(), new C0237j(next.qa(), next.ff(), next.t(), map));
        }
    }

    private static boolean j(com.bytedance.msdk.core.oq.xt xtVar) {
        if (xtVar == null) {
            return false;
        }
        for (oq oqVar : xtVar.ol()) {
            if (TextUtils.equals(oqVar.az(), MediationConstant.ADN_BAIDU) && oqVar.la()) {
                return true;
            }
        }
        return false;
    }
}
