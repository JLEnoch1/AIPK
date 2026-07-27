package com.baidu.b.c.c;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte[] f3740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static byte[] f3741b;

    public static byte[] a() {
        byte[] bArr = f3740a;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(a.f3737a).modPow(new BigInteger(a.f3738b), new BigInteger(a.e)).toByteArray();
        f3740a = byteArray;
        return byteArray;
    }

    public static byte[] b() {
        byte[] bArr = f3741b;
        if (bArr != null) {
            return bArr;
        }
        byte[] byteArray = new BigInteger(a.f3739c).modPow(new BigInteger(a.d), new BigInteger(a.e)).toByteArray();
        f3741b = byteArray;
        return byteArray;
    }
}
