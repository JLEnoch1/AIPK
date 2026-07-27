package com.bytedance.sdk.component.oq;

import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.analytics.pro.bt;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class qv {
    public static final int j = ae.j;
    public static final qv xt = new qv();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f8095a;
    private boolean ch;
    private int f;
    private volatile boolean g;
    private com.bytedance.sdk.component.oq.j.up i;
    private volatile ScheduledExecutorService kt;
    private volatile ThreadPoolExecutor mi;
    private volatile boolean s;
    private volatile ThreadPoolExecutor w;
    private com.bytedance.sdk.component.oq.j.xt x;
    public volatile boolean cw = true;
    private long m = PushUIConfig.dismissTime;
    private long ae = 20000;
    private volatile boolean tl = true;
    private boolean oq = true;
    private long qv = 100;
    private long vl = 50;
    private long jy = 1000;
    private long ws = SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL;
    private boolean az = false;
    private volatile boolean av = true;
    private boolean tj = true;
    private boolean v = true;
    private volatile boolean l = true;
    private volatile boolean p = true;
    private int r = Math.min(j, 4);
    private int up = 50;

    private qv() {
    }

    public com.bytedance.sdk.component.oq.j.up ae() {
        if (this.i == null) {
            this.i = new com.bytedance.sdk.component.oq.j.up();
        }
        return this.i;
    }

    public boolean av() {
        return this.l && ae.up();
    }

    public boolean az() {
        return this.f8095a;
    }

    public com.bytedance.sdk.component.oq.j.xt cw() {
        return this.x;
    }

    public ThreadPoolExecutor g() {
        if (this.w == null) {
            synchronized (this) {
                if (this.w == null) {
                    this.w = new com.bytedance.sdk.component.oq.cw.r(this.r, this.up, this.ae, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new oq(10, bt.at) { // from class: com.bytedance.sdk.component.oq.qv.1
                        @Override // com.bytedance.sdk.component.oq.oq
                        protected Thread j(ThreadGroup threadGroup, Runnable runnable, String str) {
                            return new Thread(threadGroup, runnable, str);
                        }
                    });
                }
            }
        }
        return this.w;
    }

    public long i() {
        return this.vl;
    }

    public ThreadPoolExecutor jy() {
        return this.g ? oq() : g();
    }

    public boolean kt() {
        return this.az;
    }

    public boolean m() {
        return this.ch;
    }

    public long mi() {
        return this.ws;
    }

    public ThreadPoolExecutor oq() {
        if (this.mi == null) {
            synchronized (this) {
                if (this.mi == null) {
                    this.mi = new com.bytedance.sdk.component.oq.cw.xt(this.r, this.up, this.m, TimeUnit.MILLISECONDS, new oq(10, "b") { // from class: com.bytedance.sdk.component.oq.qv.2
                        @Override // com.bytedance.sdk.component.oq.oq
                        protected Thread j(ThreadGroup threadGroup, Runnable runnable, String str) {
                            return new Thread(threadGroup, runnable, str);
                        }
                    });
                    if (this.p) {
                        try {
                            this.mi.allowCoreThreadTimeOut(true);
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
        return this.mi;
    }

    public int qv() {
        return this.up;
    }

    public long r() {
        return this.qv;
    }

    public int tl() {
        return this.r;
    }

    public boolean up() {
        return this.cw;
    }

    public ScheduledExecutorService vl() {
        if (this.kt == null) {
            synchronized (this) {
                if (this.kt == null) {
                    this.kt = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: com.bytedance.sdk.component.oq.qv.3
                        @Override // java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            return new Thread(runnable, qv.this.ch ? "csj-p-wp" : "csj-wp");
                        }
                    }, com.bytedance.sdk.component.oq.r.j.j);
                }
            }
        }
        return this.kt;
    }

    public long w() {
        return this.jy;
    }

    public boolean ws() {
        return this.s;
    }

    public boolean xt(int i) {
        return (this.f & i) == i;
    }

    public void cw(boolean z) {
        this.cw = z;
    }

    public void j(int i) {
        this.f = i;
    }

    public void m(boolean z) {
        this.tl = z;
    }

    public void r(boolean z) {
        this.ch = z;
    }

    public void tl(boolean z) {
        if (this.s) {
            return;
        }
        if (this.mi != null) {
            this.mi.allowCoreThreadTimeOut(z);
        }
        this.p = z;
    }

    public void up(boolean z) {
        this.g = z;
    }

    public boolean xt() {
        return this.tj;
    }

    public void cw(int i) {
        this.r = i;
        g().setCorePoolSize(i);
        oq().setCorePoolSize(i);
    }

    public boolean j() {
        return this.oq;
    }

    public void r(int i) {
        this.up = i;
        g().setMaximumPoolSize(i);
        oq().setMaximumPoolSize(i);
    }

    public void xt(boolean z) {
        this.tj = z;
    }

    public void ae(boolean z) {
        if (z) {
            tl(false);
            ae.j(false);
        }
        this.s = z;
    }

    public void j(boolean z) {
        this.oq = z;
    }

    public void xt(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor == null) {
            return;
        }
        ThreadPoolExecutor threadPoolExecutor2 = this.w;
        this.w = threadPoolExecutor;
        if (threadPoolExecutor2 == null || threadPoolExecutor2 == threadPoolExecutor) {
            return;
        }
        ((com.bytedance.sdk.component.oq.cw.r) threadPoolExecutor2).cw();
        up.j(threadPoolExecutor, threadPoolExecutor2);
    }

    public void j(com.bytedance.sdk.component.oq.j.xt xtVar) {
        this.x = xtVar;
    }

    public void cw(long j2) {
        this.jy = j2;
    }

    public void j(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor == null) {
            return;
        }
        ThreadPoolExecutor threadPoolExecutor2 = this.mi;
        this.mi = threadPoolExecutor;
        if (threadPoolExecutor2 == null || threadPoolExecutor2 == threadPoolExecutor) {
            return;
        }
        up.j(threadPoolExecutor, threadPoolExecutor2);
    }

    public void r(long j2) {
        this.ws = j2;
    }

    public void g(boolean z) {
        this.az = z;
    }

    public void xt(long j2) {
        this.vl = j2;
    }

    public void j(ScheduledExecutorService scheduledExecutorService) {
        if (scheduledExecutorService == null) {
            return;
        }
        final ScheduledExecutorService scheduledExecutorService2 = this.kt;
        this.kt = scheduledExecutorService;
        if (scheduledExecutorService2 == null || scheduledExecutorService2 == scheduledExecutorService) {
            return;
        }
        this.kt.schedule(new Runnable() { // from class: com.bytedance.sdk.component.oq.qv.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    scheduledExecutorService2.shutdown();
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.vl.cw("ThreadCenter", e);
                }
            }
        }, PushUIConfig.dismissTime, TimeUnit.MILLISECONDS);
    }

    public void j(long j2) {
        this.m = j2;
        oq().setKeepAliveTime(j2, TimeUnit.MILLISECONDS);
    }
}
