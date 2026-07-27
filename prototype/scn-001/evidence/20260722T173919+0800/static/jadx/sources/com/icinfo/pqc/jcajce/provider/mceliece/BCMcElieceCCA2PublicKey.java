package com.icinfo.pqc.jcajce.provider.mceliece;

import java.security.PublicKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCMcElieceCCA2PublicKey implements PublicKey {
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCMcElieceCCA2PublicKey)) {
            return false;
        }
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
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
