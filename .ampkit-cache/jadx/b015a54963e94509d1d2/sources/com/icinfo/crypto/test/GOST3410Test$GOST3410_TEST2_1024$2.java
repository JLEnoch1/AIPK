package com.icinfo.crypto.test;

import defpackage.eu4;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
class GOST3410Test$GOST3410_TEST2_1024$2 extends SecureRandom {
    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        byte[] bArrA = eu4.a("90F3A564439242F5186EBB224C8E223811B7105C64E4F5390807E6362DF4C72A");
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
