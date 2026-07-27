package com.xiaomi.mipush.sdk;

/* JADX INFO: loaded from: classes5.dex */
class ab implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ NotificationClickedActivity f19209a;

    ab(NotificationClickedActivity notificationClickedActivity) {
        this.f19209a = notificationClickedActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.channel.commonutils.logger.b.m148a("clicked activity finish by timeout.");
        this.f19209a.finish();
    }
}
