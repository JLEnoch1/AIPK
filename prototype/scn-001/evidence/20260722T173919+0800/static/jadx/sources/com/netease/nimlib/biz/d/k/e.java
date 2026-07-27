package com.netease.nimlib.biz.d.k;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f14524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final SessionTypeEnum f14525c;
    protected final String d;

    public e(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        this.f14524b = str;
        this.f14525c = sessionTypeEnum;
        this.d = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, com.netease.nimlib.session.j.a(this.f14525c, this.f14524b));
        String str = this.d;
        if (str != null) {
            cVar.a(2, str);
        }
        bVar.a(cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.d(m());
    }
}
