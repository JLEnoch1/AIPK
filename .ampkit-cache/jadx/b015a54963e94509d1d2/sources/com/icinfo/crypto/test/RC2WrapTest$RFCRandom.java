package com.icinfo.crypto.test;

import defpackage.eu4;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
class RC2WrapTest$RFCRandom extends SecureRandom {
    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        System.arraycopy(eu4.a("4845cce7fd1250"), 0, bArr, 0, bArr.length);
    }
}
