package com.netease.nimlib.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.c;
import com.netease.nimlib.l.a.c;
import com.netease.nimlib.l.e;
import com.netease.nimlib.o.aa;
import com.netease.nimlib.o.n;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;

/* JADX INFO: loaded from: classes4.dex */
public class ResponseService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16633a;

    public static void a(Context context) {
        if (context == null) {
            com.netease.nimlib.log.c.b.a.O("Push awake UI by Service failed, as context is null");
            return;
        }
        if (!n.a(context, ResponseService.class)) {
            com.netease.nimlib.log.c.b.a.O("Push awake UI by Service failed, as AndroidManifest.xml has not configured");
        }
        Intent intent = new Intent(context, (Class<?>) ResponseService.class);
        try {
            if (aa.a(context)) {
                com.netease.nimlib.log.c.b.a.O("android 12 can not startForegroundService in background");
            } else if (aa.b(context)) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.O("Push awake UI Exception = " + th);
        }
    }

    public static int b(Context context) {
        int i;
        StatusBarNotificationConfig statusBarNotificationConfig = c.f().statusBarNotificationConfig;
        return (statusBarNotificationConfig == null || (i = statusBarNotificationConfig.notificationSmallIconId) == 0) ? context.getApplicationInfo().icon : i;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        a();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        try {
            a();
            i.a().i();
        } catch (Throwable unused) {
        }
        this.f16633a = false;
        return super.onStartCommand(intent, i, i2);
    }

    private void a() {
        if (!aa.b(this) || this.f16633a) {
            com.netease.nimlib.log.c.b.a.d("ResponseService", String.format("callStartForeground %s %s", Boolean.valueOf(!aa.b(this)), Boolean.valueOf(this.f16633a)));
            return;
        }
        com.netease.nimlib.log.c.b.a.d("ResponseService", "callStartForeground");
        try {
            e.e(this);
            startForeground(10001, new c.d(this, e.d(this)).a(b(this)).a());
            com.netease.nimlib.c.b.a.a(this).postDelayed(new Runnable() { // from class: com.netease.nimlib.service.ResponseService.1
                @Override // java.lang.Runnable
                public void run() {
                    ResponseService.this.stopForeground(true);
                }
            }, 1000L);
            this.f16633a = true;
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("ResponseService", "callStartForeground", th);
        }
    }
}
