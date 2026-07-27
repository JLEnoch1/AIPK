package com.icinfo.pqc.jcajce.provider.mceliece;

import java.security.PublicKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCMcEliecePublicKey implements PublicKey {
    public boolean equals(Object obj) {
        if (!(obj instanceof BCMcEliecePublicKey)) {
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
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        throw null;
    }

    public String toString() {
        throw null;
    }
}
