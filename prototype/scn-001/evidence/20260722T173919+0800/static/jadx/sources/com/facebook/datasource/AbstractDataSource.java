package com.facebook.datasource;

import android.util.Pair;
import defpackage.c80;
import defpackage.kz2;
import defpackage.y70;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDataSource<T> implements y70<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy
    @Nullable
    private T f9027c = null;

    @GuardedBy
    private Throwable d = null;

    @GuardedBy
    private float e = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy
    private boolean f9026b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy
    private DataSourceStatus f9025a = DataSourceStatus.IN_PROGRESS;
    private final ConcurrentLinkedQueue<Pair<c80<T>, Executor>> f = new ConcurrentLinkedQueue<>();

    private enum DataSourceStatus {
        IN_PROGRESS,
        SUCCESS,
        FAILURE
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f9028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c80 f9029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f9030c;

        a(boolean z, c80 c80Var, boolean z2) {
            this.f9028a = z;
            this.f9029b = c80Var;
            this.f9030c = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9028a) {
                this.f9029b.c(AbstractDataSource.this);
            } else if (this.f9030c) {
                this.f9029b.d(AbstractDataSource.this);
            } else {
                this.f9029b.b(AbstractDataSource.this);
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c80 f9031a;

        b(c80 c80Var) {
            this.f9031a = c80Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f9031a.a(AbstractDataSource.this);
        }
    }

    protected AbstractDataSource() {
    }

    private void h(c80<T> c80Var, Executor executor, boolean z, boolean z2) {
        executor.execute(new a(z, c80Var, z2));
    }

    private void i() {
        boolean zF = f();
        boolean zP = p();
        for (Pair<c80<T>, Executor> pair : this.f) {
            h((c80) pair.first, (Executor) pair.second, zF, zP);
        }
    }

    private synchronized boolean l(Throwable th) {
        if (!this.f9026b && this.f9025a == DataSourceStatus.IN_PROGRESS) {
            this.f9025a = DataSourceStatus.FAILURE;
            this.d = th;
            return true;
        }
        return false;
    }

    private synchronized boolean n(float f) {
        if (!this.f9026b && this.f9025a == DataSourceStatus.IN_PROGRESS) {
            if (f < this.e) {
                return false;
            }
            this.e = f;
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0029, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002c, code lost:
    
        if (r4 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002e, code lost:
    
        e(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean o(@javax.annotation.Nullable T r4, boolean r5) {
        /*
            r3 = this;
            r0 = 0
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L3a
            boolean r1 = r3.f9026b     // Catch: java.lang.Throwable -> L37
            if (r1 != 0) goto L2b
            com.facebook.datasource.AbstractDataSource$DataSourceStatus r1 = r3.f9025a     // Catch: java.lang.Throwable -> L37
            com.facebook.datasource.AbstractDataSource$DataSourceStatus r2 = com.facebook.datasource.AbstractDataSource.DataSourceStatus.IN_PROGRESS     // Catch: java.lang.Throwable -> L37
            if (r1 == r2) goto Ld
            goto L2b
        Ld:
            if (r5 == 0) goto L17
            com.facebook.datasource.AbstractDataSource$DataSourceStatus r5 = com.facebook.datasource.AbstractDataSource.DataSourceStatus.SUCCESS     // Catch: java.lang.Throwable -> L37
            r3.f9025a = r5     // Catch: java.lang.Throwable -> L37
            r5 = 1065353216(0x3f800000, float:1.0)
            r3.e = r5     // Catch: java.lang.Throwable -> L37
        L17:
            T r5 = r3.f9027c     // Catch: java.lang.Throwable -> L37
            if (r5 == r4) goto L22
            r3.f9027c = r4     // Catch: java.lang.Throwable -> L1f
            r4 = r5
            goto L23
        L1f:
            r4 = move-exception
            r0 = r5
            goto L38
        L22:
            r4 = r0
        L23:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L33
            if (r4 == 0) goto L29
            r3.e(r4)
        L29:
            r4 = 1
            return r4
        L2b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L33
            if (r4 == 0) goto L31
            r3.e(r4)
        L31:
            r4 = 0
            return r4
        L33:
            r5 = move-exception
            r0 = r4
            r4 = r5
            goto L38
        L37:
            r4 = move-exception
        L38:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L37
            throw r4     // Catch: java.lang.Throwable -> L3a
        L3a:
            r4 = move-exception
            if (r0 == 0) goto L40
            r3.e(r0)
        L40:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.datasource.AbstractDataSource.o(java.lang.Object, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean p() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.g()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto Lf
            boolean r0 = r1.isFinished()     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            monitor-exit(r1)
            return r0
        L12:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.datasource.AbstractDataSource.p():boolean");
    }

    @Override // defpackage.y70
    public synchronized boolean a() {
        return this.f9027c != null;
    }

    @Override // defpackage.y70
    @Nullable
    public synchronized Throwable b() {
        return this.d;
    }

    @Override // defpackage.y70
    public void c(c80<T> c80Var, Executor executor) {
        kz2.g(c80Var);
        kz2.g(executor);
        synchronized (this) {
            if (this.f9026b) {
                return;
            }
            if (this.f9025a == DataSourceStatus.IN_PROGRESS) {
                this.f.add(Pair.create(c80Var, executor));
            }
            boolean z = a() || isFinished() || p();
            if (z) {
                h(c80Var, executor, f(), p());
            }
        }
    }

    @Override // defpackage.y70
    public boolean close() {
        synchronized (this) {
            if (this.f9026b) {
                return false;
            }
            this.f9026b = true;
            T t = this.f9027c;
            this.f9027c = null;
            if (t != null) {
                e(t);
            }
            if (!isFinished()) {
                i();
            }
            synchronized (this) {
                this.f.clear();
            }
            return true;
        }
    }

    @Override // defpackage.y70
    public boolean d() {
        return false;
    }

    protected void e(@Nullable T t) {
    }

    public synchronized boolean f() {
        return this.f9025a == DataSourceStatus.FAILURE;
    }

    public synchronized boolean g() {
        return this.f9026b;
    }

    @Override // defpackage.y70
    public synchronized float getProgress() {
        return this.e;
    }

    @Override // defpackage.y70
    @Nullable
    public synchronized T getResult() {
        return this.f9027c;
    }

    @Override // defpackage.y70
    public synchronized boolean isFinished() {
        return this.f9025a != DataSourceStatus.IN_PROGRESS;
    }

    protected void j() {
        for (Pair<c80<T>, Executor> pair : this.f) {
            ((Executor) pair.second).execute(new b((c80) pair.first));
        }
    }

    protected boolean k(Throwable th) {
        boolean zL = l(th);
        if (zL) {
            i();
        }
        return zL;
    }

    protected boolean m(float f) {
        boolean zN = n(f);
        if (zN) {
            j();
        }
        return zN;
    }

    protected boolean setResult(@Nullable T t, boolean z) {
        boolean zO = o(t, z);
        if (zO) {
            i();
        }
        return zO;
    }
}
