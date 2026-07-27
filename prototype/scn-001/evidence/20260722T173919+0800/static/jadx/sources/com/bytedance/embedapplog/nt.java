package com.bytedance.embedapplog;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class nt {
    private static final y j = new y();
    private static final Map<String, String> xt = new ConcurrentHashMap();

    public static String j(String str) {
        Map<String, String> map = xt;
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        String strJ = j.j(str);
        if (strJ != null) {
            map.put(str, strJ);
        }
        return strJ;
    }
}
