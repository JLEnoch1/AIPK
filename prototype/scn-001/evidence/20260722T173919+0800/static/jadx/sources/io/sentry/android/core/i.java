package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import defpackage.b90;
import defpackage.gg1;
import defpackage.gg3;
import defpackage.iq;
import defpackage.l50;
import defpackage.mf1;
import defpackage.o13;
import defpackage.p13;
import defpackage.tl2;
import defpackage.tr2;
import defpackage.x62;
import io.sentry.SentryLevel;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f22467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22468c;
    private String f;
    private final gg3 g;
    private final iq l;
    private final gg1 m;
    private final mf1 n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f22466a = 0;
    private Future<?> d = null;
    private File e = null;
    private final ArrayDeque<p13> h = new ArrayDeque<>();
    private final ArrayDeque<p13> i = new ArrayDeque<>();
    private final ArrayDeque<p13> j = new ArrayDeque<>();
    private final Map<String, o13> k = new HashMap();
    private boolean o = false;

    class a implements gg3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f22469a = 0.0f;

        a() {
        }

        @Override // gg3.b
        public void e(long j, long j2, long j3, long j4, boolean z, boolean z2, float f) {
            long jNanoTime = ((j2 - System.nanoTime()) + SystemClock.elapsedRealtimeNanos()) - i.this.f22466a;
            if (jNanoTime < 0) {
                return;
            }
            if (z2) {
                i.this.j.addLast(new p13(Long.valueOf(jNanoTime), Long.valueOf(j3)));
            } else if (z) {
                i.this.i.addLast(new p13(Long.valueOf(jNanoTime), Long.valueOf(j3)));
            }
            if (f != this.f22469a) {
                this.f22469a = f;
                i.this.h.addLast(new p13(Long.valueOf(jNanoTime), Float.valueOf(f)));
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f22471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f22472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final File f22473c;
        public final Map<String, o13> d;
        public final boolean e;

        public b(long j, long j2, boolean z, File file, Map<String, o13> map) {
            this.f22471a = j;
            this.f22473c = file;
            this.f22472b = j2;
            this.d = map;
            this.e = z;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f22474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f22475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Date f22476c;

        public c(long j, long j2, Date date) {
            this.f22474a = j;
            this.f22475b = j2;
            this.f22476c = date;
        }
    }

    public i(String str, int i, gg3 gg3Var, gg1 gg1Var, mf1 mf1Var, iq iqVar) {
        this.f22467b = new File((String) tl2.c(str, "TracesFilesDirPath is required"));
        this.f22468c = i;
        this.n = (mf1) tl2.c(mf1Var, "Logger is required");
        this.m = (gg1) tl2.c(gg1Var, "ExecutorService is required.");
        this.g = (gg3) tl2.c(gg3Var, "SentryFrameMetricsCollector is required");
        this.l = (iq) tl2.c(iqVar, "The BuildInfoProvider is required.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        g(true, null);
    }

    @SuppressLint({"NewApi"})
    private void i(List<tr2> list) {
        if (this.l.d() < 21) {
            return;
        }
        long jElapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - this.f22466a) - TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        if (list != null) {
            ArrayDeque arrayDeque = new ArrayDeque(list.size());
            ArrayDeque arrayDeque2 = new ArrayDeque(list.size());
            ArrayDeque arrayDeque3 = new ArrayDeque(list.size());
            synchronized (list) {
                for (tr2 tr2Var : list) {
                    l50 l50VarC = tr2Var.c();
                    x62 x62VarD = tr2Var.d();
                    if (l50VarC != null) {
                        arrayDeque3.add(new p13(Long.valueOf(TimeUnit.MILLISECONDS.toNanos(l50VarC.b()) + jElapsedRealtimeNanos), Double.valueOf(l50VarC.a())));
                    }
                    if (x62VarD != null && x62VarD.b() > -1) {
                        arrayDeque.add(new p13(Long.valueOf(TimeUnit.MILLISECONDS.toNanos(x62VarD.a()) + jElapsedRealtimeNanos), Long.valueOf(x62VarD.b())));
                    }
                    if (x62VarD != null && x62VarD.c() > -1) {
                        arrayDeque2.add(new p13(Long.valueOf(TimeUnit.MILLISECONDS.toNanos(x62VarD.a()) + jElapsedRealtimeNanos), Long.valueOf(x62VarD.c())));
                    }
                }
            }
            if (!arrayDeque3.isEmpty()) {
                this.k.put("cpu_usage", new o13("percent", arrayDeque3));
            }
            if (!arrayDeque.isEmpty()) {
                this.k.put("memory_footprint", new o13("byte", arrayDeque));
            }
            if (arrayDeque2.isEmpty()) {
                return;
            }
            this.k.put("memory_native_footprint", new o13("byte", arrayDeque2));
        }
    }

    public synchronized void f() {
        Future<?> future = this.d;
        if (future != null) {
            future.cancel(true);
            this.d = null;
        }
        if (this.o) {
            g(true, null);
        }
    }

    @SuppressLint({"NewApi"})
    public synchronized b g(boolean z, List<tr2> list) {
        if (!this.o) {
            this.n.c(SentryLevel.WARNING, "Profiler not running", new Object[0]);
            return null;
        }
        if (this.l.d() < 21) {
            return null;
        }
        try {
            Debug.stopMethodTracing();
        } finally {
            try {
            } finally {
            }
        }
        this.g.n(this.f);
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long elapsedCpuTime = Process.getElapsedCpuTime();
        if (this.e == null) {
            this.n.c(SentryLevel.ERROR, "Trace file does not exists", new Object[0]);
            return null;
        }
        if (!this.i.isEmpty()) {
            this.k.put("slow_frame_renders", new o13("nanosecond", this.i));
        }
        if (!this.j.isEmpty()) {
            this.k.put("frozen_frame_renders", new o13("nanosecond", this.j));
        }
        if (!this.h.isEmpty()) {
            this.k.put("screen_frame_rates", new o13("hz", this.h));
        }
        i(list);
        Future<?> future = this.d;
        if (future != null) {
            future.cancel(true);
            this.d = null;
        }
        return new b(jElapsedRealtimeNanos, elapsedCpuTime, z, this.e, this.k);
    }

    @SuppressLint({"NewApi"})
    public synchronized c j() {
        int i = this.f22468c;
        if (i == 0) {
            this.n.c(SentryLevel.WARNING, "Disabling profiling because intervaUs is set to %d", Integer.valueOf(i));
            return null;
        }
        if (this.o) {
            this.n.c(SentryLevel.WARNING, "Profiling has already started...", new Object[0]);
            return null;
        }
        if (this.l.d() < 21) {
            return null;
        }
        this.e = new File(this.f22467b, UUID.randomUUID() + ".trace");
        this.k.clear();
        this.h.clear();
        this.i.clear();
        this.j.clear();
        this.f = this.g.m(new a());
        try {
            this.d = this.m.b(new Runnable() { // from class: k8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23272a.h();
                }
            }, 30000L);
        } catch (RejectedExecutionException e) {
            this.n.b(SentryLevel.ERROR, "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?", e);
        }
        this.f22466a = SystemClock.elapsedRealtimeNanos();
        Date dateC = b90.c();
        long elapsedCpuTime = Process.getElapsedCpuTime();
        try {
            Debug.startMethodTracingSampling(this.e.getPath(), 3000000, this.f22468c);
            this.o = true;
            return new c(this.f22466a, elapsedCpuTime, dateC);
        } catch (Throwable th) {
            g(false, null);
            this.n.b(SentryLevel.ERROR, "Unable to start a profile: ", th);
            this.o = false;
            return null;
        }
    }
}
