package com.netease.nimlib.v2.l.b;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f17385c;

    public d(List<String> list) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17384b = cVar;
        this.f17385c = list;
        if (com.netease.nimlib.o.f.d((Collection) list)) {
            cVar.a(1, new JSONArray((Collection) list).toString());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17384b);
        com.netease.nimlib.log.b.J("************ V2ClearConversationUnreadByIdsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17384b);
        com.netease.nimlib.log.b.J("************ V2ClearConversationUnreadByIdsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 18;
    }
}
