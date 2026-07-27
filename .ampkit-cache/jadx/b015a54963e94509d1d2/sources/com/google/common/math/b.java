package com.google.common.math;

import defpackage.nz2;

/* JADX INFO: loaded from: classes2.dex */
final class b {
    static double a(double d) {
        nz2.d(!Double.isNaN(d));
        return Math.max(d, 0.0d);
    }

    static long b(double d) {
        nz2.e(c(d), "not a normal value");
        int exponent = Math.getExponent(d);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    static boolean c(double d) {
        return Math.getExponent(d) <= 1023;
    }
}
