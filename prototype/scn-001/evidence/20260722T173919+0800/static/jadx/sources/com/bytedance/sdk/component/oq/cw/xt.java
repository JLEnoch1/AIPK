package com.bytedance.sdk.component.oq.cw;

import com.bytedance.sdk.component.oq.qv;
import com.bytedance.sdk.component.utils.vl;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends j {
    private AtomicInteger j;

    public xt(int i, int i2, long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, new SynchronousQueue(), threadFactory);
        this.j = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        Runnable runnablePoll;
        super.afterExecute(runnable, th);
        BlockingQueue<Runnable> queue = qv.xt.g().getQueue();
        if (queue.size() == 0) {
            return;
        }
        int maximumPoolSize = getMaximumPoolSize();
        if (this.j.get() >= Math.max(getCorePoolSize(), maximumPoolSize / 4)) {
            return;
        }
        try {
            this.j.getAndIncrement();
            int activeCount = getActiveCount();
            while (activeCount < maximumPoolSize / 2 && !isShutdown() && !isTerminated() && !isTerminating() && (runnablePoll = queue.poll()) != null) {
                if (runnablePoll instanceof com.bytedance.sdk.component.oq.j.cw) {
                    com.bytedance.sdk.component.oq.j.cw cwVar = (com.bytedance.sdk.component.oq.j.cw) runnablePoll;
                    cwVar.j(xt());
                    cwVar.xt();
                }
                runnablePoll.run();
                activeCount = getActiveCount();
            }
        } finally {
            this.j.getAndDecrement();
        }
    }

    @Override // com.bytedance.sdk.component.oq.cw.j, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable instanceof cw) {
            super.execute(runnable);
            return;
        }
        if (j(runnable)) {
            return;
        }
        if (!j()) {
            super.execute(runnable);
            return;
        }
        if (runnable instanceof com.bytedance.sdk.component.oq.j.cw) {
            ((com.bytedance.sdk.component.oq.j.cw) runnable).j(false);
        } else {
            runnable = new cw(runnable);
        }
        qv.xt.g().execute(runnable);
    }

    @Override // com.bytedance.sdk.component.oq.cw.j
    protected void j(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        super.j(runnable, outOfMemoryError);
        if (runnable != null) {
            if (runnable instanceof com.bytedance.sdk.component.oq.j.cw) {
                ((com.bytedance.sdk.component.oq.j.cw) runnable).j(false);
            } else {
                runnable = new cw(runnable);
            }
            qv.xt.g().execute(runnable);
        }
        try {
            allowCoreThreadTimeOut(false);
        } catch (Exception e) {
            vl.cw("BigThreadPool", e);
        }
    }

    @Override // com.bytedance.sdk.component.oq.cw.j
    protected int xt() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.oq.cw.j
    public boolean j() {
        return getActiveCount() >= getMaximumPoolSize();
    }

    private boolean j(Runnable runnable) {
        com.bytedance.sdk.component.oq.j.cw cwVar;
        if (!r.r()) {
            return false;
        }
        if (runnable instanceof com.bytedance.sdk.component.oq.j.cw) {
            cwVar = (com.bytedance.sdk.component.oq.j.cw) runnable;
            if (!cwVar.cw()) {
                return false;
            }
        } else {
            cwVar = new cw(runnable);
        }
        com.bytedance.sdk.component.oq.j.cw.j.incrementAndGet();
        cwVar.j(false);
        qv.xt.g().execute(cwVar);
        return true;
    }
}
