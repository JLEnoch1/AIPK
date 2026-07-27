package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.service.XMPushService.f;

/* JADX INFO: loaded from: classes5.dex */
class by extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ XMPushService f19802a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    by(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.f19802a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        boolean zM695f = this.f19802a.m695f();
        com.xiaomi.channel.commonutils.logger.b.m148a("ExtremePowerMode:" + zM695f);
        if (!zM695f) {
            this.f19802a.a(true);
        } else {
            XMPushService xMPushService = this.f19802a;
            xMPushService.a(xMPushService.new f(23, null));
        }
    }
}
