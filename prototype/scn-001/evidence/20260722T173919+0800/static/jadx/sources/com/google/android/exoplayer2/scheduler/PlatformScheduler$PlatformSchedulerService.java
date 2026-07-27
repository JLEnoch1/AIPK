package com.google.android.exoplayer2.scheduler;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.PersistableBundle;
import defpackage.mf;
import defpackage.p54;
import defpackage.yy1;

/* JADX INFO: loaded from: classes3.dex */
public final class PlatformScheduler$PlatformSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        PersistableBundle extras = jobParameters.getExtras();
        int iB = new Requirements(extras.getInt("requirements")).b(this);
        if (iB == 0) {
            p54.Z0(this, new Intent((String) mf.e(extras.getString("service_action"))).setPackage((String) mf.e(extras.getString("service_package"))));
            return false;
        }
        yy1.i("PlatformScheduler", "Requirements not met: " + iB);
        jobFinished(jobParameters, true);
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
