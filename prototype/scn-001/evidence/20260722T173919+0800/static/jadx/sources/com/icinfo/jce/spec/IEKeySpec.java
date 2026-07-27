package com.icinfo.jce.spec;

import com.icinfo.jce.interfaces.IESKey;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class IEKeySpec implements KeySpec, IESKey {
    @Override // java.security.Key
    public String getAlgorithm() {
        return "IES";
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
