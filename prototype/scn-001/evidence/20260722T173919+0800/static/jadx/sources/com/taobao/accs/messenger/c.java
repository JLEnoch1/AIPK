package com.taobao.accs.messenger;

import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f17969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f17970b;

    c(b bVar, Intent intent) {
        this.f17970b = bVar;
        this.f17969a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        MessengerService.a();
    }
}
