package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f19463a = a(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f19464b = a(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f19465c = a(2, 0);
    static final int d = a(3, 2);

    static int a(int i) {
        return i & 7;
    }

    static int a(int i, int i2) {
        return (i << 3) | i2;
    }

    public static int b(int i) {
        return i >>> 3;
    }
}
