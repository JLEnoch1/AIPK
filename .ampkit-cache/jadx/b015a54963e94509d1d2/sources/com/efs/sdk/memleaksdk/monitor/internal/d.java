package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f8777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile ScheduledThreadPoolExecutor f8778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadFactory f8779c;

    static {
        HandlerThread handlerThread = new HandlerThread("UMonitor Loop");
        handlerThread.start();
        f8777a = new Handler(handlerThread.getLooper());
        f8779c = new ThreadFactory() { // from class: com.efs.sdk.memleaksdk.monitor.internal.d.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final AtomicInteger f8780a = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "UMonitor #" + this.f8780a.addAndGet(1));
            }
        };
    }

    public static Handler a() {
        return f8777a;
    }

    private static ScheduledThreadPoolExecutor b() {
        if (f8778b == null) {
            synchronized (d.class) {
                if (f8778b == null) {
                    f8778b = new ScheduledThreadPoolExecutor(2, f8779c);
                    f8778b.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f8778b;
    }

    public static void a(Runnable runnable, long j) {
        try {
            b().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            g.b("UMonitor.Executor", "schedule", th);
        }
    }
}
