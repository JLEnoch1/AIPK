package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.service.XMPushService.f;

/* JADX INFO: loaded from: classes5.dex */
class bz extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19803a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bz(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.f19803a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        boolean zM696g = this.f19803a.m696g();
        com.xiaomi.channel.commonutils.logger.b.m148a("SuperPowerMode:" + zM696g);
        this.f19803a.e();
        if (!zM696g) {
            this.f19803a.a(true);
        } else {
            XMPushService xMPushService = this.f19803a;
            xMPushService.a(xMPushService.new f(24, null));
        }
    }
}
