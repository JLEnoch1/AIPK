package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
class bt extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19797a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bt(XMPushService xMPushService, int i) {
        super(i);
        this.f19797a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "disconnect for service destroy.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        if (this.f19797a.f986a != null) {
            this.f19797a.f986a.b(15, (Exception) null);
            this.f19797a.f986a = null;
        }
    }
}
