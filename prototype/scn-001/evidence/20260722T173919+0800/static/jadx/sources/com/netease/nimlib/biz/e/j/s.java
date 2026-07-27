package com.netease.nimlib.biz.e.j;

import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.umeng.analytics.pro.dv;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {dv.b.g, 30}, b = {"116"})
public class s extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f14666c;
    private String d;
    private long e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14666c = fVar.c();
        this.d = fVar.e();
        this.e = fVar.h();
        return null;
    }

    public String b() {
        return this.d;
    }

    public long c() {
        return this.e;
    }

    public SessionTypeEnum a() {
        byte b2 = this.f14666c;
        if (b2 == 0) {
            return SessionTypeEnum.P2P;
        }
        if (b2 == 1) {
            return SessionTypeEnum.Team;
        }
        return SessionTypeEnum.None;
    }
}
