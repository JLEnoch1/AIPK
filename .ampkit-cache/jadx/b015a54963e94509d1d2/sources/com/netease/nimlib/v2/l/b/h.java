package com.netease.nimlib.v2.l.b;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17391c;

    public h(String str) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17390b = cVar;
        this.f17391c = str;
        cVar.a(1, str);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17390b);
        com.netease.nimlib.log.b.J("************ V2DeleteConversationGroupRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17390b);
        com.netease.nimlib.log.b.J("************ V2DeleteConversationGroupRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 10;
    }

    public String d() {
        return this.f17391c;
    }
}
