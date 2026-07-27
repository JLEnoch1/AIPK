package com.taobao.accs.data;

import com.taobao.accs.ut.monitor.TrafficsMonitor;

/* JADX INFO: loaded from: classes5.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TrafficsMonitor.a f17937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f17938b;

    e(d dVar, TrafficsMonitor.a aVar) {
        this.f17938b = dVar;
        this.f17937a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        TrafficsMonitor trafficsMonitor = this.f17938b.f17936c;
        if (trafficsMonitor != null) {
            trafficsMonitor.a(this.f17937a);
        }
    }
}
