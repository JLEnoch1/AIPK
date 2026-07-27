package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.xiaomi.push.er;

/* JADX INFO: loaded from: classes5.dex */
public class XMJobService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Service f19702a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private IBinder f980a = null;

    @TargetApi(21)
    static class a extends JobService {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Binder f19703a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Handler f981a;

        /* JADX INFO: renamed from: com.xiaomi.push.service.XMJobService$a$a, reason: collision with other inner class name */
        private static class HandlerC0664a extends Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            JobService f19704a;

            HandlerC0664a(JobService jobService) {
                super(jobService.getMainLooper());
                this.f19704a = jobService;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1) {
                    return;
                }
                JobParameters jobParameters = (JobParameters) message.obj;
                com.xiaomi.channel.commonutils.logger.b.m148a("Job finished " + jobParameters.getJobId());
                this.f19704a.jobFinished(jobParameters, false);
                if (jobParameters.getJobId() == 1) {
                    er.a(false);
                }
            }
        }

        a(Service service) {
            this.f19703a = null;
            this.f19703a = (Binder) com.xiaomi.push.bh.a((Object) this, "onBind", new Intent());
            com.xiaomi.push.bh.a((Object) this, "attachBaseContext", service);
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Job started " + jobParameters.getJobId());
            Intent intent = new Intent(this, (Class<?>) XMPushService.class);
            intent.setAction("com.xiaomi.push.timer");
            intent.setPackage(getPackageName());
            startService(intent);
            if (this.f981a == null) {
                this.f981a = new HandlerC0664a(this);
            }
            Handler handler = this.f981a;
            handler.sendMessage(Message.obtain(handler, 1, jobParameters));
            return true;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Job stop " + jobParameters.getJobId());
            return false;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder iBinder = this.f980a;
        return iBinder != null ? iBinder : new Binder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f980a = new a(this).f19703a;
        f19702a = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f19702a = null;
    }
}
