package com.umeng.crash;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ScheduledThreadPoolExecutor f18860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadFactory f18861b = new ThreadFactory() { // from class: com.umeng.crash.b.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f18862a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "UCrash #" + this.f18862a.addAndGet(1));
        }
    };

    b() {
    }

    private static ScheduledThreadPoolExecutor a() {
        if (f18860a == null) {
            synchronized (b.class) {
                if (f18860a == null) {
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, f18861b);
                    f18860a = scheduledThreadPoolExecutor;
                    scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f18860a;
    }

    public static void b(Runnable runnable) {
        try {
            a().schedule(runnable, 3L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            UCrash.a().a("UCrash.Executor", "schedule", th);
        }
    }

    public static void a(Runnable runnable) {
        try {
            a().execute(runnable);
        } catch (Throwable th) {
            UCrash.a().a("UCrash.Executor", "execute", th);
        }
    }
}
