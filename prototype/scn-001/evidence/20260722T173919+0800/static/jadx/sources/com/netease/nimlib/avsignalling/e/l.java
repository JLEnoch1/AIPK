package com.netease.nimlib.avsignalling.e;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14288c;

    public l(String str) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f14287b = cVar;
        this.f14288c = str;
        cVar.a(2, str);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14287b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.m;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.m;
    }
}
