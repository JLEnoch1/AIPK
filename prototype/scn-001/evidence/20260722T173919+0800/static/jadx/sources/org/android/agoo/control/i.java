package org.android.agoo.control;

import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f24948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f24949b;

    i(h hVar, Intent intent) {
        this.f24949b = hVar;
        this.f24948a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f24949b.f24947a.onHandleIntent(this.f24948a);
    }
}
