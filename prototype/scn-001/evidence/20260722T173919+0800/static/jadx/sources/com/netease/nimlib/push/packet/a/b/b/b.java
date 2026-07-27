package com.netease.nimlib.push.packet.a.b.b;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final a f16127a = new c(BigInteger.valueOf(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final a f16128b = new c(BigInteger.valueOf(3));

    public static a a(BigInteger bigInteger) {
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || iBitLength < 2) {
            throw new IllegalArgumentException("'characteristic' must be >= 2");
        }
        if (iBitLength < 3) {
            int iIntValue = bigInteger.intValue();
            if (iIntValue == 2) {
                return f16127a;
            }
            if (iIntValue == 3) {
                return f16128b;
            }
        }
        return new c(bigInteger);
    }
}
