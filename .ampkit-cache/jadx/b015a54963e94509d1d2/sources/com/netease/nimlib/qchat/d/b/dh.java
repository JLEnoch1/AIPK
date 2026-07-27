package com.netease.nimlib.qchat.d.b;

import com.facebook.stetho.dumpapp.Framer;
import com.netease.nimlib.sdk.qchat.model.QChatAntiSpamConfig;

/* JADX INFO: loaded from: classes4.dex */
public class dh extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16343b;

    public dh(QChatAntiSpamConfig qChatAntiSpamConfig, com.netease.nimlib.push.packet.b.c cVar) {
        super(qChatAntiSpamConfig);
        this.f16343b = cVar;
    }

    @Override // com.netease.nimlib.qchat.d.b.h, com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatUpdateChannelRequest begin ****************");
        com.netease.nimlib.push.packet.c.b bVarA = super.a();
        com.netease.nimlib.log.b.J("************ QChatUpdateChannelRequest end ****************");
        return bVarA;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return Framer.STDERR_FRAME_PREFIX;
    }

    @Override // com.netease.nimlib.qchat.d.b.h
    public com.netease.nimlib.push.packet.c.b a(com.netease.nimlib.push.packet.c.b bVar) {
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16343b);
        return bVar.a(this.f16343b);
    }
}
