package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
class gt extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ gs f19545a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    gt(gs gsVar, int i) {
        super(i);
        this.f19545a = gsVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "Handling bind stats";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        this.f19545a.c();
    }
}
