package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetMemberRolesParam;

/* JADX INFO: loaded from: classes4.dex */
public class aw extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16261b;

    public aw(QChatGetMemberRolesParam qChatGetMemberRolesParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16261b = cVar;
        cVar.a(1, qChatGetMemberRolesParam.getServerId().longValue());
        cVar.a(2, qChatGetMemberRolesParam.getChannelId().longValue());
        cVar.a(3, qChatGetMemberRolesParam.getTimeTag().longValue());
        Integer limit = qChatGetMemberRolesParam.getLimit();
        if (limit != null) {
            cVar.a(4, limit.intValue());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16261b);
        com.netease.nimlib.log.b.J("************ QChatGetMemberRolesRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16261b);
        com.netease.nimlib.log.b.J("************ QChatGetMemberRolesRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 72;
    }
}
