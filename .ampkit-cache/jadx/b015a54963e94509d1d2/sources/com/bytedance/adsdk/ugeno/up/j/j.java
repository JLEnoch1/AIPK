package com.bytedance.adsdk.ugeno.up.j;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private volatile Map<String, cw> j = new HashMap();

    public cw j(String str) {
        if (this.j.containsKey(str) && this.j.get(str) != null) {
            return this.j.get(str);
        }
        xt xtVar = new xt();
        this.j.put(str, xtVar);
        return xtVar;
    }

    public void j(String str, cw cwVar) {
        if (!this.j.containsKey(str) || this.j.get(str) == null) {
            this.j.put(str, cwVar);
        }
    }
}
