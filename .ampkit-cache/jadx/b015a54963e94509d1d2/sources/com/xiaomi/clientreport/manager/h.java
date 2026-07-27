package com.xiaomi.clientreport.manager;

import com.xiaomi.push.bn;

/* JADX INFO: loaded from: classes5.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f19191a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ bn f183a;

    h(a aVar, bn bnVar) {
        this.f19191a = aVar;
        this.f183a = bnVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f183a.run();
    }
}
