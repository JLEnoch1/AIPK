package com.xiaomi.clientreport.manager;

import com.xiaomi.clientreport.data.PerfClientReport;

/* JADX INFO: loaded from: classes5.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ PerfClientReport f19186a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ a f182a;

    c(a aVar, PerfClientReport perfClientReport) {
        this.f182a = aVar;
        this.f19186a = perfClientReport;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f182a.b(this.f19186a);
    }
}
