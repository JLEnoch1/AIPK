package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetChannelBlackWhiteRolesByPageParam;

/* JADX INFO: loaded from: classes4.dex */
public class z extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatGetChannelBlackWhiteRolesByPageParam f16385b;

    public z(QChatGetChannelBlackWhiteRolesByPageParam qChatGetChannelBlackWhiteRolesByPageParam) {
        this.f16385b = qChatGetChannelBlackWhiteRolesByPageParam;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f16385b.getServerId().longValue());
        cVar.a(2, this.f16385b.getChannelId().longValue());
        cVar.a(3, this.f16385b.getType().getValue());
        cVar.a(4, this.f16385b.getTimeTag().longValue());
        if (this.f16385b.getLimit() != null) {
            cVar.a(5, this.f16385b.getLimit().intValue());
        }
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(cVar);
        com.netease.nimlib.log.b.J("************ QChatGetChannelBlackWhiteRolesByPageRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
        com.netease.nimlib.log.b.J("************ QChatGetChannelBlackWhiteRolesByPageRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 55;
    }
}
