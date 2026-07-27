package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
public enum hl {
    MISC_CONFIG(1),
    PLUGIN_CONFIG(2);


    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f638a;

    hl(int i) {
        this.f638a = i;
    }

    public static hl a(int i) {
        if (i == 1) {
            return MISC_CONFIG;
        }
        if (i != 2) {
            return null;
        }
        return PLUGIN_CONFIG;
    }

    public int a() {
        return this.f638a;
    }
}
