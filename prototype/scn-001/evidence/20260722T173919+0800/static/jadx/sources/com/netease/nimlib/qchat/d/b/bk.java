package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetServerRolesParam;

/* JADX INFO: loaded from: classes4.dex */
public class bk extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16279b;

    public bk(QChatGetServerRolesParam qChatGetServerRolesParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16279b = cVar;
        cVar.a(1, qChatGetServerRolesParam.getServerId().longValue());
        cVar.a(4, qChatGetServerRolesParam.getPriority().longValue());
        Integer limit = qChatGetServerRolesParam.getLimit();
        if (limit != null) {
            cVar.a(3, limit.intValue());
        }
        Long channelId = qChatGetServerRolesParam.getChannelId();
        if (channelId != null) {
            cVar.a(5, channelId.longValue());
        }
        Long categoryId = qChatGetServerRolesParam.getCategoryId();
        if (categoryId != null) {
            cVar.a(6, categoryId.longValue());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16279b);
        com.netease.nimlib.log.b.J("************ QChatGetServerRolesRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16279b);
        com.netease.nimlib.log.b.J("************ QChatGetServerRolesRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 64;
    }
}
