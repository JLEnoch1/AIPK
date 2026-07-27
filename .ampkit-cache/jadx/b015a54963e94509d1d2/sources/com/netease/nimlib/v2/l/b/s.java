package com.netease.nimlib.v2.l.b;

/* JADX INFO: loaded from: classes4.dex */
public class s extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17404c;

    public s(String str, boolean z) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17403b = cVar;
        this.f17404c = str;
        cVar.a(1, str);
        cVar.a(2, z ? 1 : 0);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17403b);
        com.netease.nimlib.log.b.J("************ V2StickTopConversationRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17403b);
        com.netease.nimlib.log.b.J("************ V2StickTopConversationRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 4;
    }
}
