package com.icinfo.bouncycastle.jcajce.provider.symmetric.util;

import javax.crypto.interfaces.PBEKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCPBEKey implements PBEKey {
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
        return "RAW";
    }

    @Override // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
        throw null;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public char[] getPassword() {
        throw null;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
        throw null;
    }
}
