package com.taobao.accs.messenger;

import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f17977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f17978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ e f17979c;

    f(e eVar, String str, Intent intent) {
        this.f17979c = eVar;
        this.f17977a = str;
        this.f17978b = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17979c.b(this.f17977a, this.f17978b);
    }
}
