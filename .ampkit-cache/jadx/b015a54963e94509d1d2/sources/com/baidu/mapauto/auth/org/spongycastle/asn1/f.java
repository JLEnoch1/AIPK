package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static f[] f5230b = new f[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5231a;

    public f(byte[] bArr) {
        if (!com.baidu.mapauto.auth.org.spongycastle.util.c.a() && j.b(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        this.f5231a = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        pVar.a(this.f5231a, 10);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (rVar instanceof f) {
            return com.baidu.mapauto.auth.org.spongycastle.util.a.a(this.f5231a, ((f) rVar).f5231a);
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return u1.a(this.f5231a.length) + 1 + this.f5231a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return com.baidu.mapauto.auth.org.spongycastle.util.a.b(this.f5231a);
    }
}
