package com.netease.nimlib.biz.d.k;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f14526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SessionTypeEnum f14527c;
    private final long d;

    public f(String str, SessionTypeEnum sessionTypeEnum, long j) {
        this.f14526b = str;
        this.f14527c = sessionTypeEnum;
        this.d = j;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        String strA = com.netease.nimlib.session.j.a(this.f14527c, this.f14526b);
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, strA);
        cVar.a(2, this.d);
        bVar.a(cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.d(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 21;
    }

    public String d() {
        return this.f14526b;
    }
}
