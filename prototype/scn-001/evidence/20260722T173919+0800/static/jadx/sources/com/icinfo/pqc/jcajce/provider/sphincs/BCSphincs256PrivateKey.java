package com.icinfo.pqc.jcajce.provider.sphincs;

import com.icinfo.pqc.jcajce.interfaces.SPHINCSKey;
import defpackage.lq4;
import defpackage.me5;
import java.io.IOException;
import java.math.BigInteger;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCSphincs256PrivateKey implements PrivateKey, SPHINCSKey {
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCSphincs256PrivateKey)) {
            return false;
        }
        throw null;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            me5 me5Var = lq4.f23990a;
            BigInteger.valueOf(0L).toByteArray();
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
