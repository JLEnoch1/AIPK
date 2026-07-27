package com.icinfo.bouncycastle.pqc.jcajce.provider.rainbow;

import defpackage.ex4;
import defpackage.fp4;
import defpackage.lp4;
import defpackage.mf5;
import defpackage.nu4;
import defpackage.yo4;
import java.io.IOException;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes4.dex */
public class BCRainbowPrivateKey implements PrivateKey {
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPrivateKey)) {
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
        try {
            try {
                return new nu4(new lp4(yo4.f28476a, mf5.f24219a), new ex4(null, null, null, null, null, null), null).e();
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
