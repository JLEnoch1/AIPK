package com.bytedance.sdk.component.oq.r;

import com.bytedance.sdk.component.oq.qv;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class up extends ScheduledThreadPoolExecutor {
    private final ConcurrentHashMap j;

    public up(int i, ThreadFactory threadFactory) {
        super(i, new com.bytedance.sdk.component.oq.j.r(threadFactory, 8));
        this.j = new ConcurrentHashMap();
        j();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void allowCoreThreadTimeOut(boolean z) {
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    protected RunnableScheduledFuture decorateTask(Runnable runnable, RunnableScheduledFuture runnableScheduledFuture) {
        if (!qv.xt.up()) {
            return super.decorateTask(runnable, runnableScheduledFuture);
        }
        RunnableScheduledFuture runnableScheduledFuture2 = (RunnableScheduledFuture) this.j.get(runnable);
        if (runnableScheduledFuture2 != null) {
            return runnableScheduledFuture2;
        }
        RunnableScheduledFuture runnableScheduledFutureDecorateTask = super.decorateTask(runnable, runnableScheduledFuture);
        this.j.put(runnable, runnableScheduledFutureDecorateTask);
        return runnableScheduledFutureDecorateTask;
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable runnable, final long j, final TimeUnit timeUnit) {
        if (!qv.xt.up()) {
            return super.schedule(runnable, j, timeUnit);
        }
        try {
            ScheduledFuture<?> scheduledFutureSchedule = super.schedule(runnable, j, timeUnit);
            this.j.remove(runnable);
            return scheduledFutureSchedule;
        } catch (OutOfMemoryError unused) {
            com.bytedance.sdk.component.oq.r.j.j("PThreadScheduledThreadPoolExecutor");
            qv qvVar = qv.xt;
            qvVar.vl().schedule(new Runnable() { // from class: com.bytedance.sdk.component.oq.r.up.1
                @Override // java.lang.Runnable
                public void run() {
                    up.super.schedule(runnable, j, timeUnit);
                    up.this.j.remove(runnable);
                }
            }, qvVar.r(), TimeUnit.MILLISECONDS);
            return (ScheduledFuture) this.j.get(runnable);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        if (!qv.xt.up()) {
            return super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
        }
        try {
            ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
            this.j.remove(runnable);
            return scheduledFutureScheduleAtFixedRate;
        } catch (OutOfMemoryError unused) {
            com.bytedance.sdk.component.oq.r.j.j("PThreadScheduledThreadPoolExecutor");
            qv qvVar = qv.xt;
            qvVar.vl().schedule(new Runnable() { // from class: com.bytedance.sdk.component.oq.r.up.2
                @Override // java.lang.Runnable
                public void run() {
                    up.super.scheduleAtFixedRate(runnable, j, j2, timeUnit);
                    up.this.j.remove(runnable);
                }
            }, qvVar.r(), TimeUnit.MILLISECONDS);
            return (ScheduledFuture) this.j.get(runnable);
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable runnable, final long j, final long j2, final TimeUnit timeUnit) {
        if (!qv.xt.up()) {
            return super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
        }
        try {
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
            this.j.remove(runnable);
            return scheduledFutureScheduleWithFixedDelay;
        } catch (OutOfMemoryError unused) {
            com.bytedance.sdk.component.oq.r.j.j("PThreadScheduledThreadPoolExecutor");
            qv qvVar = qv.xt;
            qvVar.vl().schedule(new Runnable() { // from class: com.bytedance.sdk.component.oq.r.up.3
                @Override // java.lang.Runnable
                public void run() {
                    up.super.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
                    up.this.j.remove(runnable);
                }
            }, qvVar.r(), TimeUnit.MILLISECONDS);
            return (ScheduledFuture) this.j.get(runnable);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setThreadFactory(ThreadFactory threadFactory) {
        super.setThreadFactory(new com.bytedance.sdk.component.oq.j.r(threadFactory, 8));
    }

    private void j() {
        if (!qv.xt.up() || allowsCoreThreadTimeOut()) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        super.setKeepAliveTime(Math.max(10L, getKeepAliveTime(timeUnit)), timeUnit);
        super.allowCoreThreadTimeOut(true);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor
    protected RunnableScheduledFuture decorateTask(Callable callable, RunnableScheduledFuture runnableScheduledFuture) {
        if (qv.xt.up()) {
            RunnableScheduledFuture runnableScheduledFuture2 = (RunnableScheduledFuture) this.j.get(callable);
            if (runnableScheduledFuture2 != null) {
                return runnableScheduledFuture2;
            }
            RunnableScheduledFuture runnableScheduledFutureDecorateTask = super.decorateTask(callable, runnableScheduledFuture);
            this.j.put(callable, runnableScheduledFutureDecorateTask);
            return runnableScheduledFutureDecorateTask;
        }
        return super.decorateTask(callable, runnableScheduledFuture);
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable callable, final long j, final TimeUnit timeUnit) {
        if (qv.xt.up()) {
            try {
                ScheduledFuture scheduledFutureSchedule = super.schedule(callable, j, timeUnit);
                this.j.remove(callable);
                return scheduledFutureSchedule;
            } catch (OutOfMemoryError unused) {
                com.bytedance.sdk.component.oq.r.j.j("PThreadScheduledThreadPoolExecutor");
                qv qvVar = qv.xt;
                qvVar.vl().schedule(new Runnable() { // from class: com.bytedance.sdk.component.oq.r.up.4
                    @Override // java.lang.Runnable
                    public void run() {
                        up.super.schedule(callable, j, timeUnit);
                        up.this.j.remove(callable);
                    }
                }, qvVar.r(), TimeUnit.MILLISECONDS);
                return (ScheduledFuture) this.j.get(callable);
            }
        }
        return super.schedule(callable, j, timeUnit);
    }
}
