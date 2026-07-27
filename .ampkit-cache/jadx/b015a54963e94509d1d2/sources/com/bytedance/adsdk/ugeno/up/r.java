package com.bytedance.adsdk.ugeno.up;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private static Map<String, xt> j = new HashMap();

    public static void j(List<xt> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (xt xtVar : list) {
            if (xtVar != null) {
                j.put(xtVar.j(), xtVar);
            }
        }
    }

    public static xt j(String str) {
        return j.get(str);
    }
}
