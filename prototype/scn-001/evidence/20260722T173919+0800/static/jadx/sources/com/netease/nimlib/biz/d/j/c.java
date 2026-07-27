package com.netease.nimlib.biz.d.j;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SessionTypeEnum f14488c;
    public boolean d;
    public boolean e;
    public String f;

    public c(String str, SessionTypeEnum sessionTypeEnum, boolean z, boolean z2, String str2) {
        this.f14488c = sessionTypeEnum;
        this.f14487b = str;
        this.d = sessionTypeEnum != SessionTypeEnum.P2P || z;
        this.e = z2;
        this.f = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        int i;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        SessionTypeEnum sessionTypeEnum = this.f14488c;
        int i2 = 3;
        if (sessionTypeEnum == SessionTypeEnum.Team) {
            i = 3;
            i2 = 2;
        } else if (sessionTypeEnum == SessionTypeEnum.SUPER_TEAM) {
            i = 3;
        } else {
            i2 = 1;
            i = 1;
        }
        cVar.a(0, i2);
        cVar.a(i, this.f14487b);
        cVar.a(2, this.d ? 1 : 0);
        cVar.a(4, this.e ? 1 : 0);
        cVar.a(7, this.f);
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 18;
    }
}
