package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetChannelRolesParam;

/* JADX INFO: loaded from: classes4.dex */
public class ai extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16247b;

    public ai(QChatGetChannelRolesParam qChatGetChannelRolesParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16247b = cVar;
        cVar.a(1, qChatGetChannelRolesParam.getServerId().longValue());
        cVar.a(2, qChatGetChannelRolesParam.getChannelId().longValue());
        cVar.a(3, qChatGetChannelRolesParam.getTimeTag().longValue());
        Integer limit = qChatGetChannelRolesParam.getLimit();
        if (limit != null) {
            cVar.a(4, limit.intValue());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16247b);
        com.netease.nimlib.log.b.J("************ QChatGetChannelRolesRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16247b);
        com.netease.nimlib.log.b.J("************ QChatGetChannelRolesRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 68;
    }
}
