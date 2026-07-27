package com.netease.nimlib.v2.l.b;

/* JADX INFO: loaded from: classes4.dex */
public class j extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17395c;
    private final boolean d;

    public j(String str, boolean z) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17394b = cVar;
        this.f17395c = str;
        this.d = z;
        cVar.a(1, str);
        cVar.a(2, z ? 1 : 0);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17394b);
        com.netease.nimlib.log.b.J("************ V2DeleteConversationRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17394b);
        com.netease.nimlib.log.b.J("************ V2DeleteConversationRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 2;
    }

    public String d() {
        return this.f17395c;
    }

    public boolean e() {
        return this.d;
    }
}
