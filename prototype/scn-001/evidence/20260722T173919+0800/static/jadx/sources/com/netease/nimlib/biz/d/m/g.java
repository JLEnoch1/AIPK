package com.netease.nimlib.biz.d.m;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.netease.nimlib.push.packet.b.c f14595b;

    public g(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14595b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14595b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.f(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.m;
    }

    public com.netease.nimlib.push.packet.b.c d() {
        return this.f14595b;
    }
}
