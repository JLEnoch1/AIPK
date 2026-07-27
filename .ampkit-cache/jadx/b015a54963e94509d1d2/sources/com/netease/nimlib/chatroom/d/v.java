package com.netease.nimlib.chatroom.d;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {36, ei.k}, b = {"32"})
public class v extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14975c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14975c = fVar.f();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QueryTagMembersCountResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "count = " + this.f14975c);
        com.netease.nimlib.log.b.J("************ QueryTagMembersCountResponse end ****************");
        return null;
    }

    public long a() {
        return this.f14975c;
    }
}
