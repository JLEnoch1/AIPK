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
    */
    private boolean o(@Nullable T t, boolean z) {
        T t2;
        T t3 = null;
        try {
            synchronized (this) {
                try {
                    try {
                        if (!this.f9026b && this.f9025a == DataSourceStatus.IN_PROGRESS) {
                            if (z) {
                                this.f9025a = DataSourceStatus.SUCCESS;
                                this.e = 1.0f;
                            }
                            T t4 = this.f9027c;
                            if (t4 != t) {
                                try {
                                    this.f9027c = t;
                                    t2 = t4;
                                } catch (Throwable th) {
                                    th = th;
                                    t3 = t4;
                                }
                            } else {
                                t2 = null;
                            }
                        }
                    } catch (Throwable th2) {
                        t3 = t;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            throw th;
        } finally {
            if (t3 != null) {
                e(t3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized boolean p() {
        boolean z;
        if (g()) {
            z = !isFinished();
        }
        return z;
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
