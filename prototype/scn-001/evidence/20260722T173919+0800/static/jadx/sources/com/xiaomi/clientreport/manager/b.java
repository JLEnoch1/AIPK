package com.xiaomi.clientreport.manager;

import com.xiaomi.clientreport.data.EventClientReport;

/* JADX INFO: loaded from: classes5.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ EventClientReport f19185a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ a f181a;

    b(a aVar, EventClientReport eventClientReport) {
        this.f181a = aVar;
        this.f19185a = eventClientReport;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f181a.b(this.f19185a);
    }
}
