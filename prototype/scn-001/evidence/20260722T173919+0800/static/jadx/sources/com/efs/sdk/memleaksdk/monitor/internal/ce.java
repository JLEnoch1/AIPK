package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public final class ce {
    public static final short a(byte[] bArr, int i) {
        pn1.f(bArr, "$this$readShort");
        int i2 = i + 1;
        return (short) ((bArr[i2] & 255) | ((bArr[i] & 255) << 8));
    }

    public static final int b(byte[] bArr, int i) {
        pn1.f(bArr, "$this$readInt");
        int i2 = i + 1;
        int i3 = i2 + 1;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i5 = i3 + 1;
        return (bArr[i5] & 255) | i4 | ((bArr[i3] & 255) << 8);
    }

    public static final long c(byte[] bArr, int i) {
        pn1.f(bArr, "$this$readLong");
        int i2 = i + 1;
        long j = (((long) bArr[i]) & 255) << 56;
        int i3 = i2 + 1;
        int i4 = i3 + 1;
        long j2 = j | ((((long) bArr[i2]) & 255) << 48) | ((((long) bArr[i3]) & 255) << 40);
        int i5 = i4 + 1;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 32);
        int i6 = i5 + 1;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 16);
        int i8 = i7 + 1;
        return (((long) bArr[i8]) & 255) | j5 | ((((long) bArr[i7]) & 255) << 8);
    }
}
