package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatRemoveChannelRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class cf extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16308c;
    private final long d;

    public cf(QChatRemoveChannelRoleParam qChatRemoveChannelRoleParam) {
        this.f16307b = qChatRemoveChannelRoleParam.getServerId().longValue();
        this.f16308c = qChatRemoveChannelRoleParam.getChannelId().longValue();
        this.d = qChatRemoveChannelRoleParam.getRoleId().longValue();
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16307b);
        bVar.a(this.f16308c);
        bVar.a(this.d);
        com.netease.nimlib.log.b.J("************ QChatRemoveChannelRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16307b);
        com.netease.nimlib.log.b.a(b(), c(), "channelId = " + this.f16308c);
        com.netease.nimlib.log.b.a(b(), c(), "roleId = " + this.d);
        com.netease.nimlib.log.b.J("************ QChatRemoveChannelRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 66;
    }
}
