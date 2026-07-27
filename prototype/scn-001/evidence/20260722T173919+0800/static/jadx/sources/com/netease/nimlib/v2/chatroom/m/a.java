package com.netease.nimlib.v2.chatroom.m;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.chatroom.c.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f17053b;

    public a(com.netease.nimlib.push.packet.b.c cVar) {
        this.f17053b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17053b);
        com.netease.nimlib.log.b.J("************ V2ChatRoomMemberQueryByRoleRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17053b);
        com.netease.nimlib.log.b.J("************ V2ChatRoomMemberQueryByRoleRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.chatroom.c.c, com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 36;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 37;
    }
}
