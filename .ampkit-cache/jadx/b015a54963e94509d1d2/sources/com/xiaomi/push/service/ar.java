package com.xiaomi.push.service;

import android.util.Pair;
import com.xiaomi.push.hl;
import com.xiaomi.push.hm;
import com.xiaomi.push.ho;
import com.xiaomi.push.hq;
import com.xiaomi.push.ic;
import com.xiaomi.push.id;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ar {
    public static int a(aq aqVar, hl hlVar) {
        return aqVar.f1041a.getInt(a(hlVar), as.f19751a[hlVar.ordinal()] != 1 ? 0 : 1);
    }

    private static String a(hl hlVar) {
        return "oc_version_" + hlVar.a();
    }

    private static List<Pair<Integer, Object>> a(List<hq> list, boolean z) {
        if (com.xiaomi.push.ad.a(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (hq hqVar : list) {
            int iA = hqVar.a();
            hm hmVarA = hm.a(hqVar.b());
            if (hmVarA != null) {
                if (z && hqVar.f658a) {
                    arrayList.add(new Pair(Integer.valueOf(iA), null));
                } else {
                    int i = as.f19752b[hmVarA.ordinal()];
                    arrayList.add(i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : new Pair(Integer.valueOf(iA), Boolean.valueOf(hqVar.g())) : new Pair(Integer.valueOf(iA), hqVar.m531a()) : new Pair(Integer.valueOf(iA), Long.valueOf(hqVar.m530a())) : new Pair(Integer.valueOf(iA), Integer.valueOf(hqVar.c())));
                }
            }
        }
        return arrayList;
    }

    public static void a(aq aqVar, hl hlVar, int i) {
        aqVar.f1041a.edit().putInt(a(hlVar), i).commit();
    }

    public static void a(aq aqVar, ic icVar) {
        aqVar.b(a(icVar.a(), true));
        aqVar.b();
    }

    public static void a(aq aqVar, id idVar) {
        for (ho hoVar : idVar.a()) {
            if (hoVar.a() > a(aqVar, hoVar.m526a())) {
                a(aqVar, hoVar.m526a(), hoVar.a());
                aqVar.a(a(hoVar.f650a, false));
            }
        }
        aqVar.b();
    }
}
