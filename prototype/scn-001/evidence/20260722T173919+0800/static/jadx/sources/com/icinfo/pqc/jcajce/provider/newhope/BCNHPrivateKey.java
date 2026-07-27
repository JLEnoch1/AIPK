package com.icinfo.pqc.jcajce.provider.newhope;

import com.icinfo.pqc.jcajce.interfaces.NHPrivateKey;
import defpackage.lq4;
import defpackage.me5;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class BCNHPrivateKey implements NHPrivateKey {
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCNHPrivateKey)) {
            return false;
        }
        throw null;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            me5 me5Var = lq4.f23990a;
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
}
