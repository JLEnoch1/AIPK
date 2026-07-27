package xyz.adscope.common.v2.thread.pool;

import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import xyz.adscope.common.v2.log.SDKLog;

/* JADX INFO: loaded from: classes6.dex */
public class IRemoveAbleScheduledTask {
    protected final int SCHEDULE_IMMEDIATELY = 0;
    private final Runnable mTask;
    private RunnableScheduledFuture<?> scheduledFuture;

    public IRemoveAbleScheduledTask(Runnable runnable) {
        this.mTask = runnable;
    }

    protected final void startScheduled(long j, long j2, TimeUnit timeUnit) {
        IBaseThreadPool orCreateImplement = ScopeThreadPoolManager.getInstance().getOrCreateImplement(null);
        if (orCreateImplement instanceof ScopeThreadPool) {
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = ((ScopeThreadPool) orCreateImplement).scheduleWithFixedDelay(this.mTask, j, j2, timeUnit);
            if (scheduledFutureScheduleWithFixedDelay instanceof RunnableScheduledFuture) {
                try {
                    this.scheduledFuture = (RunnableScheduledFuture) scheduledFutureScheduleWithFixedDelay;
                } catch (Throwable th) {
                    SDKLog.stack(th);
                    this.scheduledFuture = null;
                }
            }
        }
    }

    protected final void stopScheduled() {
        if (this.scheduledFuture != null) {
            IBaseThreadPool orCreateImplement = ScopeThreadPoolManager.getInstance().getOrCreateImplement(null);
            if (orCreateImplement instanceof ScopeThreadPool) {
                ((ScopeThreadPool) orCreateImplement).removeScheduleAtFixedRate(this.scheduledFuture);
                this.scheduledFuture = null;
            }
        }
    }
}
