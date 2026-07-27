package com.icinfo.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.PrivateKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCMcEliecePrivateKey implements PrivateKey {
    public boolean equals(Object obj) {
        if (!(obj instanceof BCMcEliecePrivateKey)) {
            return false;
        }
        ((BCMcEliecePrivateKey) obj).getClass();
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
        return (((((" length of the code          : 0\n") + " dimension of the code       : 0\n") + " irreducible Goppa polynomial: " + ((Object) null) + "\n") + " (k x k)-matrix S^-1         : " + ((Object) null) + "\n") + " permutation P1              : " + ((Object) null) + "\n") + " permutation P2              : " + ((Object) null);
    }
}
