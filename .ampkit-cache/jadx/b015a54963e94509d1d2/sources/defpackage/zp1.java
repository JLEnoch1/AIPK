package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(api = 21)
public class zp1 implements qg4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f28751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zp0 f28752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SchedulerConfig f28753c;

    public zp1(Context context, zp0 zp0Var, SchedulerConfig schedulerConfig) {
        this.f28751a = context;
        this.f28752b = zp0Var;
        this.f28753c = schedulerConfig;
    }

    private boolean d(JobScheduler jobScheduler, int i, int i2) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i3 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i) {
                return i3 >= i2;
            }
        }
        return false;
    }

    @Override // defpackage.qg4
    public void a(k04 k04Var, int i) {
        b(k04Var, i, false);
    }

    @Override // defpackage.qg4
    public void b(k04 k04Var, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.f28751a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f28751a.getSystemService("jobscheduler");
        int iC = c(k04Var);
        if (!z && d(jobScheduler, iC, i)) {
            tz1.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", k04Var);
            return;
        }
        long jG0 = this.f28752b.g0(k04Var);
        JobInfo.Builder builderC = this.f28753c.c(new JobInfo.Builder(iC, componentName), k04Var.d(), jG0, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", k04Var.b());
        persistableBundle.putInt(RemoteMessageConst.Notification.PRIORITY, q03.a(k04Var.d()));
        if (k04Var.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(k04Var.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        tz1.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", k04Var, Integer.valueOf(iC), Long.valueOf(this.f28753c.g(k04Var.d(), jG0, i)), Long.valueOf(jG0), Integer.valueOf(i));
        jobScheduler.schedule(builderC.build());
    }

    @VisibleForTesting
    int c(k04 k04Var) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f28751a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(k04Var.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(q03.a(k04Var.d())).array());
        if (k04Var.c() != null) {
            adler32.update(k04Var.c());
        }
        return (int) adler32.getValue();
    }
}
