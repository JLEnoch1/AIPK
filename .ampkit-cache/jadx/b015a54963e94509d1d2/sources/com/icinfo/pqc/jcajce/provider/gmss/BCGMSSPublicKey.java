package com.icinfo.pqc.jcajce.provider.gmss;

import defpackage.eu4;
import defpackage.lq4;
import defpackage.me5;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCGMSSPublicKey implements PublicKey {
    @Override // java.security.Key
    public String getAlgorithm() {
        return "GMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        me5 me5Var = lq4.f23990a;
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public String toString() {
        eu4.b(null);
        throw null;
    }
}
