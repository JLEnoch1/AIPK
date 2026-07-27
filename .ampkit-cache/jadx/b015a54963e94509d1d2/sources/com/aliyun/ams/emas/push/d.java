package com.aliyun.ams.emas.push;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Notification f3640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Notification f3641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f3642c;

    d(c cVar, Notification notification, Notification notification2) {
        this.f3642c = cVar;
        this.f3640a = notification;
        this.f3641b = notification2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3642c.g.a(this.f3640a, this.f3641b);
    }
}
