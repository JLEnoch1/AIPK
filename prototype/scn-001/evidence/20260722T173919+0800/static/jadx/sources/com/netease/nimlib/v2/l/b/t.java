package com.netease.nimlib.v2.l.b;

/* JADX INFO: loaded from: classes4.dex */
public class t extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17405b;

    public t(long j) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17405b = cVar;
        cVar.a(1, j);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17405b);
        com.netease.nimlib.log.b.J("************ V2SyncConversationRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17405b);
        com.netease.nimlib.log.b.J("************ V2SyncConversationRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 19;
    }
}
