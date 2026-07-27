package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.m;

/* JADX INFO: loaded from: classes5.dex */
class cb implements m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService.i f19806a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f1089a;

    cb(XMPushService xMPushService, XMPushService.i iVar) {
        this.f1089a = xMPushService;
        this.f19806a = iVar;
    }

    @Override // com.xiaomi.push.service.m.a
    public void a() {
        this.f1089a.a(this.f19806a);
    }
}
