package com.icinfo.bouncycastle.jcajce.provider.asymmetric.dstu;

import defpackage.ak5;
import defpackage.ax4;
import defpackage.h75;
import defpackage.io4;
import defpackage.it4;
import defpackage.lo4;
import defpackage.lp4;
import defpackage.mf5;
import defpackage.mq4;
import defpackage.nu4;
import defpackage.q25;
import defpackage.wt4;
import defpackage.xg5;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public class BCDSTU4145PrivateKey implements ECPrivateKey, com.icinfo.bouncycastle.jce.interfaces.ECPrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12904a = "DSTU4145";

    public BCDSTU4145PrivateKey() {
        lo4.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCDSTU4145PrivateKey)) {
            return false;
        }
        ((BCDSTU4145PrivateKey) obj).getClass();
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f12904a;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        io4 io4Var = new io4(mf5.f24219a);
        byte[] bArrA = wt4.a(getS());
        q25 q25Var = new q25();
        q25Var.c(new h75(1L));
        q25Var.c(new xg5(bArrA));
        q25Var.c(new ax4(true, 0, io4Var));
        ak5 ak5Var = new ak5(q25Var);
        try {
            return (this.f12904a.equals("DSTU4145") ? new nu4(new lp4(mq4.f24303a, io4Var.f22824a), ak5Var, null) : new nu4(new lp4(it4.e, io4Var.f22824a), ak5Var, null)).a("DER");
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
