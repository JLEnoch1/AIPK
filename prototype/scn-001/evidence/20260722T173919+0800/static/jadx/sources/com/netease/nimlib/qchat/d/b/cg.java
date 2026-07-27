package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatRemoveMemberRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class cg extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16309b;

    public cg(QChatRemoveMemberRoleParam qChatRemoveMemberRoleParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16309b = cVar;
        cVar.a(1, qChatRemoveMemberRoleParam.getServerId().longValue());
        cVar.a(3, qChatRemoveMemberRoleParam.getAccid());
        cVar.a(4, qChatRemoveMemberRoleParam.getChannelId().longValue());
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16309b);
        com.netease.nimlib.log.b.J("************ QChatRemoveMemberRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16309b);
        com.netease.nimlib.log.b.J("************ QChatRemoveMemberRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 70;
    }
}
