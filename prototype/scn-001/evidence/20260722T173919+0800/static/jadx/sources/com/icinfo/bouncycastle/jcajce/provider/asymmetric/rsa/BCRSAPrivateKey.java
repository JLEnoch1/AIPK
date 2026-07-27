package com.icinfo.bouncycastle.jcajce.provider.asymmetric.rsa;

import defpackage.jq4;
import defpackage.lo4;
import defpackage.lp4;
import defpackage.mf5;
import defpackage.oo4;
import defpackage.xx4;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCRSAPrivateKey implements RSAPrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static BigInteger f12907a = BigInteger.valueOf(0);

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
        lp4 lp4Var = new lp4(jq4.f23147a, mf5.f24219a);
        BigInteger modulus = getModulus();
        BigInteger bigInteger = f12907a;
        BigInteger privateExponent = getPrivateExponent();
        BigInteger bigInteger2 = f12907a;
        return oo4.a(lp4Var, new xx4(modulus, bigInteger, privateExponent, bigInteger2, bigInteger2, bigInteger2, bigInteger2, bigInteger2));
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
