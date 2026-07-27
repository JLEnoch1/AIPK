package com.taobao.accs.data;

import com.taobao.accs.ut.monitor.TrafficsMonitor;

/* JADX INFO: loaded from: classes5.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f17939a;

    f(d dVar) {
        this.f17939a = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        TrafficsMonitor trafficsMonitor = this.f17939a.f17936c;
        if (trafficsMonitor != null) {
            trafficsMonitor.a();
        }
    }
}
