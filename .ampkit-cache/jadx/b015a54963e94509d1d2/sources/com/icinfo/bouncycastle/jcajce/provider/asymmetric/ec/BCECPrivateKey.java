package com.icinfo.bouncycastle.jcajce.provider.asymmetric.ec;

import defpackage.io4;
import defpackage.it4;
import defpackage.kq4;
import defpackage.lo4;
import defpackage.lp4;
import defpackage.mf5;
import defpackage.nu4;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public class BCECPrivateKey implements ECPrivateKey, com.icinfo.bouncycastle.jce.interfaces.ECPrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12905a = "EC";

    public BCECPrivateKey() {
        lo4.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECPrivateKey)) {
            return false;
        }
        ((BCECPrivateKey) obj).getClass();
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f12905a;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        io4 io4Var = new io4(mf5.f24219a);
        try {
            return new nu4(new lp4(it4.e, io4Var), new kq4(getS(), null, io4Var), null).a("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return null;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        return null;
    }

    public int hashCode() {
        throw null;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String property = System.getProperty("line.separator");
        stringBuffer.append("EC Private Key");
        stringBuffer.append(property);
        stringBuffer.append("             S: ");
        throw null;
    }
}
