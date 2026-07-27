package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatDeleteServerRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class t extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f16378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16379c;

    public t(QChatDeleteServerRoleParam qChatDeleteServerRoleParam) {
        this.f16378b = qChatDeleteServerRoleParam.getServerId().longValue();
        this.f16379c = qChatDeleteServerRoleParam.getRoleId().longValue();
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16378b);
        bVar.a(this.f16379c);
        com.netease.nimlib.log.b.J("************ QChatDeleteServerRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16378b);
        com.netease.nimlib.log.b.a(b(), c(), "roleId = " + this.f16379c);
        com.netease.nimlib.log.b.J("************ QChatDeleteServerRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 62;
    }
}
