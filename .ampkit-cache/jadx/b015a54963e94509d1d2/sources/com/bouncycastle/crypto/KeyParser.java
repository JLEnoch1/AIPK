package com.bouncycastle.crypto;

import com.bouncycastle.crypto.params.AsymmetricKeyParameter;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public interface KeyParser {
    AsymmetricKeyParameter readKey(InputStream inputStream);
}
