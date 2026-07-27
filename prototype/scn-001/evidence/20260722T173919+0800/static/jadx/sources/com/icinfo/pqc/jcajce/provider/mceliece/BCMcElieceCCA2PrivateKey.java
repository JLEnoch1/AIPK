package com.icinfo.pqc.jcajce.provider.mceliece;

import java.io.IOException;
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
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            throw null;
        } catch (IOException unused) {
            return null;
        }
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
