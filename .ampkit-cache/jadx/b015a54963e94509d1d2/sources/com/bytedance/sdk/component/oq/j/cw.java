package com.bytedance.sdk.component.oq.j;

import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.oq.qv;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements Comparable<cw>, Runnable {
    public static final AtomicInteger j = new AtomicInteger(0);
    public static boolean xt = false;
    public final Runnable cw;
    private m r;
    private long tl;
    private boolean up = true;
    private boolean m = true;
    private final long ae = System.currentTimeMillis();
    private int g = 0;
    private int oq = 0;

    public cw(Runnable runnable) {
        this.cw = runnable;
    }

    private void cw(boolean z) {
        m mVar = this.r;
        if (mVar != null) {
            mVar.j(this, z);
        }
    }

    public void j(m mVar) {
        this.r = mVar;
    }

    public int r() {
        return this.g;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(13:4|42|5|6|11|(1:13)(1:14)|15|(1:19)|40|20|21|24|(1:26)(2:27|(2:31|(2:33|34)(3:(1:36)(1:37)|38|39))(1:44)))(1:9)|10|11|(0)(0)|15|(2:17|19)|40|20|21|24|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        r2 = false;
        com.bytedance.sdk.component.utils.vl.xt("BizRunnable", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        g gVar;
        int i;
        boolean zKt;
        int i2;
        long j2;
        long j3;
        int activeCount;
        int i3;
        Thread threadCurrentThread = Thread.currentThread();
        int priority = threadCurrentThread.getPriority();
        Runnable runnable = this.cw;
        if (runnable instanceof g) {
            gVar = (g) runnable;
            int iMin = Math.min(gVar.getPriority(), 10);
            try {
                threadCurrentThread.setPriority(iMin);
                i = iMin;
            } catch (Throwable th) {
                vl.xt("BizRunnable", th);
                i = priority;
            }
            qv qvVar = qv.xt;
            zKt = qvVar.kt();
            if (zKt) {
                i2 = i;
                j2 = 0;
                j3 = 0;
                activeCount = 0;
                i3 = 0;
            } else {
                activeCount = qvVar.g().getActiveCount();
                int activeCount2 = qvVar.oq().getActiveCount();
                long jCurrentTimeMillis = System.currentTimeMillis();
                i2 = i;
                j3 = jCurrentTimeMillis;
                j2 = (jCurrentTimeMillis - this.tl) - this.ae;
                i3 = activeCount2;
            }
            this.cw.run();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - j3;
            if (!this.up && this.g == 2) {
                j.decrementAndGet();
            }
            threadCurrentThread.setPriority(priority);
            boolean z = false;
            cw(z);
            if (zKt) {
                return;
            }
            if (j(j2) || jCurrentTimeMillis2 > qv.xt.mi()) {
                com.bytedance.sdk.component.r.cw cwVar = (com.bytedance.sdk.component.r.cw) AutoService.j(com.bytedance.sdk.component.r.cw.class);
                if (cwVar == null) {
                    vl.xt("BizRunnable", "IEvent service is null");
                    return;
                } else {
                    j(j2, jCurrentTimeMillis2, gVar != null ? gVar.getName() : this.cw.getClass().getName(), i2, activeCount, i3, cwVar);
                    return;
                }
            }
            return;
        }
        gVar = null;
        i = priority;
        qv qvVar2 = qv.xt;
        zKt = qvVar2.kt();
        if (zKt) {
        }
        this.cw.run();
        long jCurrentTimeMillis22 = System.currentTimeMillis() - j3;
        if (!this.up) {
            j.decrementAndGet();
        }
        threadCurrentThread.setPriority(priority);
        boolean z2 = false;
        cw(z2);
        if (zKt) {
        }
    }

    public void xt() {
        this.tl = System.currentTimeMillis() - this.ae;
    }

    Runnable j() {
        return this.cw;
    }

    public void xt(boolean z) {
        this.m = z;
    }

    private boolean j(long j2) {
        return this.oq == 1 ? j2 > qv.xt.i() : j2 > qv.xt.w();
    }

    public boolean cw() {
        return this.m;
    }

    private void j(long j2, long j3, String str, int i, int i2, int i3, com.bytedance.sdk.component.r.cw cwVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("create_time", this.ae);
            jSONObject.put("is_wrap", this.cw instanceof cw);
            jSONObject.put("is_oom", xt);
            jSONObject.put("pool_wait_time", j2);
            jSONObject.put(RemoteMessageConst.Notification.PRIORITY, i);
            jSONObject.put("wait_in_queue", this.tl);
            jSONObject.put("pool_type", this.g);
            jSONObject.put("origin_pool_type", this.oq);
            jSONObject.put("run_cost", j3);
            jSONObject.put("task_name", str);
            jSONObject.put(CrashHianalyticsData.THREAD_NAME, Thread.currentThread().getName());
            qv qvVar = qv.xt;
            jSONObject.put("little_active_count", i2);
            jSONObject.put("big_active_count", i3);
            jSONObject.put("is_crash", qvVar.ws());
            jSONObject.put("auto_size", com.bytedance.sdk.component.oq.ae.up());
            jSONObject.put("pri_task_in_little", j.get());
            jSONObject.put("core_count", qvVar.tl());
            jSONObject.put("max_pool_size", qvVar.qv());
            jSONObject.put("use_little_pool", qvVar.av());
        } catch (Exception unused) {
        }
        cwVar.j("task_run_cost", jSONObject);
    }

    public cw(Runnable runnable, m mVar) {
        this.cw = runnable;
        this.r = mVar;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(cw cwVar) {
        Class<?> cls = this.cw.getClass();
        Class<?> cls2 = cwVar.cw.getClass();
        if (!cls.isAssignableFrom(cls2) && !cls2.isAssignableFrom(cls)) {
            return 0;
        }
        Runnable runnable = this.cw;
        if (!(runnable instanceof Comparable)) {
            return 0;
        }
        Runnable runnable2 = cwVar.cw;
        if (runnable2 instanceof Comparable) {
            return ((Comparable) runnable).compareTo(runnable2);
        }
        return 0;
    }

    public void j(boolean z) {
        this.up = z;
    }

    public void j(int i) {
        int i2 = this.g;
        if (i2 == 0) {
            this.oq = i;
        } else {
            this.oq = i2;
        }
        this.g = i;
    }
}
