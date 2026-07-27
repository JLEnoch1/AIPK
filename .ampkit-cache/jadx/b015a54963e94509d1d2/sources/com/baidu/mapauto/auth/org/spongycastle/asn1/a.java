package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f5212c;

    public a(boolean z, int i, byte[] bArr) {
        this.f5210a = z;
        this.f5211b = i;
        this.f5212c = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public void a(p pVar) throws IOException {
        int i = this.f5210a ? 96 : 64;
        int i2 = this.f5211b;
        byte[] bArr = this.f5212c;
        pVar.a(i, i2);
        pVar.b(bArr.length);
        pVar.f5264a.write(bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof a)) {
            return false;
        }
        a aVar = (a) rVar;
        return this.f5210a == aVar.f5210a && this.f5211b == aVar.f5211b && com.baidu.mapauto.auth.org.spongycastle.util.a.a(this.f5212c, aVar.f5212c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() throws IOException {
        return u1.a(this.f5212c.length) + u1.b(this.f5211b) + this.f5212c.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return this.f5210a;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        boolean z = this.f5210a;
        return ((z ? 1 : 0) ^ this.f5211b) ^ com.baidu.mapauto.auth.org.spongycastle.util.a.b(this.f5212c);
    }
}
