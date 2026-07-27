package com.taobao.accs.internal;

import android.app.job.JobParameters;

/* JADX INFO: loaded from: classes5.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ JobParameters f17958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AccsJobService f17959b;

    c(AccsJobService accsJobService, JobParameters jobParameters) {
        this.f17959b = accsJobService;
        this.f17958a = jobParameters;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17959b.jobFinished(this.f17958a, false);
    }
}
