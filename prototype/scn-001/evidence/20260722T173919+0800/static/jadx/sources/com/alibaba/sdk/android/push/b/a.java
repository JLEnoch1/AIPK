package com.alibaba.sdk.android.push.b;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.alibaba.sdk.android.ams.common.logger.AmsLogger;
import com.alibaba.sdk.android.push.channel.KeepChannelService;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AmsLogger f3495a = AmsLogger.getLogger("MPS:KeepLiveManager");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f3496b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f3497c = null;

    private a() {
    }

    public static a a() {
        if (f3497c == null) {
            f3497c = new a();
        }
        return f3497c;
    }

    public static void a(Context context) {
        f3496b = context;
        if (f3497c == null) {
            f3497c = a();
        }
    }

    public void b() {
        if (f3496b != null) {
            f3495a.d("Check KeepChannelService");
            try {
                JobScheduler jobScheduler = (JobScheduler) f3496b.getSystemService("jobscheduler");
                for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                    if (jobInfo.getId() == 900715 && jobInfo.getService().equals(new ComponentName(f3496b.getPackageName(), KeepChannelService.class.getName()))) {
                        f3495a.d("cancel Keep Channel Service");
                        jobScheduler.cancel(jobInfo.getId());
                        return;
                    }
                }
            } catch (Throwable th) {
                f3495a.e("start KeepChannelService failed.", th);
            }
        }
    }
}
