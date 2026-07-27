package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: loaded from: classes3.dex */
public class ad extends ae {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8365b;

    @Override // com.efs.sdk.memleaksdk.monitor.internal.ae
    public boolean b() {
        if (ah.i.e > a().getForceDumpJavaHeapMaxThreshold()) {
            this.f8365b = "high watermark";
            g.d("UMonitor.HugeMem", "match: huge memory allocated detected, high memory watermark, force dump analysis!");
            return true;
        }
        if (ah.j.f8371a == 0 || r0.d - r1.d <= ai.f8379b.a(a().getForceDumpJavaHeapDeltaThreshold())) {
            return false;
        }
        this.f8365b = "delta";
        g.d("UMonitor.HugeMem", "match: huge memory allocated detected, over the delta threshold!");
        return true;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.ae
    public String d() {
        return "reason_huge_memory_" + this.f8365b;
    }
}
