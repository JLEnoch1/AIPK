package com.netease.nimlib.biz.d.m;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14588c;

    public c(boolean z, String str) {
        this.f14587b = z;
        this.f14588c = str;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14588c);
        bVar.a(this.f14587b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.f(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 3;
    }

    public boolean d() {
        return this.f14587b;
    }

    public String e() {
        return this.f14588c;
    }
}
