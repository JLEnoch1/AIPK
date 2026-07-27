package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatAddMemberRoleParam;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16363b;

    public f(QChatAddMemberRoleParam qChatAddMemberRoleParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16363b = cVar;
        cVar.a(1, qChatAddMemberRoleParam.getServerId().longValue());
        cVar.a(3, qChatAddMemberRoleParam.getAccid());
        cVar.a(4, qChatAddMemberRoleParam.getChannelId().longValue());
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16363b);
        com.netease.nimlib.log.b.J("************ QChatAddMemberRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16363b);
        com.netease.nimlib.log.b.J("************ QChatAddMemberRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 69;
    }
}
