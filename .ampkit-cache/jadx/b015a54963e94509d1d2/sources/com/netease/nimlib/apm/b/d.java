package com.netease.nimlib.apm.b;

/* JADX INFO: loaded from: classes4.dex */
public enum d {
    STAT_NET_TYPE_UNKNOWN(0),
    STAT_NET_TYPE_ETHERNET(1),
    STAT_NET_TYPE_WIFI(2),
    STAT_NET_TYPE_2_G(3),
    STAT_NET_TYPE_3_G(4),
    STAT_NET_TYPE_4_G(5),
    STAT_NET_TYPE_5_G(6);

    final int h;

    d(int i2) {
        this.h = i2;
    }

    public static d a(int i2) {
        for (d dVar : values()) {
            if (dVar.a() == i2) {
                return dVar;
            }
        }
        return STAT_NET_TYPE_UNKNOWN;
    }

    public static d b(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 10 ? STAT_NET_TYPE_UNKNOWN : STAT_NET_TYPE_WIFI : STAT_NET_TYPE_5_G : STAT_NET_TYPE_4_G : STAT_NET_TYPE_3_G : STAT_NET_TYPE_2_G;
    }

    public int a() {
        return this.h;
    }
}
