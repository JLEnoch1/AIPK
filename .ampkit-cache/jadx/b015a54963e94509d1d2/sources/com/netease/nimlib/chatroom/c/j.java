package com.netease.nimlib.chatroom.c;

/* JADX INFO: loaded from: classes4.dex */
public class j extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f14913b;

    public j(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14913b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14913b);
        com.netease.nimlib.log.b.J("************ GetMessagesByTagsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f14913b);
        com.netease.nimlib.log.b.J("************ GetMessagesByTagsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 36;
    }
}
