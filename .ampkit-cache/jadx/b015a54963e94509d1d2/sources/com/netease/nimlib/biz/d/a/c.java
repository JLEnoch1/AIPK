package com.netease.nimlib.biz.d.a;

import com.netease.nimlib.sdk.event.model.EventSubscribeRequest;
import com.umeng.analytics.pro.ei;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventSubscribeRequest f14433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f14434c;

    public c(EventSubscribeRequest eventSubscribeRequest, List<String> list) {
        this.f14433b = eventSubscribeRequest;
        this.f14434c = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14433b.getEventType());
        bVar.a(cVar);
        List<String> list = this.f14434c;
        if (list != null) {
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) list);
        }
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.l;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return this.f14434c == null ? (byte) 7 : (byte) 6;
    }
}
