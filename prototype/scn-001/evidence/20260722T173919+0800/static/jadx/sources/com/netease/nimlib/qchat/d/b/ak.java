package com.netease.nimlib.qchat.d.b;

import com.facebook.stetho.dumpapp.Framer;

/* JADX INFO: loaded from: classes4.dex */
public class ak extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16249b;

    public ak(com.netease.nimlib.push.packet.b.c cVar) {
        this.f16249b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16249b);
        com.netease.nimlib.log.b.J("************ QChatGetChannelsInCategoryByPageRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16249b);
        com.netease.nimlib.log.b.J("************ QChatGetChannelsInCategoryByPageRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return Framer.EXIT_FRAME_PREFIX;
    }
}
