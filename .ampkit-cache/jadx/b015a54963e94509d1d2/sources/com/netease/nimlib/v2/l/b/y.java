package com.netease.nimlib.v2.l.b;

/* JADX INFO: loaded from: classes4.dex */
public class y extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17406b;

    public y(String str, String str2, String str3) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17406b = cVar;
        cVar.a(1, str);
        cVar.a(2, str2);
        cVar.a(3, str3);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17406b);
        com.netease.nimlib.log.b.J("************ V2UpdateConversationGroupRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17406b);
        com.netease.nimlib.log.b.J("************ V2UpdateConversationGroupRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 11;
    }
}
