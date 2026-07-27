package com.netease.nimlib.biz.d.m;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.biz.e f14593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14594c;

    public f(com.netease.nimlib.biz.e eVar) {
        this.f14593b = eVar;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f14594c = cVar;
        cVar.a(1, eVar.f() ? 2 : 1);
        this.f14594c.a(2, eVar.isOpen() ? 1 : 2);
        this.f14594c.a(3, eVar.b());
        this.f14594c.a(4, eVar.c());
        this.f14594c.a(5, eVar.d());
        this.f14594c.a(6, eVar.e());
        com.netease.nimlib.log.b.J("************ UpdateDndConfigRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f14594c);
        com.netease.nimlib.log.b.J("************ UpdateDndConfigRequest end ****************");
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14594c);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.f(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.k;
    }

    public com.netease.nimlib.biz.e d() {
        return this.f14593b;
    }
}
