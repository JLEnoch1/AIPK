package com.bouncycastle.util;

/* JADX INFO: loaded from: classes2.dex */
public final class Times {
    private static long NANOS_PER_MILLI = 1000000;

    public static long nanoTime() {
        return System.currentTimeMillis() * NANOS_PER_MILLI;
    }
}
