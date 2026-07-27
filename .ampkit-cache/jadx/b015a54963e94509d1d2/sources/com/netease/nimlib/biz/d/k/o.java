package com.netease.nimlib.biz.d.k;

/* JADX INFO: loaded from: classes4.dex */
public class o extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f14541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14542c;
    private String d;

    public o(long j, long j2, String str) {
        this.f14541b = j;
        this.f14542c = j2;
        this.d = str;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14541b);
        cVar.a(6, this.f14542c);
        cVar.a(4, this.d);
        bVar.a(cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.d(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 10;
    }
}
