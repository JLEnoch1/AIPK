package com.icinfo.bouncycastle.pqc.jcajce.provider.mceliece;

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
        StringBuilder sb = new StringBuilder();
        sb.append("McEliecePublicKey:\n length of the code         : 0\n");
        sb.append(" error correction capability: ");
        sb.append(0);
        sb.append("\n");
        throw null;
    }
}
