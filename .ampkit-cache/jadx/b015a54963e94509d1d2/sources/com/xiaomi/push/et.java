package com.xiaomi.push;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.push.er;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(21)
public class et implements er.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    JobScheduler f19449a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Context f480a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f481a = false;

    et(Context context) {
        this.f480a = context;
        this.f19449a = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.xiaomi.push.er.a
    /* JADX INFO: renamed from: a */
    public void mo430a() {
        this.f481a = false;
        this.f19449a.cancel(1);
    }

    void a(long j) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f480a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j);
        builder.setOverrideDeadline(j);
        builder.setRequiredNetworkType(1);
        builder.setPersisted(false);
        com.xiaomi.channel.commonutils.logger.b.c("schedule Job = " + builder.build().getId() + " in " + j);
        this.f19449a.schedule(builder.build());
    }

    @Override // com.xiaomi.push.er.a
    public void a(boolean z) {
        if (z || this.f481a) {
            long jB = fr.b();
            if (z) {
                mo430a();
                jB -= SystemClock.elapsedRealtime() % jB;
            }
            this.f481a = true;
            a(jB);
        }
    }

    @Override // com.xiaomi.push.er.a
    /* JADX INFO: renamed from: a */
    public boolean mo429a() {
        return this.f481a;
    }
}
