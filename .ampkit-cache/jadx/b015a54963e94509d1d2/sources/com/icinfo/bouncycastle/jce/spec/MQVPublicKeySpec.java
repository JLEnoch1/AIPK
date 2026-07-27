package com.icinfo.bouncycastle.jce.spec;

import com.icinfo.bouncycastle.jce.interfaces.MQVPublicKey;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class MQVPublicKeySpec implements KeySpec, MQVPublicKey {
    @Override // java.security.Key
    public String getAlgorithm() {
        return "ECMQV";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return null;
    }
}
