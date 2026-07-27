package com.netease.nimlib.v2.l.b;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f17388c;

    public f(String str, String str2, List<String> list) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17387b = cVar;
        this.f17388c = list;
        if (com.netease.nimlib.o.f.d((Collection) list)) {
            cVar.a(1, new JSONArray((Collection) list).toString());
        }
        cVar.a(2, str);
        cVar.a(3, str2);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17387b);
        com.netease.nimlib.log.b.J("************ V2CreateConversationGroupRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17387b);
        com.netease.nimlib.log.b.J("************ V2CreateConversationGroupRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 9;
    }
}
