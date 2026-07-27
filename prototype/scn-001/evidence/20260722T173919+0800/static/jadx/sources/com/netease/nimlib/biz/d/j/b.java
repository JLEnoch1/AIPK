package com.netease.nimlib.biz.d.j;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SessionTypeEnum f14485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14486c;
    private final long d;

    public b(SessionTypeEnum sessionTypeEnum, String str, long j) {
        this.f14485b = sessionTypeEnum;
        this.f14486c = str;
        this.d = j;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a((byte) this.f14485b.getValue());
        bVar.a(this.f14486c);
        bVar.a(this.d);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 16;
    }

    public String d() {
        return this.f14486c;
    }

    public SessionTypeEnum e() {
        return this.f14485b;
    }

    public long f() {
        return this.d;
    }
}
