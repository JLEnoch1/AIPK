package com.netease.nimlib.chatroom.d;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {36, ei.k}, b = {"3"})
public class s extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14972c;
    private String d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14972c = fVar.f();
        this.d = fVar.e();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ KickOutRoomNotify begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "reason = " + this.f14972c);
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "extension = " + this.d);
        com.netease.nimlib.log.b.J("************ KickOutRoomNotify end ****************");
        return null;
    }

    public String b() {
        return this.d;
    }

    public int a() {
        return this.f14972c;
    }
}
