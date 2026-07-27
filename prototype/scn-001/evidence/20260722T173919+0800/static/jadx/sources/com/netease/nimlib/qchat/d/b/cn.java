package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;

/* JADX INFO: loaded from: classes4.dex */
public class cn extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatMessage f16317b;

    public cn(QChatMessage qChatMessage) {
        this.f16317b = qChatMessage;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.qchat.d.a.a((QChatMessageImpl) this.f16317b);
        bVar.a(cVarA);
        com.netease.nimlib.log.b.J("************ QChatSendMessageRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "message", cVarA);
        com.netease.nimlib.log.b.J("************ QChatSendMessageRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 10;
    }

    public QChatMessage d() {
        return this.f16317b;
    }
}
