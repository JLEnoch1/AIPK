package com.netease.nimlib.chatroom.d;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {36, ei.k}, b = {"101"})
public class aa extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14960c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14960c = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ UpdateChatRoomTagNotify begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "property", this.f14960c);
        com.netease.nimlib.log.b.J("************ UpdateChatRoomTagNotify end ****************");
        return null;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f14960c;
    }
}
