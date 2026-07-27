package com.bytedance.sdk.component.qv.up;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j j;
    private static Map<String, Map<String, Object>> xt = new HashMap();

    private j() {
    }

    public static j j() {
        if (j != null) {
            return j;
        }
        synchronized (j.class) {
            if (j != null) {
                return j;
            }
            j jVar = new j();
            j = jVar;
            return jVar;
        }
    }

    public Map<String, Object> j(String str) {
        Map<String, Object> map = xt.get(str);
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        xt.put(str, map2);
        return map2;
    }
}
