package com.bytedance.adsdk.xt.xt.r;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public enum j implements up {
    TRUE,
    FALSE,
    NULL;

    private static final Map<String, j> r = new HashMap(128);

    static {
        for (j jVar : values()) {
            r.put(jVar.name().toLowerCase(), jVar);
        }
    }

    public static j j(String str) {
        return r.get(str.toLowerCase());
    }
}
