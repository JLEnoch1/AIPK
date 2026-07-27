package com.icinfo.util.encoders;

/* JADX INFO: loaded from: classes4.dex */
public class DecoderException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f12991a;

    public DecoderException(String str, Throwable th) {
        super(str);
        this.f12991a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f12991a;
    }
}
