package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
class ft extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f19496a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ fs f556a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ft(fs fsVar, int i, long j) {
        super(i);
        this.f556a = fsVar;
        this.f19496a = j;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "check the ping-pong." + this.f19496a;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo469a() {
        Thread.yield();
        if (!this.f556a.m462c() || this.f556a.a(this.f19496a)) {
            return;
        }
        this.f556a.f19494b.a(22, (Exception) null);
    }
}
