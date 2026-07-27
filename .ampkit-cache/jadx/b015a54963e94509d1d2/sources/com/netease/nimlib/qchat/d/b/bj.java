package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetServerRolesByAccidParam;

/* JADX INFO: loaded from: classes4.dex */
public class bj extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16278b;

    public bj(QChatGetServerRolesByAccidParam qChatGetServerRolesByAccidParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f16278b = cVar;
        cVar.a(1, qChatGetServerRolesByAccidParam.getServerId().longValue());
        cVar.a(2, qChatGetServerRolesByAccidParam.getAccid());
        cVar.a(3, qChatGetServerRolesByAccidParam.getTimeTag().longValue());
        Integer limit = qChatGetServerRolesByAccidParam.getLimit();
        if (limit != null) {
            cVar.a(4, limit.intValue());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16278b);
        com.netease.nimlib.log.b.J("************ QChatGetServerRolesByAccidRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16278b);
        com.netease.nimlib.log.b.J("************ QChatGetServerRolesByAccidRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 76;
    }
}
