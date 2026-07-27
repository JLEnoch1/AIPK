package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
public class n extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16372b;

    public n(QChatAntiSpamConfig qChatAntiSpamConfig, com.netease.nimlib.push.packet.b.c cVar) {
        super(qChatAntiSpamConfig);
        this.f16372b = cVar;
    }

    @Override // com.netease.nimlib.qchat.d.b.h, com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatCreateChannelRequest begin ****************");
        com.netease.nimlib.push.packet.c.b bVarA = super.a();
        com.netease.nimlib.log.b.J("************ QChatCreateChannelRequest end ****************");
        return bVarA;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 48;
    }

    @Override // com.netease.nimlib.qchat.d.b.h
    public com.netease.nimlib.push.packet.c.b a(com.netease.nimlib.push.packet.c.b bVar) {
        com.netease.nimlib.log.b.a(b(), c(), "createChannelProperty", this.f16372b);
        return bVar.a(this.f16372b);
    }
}
