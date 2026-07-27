package com.icinfo.pqc.jcajce.provider.mceliece;

import java.security.PrivateKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCMcEliecePrivateKey implements PrivateKey {
    public boolean equals(Object obj) {
        if (!(obj instanceof BCMcEliecePrivateKey)) {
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
        return "PKCS#8";
    }

    public int hashCode() {
        throw null;
    }

    public String toString() {
        throw null;
    }
}
