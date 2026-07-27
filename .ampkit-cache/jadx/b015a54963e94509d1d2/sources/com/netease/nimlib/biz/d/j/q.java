package com.netease.nimlib.biz.d.j;

/* JADX INFO: loaded from: classes4.dex */
public class q extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14515c;
    private long d;

    public q(String str, String str2, long j) {
        this.f14514b = str;
        this.f14515c = str2;
        this.d = j;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14514b);
        cVar.a(11, this.f14515c);
        cVar.a(7, this.d);
        return new com.netease.nimlib.push.packet.c.b().a(cVar);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 11;
    }

    public String d() {
        return this.f14514b;
    }

    public long e() {
        return this.d;
    }
}
