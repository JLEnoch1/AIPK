package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16366b;

    public h(QChatAntiSpamConfig qChatAntiSpamConfig) {
        if (qChatAntiSpamConfig != null) {
            this.f16366b = com.netease.nimlib.qchat.d.a.a(qChatAntiSpamConfig);
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVarA = a(new com.netease.nimlib.push.packet.c.b());
        com.netease.nimlib.push.packet.b.c cVar = this.f16366b;
        if (cVar != null) {
            bVarA.a(cVar);
            com.netease.nimlib.log.b.a(b(), c(), "antiSpamProperty", d());
        }
        return bVarA;
    }

    public abstract com.netease.nimlib.push.packet.c.b a(com.netease.nimlib.push.packet.c.b bVar);

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    protected com.netease.nimlib.push.packet.b.c d() {
        return this.f16366b;
    }
}
