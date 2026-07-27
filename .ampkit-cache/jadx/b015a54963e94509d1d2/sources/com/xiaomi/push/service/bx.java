package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService.f;
import com.xiaomi.push.service.av;

/* JADX INFO: loaded from: classes5.dex */
class bx implements av.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19801a;

    bx(XMPushService xMPushService) {
        this.f19801a = xMPushService;
    }

    @Override // com.xiaomi.push.service.av.a
    public void a() {
        this.f19801a.e();
        if (av.a().m737a() <= 0) {
            XMPushService xMPushService = this.f19801a;
            xMPushService.a(xMPushService.new f(12, null));
        }
    }
}
