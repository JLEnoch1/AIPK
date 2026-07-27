package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.param.QChatGetQuickCommentsParam;

/* JADX INFO: loaded from: classes4.dex */
public class bd extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatGetQuickCommentsParam f16272b;

    public bd(QChatGetQuickCommentsParam qChatGetQuickCommentsParam) {
        this.f16272b = qChatGetQuickCommentsParam;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.qchat.d.a.a(this.f16272b);
        bVar.a(cVarA);
        com.netease.nimlib.log.b.J("************ QChatGetQuickCommentsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", cVarA);
        com.netease.nimlib.log.b.J("************ QChatGetQuickCommentsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 103;
    }
}
