package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
class ca extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19805a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ca(XMPushService xMPushService, int i) {
        super(i);
        this.f19805a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "prepare the mi push account.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        y.a(this.f19805a);
        if (com.xiaomi.push.bg.b(this.f19805a)) {
            this.f19805a.a(true);
        }
    }
}
