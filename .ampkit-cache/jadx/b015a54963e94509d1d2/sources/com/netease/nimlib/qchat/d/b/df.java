package com.netease.nimlib.qchat.d.b;

import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
public class df extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16341b;

    public df(QChatAntiSpamConfig qChatAntiSpamConfig, com.netease.nimlib.push.packet.b.c cVar) {
        super(qChatAntiSpamConfig);
        this.f16341b = cVar;
    }

    @Override // com.netease.nimlib.qchat.d.b.h, com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatUpdateChannelCategoryRequest begin ****************");
        com.netease.nimlib.push.packet.c.b bVarA = super.a();
        com.netease.nimlib.log.b.J("************ QChatUpdateChannelCategoryRequest end ****************");
        return bVarA;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 111;
    }

    @Override // com.netease.nimlib.qchat.d.b.h
    public com.netease.nimlib.push.packet.c.b a(com.netease.nimlib.push.packet.c.b bVar) {
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16341b);
        return bVar.a(this.f16341b);
    }
}
