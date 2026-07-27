package com.icinfo.jcajce.provider.asymmetric.dstu;

import com.icinfo.jce.provider.BouncyCastleProvider;
import com.icinfo.util.Strings;
import defpackage.am5;
import defpackage.ao4;
import defpackage.bk5;
import defpackage.bq4;
import defpackage.h25;
import defpackage.i75;
import defpackage.ju4;
import defpackage.k25;
import defpackage.lo4;
import defpackage.t75;
import defpackage.tp4;
import defpackage.tu4;
import defpackage.yc5;
import defpackage.zp4;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public class BCDSTU4145PrivateKey implements ECPrivateKey, com.icinfo.jce.interfaces.ECPrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12966a = "DSTU4145";

    public BCDSTU4145PrivateKey() {
        lo4.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCDSTU4145PrivateKey)) {
            return false;
        }
        ((BCDSTU4145PrivateKey) obj).getClass();
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f12966a;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        bq4 bq4Var = new bq4(bk5.f2171a);
        byte[] bArrA = tu4.a((ao4.a(BouncyCastleProvider.f12980a, null, getS()) + 7) / 8, getS());
        i75 i75Var = new i75();
        i75Var.c(new yc5(1L));
        i75Var.c(new am5(bArrA));
        i75Var.c(new t75(true, 0, bq4Var));
        h25 h25Var = new h25(i75Var);
        try {
            return (this.f12966a.equals("DSTU4145") ? new k25(new zp4(tp4.f26553a, bq4Var.f2214a), h25Var, null) : new k25(new zp4(ju4.g, bq4Var.f2214a), h25Var, null)).a("DER");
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
