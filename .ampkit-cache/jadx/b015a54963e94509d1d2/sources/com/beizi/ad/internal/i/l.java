package com.beizi.ad.internal.i;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f6709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.beizi.ad.internal.i.a f6710b;
    private volatile Thread f;
    private volatile boolean g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f6711c = new Object();
    private final Object d = new Object();
    private volatile int h = -1;
    private final AtomicInteger e = new AtomicInteger();

    private class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.e();
        }
    }

    public l(o oVar, com.beizi.ad.internal.i.a aVar) {
        this.f6709a = (o) k.a(oVar);
        this.f6710b = (com.beizi.ad.internal.i.a) k.a(aVar);
    }

    private void b() throws m {
        int i = this.e.get();
        if (i < 1) {
            return;
        }
        this.e.set(0);
        throw new m("Error reading source " + i + " times");
    }

    private synchronized void c() throws m {
        boolean z = (this.f == null || this.f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.g && !this.f6710b.d() && !z) {
            this.f = new Thread(new a(), "Source reader for " + this.f6709a);
            this.f.start();
        }
    }

    private void d() throws m {
        synchronized (this.f6711c) {
            try {
                try {
                    this.f6711c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new m("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        Throwable th;
        int iA;
        int iA2 = 0;
        try {
            iA2 = this.f6710b.a();
            this.f6709a.a(iA2);
            iA = this.f6709a.a();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int iA3 = this.f6709a.a(bArr);
                    if (iA3 == -1) {
                        g();
                        f();
                        break;
                    }
                    synchronized (this.d) {
                        if (h()) {
                            return;
                        } else {
                            this.f6710b.a(bArr, iA3);
                        }
                    }
                    iA2 += iA3;
                    b(iA2, iA);
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    this.e.incrementAndGet();
                    a(th);
                } finally {
                    i();
                    b(iA2, iA);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            iA = -1;
        }
    }

    private void f() {
        this.h = 100;
        a(this.h);
    }

    private void g() throws m {
        synchronized (this.d) {
            if (!h() && this.f6710b.a() == this.f6709a.a()) {
                this.f6710b.c();
            }
        }
    }

    private boolean h() {
        return Thread.currentThread().isInterrupted() || this.g;
    }

    private void i() {
        try {
            this.f6709a.b();
        } catch (m e) {
            a(new m("Error closing source " + this.f6709a, e));
        }
    }

    protected void a(int i) {
    }

    public int a(byte[] bArr, long j, int i) throws m {
        n.a(bArr, j, i);
        while (!this.f6710b.d() && this.f6710b.a() < ((long) i) + j && !this.g) {
            c();
            d();
            b();
        }
        int iA = this.f6710b.a(bArr, j, i);
        if (this.f6710b.d() && this.h != 100) {
            this.h = 100;
            a(100);
        }
        return iA;
    }

    private void b(long j, long j2) {
        a(j, j2);
        synchronized (this.f6711c) {
            this.f6711c.notifyAll();
        }
    }

    public void a() {
        synchronized (this.d) {
            try {
                this.g = true;
                if (this.f != null) {
                    this.f.interrupt();
                }
                this.f6710b.b();
            } catch (m e) {
                a(e);
            }
        }
    }

    protected void a(long j, long j2) {
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) == 0 ? 100 : (int) ((j * 100) / j2);
        boolean z = i != this.h;
        if ((j2 >= 0) && z) {
            a(i);
        }
        this.h = i;
    }

    protected final void a(Throwable th) {
        boolean z = th instanceof i;
    }
}
