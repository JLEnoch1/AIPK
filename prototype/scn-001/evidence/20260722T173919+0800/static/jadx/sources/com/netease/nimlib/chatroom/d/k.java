package com.netease.nimlib.chatroom.d;

import androidx.annotation.NonNull;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {36, ei.k}, b = {"2"})
public class k extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14966c;
    private com.netease.nimlib.push.packet.b.c d;
    private com.netease.nimlib.push.packet.b.c e;
    private com.netease.nimlib.v2.chatroom.g.b f;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14966c = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.d = com.netease.nimlib.push.packet.c.d.a(fVar);
        try {
            this.e = com.netease.nimlib.push.packet.c.d.a(fVar);
        } catch (com.netease.nimlib.push.packet.c.g unused) {
            this.e = null;
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ EnterRoomResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "roomInfoProperty", this.f14966c);
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "memberInfoProperty", this.d);
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "cdnInfoProperty", this.e);
            com.netease.nimlib.log.b.J("************ EnterRoomResponse end ****************");
        }
        return null;
    }

    public com.netease.nimlib.push.packet.b.c b() {
        return this.d;
    }

    public com.netease.nimlib.push.packet.b.c c() {
        return this.e;
    }

    @NonNull
    public com.netease.nimlib.v2.chatroom.g.b d() {
        if (this.f == null) {
            com.netease.nimlib.v2.chatroom.g.c cVarA = com.netease.nimlib.v2.chatroom.g.c.a(a());
            com.netease.nimlib.v2.chatroom.g.e eVarA = com.netease.nimlib.v2.chatroom.g.e.a(b());
            eVarA.a(cVarA.getRoomId());
            this.f = new com.netease.nimlib.v2.chatroom.g.b(cVarA, eVarA, this.e);
        }
        return this.f;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f14966c;
    }
}
