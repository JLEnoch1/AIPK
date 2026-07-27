package com.bytedance.sdk.component.oq.r;

import com.bytedance.sdk.component.oq.qv;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class r extends j {
    public r(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, new com.bytedance.sdk.component.oq.j.j(blockingQueue), new com.bytedance.sdk.component.oq.j.r(threadFactory, 2));
        j();
    }

    private void j() {
        if (qv.xt.up()) {
            if (!allowsCoreThreadTimeOut()) {
                setKeepAliveTime(j(20L), TimeUnit.SECONDS);
                try {
                    super.allowCoreThreadTimeOut(true);
                } catch (Throwable unused) {
                }
            }
            com.bytedance.sdk.component.oq.r.j.j(this);
        }
    }

    private ExecutorService xt() {
        com.bytedance.sdk.component.oq.r rVar = com.bytedance.sdk.component.oq.r.j;
        return rVar.j("PThreadPoolExecutor", rVar.j(getQueue()));
    }

    @Override // com.bytedance.sdk.component.oq.r.j, java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public void allowCoreThreadTimeOut(boolean z) {
    }

    @Override // com.bytedance.sdk.component.oq.r.j, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor, com.bytedance.sdk.component.oq.xt
    public void execute(Runnable runnable) {
        if (!qv.xt.up()) {
            super.execute(runnable);
            return;
        }
        try {
            super.execute(runnable);
        } catch (OutOfMemoryError e) {
            ExecutorService executorServiceXt = xt();
            if (executorServiceXt == null) {
                throw e;
            }
            executorServiceXt.execute(runnable);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void finalize() {
        super.finalize();
        shutdown();
        com.bytedance.sdk.component.oq.r.j.xt(this);
    }

    @Override // com.bytedance.sdk.component.oq.r.j, java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public void setThreadFactory(ThreadFactory threadFactory) {
        super.setThreadFactory(new com.bytedance.sdk.component.oq.j.r(threadFactory, 2));
    }

    @Override // com.bytedance.sdk.component.oq.r.j, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public void shutdown() {
        super.shutdown();
        com.bytedance.sdk.component.oq.r.j.xt(this);
    }

    @Override // com.bytedance.sdk.component.oq.r.j, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public List shutdownNow() {
        com.bytedance.sdk.component.oq.r.j.xt(this);
        return super.shutdownNow();
    }

    @Override // com.bytedance.sdk.component.oq.r.j, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public <T> Future<T> submit(Callable<T> callable) {
        if (!qv.xt.up()) {
            return super.submit(callable);
        }
        try {
            return super.submit(callable);
        } catch (OutOfMemoryError e) {
            ExecutorService executorServiceXt = xt();
            if (executorServiceXt != null) {
                return executorServiceXt.submit(callable);
            }
            throw e;
        }
    }

    public r(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, new com.bytedance.sdk.component.oq.j.j(blockingQueue), new com.bytedance.sdk.component.oq.j.r(threadFactory, 2), rejectedExecutionHandler);
        j();
    }

    private long j(long j) {
        long jMin = Math.min(j, getKeepAliveTime(TimeUnit.SECONDS));
        if (jMin > 1) {
            return jMin;
        }
        return 1L;
    }

    @Override // com.bytedance.sdk.component.oq.r.j, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public <T> Future<T> submit(Runnable runnable, T t) {
        if (qv.xt.up()) {
            try {
                return super.submit(runnable, t);
            } catch (OutOfMemoryError e) {
                ExecutorService executorServiceXt = xt();
                if (executorServiceXt != null) {
                    return executorServiceXt.submit(runnable, t);
                }
                throw e;
            }
        }
        return super.submit(runnable, t);
    }

    @Override // com.bytedance.sdk.component.oq.r.j, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public Future submit(Runnable runnable) {
        if (qv.xt.up()) {
            try {
                return super.submit(runnable);
            } catch (OutOfMemoryError e) {
                ExecutorService executorServiceXt = xt();
                if (executorServiceXt != null) {
                    return executorServiceXt.submit(runnable);
                }
                throw e;
            }
        }
        return super.submit(runnable);
    }
}
