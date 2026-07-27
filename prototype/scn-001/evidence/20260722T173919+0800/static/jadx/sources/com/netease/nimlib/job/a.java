package com.netease.nimlib.job;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.netease.nimlib.c;
import com.netease.nimlib.o.n;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(21)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f15285a;

    /* JADX INFO: renamed from: com.netease.nimlib.job.a$a, reason: collision with other inner class name */
    static class C0550a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f15286a = new a();
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f15288b;

        private b() {
            this.f15287a = false;
            this.f15288b = false;
        }

        public boolean a(Context context) {
            if (this.f15287a) {
                return this.f15288b;
            }
            boolean zA = n.a(context, a.b());
            this.f15288b = zA;
            this.f15287a = true;
            return zA;
        }
    }

    public static a a() {
        return C0550a.f15286a;
    }

    private void c(Context context) throws Exception {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null) {
            return;
        }
        List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
        if (!allPendingJobs.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("pending job ids=[");
            Iterator<JobInfo> it = allPendingJobs.iterator();
            while (it.hasNext()) {
                sb.append(it.next().getId());
                sb.append(";");
            }
            sb.append("]");
            com.netease.nimlib.log.c.b.a.c("JobCore", sb.toString());
        }
        for (JobInfo jobInfo : d(context)) {
            int iSchedule = jobScheduler.schedule(jobInfo);
            if (iSchedule > 0) {
                com.netease.nimlib.log.c.b.a.d("JobCore", "schedule job success, job id=" + jobInfo.getId());
            } else {
                com.netease.nimlib.log.c.b.a.f("JobCore", "schedule job failed, job id=" + jobInfo.getId() + ", error code=" + iSchedule);
            }
        }
    }

    private JobInfo[] d(Context context) {
        ComponentName componentName = new ComponentName(context, b());
        JobInfo.Builder builder = new JobInfo.Builder(0, componentName);
        builder.setPeriodic(180000L);
        JobInfo.Builder builder2 = new JobInfo.Builder(1, componentName);
        builder2.setRequiredNetworkType(1);
        builder2.setPeriodic(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        JobInfo.Builder builder3 = new JobInfo.Builder(2, componentName);
        builder3.setRequiresCharging(true);
        builder3.setOverrideDeadline(1200000L);
        return new JobInfo[]{builder.build(), builder2.build(), builder3.build()};
    }

    private void e(Context context) {
        JobScheduler jobScheduler;
        if (this.f15285a.a(context) && (jobScheduler = (JobScheduler) context.getSystemService("jobscheduler")) != null) {
            jobScheduler.cancel(0);
            jobScheduler.cancel(1);
            jobScheduler.cancel(2);
            com.netease.nimlib.log.c.b.a.d("JobCore", "cancel all scheduled jobs");
        }
    }

    public void b(Context context) {
        if (c.l() || c.j() || c.k() || c.n()) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("JobCore", "job core shutdown");
        try {
            e(context);
        } catch (Exception e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.f("JobCore", "job core shutdown failed, e=" + e.getMessage());
        }
    }

    private a() {
        this.f15285a = new b();
    }

    public void a(Context context) {
        if (c.l() || c.j() || c.k() || c.n()) {
            return;
        }
        try {
            if (this.f15285a.a(context)) {
                c(context);
                com.netease.nimlib.log.c.b.a.d("JobCore", "job core startup success");
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.f("JobCore", "job core startup failed, e=" + e.getMessage());
        }
    }

    public static Class<NIMJobService> b() {
        return NIMJobService.class;
    }
}
