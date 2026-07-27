package com.icinfo.crypto.test;

import defpackage.eu4;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
class GOST3410Test$GOST3410_TEST1_1024$3 extends SecureRandom {
    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        byte[] bArrA = eu4.a("3036314538303830343630454235324435324234314132373832433138443046");
        int length = 0;
        while (length < bArr.length - bArrA.length) {
            System.arraycopy(bArrA, 0, bArr, length, bArrA.length);
            length += bArrA.length;
        }
        if (length > bArr.length) {
            System.arraycopy(bArrA, 0, bArr, length - bArrA.length, bArr.length - (length - bArrA.length));
        } else {
            System.arraycopy(bArrA, 0, bArr, length, bArr.length - length);
        }
    }
}
