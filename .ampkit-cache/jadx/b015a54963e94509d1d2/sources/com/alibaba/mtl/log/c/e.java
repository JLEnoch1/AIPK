package com.alibaba.mtl.log.c;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f3268a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ScheduledExecutorService f62a;
    private static final AtomicInteger f = new AtomicInteger();

    static class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "TaskExecutor:" + e.f.getAndIncrement());
        }
    }

    e() {
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static synchronized ScheduledExecutorService m36a() {
        if (f62a == null) {
            f62a = Executors.newScheduledThreadPool(1, new a());
        }
        return f62a;
    }

    public static synchronized e a() {
        if (f3268a == null) {
            f3268a = new e();
        }
        return f3268a;
    }

    public final ScheduledFuture a(ScheduledFuture scheduledFuture, Runnable runnable, long j) {
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            scheduledFuture.cancel(true);
        }
        return m36a().schedule(runnable, j, TimeUnit.MILLISECONDS);
    }
}
