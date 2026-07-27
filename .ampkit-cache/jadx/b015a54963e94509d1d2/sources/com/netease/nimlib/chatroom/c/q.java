package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class q extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14920b;

    public q(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14920b = cVar;
        a(true);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14920b);
        com.netease.nimlib.log.b.J("************ RoomTalkRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f14920b);
        com.netease.nimlib.log.b.J("************ RoomTalkRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 6;
    }

    public com.netease.nimlib.push.packet.b.c d() {
        return this.f14920b;
    }
}
