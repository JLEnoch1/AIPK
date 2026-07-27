package com.xiaomi.push.service;

import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.service.av;

/* JADX INFO: loaded from: classes5.dex */
final class ab implements av.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19728a;

    ab(XMPushService xMPushService) {
        this.f19728a = xMPushService;
    }

    @Override // com.xiaomi.push.service.av.b.a
    public void a(av.c cVar, av.c cVar2, int i) {
        if (cVar2 == av.c.binded) {
            p.a(this.f19728a);
            p.b(this.f19728a);
        } else if (cVar2 == av.c.unbind) {
            p.a(this.f19728a, ErrorCode.ERROR_SERVICE_UNAVAILABLE, " the push is not connected.");
        }
    }
}
