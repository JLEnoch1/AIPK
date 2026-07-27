package com.icinfo.bouncycastle.util.test;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public class FixedSecureRandom extends SecureRandom {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12925a;

    public final int a() {
        this.f12925a++;
        throw null;
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        System.arraycopy(null, this.f12925a, bArr, 0, bArr.length);
        this.f12925a += bArr.length;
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
