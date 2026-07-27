package com.netease.nimlib.biz.e.m;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {3, 34}, b = {"109"})
public class f extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14721c;
    private long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14721c = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.d = fVar.h();
        return null;
    }

    public long b() {
        return this.d;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f14721c;
    }
}
