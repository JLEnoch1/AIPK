package com.netease.nimlib.network;

import com.netease.nimlib.network.d;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduledExecutorService f15837a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f15838b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f15839c = null;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread b(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("NetworkChecker_ScheduledThreadPool");
        return thread;
    }

    private boolean e() {
        c cVar = this.f15839c;
        return cVar != null && cVar.a();
    }

    public void a(int i, String str, int i2, String str2, int i3, int i4, b bVar) {
        try {
            if (e()) {
                return;
            }
            b();
            if (i <= 3) {
                i = 3;
            }
            this.f15839c = new c(str, i2, str2, i3, i4, bVar);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: d05
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return d.b(runnable);
                }
            });
            this.f15837a = scheduledThreadPoolExecutor;
            scheduledThreadPoolExecutor.scheduleWithFixedDelay(this.f15839c, 0L, i, TimeUnit.SECONDS);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkChecker", "startSchedule error", th);
        }
    }

    public void c() {
        try {
            ExecutorService executorService = this.f15838b;
            if (executorService != null) {
                executorService.shutdown();
                this.f15838b = null;
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkChecker", "stopOnce error", th);
        }
    }

    public void d() {
        b();
        c();
    }

    public void b() {
        try {
            if (this.f15837a != null) {
                c cVar = this.f15839c;
                if (cVar != null) {
                    cVar.b();
                }
                this.f15837a.shutdown();
                this.f15837a = null;
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkChecker", "stopSchedule error", th);
        }
    }

    public boolean a() {
        if (this.f15837a != null) {
            return !r0.isShutdown();
        }
        return false;
    }

    public void a(String str, int i, String str2, int i2, int i3, b bVar) {
        try {
            ExecutorService executorService = this.f15838b;
            if (executorService == null || executorService.isShutdown()) {
                this.f15838b = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(3), new ThreadFactory() { // from class: s05
                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        return d.a(runnable);
                    }
                }, new ThreadPoolExecutor.DiscardOldestPolicy());
            }
            this.f15838b.execute(new c(str, i, str2, i2, i3, bVar));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("NetworkChecker", "startOnce error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("NetworkChecker_SingleThreadPool");
        return thread;
    }
}
