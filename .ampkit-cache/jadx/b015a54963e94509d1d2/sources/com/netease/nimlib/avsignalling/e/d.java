package com.netease.nimlib.avsignalling.e;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14278c;

    public d(String str, boolean z, String str2) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f14277b = cVar;
        this.f14278c = str;
        cVar.a(3, str);
        this.f14277b.a(21, z ? 1 : 0);
        this.f14277b.a(20, str2);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14277b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.m;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 3;
    }

    public String d() {
        return this.f14278c;
    }
}
