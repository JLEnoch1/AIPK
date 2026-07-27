package com.xiaomi.clientreport.manager;

import com.xiaomi.push.bo;

/* JADX INFO: loaded from: classes5.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f19192a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ bo f184a;

    i(a aVar, bo boVar) {
        this.f19192a = aVar;
        this.f184a = boVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f184a.run();
    }
}
