package com.netease.nimlib.avsignalling.e;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class k extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14286c;

    public k(String str, boolean z, String str2) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f14285b = cVar;
        this.f14286c = str;
        cVar.a(3, str);
        this.f14285b.a(21, z ? 1 : 0);
        this.f14285b.a(20, str2);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14285b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.m;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 5;
    }

    public String d() {
        return this.f14286c;
    }
}
