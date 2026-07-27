package com.bouncycastle.crypto.params;

import com.bouncycastle.crypto.CipherParameters;

/* JADX INFO: loaded from: classes2.dex */
public class AsymmetricKeyParameter implements CipherParameters {
    public boolean privateKey;

    public AsymmetricKeyParameter(boolean z) {
        this.privateKey = z;
    }

    public boolean isPrivate() {
        return this.privateKey;
    }
}
