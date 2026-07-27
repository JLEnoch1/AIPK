package com.icinfo.bouncycastle.jce.provider;

import defpackage.ak5;
import defpackage.ax4;
import defpackage.fq4;
import defpackage.h75;
import defpackage.io4;
import defpackage.it4;
import defpackage.lo4;
import defpackage.lp4;
import defpackage.mf5;
import defpackage.nu4;
import defpackage.q25;
import defpackage.wt4;
import defpackage.xg5;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public class JCEECPrivateKey implements ECPrivateKey, com.icinfo.bouncycastle.jce.interfaces.ECPrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12917a = "EC";

    public JCEECPrivateKey() {
        lo4.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JCEECPrivateKey)) {
            return false;
        }
        ((JCEECPrivateKey) obj).getClass();
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f12917a;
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
            return (this.f12917a.equals("ECGOST3410") ? new nu4(new lp4(fq4.f20887b, io4Var.f22824a), ak5Var, null) : new nu4(new lp4(it4.e, io4Var.f22824a), ak5Var, null)).a("DER");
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
