package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetMembersFromServerRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class ax extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16262b;

    public ax(QChatGetMembersFromServerRoleParam qChatGetMembersFromServerRoleParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16262b = cVar;
        cVar.a(1, qChatGetMembersFromServerRoleParam.getServerId().longValue());
        cVar.a(2, qChatGetMembersFromServerRoleParam.getRoleId().longValue());
        cVar.a(3, qChatGetMembersFromServerRoleParam.getTimeTag().longValue());
        Integer limit = qChatGetMembersFromServerRoleParam.getLimit();
        if (limit != null) {
            cVar.a(5, limit.intValue());
        }
        if (qChatGetMembersFromServerRoleParam.getAccid() != null) {
            cVar.a(4, qChatGetMembersFromServerRoleParam.getAccid());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16262b);
        com.netease.nimlib.log.b.J("************ QChatGetMembersFromServerRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16262b);
        com.netease.nimlib.log.b.J("************ QChatGetMembersFromServerRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 75;
    }
}
