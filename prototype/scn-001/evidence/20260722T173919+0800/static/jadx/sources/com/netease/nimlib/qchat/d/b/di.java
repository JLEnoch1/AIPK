package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class di extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16344b;

    public di(QChatUpdateChannelRoleParam qChatUpdateChannelRoleParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16344b = cVar;
        cVar.a(1, qChatUpdateChannelRoleParam.getServerId().longValue());
        cVar.a(2, qChatUpdateChannelRoleParam.getRoleId().longValue());
        cVar.a(3, qChatUpdateChannelRoleParam.getChannelId().longValue());
        cVar.a(4, com.netease.nimlib.qchat.d.a.a(qChatUpdateChannelRoleParam.getResourceAuths()));
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16344b);
        com.netease.nimlib.log.b.J("************ QChatUpdateChannelRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16344b);
        com.netease.nimlib.log.b.J("************ QChatUpdateChannelRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 67;
    }
}
