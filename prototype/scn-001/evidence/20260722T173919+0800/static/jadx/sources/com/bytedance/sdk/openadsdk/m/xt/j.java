package com.bytedance.sdk.openadsdk.m.xt;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private int xt = 0;
    public Map<Integer, Long> j = new ConcurrentHashMap();

    public void cw(int i) {
        if (j(i)) {
            return;
        }
        this.xt |= i;
        try {
            this.j.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
        } catch (Exception unused) {
        }
    }

    public void j() {
        this.xt = 0;
        try {
            this.j.clear();
        } catch (Exception unused) {
        }
    }

    public boolean r(int i) {
        return i == this.xt;
    }

    public Long xt(int i) {
        try {
            if (j(i)) {
                return this.j.get(Integer.valueOf(i));
            }
        } catch (Exception unused) {
        }
        return -1L;
    }

    public boolean j(int i) {
        return (this.xt & i) == i;
    }
}
