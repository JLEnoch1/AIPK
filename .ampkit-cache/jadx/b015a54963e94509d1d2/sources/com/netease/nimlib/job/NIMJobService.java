package com.netease.nimlib.job;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import com.netease.nimlib.c;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(21)
public class NIMJobService extends JobService {
    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (c.l() || c.j() || c.k()) {
            return;
        }
        c.a("NIMJobService");
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (c.l() || c.j() || c.k()) {
            return false;
        }
        try {
            com.netease.nimlib.log.c.b.a.d("JobCore", "onStartJob " + jobParameters.getJobId());
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (c.l() || c.j() || c.k()) {
            return false;
        }
        try {
            com.netease.nimlib.log.c.b.a.d("JobCore", "onStopJob " + jobParameters.getJobId());
        } catch (Throwable unused) {
        }
        return false;
    }
}
