package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class av extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16260b;

    public av(com.netease.nimlib.push.packet.b.c cVar) {
        this.f16260b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatGetLastMessageOfChannelsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16260b);
        com.netease.nimlib.log.b.J("************ QChatGetLastMessageOfChannelsRequest end ****************");
        return new com.netease.nimlib.push.packet.c.b().a(this.f16260b);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 121;
    }
}
