package com.bytedance.sdk.component.oq.cw;

import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.qv;
import com.bytedance.sdk.component.utils.vl;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends ThreadPoolExecutor {
    public j(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        this(i, i2, j, timeUnit, blockingQueue, threadFactory, com.bytedance.sdk.component.oq.r.j.j);
    }

    private void j(Runnable runnable) {
        try {
            com.bytedance.sdk.component.oq.j.cw cwVar = runnable instanceof com.bytedance.sdk.component.oq.j.cw ? (com.bytedance.sdk.component.oq.j.cw) runnable : new com.bytedance.sdk.component.oq.j.cw(runnable);
            cwVar.xt();
            qv qvVar = qv.xt;
            if (qvVar.ws()) {
                if (!(getCorePoolSize() > getActiveCount() && getQueue().size() <= 0)) {
                    vl.xt("BaseThreadPool", "crashing drop task :".concat(String.valueOf(runnable)));
                    cwVar.j(3);
                    qvVar.vl().submit(cwVar);
                    return;
                }
            }
            cwVar.j(xt());
            super.execute(cwVar);
        } catch (OutOfMemoryError e) {
            if (qv.xt.xt()) {
                ae.j(false);
            }
            j(runnable, e);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        j(runnable);
    }

    public boolean j() {
        return false;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setCorePoolSize(int i) {
        try {
            super.setCorePoolSize(i);
        } catch (Exception e) {
            vl.j("BaseThreadPool", e.getMessage());
        } catch (OutOfMemoryError e2) {
            j(null, e2);
        }
    }

    protected int xt() {
        return 0;
    }

    public j(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
    }

    protected void j(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        com.bytedance.sdk.component.oq.j.cw.xt = true;
    }
}
