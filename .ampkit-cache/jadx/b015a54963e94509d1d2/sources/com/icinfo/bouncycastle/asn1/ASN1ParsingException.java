package com.icinfo.bouncycastle.asn1;

/* JADX INFO: loaded from: classes4.dex */
public class ASN1ParsingException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f12901a;

    public ASN1ParsingException(String str) {
        super(str);
    }

    public ASN1ParsingException(String str, Throwable th) {
        super(str);
        this.f12901a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f12901a;
    }
}
