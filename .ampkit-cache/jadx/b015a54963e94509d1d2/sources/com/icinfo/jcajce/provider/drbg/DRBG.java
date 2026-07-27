package com.icinfo.jcajce.provider.drbg;

import com.icinfo.crypto.prng.SP800SecureRandom;
import com.icinfo.util.Strings;
import defpackage.bo4;
import defpackage.e55;
import defpackage.fo4;
import defpackage.n25;
import defpackage.on4;
import defpackage.xp4;
import defpackage.zw4;
import java.security.AccessController;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;

/* JADX INFO: loaded from: classes4.dex */
public class DRBG {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[][] f12976a = {new String[]{"sun.security.provider.Sun", "sun.security.provider.SecureRandom"}, new String[]{"org.apache.harmony.security.provider.crypto.CryptoProvider", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl"}, new String[]{"com.android.org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLRandom"}, new String[]{"org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLRandom"}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object[] f12977b;

    public static class CoreSecureRandom extends SecureRandom {
        public CoreSecureRandom() {
            super((SecureRandomSpi) DRBG.f12977b[1], (Provider) DRBG.f12977b[0]);
        }
    }

    public static class Default extends SecureRandomSpi {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SecureRandom f12978a = DRBG.a(true);

        @Override // java.security.SecureRandomSpi
        public byte[] engineGenerateSeed(int i) {
            return f12978a.generateSeed(i);
        }

        @Override // java.security.SecureRandomSpi
        public void engineNextBytes(byte[] bArr) {
            f12978a.nextBytes(bArr);
        }

        @Override // java.security.SecureRandomSpi
        public void engineSetSeed(byte[] bArr) {
            f12978a.setSeed(bArr);
        }
    }

    public static class NonceAndIV extends SecureRandomSpi {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SecureRandom f12979a = DRBG.a(false);

        @Override // java.security.SecureRandomSpi
        public byte[] engineGenerateSeed(int i) {
            return f12979a.generateSeed(i);
        }

        @Override // java.security.SecureRandomSpi
        public void engineNextBytes(byte[] bArr) {
            f12979a.nextBytes(bArr);
        }

        @Override // java.security.SecureRandomSpi
        public void engineSetSeed(byte[] bArr) {
            f12979a.setSeed(bArr);
        }
    }

    static {
        Object[] objArr;
        int i = 0;
        while (true) {
            String[][] strArr = f12976a;
            if (i >= strArr.length) {
                objArr = null;
                break;
            }
            String[] strArr2 = strArr[i];
            try {
                objArr = new Object[]{Class.forName(strArr2[0]).newInstance(), Class.forName(strArr2[1]).newInstance()};
                break;
            } catch (Throwable unused) {
                i++;
            }
        }
        f12977b = objArr;
    }

    public static SecureRandom a(boolean z) {
        if (System.getProperty("com.icinfo.drbg.entropysource") != null) {
            n25 n25Var = (n25) AccessController.doPrivileged(new bo4(System.getProperty("com.icinfo.drbg.entropysource")));
            on4.a aVar = (on4.a) n25Var.get(128);
            return new SP800SecureRandom(null, n25Var.get(256), new e55(new xp4(), fo4.g(aVar.b(), aVar.b()), b(aVar.b()), 256), z);
        }
        SecureRandom coreSecureRandom = f12977b != null ? new CoreSecureRandom() : new SecureRandom();
        return new SP800SecureRandom(coreSecureRandom, new on4(coreSecureRandom, true).get(256), new e55(new xp4(), coreSecureRandom.generateSeed(32), b(coreSecureRandom.generateSeed(16)), 256), z);
    }

    public static byte[] b(byte[] bArr) {
        byte[] bArrC = Strings.c("Default");
        byte[] bArr2 = new byte[8];
        zw4.c(Thread.currentThread().getId(), bArr2, 0);
        byte[] bArr3 = new byte[8];
        zw4.c(System.currentTimeMillis(), bArr3, 0);
        return fo4.e(bArrC, bArr, bArr2, bArr3);
    }
}
