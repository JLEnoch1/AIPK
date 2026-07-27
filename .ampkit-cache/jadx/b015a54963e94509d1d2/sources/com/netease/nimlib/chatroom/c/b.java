package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class b extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14905b;

    public b(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14905b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14905b);
        com.netease.nimlib.log.b.J("************ ChatRoomMsgAckRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "chat room msg ack", this.f14905b);
        com.netease.nimlib.log.b.J("************ ChatRoomMsgAckRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 35;
    }
}
