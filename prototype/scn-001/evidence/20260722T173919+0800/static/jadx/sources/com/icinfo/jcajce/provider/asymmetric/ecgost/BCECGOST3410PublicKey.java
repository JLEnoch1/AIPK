package com.icinfo.jcajce.provider.asymmetric.ecgost;

import com.icinfo.util.Strings;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: classes4.dex */
public class BCECGOST3410PublicKey implements ECPublicKey, com.icinfo.jce.interfaces.ECPublicKey {
    public boolean equals(Object obj) {
        if (!(obj instanceof BCECGOST3410PublicKey)) {
            return false;
        }
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return null;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return null;
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        throw null;
    }

    public int hashCode() {
        throw null;
    }

    public String toString() {
        String str = Strings.f12990a;
        throw null;
    }
}
