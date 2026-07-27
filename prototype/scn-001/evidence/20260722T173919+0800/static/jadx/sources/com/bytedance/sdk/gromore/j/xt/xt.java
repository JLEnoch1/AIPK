package com.bytedance.sdk.gromore.j.xt;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static Map<String, Object> j(Map<String, Object> map, Map<String, Object> map2) {
        if (map == null) {
            return map2;
        }
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }
}
