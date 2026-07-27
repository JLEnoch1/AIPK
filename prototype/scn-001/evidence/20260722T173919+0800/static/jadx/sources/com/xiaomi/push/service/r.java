package com.xiaomi.push.service;

import com.xiaomi.push.fw;
import com.xiaomi.push.ib;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
final class r extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ib f19838a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f1112a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    r(int i, XMPushService xMPushService, ib ibVar) {
        super(i);
        this.f1112a = xMPushService;
        this.f19838a = ibVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send app absent message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        try {
            y.a(this.f1112a, y.a(this.f19838a.b(), this.f19838a.m589a()));
        } catch (fw e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            this.f1112a.a(10, e);
        }
    }
}
