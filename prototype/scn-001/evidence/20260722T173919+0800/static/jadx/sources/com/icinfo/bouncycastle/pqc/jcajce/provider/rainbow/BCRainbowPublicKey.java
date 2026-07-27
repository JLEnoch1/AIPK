package com.icinfo.bouncycastle.pqc.jcajce.provider.rainbow;

import defpackage.fp4;
import defpackage.ip4;
import defpackage.y25;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCRainbowPublicKey implements PublicKey {
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPublicKey)) {
            return false;
        }
        fp4.a(null, null);
        throw null;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        new y25(0, null, null, null);
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        ip4.a(null);
        throw null;
    }
}
