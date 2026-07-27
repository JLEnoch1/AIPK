package com.icinfo.bouncycastle.jce.provider;

import com.icinfo.bouncycastle.jce.interfaces.ElGamalPublicKey;
import defpackage.hq4;
import defpackage.lb5;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public class JCEElGamalPublicKey implements ElGamalPublicKey, DHPublicKey {
    @Override // java.security.Key
    public String getAlgorithm() {
        return "ElGamal";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        lb5 lb5Var = hq4.f21974a;
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        throw null;
    }

    @Override // javax.crypto.interfaces.DHPublicKey
    public BigInteger getY() {
        return null;
    }
}
