package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.av;

/* JADX INFO: loaded from: classes5.dex */
class ax extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ av.b.c f19768a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ax(av.b.c cVar, int i) {
        super(i);
        this.f19768a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "clear peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        av.b.c cVar = this.f19768a;
        if (cVar.f19762a == cVar.f1061a.f1048a) {
            com.xiaomi.channel.commonutils.logger.b.b("clean peer, chid = " + this.f19768a.f1061a.g);
            this.f19768a.f1061a.f1048a = null;
        }
    }
}
