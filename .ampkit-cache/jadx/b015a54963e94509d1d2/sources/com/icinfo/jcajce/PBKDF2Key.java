package com.icinfo.jcajce;

/* JADX INFO: loaded from: classes4.dex */
public class PBKDF2Key implements PBKDFKey {
    @Override // java.security.Key
    public String getAlgorithm() {
        return "PBKDF2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        throw null;
    }

    public char[] getPassword() {
        return null;
    }
}
