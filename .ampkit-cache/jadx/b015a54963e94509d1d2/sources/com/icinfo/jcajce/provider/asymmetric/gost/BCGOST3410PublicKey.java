package com.icinfo.jcajce.provider.asymmetric.gost;

import com.icinfo.jce.interfaces.GOST3410PublicKey;
import com.icinfo.util.Strings;

/* JADX INFO: loaded from: classes4.dex */
public class BCGOST3410PublicKey implements GOST3410PublicKey {
    public boolean equals(Object obj) {
        if (!(obj instanceof BCGOST3410PublicKey)) {
            return false;
        }
        ((BCGOST3410PublicKey) obj).getClass();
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
        return "X.509";
    }

    public int hashCode() {
        throw null;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String str = Strings.f12990a;
        stringBuffer.append("GOST3410 Public Key");
        stringBuffer.append(str);
        stringBuffer.append("            y: ");
        throw null;
    }
}
