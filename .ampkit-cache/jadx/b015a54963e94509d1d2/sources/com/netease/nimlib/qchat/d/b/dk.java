package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatUpdateMemberRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class dk extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16347b;

    public dk(QChatUpdateMemberRoleParam qChatUpdateMemberRoleParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16347b = cVar;
        cVar.a(1, qChatUpdateMemberRoleParam.getServerId().longValue());
        cVar.a(2, qChatUpdateMemberRoleParam.getAccid());
        cVar.a(3, qChatUpdateMemberRoleParam.getChannelId().longValue());
        cVar.a(4, com.netease.nimlib.qchat.d.a.a(qChatUpdateMemberRoleParam.getResourceAuths()));
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16347b);
        com.netease.nimlib.log.b.J("************ QChatUpdateMemberRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16347b);
        com.netease.nimlib.log.b.J("************ QChatUpdateMemberRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 71;
    }
}
