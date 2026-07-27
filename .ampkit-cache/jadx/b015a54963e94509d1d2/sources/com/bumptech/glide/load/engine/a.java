package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.m;
import defpackage.ct1;
import defpackage.g73;
import defpackage.pz2;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f7783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    final Map<ct1, c> f7784c;
    private final ReferenceQueue<m<?>> d;
    private m.a e;
    private volatile boolean f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0171a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        class RunnableC0172a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f7785a;

            RunnableC0172a(Runnable runnable) {
                this.f7785a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f7785a.run();
            }
        }

        ThreadFactoryC0171a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(new RunnableC0172a(runnable), "glide-active-resources");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    @VisibleForTesting
    static final class c extends WeakReference<m<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ct1 f7788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f7789b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        g73<?> f7790c;

        c(@NonNull ct1 ct1Var, @NonNull m<?> mVar, @NonNull ReferenceQueue<? super m<?>> referenceQueue, boolean z) {
            super(mVar, referenceQueue);
            this.f7788a = (ct1) pz2.d(ct1Var);
            this.f7790c = (mVar.e() && z) ? (g73) pz2.d(mVar.d()) : null;
            this.f7789b = mVar.e();
        }

        void a() {
            this.f7790c = null;
            clear();
        }
    }

    a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0171a()));
    }

    synchronized void a(ct1 ct1Var, m<?> mVar) {
        c cVarPut = this.f7784c.put(ct1Var, new c(ct1Var, mVar, this.d, this.f7782a));
        if (cVarPut != null) {
            cVarPut.a();
        }
    }

    void b() {
        while (!this.f) {
            try {
                c((c) this.d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(@NonNull c cVar) {
        g73<?> g73Var;
        synchronized (this) {
            this.f7784c.remove(cVar.f7788a);
            if (cVar.f7789b && (g73Var = cVar.f7790c) != null) {
                this.e.a(cVar.f7788a, new m<>(g73Var, true, false, cVar.f7788a, this.e));
            }
        }
    }

    synchronized void d(ct1 ct1Var) {
        c cVarRemove = this.f7784c.remove(ct1Var);
        if (cVarRemove != null) {
            cVarRemove.a();
        }
    }

    @Nullable
    synchronized m<?> e(ct1 ct1Var) {
        c cVar = this.f7784c.get(ct1Var);
        if (cVar == null) {
            return null;
        }
        m<?> mVar = cVar.get();
        if (mVar == null) {
            c(cVar);
        }
        return mVar;
    }

    void f(m.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.e = aVar;
            }
        }
    }

    @VisibleForTesting
    a(boolean z, Executor executor) {
        this.f7784c = new HashMap();
        this.d = new ReferenceQueue<>();
        this.f7782a = z;
        this.f7783b = executor;
        executor.execute(new b());
    }
}
