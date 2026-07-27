package com.bytedance.sdk.component.oq.cw;

import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.qv;
import com.bytedance.sdk.component.utils.vl;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class r extends j {
    private ScheduledFuture<?> j;

    public r(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory);
    }

    private boolean m() {
        BlockingQueue<Runnable> queue = getQueue();
        int corePoolSize = getCorePoolSize();
        int i = corePoolSize * 2;
        int iMin = Math.min(corePoolSize + 4, ae.j);
        if (corePoolSize >= iMin || queue == null || queue.size() < i) {
            return false;
        }
        try {
            setCorePoolSize(iMin);
            return true;
        } catch (Exception e) {
            vl.j("BizCoreThreadPool", e.getMessage());
            return false;
        }
    }

    public static boolean r() {
        ThreadPoolExecutor threadPoolExecutorG = qv.xt.g();
        if (threadPoolExecutorG.getQueue().size() != 0 || threadPoolExecutorG.isShutdown() || threadPoolExecutorG.isTerminated()) {
            return false;
        }
        int activeCount = threadPoolExecutorG.getActiveCount();
        int corePoolSize = threadPoolExecutorG.getCorePoolSize();
        return activeCount < corePoolSize + (-1) && com.bytedance.sdk.component.oq.j.cw.j.get() < corePoolSize / 2;
    }

    private void up() {
        BlockingQueue<Runnable> queue = getQueue();
        int iTl = qv.xt.tl();
        if (getCorePoolSize() == iTl || queue == null || queue.size() != 0) {
            return;
        }
        setCorePoolSize(iTl);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        if (ae.up()) {
            up();
        }
    }

    public void cw() {
        ScheduledFuture<?> scheduledFuture = this.j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    @Override // com.bytedance.sdk.component.oq.cw.j, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (ae.up()) {
            m();
        }
        super.execute(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0021 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0022  */
    @Override // com.bytedance.sdk.component.oq.cw.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void j(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        boolean zOffer;
        super.j(runnable, outOfMemoryError);
        boolean z = false;
        if (runnable != null) {
            try {
                zOffer = getQueue().offer(runnable);
                try {
                    allowCoreThreadTimeOut(false);
                } catch (Throwable unused) {
                    z = zOffer;
                    zOffer = z;
                }
            } catch (Throwable unused2) {
                zOffer = z;
                if (!zOffer) {
                }
            }
        } else {
            zOffer = true;
            try {
                ae.j(false);
                allowCoreThreadTimeOut(false);
            } catch (Throwable unused3) {
                z = true;
                zOffer = z;
                if (!zOffer) {
                }
            }
        }
        if (!zOffer) {
            throw outOfMemoryError;
        }
    }

    @Override // com.bytedance.sdk.component.oq.cw.j
    protected int xt() {
        return 2;
    }

    @Override // com.bytedance.sdk.component.oq.cw.j
    public boolean j() {
        BlockingQueue<Runnable> queue = getQueue();
        return queue != null && queue.size() > getCorePoolSize() * 2;
    }
}
