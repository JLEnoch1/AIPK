package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import defpackage.io0;
import defpackage.pk;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public class JobScheduler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f9096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f9097b;
    private final int e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f9098c = new a();
    private final Runnable d = new b();

    @GuardedBy
    io0 f = null;

    @GuardedBy
    int g = 0;

    @GuardedBy
    JobState h = JobState.IDLE;

    @GuardedBy
    long i = 0;

    @GuardedBy
    long j = 0;

    enum JobState {
        IDLE,
        QUEUED,
        RUNNING,
        RUNNING_AND_PENDING
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JobScheduler.this.d();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JobScheduler.this.j();
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9101a;

        static {
            int[] iArr = new int[JobState.values().length];
            f9101a = iArr;
            try {
                iArr[JobState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9101a[JobState.QUEUED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9101a[JobState.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9101a[JobState.RUNNING_AND_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface d {
        void a(io0 io0Var, int i);
    }

    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static ScheduledExecutorService f9102a;

        static ScheduledExecutorService a() {
            if (f9102a == null) {
                f9102a = Executors.newSingleThreadScheduledExecutor();
            }
            return f9102a;
        }
    }

    public JobScheduler(Executor executor, d dVar, int i) {
        this.f9096a = executor;
        this.f9097b = dVar;
        this.e = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        io0 io0Var;
        int i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            io0Var = this.f;
            i = this.g;
            this.f = null;
            this.g = 0;
            this.h = JobState.RUNNING;
            this.j = jUptimeMillis;
        }
        try {
            if (i(io0Var, i)) {
                this.f9097b.a(io0Var, i);
            }
        } finally {
            io0.q(io0Var);
            g();
        }
    }

    private void e(long j) {
        if (j > 0) {
            e.a().schedule(this.d, j, TimeUnit.MILLISECONDS);
        } else {
            this.d.run();
        }
    }

    private void g() {
        long jMax;
        boolean z;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            if (this.h == JobState.RUNNING_AND_PENDING) {
                jMax = Math.max(this.j + ((long) this.e), jUptimeMillis);
                this.i = jUptimeMillis;
                this.h = JobState.QUEUED;
                z = true;
            } else {
                this.h = JobState.IDLE;
                jMax = 0;
                z = false;
            }
        }
        if (z) {
            e(jMax - jUptimeMillis);
        }
    }

    private static boolean i(io0 io0Var, int i) {
        return pk.d(i) || pk.m(i, 4) || io0.U(io0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f9096a.execute(this.f9098c);
    }

    public void c() {
        io0 io0Var;
        synchronized (this) {
            io0Var = this.f;
            this.f = null;
            this.g = 0;
        }
        io0.q(io0Var);
    }

    public synchronized long f() {
        return this.j - this.i;
    }

    public boolean h() {
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            boolean z = false;
            if (!i(this.f, this.g)) {
                return false;
            }
            int i = c.f9101a[this.h.ordinal()];
            if (i != 1) {
                if (i == 3) {
                    this.h = JobState.RUNNING_AND_PENDING;
                }
                jMax = 0;
            } else {
                jMax = Math.max(this.j + ((long) this.e), jUptimeMillis);
                this.i = jUptimeMillis;
                this.h = JobState.QUEUED;
                z = true;
            }
            if (z) {
                e(jMax - jUptimeMillis);
            }
            return true;
        }
    }

    public boolean k(io0 io0Var, int i) {
        io0 io0Var2;
        if (!i(io0Var, i)) {
            return false;
        }
        synchronized (this) {
            io0Var2 = this.f;
            this.f = io0.m(io0Var);
            this.g = i;
        }
        io0.q(io0Var2);
        return true;
    }
}
