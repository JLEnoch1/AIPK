package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class e extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f14906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f14907c;

    public e(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.push.packet.b.c cVar2) {
        this.f14906b = cVar;
        this.f14907c = cVar2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a((byte) 2);
        bVar.a(this.f14906b);
        bVar.a(this.f14907c);
        com.netease.nimlib.log.b.J("************ EnterRoomRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "type = 2");
        com.netease.nimlib.log.b.a(b(), c(), "chatRoomLoginTag", this.f14906b);
        com.netease.nimlib.log.b.a(b(), c(), "loginReqTag", this.f14907c);
        com.netease.nimlib.log.b.J("************ EnterRoomRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 2;
    }
}
