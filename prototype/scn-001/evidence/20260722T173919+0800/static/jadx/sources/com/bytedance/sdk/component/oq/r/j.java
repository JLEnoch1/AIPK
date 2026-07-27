package com.bytedance.sdk.component.oq.r;

import com.bytedance.sdk.component.oq.j.m;
import com.bytedance.sdk.component.oq.qv;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class j extends ThreadPoolExecutor implements com.bytedance.sdk.component.oq.xt {
    public static final RejectedExecutionHandler j = new RejectedExecutionHandler() { // from class: com.bytedance.sdk.component.oq.r.j.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (threadPoolExecutor != null && (threadPoolExecutor instanceof ScheduledThreadPoolExecutor) && threadPoolExecutor.getCorePoolSize() == 1) {
                qv qvVar = qv.xt;
                ScheduledExecutorService scheduledExecutorServiceVl = qvVar.vl();
                if (scheduledExecutorServiceVl.isShutdown() || scheduledExecutorServiceVl.isTerminated()) {
                    qvVar.g().execute(runnable);
                } else {
                    scheduledExecutorServiceVl.execute(runnable);
                }
            } else {
                qv.xt.g().execute(runnable);
            }
            qv.xt.ae();
        }
    };
    private com.bytedance.sdk.component.oq.xt xt;

    public j(int i, int i2, long j2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        this(i, i2, j2, timeUnit, blockingQueue, threadFactory, j);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public void allowCoreThreadTimeOut(boolean z) {
        this.xt.allowCoreThreadTimeOut(z);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public boolean allowsCoreThreadTimeOut() {
        return this.xt.allowsCoreThreadTimeOut();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public boolean awaitTermination(long j2, TimeUnit timeUnit) throws InterruptedException {
        return this.xt.awaitTermination(j2, timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor, com.bytedance.sdk.component.oq.xt
    public void execute(Runnable runnable) {
        this.xt.execute(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public int getActiveCount() {
        return this.xt.getActiveCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public long getCompletedTaskCount() {
        return this.xt.getCompletedTaskCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public int getCorePoolSize() {
        return this.xt.getCorePoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public long getKeepAliveTime(TimeUnit timeUnit) {
        return this.xt.getKeepAliveTime(timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public int getLargestPoolSize() {
        return this.xt.getLargestPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public int getMaximumPoolSize() {
        return this.xt.getMaximumPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public int getPoolSize() {
        return this.xt.getPoolSize();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public BlockingQueue<Runnable> getQueue() {
        return this.xt.getQueue();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public RejectedExecutionHandler getRejectedExecutionHandler() {
        return this.xt.getRejectedExecutionHandler();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public long getTaskCount() {
        return this.xt.getTaskCount();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public ThreadFactory getThreadFactory() {
        return this.xt.getThreadFactory();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public boolean isShutdown() {
        return this.xt.isShutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public boolean isTerminated() {
        return this.xt.isTerminated();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public boolean isTerminating() {
        return this.xt.isTerminating();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public int prestartAllCoreThreads() {
        return this.xt.prestartAllCoreThreads();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public boolean prestartCoreThread() {
        return this.xt.prestartCoreThread();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public void purge() {
        this.xt.purge();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public boolean remove(Runnable runnable) {
        return this.xt.remove(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public void setCorePoolSize(int i) {
        this.xt.setCorePoolSize(i);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public void setKeepAliveTime(long j2, TimeUnit timeUnit) {
        this.xt.setKeepAliveTime(j2, timeUnit);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public void setMaximumPoolSize(int i) {
        this.xt.setMaximumPoolSize(i);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public void setRejectedExecutionHandler(RejectedExecutionHandler rejectedExecutionHandler) {
        this.xt.setRejectedExecutionHandler(rejectedExecutionHandler);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public void setThreadFactory(ThreadFactory threadFactory) {
        threadFactory.getClass();
        this.xt.setThreadFactory(threadFactory);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public void shutdown() {
        this.xt.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public List<Runnable> shutdownNow() {
        return this.xt.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public Future<?> submit(Runnable runnable) {
        return this.xt.submit(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, com.bytedance.sdk.component.oq.xt
    public String toString() {
        com.bytedance.sdk.component.oq.xt xtVar = this.xt;
        return xtVar != null ? xtVar.toString() : super.toString();
    }

    public j(int i, int i2, long j2, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j2, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.xt = new m(i, i2, j2, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler, this);
        qv.xt.ae();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public <T> Future<T> submit(Callable<T> callable) {
        return this.xt.submit(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.bytedance.sdk.component.oq.xt
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.xt.submit(runnable, t);
    }
}
