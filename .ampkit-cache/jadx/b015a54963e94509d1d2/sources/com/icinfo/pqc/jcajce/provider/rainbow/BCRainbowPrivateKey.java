package com.icinfo.pqc.jcajce.provider.rainbow;

import defpackage.bk5;
import defpackage.eo4;
import defpackage.k25;
import defpackage.lq4;
import defpackage.yx4;
import defpackage.zp4;
import java.io.IOException;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCRainbowPrivateKey implements PrivateKey {
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPrivateKey)) {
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
        try {
            try {
                return new k25(new zp4(lq4.f23990a, bk5.f2171a), new yx4(null, null, null, null, null, null), null).e();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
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
