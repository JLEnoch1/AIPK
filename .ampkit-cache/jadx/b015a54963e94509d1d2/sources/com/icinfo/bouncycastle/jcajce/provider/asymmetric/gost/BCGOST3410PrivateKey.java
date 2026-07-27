package com.icinfo.bouncycastle.jcajce.provider.asymmetric.gost;

import com.icinfo.bouncycastle.jce.interfaces.GOST3410PrivateKey;
import defpackage.lo4;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public class BCGOST3410PrivateKey implements GOST3410PrivateKey {
    public BCGOST3410PrivateKey() {
        lo4.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410PrivateKey)) {
            return false;
        }
        ((GOST3410PrivateKey) obj).getX();
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GOST3410";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // com.icinfo.bouncycastle.jce.interfaces.GOST3410PrivateKey
    public BigInteger getX() {
        return null;
    }

    public int hashCode() {
        throw null;
    }
}
