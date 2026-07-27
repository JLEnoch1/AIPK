package com.icinfo.jcajce;

import defpackage.cu4;

/* JADX INFO: loaded from: classes4.dex */
public class PKCS12Key implements PBKDFKey {
    @Override // java.security.Key
    public String getAlgorithm() {
        return "PKCS12";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return cu4.a(null);
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS12";
    }

    public char[] getPassword() {
        return null;
    }
}
