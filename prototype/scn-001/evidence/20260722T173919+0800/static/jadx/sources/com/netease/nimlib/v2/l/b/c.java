package com.netease.nimlib.v2.l.b;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17383b;

    public c(String str) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17383b = cVar;
        cVar.a(1, str);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17383b);
        com.netease.nimlib.log.b.J("************ V2ClearConversationUnreadByGroupRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17383b);
        com.netease.nimlib.log.b.J("************ V2ClearConversationUnreadByGroupRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 25;
    }
}
