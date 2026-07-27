package com.bytedance.sdk.component.panglearmor.xt;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private static up j;
    private boolean xt = false;
    private long cw = 180000;
    private long r = 43200000;
    private long up = 3;
    private long m = 30;
    private long ae = 15;

    private up() {
    }

    public static up j() {
        if (j == null) {
            synchronized (up.class) {
                if (j == null) {
                    j = new up();
                }
            }
        }
        return j;
    }

    public long ae() {
        return this.ae;
    }

    public long cw() {
        return this.r;
    }

    public long m() {
        return this.m;
    }

    public long r() {
        return this.cw;
    }

    public long up() {
        return this.up;
    }

    public boolean xt() {
        return this.xt;
    }

    public synchronized void j(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (!jSONObject.toString().isEmpty()) {
                this.xt = jSONObject.optBoolean("sensorenable", false);
                this.cw = jSONObject.optLong("interval", 180000L);
                this.r = jSONObject.optLong("expireduation", 43200000L);
                this.up = jSONObject.optLong("showinterval", 3L);
                this.m = jSONObject.optLong("azimuth_unit", 30L);
                this.ae = jSONObject.optLong("angle_unit", 15L);
            }
        }
    }
}
