package com.icinfo.crypto.test;

import defpackage.eu4;
import defpackage.go4;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
class GOST3410Test$GOST3410_DParam$1 extends SecureRandom {
    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        byte[] bArrA = eu4.a("41ab97857f42614355d32db0b1069f109a4da283676c7c53a68185b4");
        System.arraycopy(bArrA, 0, bArr, bArr.length - bArrA.length, bArrA.length);
    }

    @Override // java.util.Random
    public long nextLong() {
        return go4.b("0xA0E9DE4B");
    }
}
