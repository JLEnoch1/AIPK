package com.netease.nimlib.biz.d.j;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14490c;

    public d(int i) {
        this.f14489b = i;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        return new com.netease.nimlib.push.packet.c.b().a(this.f14490c);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return this.f14489b == 103 ? m() ? (byte) 32 : (byte) 21 : m() ? (byte) 30 : (byte) 7;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return this.f14489b == 103 ? (byte) 16 : (byte) 7;
    }

    public void a(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14490c = cVar;
    }
}
