package com.icinfo.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.PrivateKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCMcElieceCCA2PrivateKey implements PrivateKey {
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCMcElieceCCA2PrivateKey)) {
            return false;
        }
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        throw new IllegalArgumentException("'identifier' cannot be null");
    }

    @Override // java.security.Key
    public String getFormat() {
        return null;
    }

    public int hashCode() {
        throw null;
    }

    public String toString() {
        return ((" extension degree of the field      : 0\n") + " dimension of the code              : 0\n") + " irreducible Goppa polynomial       : " + ((Object) null) + "\n";
    }
}
