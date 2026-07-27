package defpackage;

import io.sentry.SentryLevel;
import io.sentry.transport.ReusableCountLatch;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
final class h33 extends ThreadPoolExecutor {
    private static final long f = b90.h(2000);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private gf3 f21734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mf1 f21735c;
    private final hf3 d;
    private final ReusableCountLatch e;

    static final class a<T> implements Future<T> {
        a() {
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            return true;
        }

        @Override // java.util.concurrent.Future
        public T get() {
            throw new CancellationException();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return true;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return true;
        }

        @Override // java.util.concurrent.Future
        public T get(long j, TimeUnit timeUnit) {
            throw new CancellationException();
        }
    }

    public h33(int i, int i2, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler, mf1 mf1Var, hf3 hf3Var) {
        super(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler);
        this.f21734b = null;
        this.e = new ReusableCountLatch();
        this.f21733a = i2;
        this.f21735c = mf1Var;
        this.d = hf3Var;
    }

    public boolean a() {
        gf3 gf3Var = this.f21734b;
        return gf3Var != null && this.d.now().c(gf3Var) < f;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        try {
            super.afterExecute(runnable, th);
        } finally {
            this.e.a();
        }
    }

    public boolean b() {
        return this.e.b() < this.f21733a;
    }

    void c(long j) {
        try {
            this.e.d(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            this.f21735c.b(SentryLevel.ERROR, "Failed to wait till idle", e);
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        if (b()) {
            this.e.c();
            return super.submit(runnable);
        }
        this.f21734b = this.d.now();
        this.f21735c.c(SentryLevel.WARNING, "Submit cancelled", new Object[0]);
        return new a();
    }
}
