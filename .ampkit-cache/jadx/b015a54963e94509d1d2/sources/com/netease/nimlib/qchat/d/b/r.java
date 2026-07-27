package com.netease.nimlib.qchat.d.b;

import com.facebook.stetho.dumpapp.Framer;

/* JADX INFO: loaded from: classes4.dex */
public class r extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16376b;

    public r(long j) {
        this.f16376b = j;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16376b);
        com.netease.nimlib.log.b.J("************ QChatDeleteChannelRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "channelId = " + this.f16376b);
        com.netease.nimlib.log.b.J("************ QChatDeleteChannelRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return Framer.STDOUT_FRAME_PREFIX;
    }
}
