package com.icinfo.jcajce;

import javax.crypto.interfaces.PBEKey;

/* JADX INFO: loaded from: classes4.dex */
public class PKCS12KeyWithParameters extends PKCS12Key implements PBEKey {
    @Override // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
        return 0;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
        return null;
    }
}
