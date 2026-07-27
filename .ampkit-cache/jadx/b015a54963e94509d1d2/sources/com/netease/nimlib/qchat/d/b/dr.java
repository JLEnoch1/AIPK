package com.netease.nimlib.qchat.d.b;

import com.facebook.stetho.dumpapp.Framer;
import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
public class dr extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16356b;

    public dr(QChatAntiSpamConfig qChatAntiSpamConfig, com.netease.nimlib.push.packet.b.c cVar) {
        super(qChatAntiSpamConfig);
        this.f16356b = cVar;
    }

    @Override // com.netease.nimlib.qchat.d.b.h, com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatUpdateServerRequest begin ****************");
        com.netease.nimlib.push.packet.c.b bVarA = super.a();
        com.netease.nimlib.log.b.J("************ QChatUpdateServerRequest end ****************");
        return bVarA;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return Framer.ENTER_FRAME_PREFIX;
    }

    @Override // com.netease.nimlib.qchat.d.b.h
    public com.netease.nimlib.push.packet.c.b a(com.netease.nimlib.push.packet.c.b bVar) {
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16356b);
        return bVar.a(this.f16356b);
    }
}
