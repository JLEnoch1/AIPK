package com.icinfo.jcajce.provider.util;

import javax.crypto.BadPaddingException;

/* JADX INFO: loaded from: classes4.dex */
public class BadBlockException extends BadPaddingException {
    @Override // java.lang.Throwable
    public Throwable getCause() {
        return null;
    }
}
