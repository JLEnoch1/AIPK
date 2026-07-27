package com.icinfo.asn1;

/* JADX INFO: loaded from: classes4.dex */
public class ASN1ParsingException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f12898a;

    public ASN1ParsingException(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f12898a;
    }

    public ASN1ParsingException(String str, Throwable th) {
        super(str);
        this.f12898a = th;
    }
}
