package com.icinfo.bouncycastle.jce.spec;

import com.icinfo.bouncycastle.jce.interfaces.MQVPrivateKey;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class MQVPrivateKeySpec implements KeySpec, MQVPrivateKey {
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
