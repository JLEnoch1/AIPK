package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class ac extends ae {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f8363b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8364c = 0;

    @Override // com.efs.sdk.memleaksdk.monitor.internal.ae
    public boolean b() {
        float f = ah.i.e;
        if (f <= a().getHeapThreshold() || f < this.f8363b - 0.05f) {
            c();
        } else {
            int i = this.f8364c + 1;
            this.f8364c = i;
            Locale locale = Locale.US;
            ai aiVar = ai.f8378a;
            g.c("UMonitor.Heap", String.format(locale, "match overThresholdCount: %d, heapRatio: %f, used: %fMB, max: %fMB", Integer.valueOf(i), Float.valueOf(f), Float.valueOf(aiVar.b(ah.i.d)), Float.valueOf(aiVar.b(ah.i.f8371a))));
        }
        this.f8363b = f;
        return this.f8364c >= a().getMaxOverThresholdCount();
    }

    public void c() {
        this.f8363b = 0.0f;
        this.f8364c = 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.ae
    public String d() {
        return "reason_heap_memory";
    }
}
