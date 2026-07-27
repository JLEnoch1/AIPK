package com.xiaomi.push.service;

import com.xiaomi.push.fw;
import com.xiaomi.push.hf;
import com.xiaomi.push.hp;
import com.xiaomi.push.hw;
import com.xiaomi.push.ib;
import com.xiaomi.push.ie;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes5.dex */
final class x extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ib f19849a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ie f1125a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f1126a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    x(int i, ie ieVar, ib ibVar, XMPushService xMPushService) {
        super(i);
        this.f1125a = ieVar;
        this.f19849a = ibVar;
        this.f1126a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "send ack message for clear push message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        try {
            hw hwVar = new hw();
            hwVar.c(hp.CancelPushMessageACK.f652a);
            hwVar.a(this.f1125a.m603a());
            hwVar.a(this.f1125a.a());
            hwVar.b(this.f1125a.b());
            hwVar.e(this.f1125a.c());
            hwVar.a(0L);
            hwVar.d("success clear push message.");
            y.a(this.f1126a, y.b(this.f19849a.b(), this.f19849a.m589a(), hwVar, hf.Notification));
        } catch (fw e) {
            com.xiaomi.channel.commonutils.logger.b.d("clear push message. " + e);
            this.f1126a.a(10, e);
        }
    }
}
