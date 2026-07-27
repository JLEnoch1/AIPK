package com.netease.nimlib.v2.l.b;

/* JADX INFO: loaded from: classes4.dex */
public class z extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17408c;

    public z(String str, String str2) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17407b = cVar;
        this.f17408c = str;
        cVar.a(1, str);
        cVar.a(2, str2);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17407b);
        com.netease.nimlib.log.b.J("************ V2UpdateConversationRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17407b);
        com.netease.nimlib.log.b.J("************ V2UpdateConversationRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 3;
    }
}
