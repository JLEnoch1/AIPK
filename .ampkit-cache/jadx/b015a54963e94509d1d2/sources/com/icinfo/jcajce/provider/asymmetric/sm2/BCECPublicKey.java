package com.icinfo.jcajce.provider.asymmetric.sm2;

import com.icinfo.util.Strings;
import defpackage.zn4;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: classes4.dex */
public class BCECPublicKey implements ECPublicKey, com.icinfo.jce.interfaces.ECPublicKey {
    public boolean equals(Object obj) {
        if (!(obj instanceof BCECPublicKey)) {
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
        zn4.a(null, false);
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
