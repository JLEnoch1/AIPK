package com.netease.nimlib.v2.l.b;

import com.umeng.analytics.pro.ei;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f17381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17382c;
    private final List<String> d;

    public a(String str, List<String> list) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        this.f17381b = cVar;
        this.f17382c = str;
        this.d = list;
        cVar.a(1, str);
        if (com.netease.nimlib.o.f.d((Collection) list)) {
            cVar.a(2, new JSONArray((Collection) list).toString());
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f17381b);
        com.netease.nimlib.log.b.J("************ V2AddConversationsToGroupRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f17381b);
        com.netease.nimlib.log.b.J("************ V2AddConversationsToGroupRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 28;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.m;
    }

    public String d() {
        return this.f17382c;
    }
}
