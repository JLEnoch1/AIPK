package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.av;

/* JADX INFO: loaded from: classes5.dex */
class ay extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ av.b.c f19769a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ay(av.b.c cVar, int i) {
        super(i);
        this.f19769a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "check peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        av avVarA = av.a();
        av.b bVar = this.f19769a.f1061a;
        if (avVarA.a(bVar.g, bVar.f1057b).f1048a == null) {
            XMPushService xMPushService = av.b.this.f1050a;
            av.b bVar2 = this.f19769a.f1061a;
            xMPushService.a(bVar2.g, bVar2.f1057b, 2, null, null);
        }
    }
}
