package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f5222b = {-1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f5223c = {0};
    public static final c d = new c(false);
    public static final c e = new c(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5224a;

    @Deprecated
    public c(boolean z) {
        this.f5224a = z ? f5222b : f5223c;
    }

    public c(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("byte value should have 1 byte in it");
        }
        byte b2 = bArr[0];
        if (b2 == 0) {
            this.f5224a = f5223c;
        } else if ((b2 & 255) == 255) {
            this.f5224a = f5222b;
        } else {
            this.f5224a = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr);
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        pVar.a(this.f5224a, 1);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        return (rVar instanceof c) && this.f5224a[0] == ((c) rVar).f5224a[0];
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return 3;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return this.f5224a[0];
    }

    public final String toString() {
        return this.f5224a[0] != 0 ? "TRUE" : "FALSE";
    }
}
