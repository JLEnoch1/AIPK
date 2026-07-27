package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class bg extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16275b;

    public bg(com.netease.nimlib.push.packet.b.c cVar) {
        this.f16275b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16275b);
        com.netease.nimlib.log.b.J("************ QChatGetRTCChannelRoomTokenRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16275b);
        com.netease.nimlib.log.b.J("************ QChatGetRTCChannelRoomTokenRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 25;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 1;
    }
}
