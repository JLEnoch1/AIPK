package com.netease.nimlib.v2.l.b;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f17393c;
    private final boolean d;

    public i(List<String> list, boolean z) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17392b = cVar;
        this.f17393c = list;
        this.d = z;
        if (com.netease.nimlib.o.f.d((Collection) list)) {
            cVar.a(1, new JSONArray((Collection) list).toString());
        }
        cVar.a(2, z ? 1 : 0);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17392b);
        com.netease.nimlib.log.b.J("************ V2DeleteConversationListByIdsRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17392b);
        com.netease.nimlib.log.b.J("************ V2DeleteConversationListByIdsRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 17;
    }

    public List<String> d() {
        return this.f17393c;
    }

    public boolean e() {
        return this.d;
    }
}
