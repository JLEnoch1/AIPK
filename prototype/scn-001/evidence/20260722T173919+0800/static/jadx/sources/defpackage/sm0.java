package defpackage;

import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes5.dex */
public final class sm0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f26263a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<DecimalFormat>[] f26264b;

    static {
        ThreadLocal<DecimalFormat>[] threadLocalArr = new ThreadLocal[4];
        for (int i = 0; i < 4; i++) {
            threadLocalArr[i] = new ThreadLocal<>();
        }
        f26264b = threadLocalArr;
    }

    public static final boolean a() {
        return f26263a;
    }
}
