package com.netease.nimlib.v2.chatroom.m;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.chatroom.c.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f17054b;

    public b(com.netease.nimlib.push.packet.b.c cVar) {
        this.f17054b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17054b);
        com.netease.nimlib.log.b.J("************ V2GetChatRoomMemberByTagRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17054b);
        com.netease.nimlib.log.b.J("************ V2GetChatRoomMemberByTagRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.chatroom.c.c, com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 36;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 41;
    }
}
