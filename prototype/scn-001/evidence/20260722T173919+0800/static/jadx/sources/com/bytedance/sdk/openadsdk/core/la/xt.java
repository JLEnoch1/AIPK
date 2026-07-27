package com.bytedance.sdk.openadsdk.core.la;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private ConcurrentHashMap<String, Object> j = new ConcurrentHashMap<>();

    private String xt(String str, String str2) {
        return (str == null || !this.j.containsKey(str)) ? str2 : (String) this.j.get(str);
    }

    public void j(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.j.put(str, str2);
    }

    public String j(String str) {
        return xt(str, "");
    }

    public void j(String str, int i) {
        if (str != null) {
            this.j.put(str, Integer.valueOf(i));
        }
    }

    public int xt(String str) {
        return xt(str, 0);
    }

    private int xt(String str, int i) {
        return (str == null || !this.j.containsKey(str)) ? i : ((Integer) this.j.get(str)).intValue();
    }
}
