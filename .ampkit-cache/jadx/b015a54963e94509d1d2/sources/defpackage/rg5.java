package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class rg5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ScheduledThreadPoolExecutor f25909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile ExecutorService f25910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadFactory f25911c = new a();

    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f25912a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "Azx-" + this.f25912a.incrementAndGet());
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f25913a;

        public b(Runnable runnable) {
            this.f25913a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Runnable runnable = this.f25913a;
                if (runnable != null) {
                    runnable.run();
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public static Future<?> a(Runnable runnable) {
        try {
            if (f25910b == null) {
                synchronized (rg5.class) {
                    if (f25910b == null) {
                        f25910b = Executors.newSingleThreadExecutor(f25911c);
                    }
                }
            }
            return f25910b.submit(new b(runnable));
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static ScheduledThreadPoolExecutor b() {
        if (f25909a == null) {
            synchronized (rg5.class) {
                if (f25909a == null) {
                    f25909a = new ScheduledThreadPoolExecutor(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 4)), f25911c);
                    f25909a.setKeepAliveTime(3L, TimeUnit.SECONDS);
                    f25909a.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f25909a;
    }

    public static void c(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            b().schedule(runnable, j, timeUnit);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
