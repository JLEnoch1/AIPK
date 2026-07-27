package com.xiaomi.push.service.receivers;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19842a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ NetworkStatusReceiver f1117a;

    a(NetworkStatusReceiver networkStatusReceiver, Context context) {
        this.f1117a = networkStatusReceiver;
        this.f19842a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1117a.a(this.f19842a);
    }
}
