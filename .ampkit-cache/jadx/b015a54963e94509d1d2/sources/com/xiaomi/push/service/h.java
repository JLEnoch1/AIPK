package com.xiaomi.push.service;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f19811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f19812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f19813c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final a f1093a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final c f1094a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f19814a;

        a(c cVar) {
            this.f19814a = cVar;
        }

        protected void finalize() throws Throwable {
            try {
                synchronized (this.f19814a) {
                    this.f19814a.f19818c = true;
                    this.f19814a.notify();
                }
            } finally {
                super.finalize();
            }
        }
    }

    public static abstract class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f19815a;

        public b(int i) {
            this.f19815a = i;
        }
    }

    private static final class c extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f1097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f19818c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile long f19816a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private volatile boolean f1096a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f19817b = 50;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private a f1095a = new a();

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f19819a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private d[] f1098a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f19820b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f19821c;

            private a() {
                this.f19819a = 256;
                this.f1098a = new d[256];
                this.f19820b = 0;
                this.f19821c = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int a(d dVar) {
                int i = 0;
                while (true) {
                    d[] dVarArr = this.f1098a;
                    if (i >= dVarArr.length) {
                        return -1;
                    }
                    if (dVarArr[i] == dVar) {
                        return i;
                    }
                    i++;
                }
            }

            private void c() {
                int i = this.f19820b - 1;
                int i2 = (i - 1) / 2;
                while (true) {
                    d[] dVarArr = this.f1098a;
                    d dVar = dVarArr[i];
                    long j = dVar.f1099a;
                    d dVar2 = dVarArr[i2];
                    if (j >= dVar2.f1099a) {
                        return;
                    }
                    dVarArr[i] = dVar2;
                    dVarArr[i2] = dVar;
                    int i3 = i2;
                    i2 = (i2 - 1) / 2;
                    i = i3;
                }
            }

            private void c(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.f19820b;
                    if (i2 >= i3 || i3 <= 0) {
                        return;
                    }
                    int i4 = i2 + 1;
                    if (i4 < i3) {
                        d[] dVarArr = this.f1098a;
                        if (dVarArr[i4].f1099a < dVarArr[i2].f1099a) {
                            i2 = i4;
                        }
                    }
                    d[] dVarArr2 = this.f1098a;
                    d dVar = dVarArr2[i];
                    long j = dVar.f1099a;
                    d dVar2 = dVarArr2[i2];
                    if (j < dVar2.f1099a) {
                        return;
                    }
                    dVarArr2[i] = dVar2;
                    dVarArr2[i2] = dVar;
                    int i5 = i2;
                    i2 = (i2 * 2) + 1;
                    i = i5;
                }
            }

            public d a() {
                return this.f1098a[0];
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public void m764a() {
                this.f1098a = new d[this.f19819a];
                this.f19820b = 0;
            }

            public void a(int i) {
                for (int i2 = 0; i2 < this.f19820b; i2++) {
                    d dVar = this.f1098a[i2];
                    if (dVar.f19822a == i) {
                        dVar.a();
                    }
                }
                b();
            }

            public void a(int i, b bVar) {
                for (int i2 = 0; i2 < this.f19820b; i2++) {
                    d dVar = this.f1098a[i2];
                    if (dVar.f1100a == bVar) {
                        dVar.a();
                    }
                }
                b();
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public void m765a(d dVar) {
                d[] dVarArr = this.f1098a;
                int length = dVarArr.length;
                int i = this.f19820b;
                if (length == i) {
                    d[] dVarArr2 = new d[i * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i);
                    this.f1098a = dVarArr2;
                }
                d[] dVarArr3 = this.f1098a;
                int i2 = this.f19820b;
                this.f19820b = i2 + 1;
                dVarArr3[i2] = dVar;
                c();
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public boolean m766a() {
                return this.f19820b == 0;
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public boolean m767a(int i) {
                for (int i2 = 0; i2 < this.f19820b; i2++) {
                    if (this.f1098a[i2].f19822a == i) {
                        return true;
                    }
                }
                return false;
            }

            public void b() {
                int i = 0;
                while (i < this.f19820b) {
                    if (this.f1098a[i].f1102a) {
                        this.f19821c++;
                        b(i);
                        i--;
                    }
                    i++;
                }
            }

            public void b(int i) {
                int i2;
                if (i < 0 || i >= (i2 = this.f19820b)) {
                    return;
                }
                d[] dVarArr = this.f1098a;
                int i3 = i2 - 1;
                this.f19820b = i3;
                dVarArr[i] = dVarArr[i3];
                dVarArr[i3] = null;
                c(i);
            }
        }

        c(String str, boolean z) {
            setName(str);
            setDaemon(z);
            start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(d dVar) {
            this.f1095a.m765a(dVar);
            notify();
        }

        public synchronized void a() {
            this.f1097b = true;
            this.f1095a.m764a();
            notify();
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m763a() {
            return this.f1096a && SystemClock.uptimeMillis() - this.f19816a > TTAdConstant.AD_MAX_EVENT_TIME;
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x008e, code lost:
        
            r10.f19816a = android.os.SystemClock.uptimeMillis();
            r10.f1096a = true;
            r2.f1100a.run();
            r10.f1096a = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x009f, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00a0, code lost:
        
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00a1, code lost:
        
            r10.f1097b = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a4, code lost:
        
            throw r1;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            while (true) {
                synchronized (this) {
                    if (this.f1097b) {
                        return;
                    }
                    if (!this.f1095a.m766a()) {
                        long jA = h.a();
                        d dVarA = this.f1095a.a();
                        synchronized (dVarA.f1101a) {
                            if (dVarA.f1102a) {
                                this.f1095a.b(0);
                            } else {
                                long j = dVarA.f1099a - jA;
                                if (j > 0) {
                                    long j2 = this.f19817b;
                                    if (j > j2) {
                                        j = j2;
                                    }
                                    long j3 = j2 + 50;
                                    this.f19817b = j3;
                                    if (j3 > 500) {
                                        this.f19817b = 500L;
                                    }
                                    wait(j);
                                } else {
                                    this.f19817b = 50L;
                                    synchronized (dVarA.f1101a) {
                                        int iA = this.f1095a.a().f1099a != dVarA.f1099a ? this.f1095a.a(dVarA) : 0;
                                        if (dVarA.f1102a) {
                                            a aVar = this.f1095a;
                                            aVar.b(aVar.a(dVarA));
                                        } else {
                                            dVarA.a(dVarA.f1099a);
                                            this.f1095a.b(iA);
                                            dVarA.f1099a = 0L;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (this.f19818c) {
                        return;
                    } else {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19822a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        long f1099a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        b f1100a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final Object f1101a = new Object();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f1102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f19823b;

        d() {
        }

        void a(long j) {
            synchronized (this.f1101a) {
                this.f19823b = j;
            }
        }

        public boolean a() {
            boolean z;
            synchronized (this.f1101a) {
                z = !this.f1102a && this.f1099a > 0;
                this.f1102a = true;
            }
            return z;
        }
    }

    static {
        long jElapsedRealtime = SystemClock.elapsedRealtime() > 0 ? SystemClock.elapsedRealtime() : 0L;
        f19811a = jElapsedRealtime;
        f19812b = jElapsedRealtime;
    }

    public h() {
        this(false);
    }

    public h(String str) {
        this(str, false);
    }

    public h(String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        c cVar = new c(str, z);
        this.f1094a = cVar;
        this.f1093a = new a(cVar);
    }

    public h(boolean z) {
        this("Timer-" + b(), z);
    }

    static synchronized long a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = f19812b;
        if (jElapsedRealtime > j) {
            f19811a += jElapsedRealtime - j;
        }
        f19812b = jElapsedRealtime;
        return f19811a;
    }

    private static synchronized long b() {
        long j;
        j = f19813c;
        f19813c = 1 + j;
        return j;
    }

    private void b(b bVar, long j) {
        synchronized (this.f1094a) {
            if (this.f1094a.f1097b) {
                throw new IllegalStateException("Timer was canceled");
            }
            long jA = j + a();
            if (jA < 0) {
                throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + jA);
            }
            d dVar = new d();
            dVar.f19822a = bVar.f19815a;
            dVar.f1100a = bVar;
            dVar.f1099a = jA;
            this.f1094a.a(dVar);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m758a() {
        com.xiaomi.channel.commonutils.logger.b.m148a("quit. finalizer:" + this.f1093a);
        this.f1094a.a();
    }

    public void a(int i) {
        synchronized (this.f1094a) {
            this.f1094a.f1095a.a(i);
        }
    }

    public void a(int i, b bVar) {
        synchronized (this.f1094a) {
            this.f1094a.f1095a.a(i, bVar);
        }
    }

    public void a(b bVar) {
        if (com.xiaomi.channel.commonutils.logger.b.a() >= 1 || Thread.currentThread() == this.f1094a) {
            bVar.run();
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        }
    }

    public void a(b bVar, long j) {
        if (j >= 0) {
            b(bVar, j);
            return;
        }
        throw new IllegalArgumentException("delay < 0: " + j);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m759a() {
        return this.f1094a.m763a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m760a(int i) {
        boolean zM767a;
        synchronized (this.f1094a) {
            zM767a = this.f1094a.f1095a.m767a(i);
        }
        return zM767a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m761b() {
        synchronized (this.f1094a) {
            this.f1094a.f1095a.m764a();
        }
    }
}
