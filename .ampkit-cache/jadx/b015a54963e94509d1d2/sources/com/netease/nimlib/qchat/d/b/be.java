package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class be extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16273b;

    public be(com.netease.nimlib.push.packet.b.c cVar) {
        this.f16273b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16273b);
        com.netease.nimlib.log.b.J("************ QChatGetRTCChannelOnlineRoomMembersRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16273b);
        com.netease.nimlib.log.b.J("************ QChatGetRTCChannelOnlineRoomMembersRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 25;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 4;
    }
}
