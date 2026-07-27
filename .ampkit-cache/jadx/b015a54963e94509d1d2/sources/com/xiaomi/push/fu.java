package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
class fu extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ fs f19497a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Exception f557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f19498b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    fu(fs fsVar, int i, int i2, Exception exc) {
        super(i);
        this.f19497a = fsVar;
        this.f19498b = i2;
        this.f557a = exc;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "shutdown the connection. " + this.f19498b + ", " + this.f557a;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        this.f19497a.f19494b.a(this.f19498b, this.f557a);
    }
}
