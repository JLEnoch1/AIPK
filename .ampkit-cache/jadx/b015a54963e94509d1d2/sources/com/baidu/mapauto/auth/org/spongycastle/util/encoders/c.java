package com.baidu.mapauto.auth.org.spongycastle.util.encoders;

/* JADX INFO: loaded from: classes.dex */
public final class c extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f5311a;

    public c(String str, Exception exc) {
        super(str);
        this.f5311a = exc;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f5311a;
    }
}
