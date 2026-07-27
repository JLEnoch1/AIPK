package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelBlackWhiteRolesParam;

/* JADX INFO: loaded from: classes4.dex */
public class db extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatUpdateChannelBlackWhiteRolesParam f16337b;

    public db(QChatUpdateChannelBlackWhiteRolesParam qChatUpdateChannelBlackWhiteRolesParam) {
        this.f16337b = qChatUpdateChannelBlackWhiteRolesParam;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f16337b.getServerId().longValue());
        cVar.a(2, this.f16337b.getChannelId().longValue());
        cVar.a(3, this.f16337b.getType().getValue());
        cVar.a(4, this.f16337b.getOperateType().getValue());
        cVar.a(5, this.f16337b.getRoleId().longValue());
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(cVar);
        com.netease.nimlib.log.b.J("************ QChatUpdateChannelBlackWhiteRolesRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", cVar);
        com.netease.nimlib.log.b.J("************ QChatUpdateChannelBlackWhiteRolesRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 54;
    }
}
