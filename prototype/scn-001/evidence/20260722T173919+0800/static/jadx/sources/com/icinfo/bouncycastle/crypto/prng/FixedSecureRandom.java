package com.icinfo.bouncycastle.crypto.prng;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public class FixedSecureRandom extends SecureRandom {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12903a;

    public final int a() {
        this.f12903a++;
        throw null;
    }

    @Override // java.security.SecureRandom
    public byte[] generateSeed(int i) {
        byte[] bArr = new byte[i];
        nextBytes(bArr);
        return bArr;
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        System.arraycopy(null, this.f12903a, bArr, 0, bArr.length);
        this.f12903a += bArr.length;
    }

    @Override // java.util.Random
    public int nextInt() {
        a();
        throw null;
    }

    @Override // java.util.Random
    public long nextLong() {
        a();
        throw null;
    }
}
