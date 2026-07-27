package com.netease.nimlib.net.b.c;

import android.os.SystemClock;
import com.netease.nimlib.net.b.a.i;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15803a = "h";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue<Runnable> f15805c;
    private final Queue<i> d;
    private final Thread e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f15804b = new AtomicInteger(1);
    private final Semaphore f = new Semaphore(0);

    protected h() {
        Thread thread = new Thread(new Runnable() { // from class: com.netease.nimlib.net.b.c.h.1
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0073, code lost:
            
                r1 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x00b5, code lost:
            
                throw r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x019a, code lost:
            
                r1 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x019b, code lost:
            
                r7.f15806a.f15804b.set(5);
                r7.f15806a.f.release();
             */
            /* JADX WARN: Code restructure failed: missing block: B:46:0x01b7, code lost:
            
                if (r7.f15806a.f15805c.isEmpty() == false) goto L47;
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x01b9, code lost:
            
                com.netease.nimlib.log.c.b.a.e(com.netease.nimlib.net.b.c.h.f15803a, "An event executor terminated with non-empty task queue (" + r7.f15806a.f15805c.size() + ')');
             */
            /* JADX WARN: Code restructure failed: missing block: B:48:0x01dc, code lost:
            
                throw r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:72:0x02d0, code lost:
            
                r1 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x02d1, code lost:
            
                r7.f15806a.f15804b.set(5);
                r7.f15806a.f.release();
             */
            /* JADX WARN: Code restructure failed: missing block: B:74:0x02ed, code lost:
            
                if (r7.f15806a.f15805c.isEmpty() == false) goto L75;
             */
            /* JADX WARN: Code restructure failed: missing block: B:75:0x02ef, code lost:
            
                com.netease.nimlib.log.c.b.a.e(com.netease.nimlib.net.b.c.h.f15803a, "An event executor terminated with non-empty task queue (" + r7.f15806a.f15805c.size() + ')');
             */
            /* JADX WARN: Code restructure failed: missing block: B:76:0x0312, code lost:
            
                throw r1;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                int i;
                int i2;
                String str;
                StringBuilder sb;
                int i3;
                try {
                    h.this.b();
                    do {
                        i3 = h.this.f15804b.get();
                        if (i3 < 3) {
                        }
                        break;
                    } while (!h.this.f15804b.compareAndSet(i3, 3));
                    break;
                    do {
                        try {
                        } catch (Throwable th) {
                            try {
                                h.this.c();
                                throw th;
                            } finally {
                                h.this.f15804b.set(5);
                                h.this.f.release();
                                if (!h.this.f15805c.isEmpty()) {
                                    com.netease.nimlib.log.c.b.a.e(h.f15803a, "An event executor terminated with non-empty task queue (" + h.this.f15805c.size() + ')');
                                }
                            }
                        }
                    } while (!h.this.l());
                    h.this.c();
                    h.this.f15804b.set(5);
                    h.this.f.release();
                } catch (Throwable th2) {
                    try {
                        com.netease.nimlib.log.c.b.a.d(h.f15803a, "Unexpected exception from an event executor: ", th2);
                        do {
                            i2 = h.this.f15804b.get();
                            if (i2 < 3) {
                            }
                            break;
                        } while (!h.this.f15804b.compareAndSet(i2, 3));
                        break;
                        do {
                            try {
                            } catch (Throwable th3) {
                                try {
                                    h.this.c();
                                    h.this.f15804b.set(5);
                                    h.this.f.release();
                                    if (!h.this.f15805c.isEmpty()) {
                                        com.netease.nimlib.log.c.b.a.e(h.f15803a, "An event executor terminated with non-empty task queue (" + h.this.f15805c.size() + ')');
                                    }
                                    throw th3;
                                } finally {
                                    h.this.f15804b.set(5);
                                    h.this.f.release();
                                    if (!h.this.f15805c.isEmpty()) {
                                        com.netease.nimlib.log.c.b.a.e(h.f15803a, "An event executor terminated with non-empty task queue (" + h.this.f15805c.size() + ')');
                                    }
                                }
                            }
                        } while (!h.this.l());
                        h.this.c();
                        h.this.f15804b.set(5);
                        h.this.f.release();
                        if (h.this.f15805c.isEmpty()) {
                            return;
                        }
                        str = h.f15803a;
                        sb = new StringBuilder();
                    } catch (Throwable th4) {
                        do {
                            i = h.this.f15804b.get();
                            if (i < 3) {
                            }
                            break;
                        } while (!h.this.f15804b.compareAndSet(i, 3));
                        break;
                        do {
                            try {
                            } catch (Throwable th5) {
                                try {
                                    h.this.c();
                                    h.this.f15804b.set(5);
                                    h.this.f.release();
                                    if (!h.this.f15805c.isEmpty()) {
                                        com.netease.nimlib.log.c.b.a.e(h.f15803a, "An event executor terminated with non-empty task queue (" + h.this.f15805c.size() + ')');
                                    }
                                    throw th5;
                                } finally {
                                    h.this.f15804b.set(5);
                                    h.this.f.release();
                                    if (!h.this.f15805c.isEmpty()) {
                                        com.netease.nimlib.log.c.b.a.e(h.f15803a, "An event executor terminated with non-empty task queue (" + h.this.f15805c.size() + ')');
                                    }
                                }
                            }
                        } while (!h.this.l());
                        h.this.c();
                        h.this.f15804b.set(5);
                        h.this.f.release();
                        if (!h.this.f15805c.isEmpty()) {
                            com.netease.nimlib.log.c.b.a.e(h.f15803a, "An event executor terminated with non-empty task queue (" + h.this.f15805c.size() + ')');
                        }
                        throw th4;
                    }
                }
                if (h.this.f15805c.isEmpty()) {
                    return;
                }
                str = h.f15803a;
                sb = new StringBuilder();
                sb.append("An event executor terminated with non-empty task queue (");
                sb.append(h.this.f15805c.size());
                sb.append(')');
                com.netease.nimlib.log.c.b.a.e(str, sb.toString());
            }
        });
        this.e = thread;
        thread.setName("Socket-Thread");
        thread.setPriority(10);
        this.f15805c = new LinkedBlockingQueue();
        this.d = new PriorityBlockingQueue();
    }

    private void d() {
        while (true) {
            i iVarPeek = this.d.peek();
            if (iVarPeek == null) {
                return;
            }
            if (iVarPeek.a() > SystemClock.elapsedRealtime()) {
                return;
            }
            this.d.remove();
            if (!iVarPeek.c()) {
                this.f15805c.add(iVarPeek);
            }
        }
    }

    protected static void m() {
        throw new RejectedExecutionException("event executor terminated");
    }

    private void o() {
        if (this.f15804b.get() == 1 && this.f15804b.compareAndSet(1, 2)) {
            this.e.start();
        }
    }

    protected abstract void a(boolean z);

    protected abstract void b();

    protected abstract void c();

    protected boolean e() {
        return !this.f15805c.isEmpty();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("task");
        }
        boolean zH = h();
        if (zH) {
            a(runnable);
        } else {
            o();
            a(runnable);
            if (k() && b(runnable)) {
                m();
            }
        }
        a(zH);
    }

    protected boolean f() {
        d();
        Runnable runnableA = a();
        if (runnableA == null) {
            return false;
        }
        do {
            try {
                runnableA.run();
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.c(f15803a, "A task raised an exception.", th);
            }
            runnableA = a();
        } while (runnableA != null);
        return true;
    }

    protected long g() {
        i iVarPeek;
        loop0: while (true) {
            iVarPeek = null;
            while (iVarPeek == null && this.d.size() > 0) {
                iVarPeek = this.d.peek();
                if (iVarPeek.c()) {
                    break;
                }
            }
            this.d.remove();
        }
        if (iVarPeek != null) {
            return iVarPeek.a() - SystemClock.elapsedRealtime();
        }
        return 15000L;
    }

    public boolean h() {
        return Thread.currentThread() == this.e;
    }

    public void i() {
        boolean z;
        if (k()) {
            return;
        }
        boolean zH = h();
        while (!j()) {
            int i = this.f15804b.get();
            int i2 = 4;
            if (zH || i == 1 || i == 2 || i == 3) {
                z = true;
            } else {
                i2 = i;
                z = false;
            }
            if (this.f15804b.compareAndSet(i, i2)) {
                if (i == 1) {
                    this.e.start();
                }
                if (z) {
                    a(zH);
                    return;
                }
                return;
            }
        }
    }

    public boolean j() {
        return this.f15804b.get() >= 3;
    }

    public boolean k() {
        return this.f15804b.get() >= 4;
    }

    protected boolean l() {
        if (!j()) {
            return false;
        }
        if (!h()) {
            throw new IllegalStateException("must be invoked from an event loop");
        }
        if (!f()) {
            k();
            return true;
        }
        if (k()) {
            return true;
        }
        a(true);
        return false;
    }

    private boolean b(Runnable runnable) {
        if (runnable != null) {
            return this.f15805c.remove(runnable);
        }
        throw new NullPointerException("task");
    }

    public void a(i iVar) {
        this.d.add(iVar);
        a(h());
    }

    private Runnable a() {
        return this.f15805c.poll();
    }

    private void a(Runnable runnable) {
        if (runnable != null) {
            if (k()) {
                m();
            }
            this.f15805c.add(runnable);
            return;
        }
        throw new NullPointerException("task");
    }
}
