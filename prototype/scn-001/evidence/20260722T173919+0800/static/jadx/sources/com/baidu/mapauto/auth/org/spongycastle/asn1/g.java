package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f5233a;

    public g(String str) {
        super(str);
    }

    public g(String str, IllegalArgumentException illegalArgumentException) {
        super(str);
        this.f5233a = illegalArgumentException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f5233a;
    }
}
