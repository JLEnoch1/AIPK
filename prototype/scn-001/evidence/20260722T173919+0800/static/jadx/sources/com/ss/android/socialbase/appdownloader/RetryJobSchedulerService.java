package com.ss.android.socialbase.appdownloader;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.downloader.mi;
import com.ss.android.socialbase.downloader.impls.w;
import com.ss.android.socialbase.downloader.m.j;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(21)
public class RetryJobSchedulerService extends JobService {
    static void a(cw cwVar, long j, boolean z, int i) {
        Context contextNd;
        long j2;
        mi miVarXt;
        mi miVarXt2;
        if (cwVar == null || j <= 0 || (contextNd = com.ss.android.socialbase.downloader.downloader.cw.nd()) == null) {
            return;
        }
        int i2 = 2;
        if (cwVar.qb() && (miVarXt2 = ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).xt()) != null) {
            miVarXt2.j(cwVar, 2, 3);
        }
        try {
            JobScheduler jobScheduler = (JobScheduler) contextNd.getSystemService("jobscheduler");
            if (jobScheduler == null) {
                return;
            }
            try {
                jobScheduler.cancel(cwVar.ae());
            } catch (Throwable th) {
                vl.j(th);
            }
            if (i == 0 || (z && i != 2)) {
                j = 1000;
                j2 = 0;
            } else {
                j2 = 60000 + j;
            }
            JobInfo.Builder minimumLatency = new JobInfo.Builder(cwVar.ae(), new ComponentName(contextNd.getPackageName(), RetryJobSchedulerService.class.getName())).setMinimumLatency(j);
            if (!z) {
                i2 = 1;
            }
            JobInfo.Builder requiresDeviceIdle = minimumLatency.setRequiredNetworkType(i2).setRequiresCharging(false).setRequiresDeviceIdle(false);
            if (j2 > 0) {
                requiresDeviceIdle.setOverrideDeadline(j2);
            }
            int iSchedule = jobScheduler.schedule(requiresDeviceIdle.build());
            if (iSchedule > 0 && cwVar.qb() && (miVarXt = ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).xt()) != null) {
                miVarXt.j(cwVar, 3, 3);
            }
            if (iSchedule <= 0) {
                j.r("RetrySchedulerService", "schedule err errCode = ".concat(String.valueOf(iSchedule)));
            }
        } catch (Throwable th2) {
            vl.j(th2);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        com.ss.android.socialbase.downloader.downloader.cw.j(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (com.ss.android.socialbase.downloader.downloader.cw.g()) {
            return 2;
        }
        return iOnStartCommand;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (jobParameters == null) {
            return false;
        }
        int jobId = jobParameters.getJobId();
        j.cw("RetrySchedulerService", "onStartJob, id = ".concat(String.valueOf(jobId)));
        w.j().j(jobId);
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
