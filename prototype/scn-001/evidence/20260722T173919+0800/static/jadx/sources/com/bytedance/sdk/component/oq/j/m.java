package com.bytedance.sdk.component.oq.j;

import com.bytedance.sdk.component.oq.qv;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class m implements com.bytedance.sdk.component.oq.xt {
    private volatile RejectedExecutionHandler ae;
    private final ReentrantLock cw;
    private volatile int g;
    private final AtomicInteger j = new AtomicInteger(j(-536870912, 0));
    private ThreadPoolExecutor jy;
    private volatile ThreadFactory m;
    private final ThreadPoolExecutor oq;
    private boolean qv;
    private final Condition r;
    private volatile long tl;
    private int up;
    private volatile int vl;
    private final BlockingQueue<Runnable> xt;

    public m(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler, ThreadPoolExecutor threadPoolExecutor) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.cw = reentrantLock;
        this.r = reentrantLock.newCondition();
        if (i < 0 || i2 <= 0 || i2 < i || j < 0) {
            throw new IllegalArgumentException();
        }
        if (blockingQueue == null || threadFactory == null || rejectedExecutionHandler == null) {
            throw null;
        }
        this.g = i;
        this.vl = i2;
        this.xt = blockingQueue;
        this.tl = timeUnit.toNanos(j);
        this.m = threadFactory;
        this.ae = rejectedExecutionHandler;
        this.oq = threadPoolExecutor;
    }

    private boolean ae(int i) {
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return com.bytedance.sdk.component.oq.cw.r.r();
        }
        return false;
    }

    private void cw() {
        while (!up(this.j.get())) {
        }
    }

    private static boolean cw(int i) {
        return i < 0;
    }

    private static boolean cw(int i, int i2) {
        return i >= i2;
    }

    private static int j(int i) {
        return i & (-536870912);
    }

    private static int j(int i, int i2) {
        return i | i2;
    }

    private void m(int i) {
        int i2;
        do {
            i2 = this.j.get();
            if (cw(i2, i)) {
                return;
            }
        } while (!this.j.compareAndSet(i2, j(i, xt(i2))));
    }

    private boolean r(int i) {
        return this.j.compareAndSet(i, i + 1);
    }

    private boolean up(int i) {
        return this.j.compareAndSet(i, i - 1);
    }

    private static int xt(int i) {
        return i & 536870911;
    }

    private static boolean xt(int i, int i2) {
        return i < i2;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public void allowCoreThreadTimeOut(boolean z) {
        this.qv = true;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public boolean allowsCoreThreadTimeOut() {
        return this.qv;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        ReentrantLock reentrantLock = this.cw;
        reentrantLock.lock();
        while (!cw(this.j.get(), 1610612736)) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                nanos = this.r.awaitNanos(nanos);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
        return true;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public void execute(Runnable runnable) {
        cw cwVar;
        if (runnable == null) {
            return;
        }
        if (runnable instanceof cw) {
            cwVar = (cw) runnable;
            cwVar.j(this);
        } else {
            cwVar = new cw(runnable, this);
        }
        j(cwVar);
    }

    protected void finalize() {
        shutdown();
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public int getActiveCount() {
        return xt(this.j.get());
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public long getCompletedTaskCount() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public int getCorePoolSize() {
        return this.g;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public long getKeepAliveTime(TimeUnit timeUnit) {
        return timeUnit.convert(this.tl, TimeUnit.NANOSECONDS);
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public int getLargestPoolSize() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public int getMaximumPoolSize() {
        return this.vl;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public int getPoolSize() {
        if (cw(this.j.get(), 1073741824)) {
            return 0;
        }
        return xt(this.j.get());
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public BlockingQueue<Runnable> getQueue() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public RejectedExecutionHandler getRejectedExecutionHandler() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public long getTaskCount() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public ThreadFactory getThreadFactory() {
        return this.m;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public boolean isShutdown() {
        return !cw(this.j.get());
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public boolean isTerminated() {
        return cw(this.j.get(), 1610612736);
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public boolean isTerminating() {
        int i = this.j.get();
        return !cw(i) && xt(i, 1610612736);
    }

    public ThreadPoolExecutor j() {
        if (this.jy == null) {
            this.jy = qv.xt.oq();
        }
        return this.jy;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public int prestartAllCoreThreads() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public boolean prestartCoreThread() {
        return false;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public void purge() {
        BlockingQueue<Runnable> blockingQueue = this.xt;
        try {
            Iterator<Runnable> it = blockingQueue.iterator();
            while (it.hasNext()) {
                Runnable next = it.next();
                if ((next instanceof Future) && ((Future) next).isCancelled()) {
                    it.remove();
                }
            }
        } catch (ConcurrentModificationException unused) {
            for (Object obj : blockingQueue.toArray()) {
                if ((obj instanceof Future) && ((Future) obj).isCancelled()) {
                    blockingQueue.remove(obj);
                }
            }
        }
        xt();
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public boolean remove(Runnable runnable) {
        boolean zRemove = this.xt.remove(runnable);
        xt();
        return zRemove;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public void setCorePoolSize(int i) {
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (j == 0 && allowsCoreThreadTimeOut()) {
            throw new IllegalArgumentException("Core threads must have nonzero keep alive times");
        }
        this.tl = timeUnit.toNanos(j);
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public void setMaximumPoolSize(int i) {
        if (i <= 0 || i < this.g) {
            throw new IllegalArgumentException();
        }
        this.vl = i;
        this.j.get();
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public void setRejectedExecutionHandler(RejectedExecutionHandler rejectedExecutionHandler) {
        rejectedExecutionHandler.getClass();
        this.ae = rejectedExecutionHandler;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public void setThreadFactory(ThreadFactory threadFactory) {
        threadFactory.getClass();
        this.m = threadFactory;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public void shutdown() {
        ReentrantLock reentrantLock = this.cw;
        reentrantLock.lock();
        try {
            m(0);
            reentrantLock.unlock();
            xt();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public List<Runnable> shutdownNow() {
        ReentrantLock reentrantLock = this.cw;
        reentrantLock.lock();
        try {
            m(536870912);
            List<Runnable> listR = r();
            reentrantLock.unlock();
            xt();
            return listR;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public Future<?> submit(Runnable runnable) {
        if (runnable == null) {
            return null;
        }
        FutureTask futureTask = new FutureTask(runnable, null);
        execute(futureTask);
        return futureTask;
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public String toString() {
        int i = this.j.get();
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + "[" + (xt(i, 0) ? "Running" : cw(i, 1610612736) ? "Terminated" : "Shutting down") + ", runnable name = , core size = " + this.g + ", max size = " + this.vl + ", worker count = " + xt(i) + ", queued tasks = " + this.xt.size() + "]";
    }

    final void xt() {
        while (true) {
            int i = this.j.get();
            if (cw(i) || cw(i, 1073741824)) {
                return;
            }
            if ((j(i) == 0 && !this.xt.isEmpty()) || xt(i) != 0) {
                return;
            }
            ReentrantLock reentrantLock = this.cw;
            reentrantLock.lock();
            try {
                if (this.j.compareAndSet(i, j(1073741824, 0))) {
                    this.j.set(j(1610612736, 0));
                    this.r.signalAll();
                    return;
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    private List<Runnable> r() {
        BlockingQueue<Runnable> blockingQueue = this.xt;
        ArrayList arrayList = new ArrayList();
        blockingQueue.drainTo(arrayList);
        if (!blockingQueue.isEmpty()) {
            for (Runnable runnable : (Runnable[]) blockingQueue.toArray(new Runnable[0])) {
                if (blockingQueue.remove(runnable)) {
                    if (runnable instanceof cw) {
                        arrayList.add(((cw) runnable).cw);
                    } else {
                        arrayList.add(runnable);
                    }
                }
            }
        }
        return arrayList;
    }

    private void up() {
        ReentrantLock reentrantLock = this.cw;
        reentrantLock.lock();
        try {
            cw();
            xt();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public <T> Future<T> submit(Callable<T> callable) {
        if (callable == null) {
            return null;
        }
        FutureTask futureTask = new FutureTask(callable);
        execute(futureTask);
        return futureTask;
    }

    final void j(Runnable runnable) {
        this.ae.rejectedExecution(runnable, this.oq);
    }

    private void j(cw cwVar) {
        int i = this.j.get();
        if (xt(i) < this.g) {
            if (xt((Runnable) cwVar, true)) {
                qv.xt.ae();
                return;
            }
            i = this.j.get();
        }
        if (xt(i) == 0) {
            if (xt((Runnable) cwVar, false)) {
                qv.xt.ae();
                return;
            }
            i = this.j.get();
        }
        if (cw(i) && this.xt.offer(cwVar)) {
            if (!cw(this.j.get()) && remove(cwVar)) {
                j(cwVar.j());
                qv.xt.ae();
                return;
            } else {
                qv.xt.ae();
                return;
            }
        }
        if (xt(i) < this.vl && xt((Runnable) cwVar, false)) {
            qv.xt.ae();
        } else {
            j(cwVar.j());
            qv.xt.ae();
        }
    }

    @Override // com.bytedance.sdk.component.oq.xt
    public <T> Future<T> submit(Runnable runnable, T t) {
        if (runnable == null) {
            return null;
        }
        FutureTask futureTask = new FutureTask(runnable, t);
        execute(futureTask);
        return futureTask;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0080, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean xt(java.lang.Runnable r6, boolean r7) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicInteger r0 = r5.j
            int r0 = r0.get()
            int r1 = j(r0)
            r2 = 0
            if (r1 < 0) goto L1a
            if (r1 != 0) goto L19
            if (r6 != 0) goto L19
            java.util.concurrent.BlockingQueue<java.lang.Runnable> r3 = r5.xt
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L1a
        L19:
            return r2
        L1a:
            int r3 = xt(r0)
            r4 = 536870911(0x1fffffff, float:1.0842021E-19)
            if (r3 >= r4) goto L80
            if (r7 == 0) goto L28
            int r4 = r5.g
            goto L2a
        L28:
            int r4 = r5.vl
        L2a:
            if (r3 < r4) goto L2d
            goto L80
        L2d:
            boolean r0 = r5.r(r0)
            if (r0 != 0) goto L40
            java.util.concurrent.atomic.AtomicInteger r0 = r5.j
            int r0 = r0.get()
            int r3 = j(r0)
            if (r3 != r1) goto L0
            goto L1a
        L40:
            java.util.concurrent.locks.ReentrantLock r7 = r5.cw     // Catch: java.lang.Throwable -> L7b
            r7.lock()     // Catch: java.lang.Throwable -> L7b
            java.util.concurrent.atomic.AtomicInteger r0 = r5.j     // Catch: java.lang.Throwable -> L76
            int r0 = r0.get()     // Catch: java.lang.Throwable -> L76
            int r0 = j(r0)     // Catch: java.lang.Throwable -> L76
            if (r0 < 0) goto L55
            if (r0 != 0) goto L6d
            if (r6 != 0) goto L6d
        L55:
            java.util.concurrent.ThreadPoolExecutor r0 = r5.j()     // Catch: java.lang.Throwable -> L76
            r0.execute(r6)     // Catch: java.lang.Throwable -> L76
            java.util.concurrent.atomic.AtomicInteger r6 = r5.j     // Catch: java.lang.Throwable -> L76
            int r6 = r6.get()     // Catch: java.lang.Throwable -> L76
            int r6 = xt(r6)     // Catch: java.lang.Throwable -> L76
            int r0 = r5.up     // Catch: java.lang.Throwable -> L76
            if (r6 <= r0) goto L6c
            r5.up = r6     // Catch: java.lang.Throwable -> L76
        L6c:
            r2 = 1
        L6d:
            r7.unlock()     // Catch: java.lang.Throwable -> L7b
            if (r2 != 0) goto L75
            r5.up()
        L75:
            return r2
        L76:
            r6 = move-exception
            r7.unlock()     // Catch: java.lang.Throwable -> L7b
            throw r6     // Catch: java.lang.Throwable -> L7b
        L7b:
            r6 = move-exception
            r5.up()
            throw r6
        L80:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.oq.j.m.xt(java.lang.Runnable, boolean):boolean");
    }

    public void j(Runnable runnable, boolean z) {
        int i = this.j.get();
        int iXt = xt(runnable);
        if (xt(i, 536870912)) {
            do {
                Runnable runnablePoll = this.xt.poll();
                if (runnablePoll != null) {
                    if (ae(iXt) && (runnablePoll instanceof cw)) {
                        cw cwVar = (cw) runnablePoll;
                        cwVar.xt();
                        cwVar.j(iXt);
                        cwVar.j((m) null);
                        runnablePoll.run();
                    } else {
                        j().execute(runnablePoll);
                        return;
                    }
                } else {
                    cw();
                    return;
                }
            } while (xt(i, 536870912));
            xt();
            return;
        }
        xt();
    }

    private int xt(Runnable runnable) {
        if (runnable instanceof cw) {
            return ((cw) runnable).r();
        }
        return 0;
    }
}
