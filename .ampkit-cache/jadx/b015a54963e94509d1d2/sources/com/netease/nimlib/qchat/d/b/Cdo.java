package com.netease.nimlib.qchat.d.b;

/* JADX INFO: renamed from: com.netease.nimlib.qchat.d.b.do, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
public class Cdo extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f16353b;

    public Cdo(com.netease.nimlib.push.packet.b.c cVar) {
        this.f16353b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16353b);
        com.netease.nimlib.log.b.J("************ QChatUpdateRTCChannelRoomInfoRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16353b);
        com.netease.nimlib.log.b.J("************ QChatUpdateRTCChannelRoomInfoRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 25;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 2;
    }
}
