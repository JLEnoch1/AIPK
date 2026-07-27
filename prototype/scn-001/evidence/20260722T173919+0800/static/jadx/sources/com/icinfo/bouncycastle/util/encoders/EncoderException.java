package com.icinfo.bouncycastle.util.encoders;

/* JADX INFO: loaded from: classes4.dex */
public class EncoderException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f12924a;

    public EncoderException(String str, Throwable th) {
        super(str);
        this.f12924a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f12924a;
    }
}
