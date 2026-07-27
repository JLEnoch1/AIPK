package com.icinfo.crypto.test;

import defpackage.eu4;
import defpackage.go4;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
class GOST3410Test$GOST3410_BExParam$1 extends SecureRandom {
    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        byte[] bArrA = eu4.a("7ec123d161477762838c2bea9dbdf33074af6d41d108a066a1e7a07ab3048de2");
        System.arraycopy(bArrA, 0, bArr, bArr.length - bArrA.length, bArrA.length);
    }

    @Override // java.util.Random
    public long nextLong() {
        return go4.b("0xD31A4FF7");
    }
}
