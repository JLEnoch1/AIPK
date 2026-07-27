package com.aliyun.ams.emas.push;

import android.app.Notification;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ IAgooPushConfig f3637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f3638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Map f3639c;
    final /* synthetic */ String d;
    final /* synthetic */ boolean e;
    final /* synthetic */ Handler f;
    final /* synthetic */ g g;

    c(IAgooPushConfig iAgooPushConfig, Context context, Map map, String str, boolean z, Handler handler, g gVar) {
        this.f3637a = iAgooPushConfig;
        this.f3638b = context;
        this.f3639c = map;
        this.d = str;
        this.e = z;
        this.f = handler;
        this.g = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Notification notificationCustomNotificationUI = this.f3637a.customNotificationUI(this.f3638b, this.f3639c);
        Notification notificationCustomSummaryNotification = (!TextUtils.isEmpty(this.d) || this.e) ? this.f3637a.customSummaryNotification(this.f3638b, this.f3639c) : null;
        Handler handler = this.f;
        if (handler != null) {
            handler.post(new d(this, notificationCustomNotificationUI, notificationCustomSummaryNotification));
        } else {
            this.g.a(notificationCustomNotificationUI, notificationCustomSummaryNotification);
        }
    }
}
