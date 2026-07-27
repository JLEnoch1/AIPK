package com.icinfo.crypto.test;

import defpackage.eu4;
import defpackage.go4;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
class GOST3410Test$GOST3410_CExParam$1 extends SecureRandom {
    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        byte[] bArrA = eu4.a("ca82cce78a738bc46f103d53b9bf809745ec845e4f6da462606c51f60ecf302e31204b81");
        System.arraycopy(bArrA, 0, bArr, bArr.length - bArrA.length, bArrA.length);
    }

    @Override // java.util.Random
    public long nextLong() {
        return go4.b("0x93F828D3");
    }
}
