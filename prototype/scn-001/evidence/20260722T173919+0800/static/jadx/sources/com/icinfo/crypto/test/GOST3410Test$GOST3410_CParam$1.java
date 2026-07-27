package com.icinfo.crypto.test;

import defpackage.eu4;
import defpackage.go4;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
class GOST3410Test$GOST3410_CParam$1 extends SecureRandom {
    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        byte[] bArrA = eu4.a("7F575E8194BC5BDF");
        System.arraycopy(bArrA, 0, bArr, bArr.length - bArrA.length, bArrA.length);
    }

    @Override // java.util.Random
    public long nextLong() {
        return go4.b("0xB50A826D");
    }
}
