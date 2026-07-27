package com.bouncycastle.crypto.params;

import com.bouncycastle.crypto.DerivationParameters;

/* JADX INFO: loaded from: classes2.dex */
public class ISO18033KDFParameters implements DerivationParameters {
    public byte[] seed;

    public ISO18033KDFParameters(byte[] bArr) {
        this.seed = bArr;
    }

    public byte[] getSeed() {
        return this.seed;
    }
}
