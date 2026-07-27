package com.icinfo.util.encoders;

/* JADX INFO: loaded from: classes4.dex */
public class EncoderException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f12992a;

    public EncoderException(String str, Throwable th) {
        super(str);
        this.f12992a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f12992a;
    }
}
