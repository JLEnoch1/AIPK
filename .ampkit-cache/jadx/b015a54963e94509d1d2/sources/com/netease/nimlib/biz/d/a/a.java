package com.netease.nimlib.biz.d.a;

import com.netease.nimlib.sdk.event.model.EventSubscribeRequest;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventSubscribeRequest f14431b;

    public a(EventSubscribeRequest eventSubscribeRequest) {
        this.f14431b = eventSubscribeRequest;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14431b.getEventType());
        bVar.a(cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.l;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 5;
    }
}
