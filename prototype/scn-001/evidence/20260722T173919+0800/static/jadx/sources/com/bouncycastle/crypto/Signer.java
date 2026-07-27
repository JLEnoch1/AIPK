package com.bouncycastle.crypto;

/* JADX INFO: loaded from: classes2.dex */
public interface Signer {
    byte[] generateSignature();

    void init(boolean z, CipherParameters cipherParameters);

    void reset();

    void update(byte b2);

    void update(byte[] bArr, int i, int i2);

    boolean verifySignature(byte[] bArr);
}
