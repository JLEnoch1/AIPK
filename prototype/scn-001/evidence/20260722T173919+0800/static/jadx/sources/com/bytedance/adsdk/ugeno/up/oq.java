package com.bytedance.adsdk.ugeno.up;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class oq {
    private static Map<String, ae> j = new HashMap();

    public static void j(List<ae> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (ae aeVar : list) {
            if (aeVar != null) {
                j.put(aeVar.j(), aeVar);
            }
        }
    }

    public static ae j(String str) {
        return j.get(str);
    }
}
