package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes.dex */
public final class r1 implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f5274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f5275b = a();

    public r1(byte[] bArr) {
        this.f5274a = new i(bArr, 0);
    }

    public final r a() {
        try {
            return this.f5274a.a();
        } catch (IOException e) {
            throw new q("malformed DER construction: " + e, e);
        }
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        return this.f5275b != null;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        r rVar = this.f5275b;
        this.f5275b = a();
        return rVar;
    }
}
