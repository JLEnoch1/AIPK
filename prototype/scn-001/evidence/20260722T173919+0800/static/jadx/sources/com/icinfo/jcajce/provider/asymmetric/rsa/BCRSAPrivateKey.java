package com.icinfo.jcajce.provider.asymmetric.rsa;

import defpackage.bk5;
import defpackage.lo4;
import defpackage.o35;
import defpackage.ox4;
import defpackage.su4;
import defpackage.zp4;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCRSAPrivateKey implements RSAPrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static BigInteger f12969a = BigInteger.valueOf(0);

    public BCRSAPrivateKey() {
        lo4.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RSAPrivateKey)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) obj;
        return getModulus().equals(rSAPrivateKey.getModulus()) && getPrivateExponent().equals(rSAPrivateKey.getPrivateExponent());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "RSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        zp4 zp4Var = new zp4(ox4.f25074a, bk5.f2171a);
        BigInteger modulus = getModulus();
        BigInteger bigInteger = f12969a;
        BigInteger privateExponent = getPrivateExponent();
        BigInteger bigInteger2 = f12969a;
        return su4.a(zp4Var, new o35(modulus, bigInteger, privateExponent, bigInteger2, bigInteger2, bigInteger2, bigInteger2, bigInteger2));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.RSAKey
    public BigInteger getModulus() {
        return null;
    }

    @Override // java.security.interfaces.RSAPrivateKey
    public BigInteger getPrivateExponent() {
        return null;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPrivateExponent().hashCode();
    }
}
