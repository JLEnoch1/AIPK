package com.netease.nimlib.biz.d.a;

import android.text.TextUtils;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.event.model.Event;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.f.a f14432b;

    public b(Event event) {
        this.f14432b = new com.netease.nimlib.f.a(event);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        this.f14432b.a(w.b());
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, this.f14432b.getEventType());
        cVar.a(2, this.f14432b.getEventValue());
        cVar.a(3, this.f14432b.getEventId());
        if (!TextUtils.isEmpty(this.f14432b.getConfig())) {
            cVar.a(4, this.f14432b.getConfig());
        }
        cVar.a(5, this.f14432b.getExpiry());
        cVar.a(6, this.f14432b.isBroadcastOnlineOnly() ? 1 : 2);
        cVar.a(7, this.f14432b.isSyncSelfEnable() ? 1 : 0);
        bVar.a(cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return ei.l;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 1;
    }

    public com.netease.nimlib.f.a d() {
        return this.f14432b;
    }
}
