package com.bouncycastle.crypto.params;

import com.bouncycastle.crypto.KeyGenerationParameters;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public class DSAKeyGenerationParameters extends KeyGenerationParameters {
    private DSAParameters params;

    public DSAKeyGenerationParameters(SecureRandom secureRandom, DSAParameters dSAParameters) {
        super(secureRandom, dSAParameters.getP().bitLength() - 1);
        this.params = dSAParameters;
    }

    public DSAParameters getParameters() {
        return this.params;
    }
}
