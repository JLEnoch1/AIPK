package org.android.agoo.control;

import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f24952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ BaseIntentService f24953b;

    l(BaseIntentService baseIntentService, Intent intent) {
        this.f24953b = baseIntentService;
        this.f24952a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f24953b.onHandleIntent(this.f24952a);
    }
}
