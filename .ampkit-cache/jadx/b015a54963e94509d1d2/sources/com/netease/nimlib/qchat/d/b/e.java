package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatAddChannelRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16362b;

    public e(QChatAddChannelRoleParam qChatAddChannelRoleParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16362b = cVar;
        cVar.a(1, qChatAddChannelRoleParam.getServerId().longValue());
        cVar.a(3, qChatAddChannelRoleParam.getServerRoleId().longValue());
        cVar.a(4, qChatAddChannelRoleParam.getChannelId().longValue());
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16362b);
        com.netease.nimlib.log.b.J("************ QChatAddChannelRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16362b);
        com.netease.nimlib.log.b.J("************ QChatAddChannelRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 65;
    }
}
