package com.icinfo.jcajce.provider.asymmetric.sm2;

import com.icinfo.util.Strings;
import defpackage.ao4;
import defpackage.bq4;
import defpackage.ju4;
import defpackage.k25;
import defpackage.lo4;
import defpackage.op4;
import defpackage.zn4;
import defpackage.zp4;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public class BCECPrivateKey implements ECPrivateKey, com.icinfo.jce.interfaces.ECPrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12970a = "EC";

    public BCECPrivateKey() {
        lo4.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECPrivateKey)) {
            return false;
        }
        ((BCECPrivateKey) obj).getClass();
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f12970a;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        bq4 bq4VarA = zn4.a(null, false);
        try {
            return new k25(new zp4(ju4.g, bq4VarA), new op4(ao4.a(null, null, getS()), getS(), null, bq4VarA), null).a("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return null;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        return null;
    }

    public int hashCode() {
        throw null;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String str = Strings.f12990a;
        stringBuffer.append("EC Private Key");
        stringBuffer.append(str);
        stringBuffer.append("             S: ");
        throw null;
    }
}
