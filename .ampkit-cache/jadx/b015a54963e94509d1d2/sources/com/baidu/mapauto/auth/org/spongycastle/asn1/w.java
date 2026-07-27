package com.baidu.mapauto.auth.org.spongycastle.asn1;

/* JADX INFO: loaded from: classes.dex */
public abstract class w extends r implements p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f5292c;

    public w(boolean z, int i, d dVar) {
        this.f5292c = null;
        this.f5291b = z;
        this.f5290a = i;
        if (!z) {
            boolean z2 = dVar.c() instanceof u;
        }
        this.f5292c = dVar;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.p1
    public final r a() {
        return this;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof w)) {
            return false;
        }
        w wVar = (w) rVar;
        if (this.f5290a != wVar.f5290a || this.f5291b != wVar.f5291b) {
            return false;
        }
        d dVar = this.f5292c;
        return dVar == null ? wVar.f5292c == null : dVar.c().equals(wVar.f5292c.c());
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r g() {
        return new e1(this.f5291b, this.f5290a, this.f5292c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r h() {
        return new n1(this.f5291b, this.f5290a, this.f5292c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        int i = this.f5290a;
        d dVar = this.f5292c;
        return dVar != null ? i ^ dVar.hashCode() : i;
    }

    public final r i() {
        d dVar = this.f5292c;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    public final int j() {
        return this.f5290a;
    }

    public final String toString() {
        StringBuilder sbA = com.baidu.mapauto.auth.a.a("[");
        sbA.append(this.f5290a);
        sbA.append("]");
        sbA.append(this.f5292c);
        return sbA.toString();
    }
}
