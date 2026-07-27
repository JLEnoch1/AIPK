package com.netease.nimlib.v2.chatroom.m;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.chatroom.c.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f17059b;

    public e(com.netease.nimlib.push.packet.b.c cVar) {
        this.f17059b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17059b);
        com.netease.nimlib.log.b.J("************ V2SetChatroomMemberRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17059b);
        com.netease.nimlib.log.b.J("************ V2SetChatroomMemberRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.chatroom.c.c, com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 36;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 38;
    }
}
