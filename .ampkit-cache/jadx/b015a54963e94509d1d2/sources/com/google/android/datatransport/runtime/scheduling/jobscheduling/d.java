package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JobInfoSchedulerService f9262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JobParameters f9263b;

    private d(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        this.f9262a = jobInfoSchedulerService;
        this.f9263b = jobParameters;
    }

    public static Runnable a(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        return new d(jobInfoSchedulerService, jobParameters);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9262a.jobFinished(this.f9263b, false);
    }
}
