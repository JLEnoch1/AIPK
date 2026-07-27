package com.xiaomi.push.service;

import com.xiaomi.push.fa;
import com.xiaomi.push.fq;
import com.xiaomi.push.gc;
import com.xiaomi.push.service.XMPushService.c;
import com.xiaomi.push.service.XMPushService.k;

/* JADX INFO: loaded from: classes5.dex */
class br implements fq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19795a;

    br(XMPushService xMPushService) {
        this.f19795a = xMPushService;
    }

    @Override // com.xiaomi.push.fq
    public void a(fa faVar) {
        XMPushService xMPushService = this.f19795a;
        xMPushService.a(xMPushService.new c(faVar));
    }

    @Override // com.xiaomi.push.fq
    public void a(gc gcVar) {
        XMPushService xMPushService = this.f19795a;
        xMPushService.a(xMPushService.new k(gcVar));
    }
}
