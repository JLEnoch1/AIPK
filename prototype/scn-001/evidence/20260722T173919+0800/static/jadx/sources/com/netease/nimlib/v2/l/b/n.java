package com.netease.nimlib.v2.l.b;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class n extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f17399c;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17398b);
        com.netease.nimlib.log.b.J("************ V2GetConversationListByIdsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17398b);
        com.netease.nimlib.log.b.J("************ V2GetConversationListByIdsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 7;
    }

    public List<String> d() {
        return this.f17399c;
    }
}
