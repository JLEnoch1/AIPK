package com.netease.nimlib.biz.d;

import com.netease.nimlib.push.packet.b.c;

/* JADX INFO: loaded from: classes4.dex */
public class b extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14438c;

    public b(String str, String str2) {
        this.f14437b = str;
        this.f14438c = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        c cVar = new c();
        cVar.a(1, this.f14437b);
        cVar.a(3, this.f14438c);
        return new com.netease.nimlib.push.packet.c.b().a(cVar);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 21;
    }
}
