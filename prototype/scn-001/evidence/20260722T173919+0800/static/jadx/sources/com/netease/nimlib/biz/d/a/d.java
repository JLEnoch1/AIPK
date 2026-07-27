package com.netease.nimlib.biz.d.a;

import com.netease.nimlib.sdk.event.model.EventSubscribeRequest;
import com.umeng.analytics.pro.ei;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventSubscribeRequest f14435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f14436c;
    private final boolean d;

    public d(EventSubscribeRequest eventSubscribeRequest, List<String> list, boolean z) {
        this.f14435b = eventSubscribeRequest;
        this.f14436c = list;
        this.d = z;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14435b.getEventType());
        if (this.d) {
            cVar.a(2, this.f14435b.getExpiry());
            cVar.a(3, this.f14435b.isSyncCurrentValue() ? 1 : 0);
        }
        bVar.a(cVar);
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14436c);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.l;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return this.d ? (byte) 3 : (byte) 4;
    }
}
