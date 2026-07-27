package com.icinfo.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ASN1Exception extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f12900a;

    public ASN1Exception(String str) {
        super(str);
    }

    public ASN1Exception(String str, Throwable th) {
        super(str);
        this.f12900a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f12900a;
    }
}
