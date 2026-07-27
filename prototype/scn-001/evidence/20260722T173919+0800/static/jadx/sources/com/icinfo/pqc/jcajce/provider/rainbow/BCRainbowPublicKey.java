package com.icinfo.pqc.jcajce.provider.rainbow;

import defpackage.eo4;
import defpackage.fo4;
import defpackage.s25;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCRainbowPublicKey implements PublicKey {
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPublicKey)) {
            return false;
        }
        eo4.a(null, null);
        throw null;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        new s25(0, null, null, null);
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        fo4.a(null);
        throw null;
    }
}
