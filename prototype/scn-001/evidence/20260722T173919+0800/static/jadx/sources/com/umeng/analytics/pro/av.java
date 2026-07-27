package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMRTLog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18246a = "UMExecutor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile ScheduledThreadPoolExecutor f18247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadFactory f18248c = new ThreadFactory() { // from class: com.umeng.analytics.pro.av.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f18249a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ccg-" + this.f18249a.incrementAndGet());
        }
    };

    private static ScheduledThreadPoolExecutor a() {
        if (f18247b == null) {
            synchronized (av.class) {
                if (f18247b == null) {
                    f18247b = new ScheduledThreadPoolExecutor(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 4)), f18248c);
                    f18247b.setKeepAliveTime(3L, TimeUnit.SECONDS);
                    f18247b.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f18247b;
    }

    public static void a(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            a().schedule(runnable, j, timeUnit);
        } catch (Throwable th) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "schedule error:" + th.getMessage());
        }
    }
}
