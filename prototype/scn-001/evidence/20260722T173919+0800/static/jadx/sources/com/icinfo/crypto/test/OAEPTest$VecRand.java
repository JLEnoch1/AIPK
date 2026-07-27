package com.icinfo.crypto.test;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
class OAEPTest$VecRand extends SecureRandom {
    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        System.arraycopy(null, 0, bArr, 0, bArr.length);
    }
}
