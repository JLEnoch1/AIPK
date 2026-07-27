package com.netease.nimlib.biz.d.m;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14590c;

    public d(boolean z, String str) {
        this.f14589b = z;
        this.f14590c = str;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14590c);
        bVar.a(this.f14589b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.f(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 5;
    }

    public boolean d() {
        return this.f14589b;
    }

    public String e() {
        return this.f14590c;
    }
}
