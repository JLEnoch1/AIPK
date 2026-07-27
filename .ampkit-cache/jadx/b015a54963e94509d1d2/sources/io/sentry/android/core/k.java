package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import defpackage.b90;
import defpackage.gg1;
import defpackage.gg3;
import defpackage.iq;
import defpackage.lg1;
import defpackage.m50;
import defpackage.mf1;
import defpackage.mg1;
import defpackage.pe1;
import defpackage.tl2;
import defpackage.tr2;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.i;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
final class k implements mg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mf1 f22488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f22489c;
    private final boolean d;
    private final int e;
    private final gg1 f;
    private final iq g;
    private boolean h;
    private int i;
    private final gg3 j;
    private io.sentry.b0 k;
    private i l;
    private long m;
    private long n;
    private Date o;

    public k(Context context, SentryAndroidOptions sentryAndroidOptions, iq iqVar, gg3 gg3Var) {
        this(context, iqVar, gg3Var, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.isProfilingEnabled(), sentryAndroidOptions.getProfilingTracesHz(), sentryAndroidOptions.getExecutorService());
    }

    private void d() {
        if (this.h) {
            return;
        }
        this.h = true;
        if (!this.d) {
            this.f22488b.c(SentryLevel.INFO, "Profiling is disabled in options.", new Object[0]);
            return;
        }
        String str = this.f22489c;
        if (str == null) {
            this.f22488b.c(SentryLevel.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
            return;
        }
        int i = this.e;
        if (i <= 0) {
            this.f22488b.c(SentryLevel.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i));
        } else {
            this.l = new i(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / this.e, this.j, this.f, this.f22488b, this.g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List e() throws Exception {
        return m50.a().c();
    }

    @SuppressLint({"NewApi"})
    private boolean f() {
        i.c cVarJ;
        i iVar = this.l;
        if (iVar == null || (cVarJ = iVar.j()) == null) {
            return false;
        }
        this.m = cVarJ.f22474a;
        this.n = cVarJ.f22475b;
        this.o = cVarJ.f22476c;
        return true;
    }

    @SuppressLint({"NewApi"})
    private synchronized io.sentry.a0 g(String str, String str2, String str3, boolean z, List<tr2> list, SentryOptions sentryOptions) {
        if (this.l == null) {
            return null;
        }
        if (this.g.d() < 22) {
            return null;
        }
        io.sentry.b0 b0Var = this.k;
        if (b0Var != null && b0Var.h().equals(str2)) {
            int i = this.i;
            if (i > 0) {
                this.i = i - 1;
            }
            this.f22488b.c(SentryLevel.DEBUG, "Transaction %s (%s) finished.", str, str3);
            if (this.i != 0) {
                io.sentry.b0 b0Var2 = this.k;
                if (b0Var2 != null) {
                    b0Var2.k(Long.valueOf(SystemClock.elapsedRealtimeNanos()), Long.valueOf(this.m), Long.valueOf(Process.getElapsedCpuTime()), Long.valueOf(this.n));
                }
                return null;
            }
            i.b bVarG = this.l.g(false, list);
            if (bVarG == null) {
                return null;
            }
            long j = bVarG.f22471a - this.m;
            ArrayList arrayList = new ArrayList(1);
            io.sentry.b0 b0Var3 = this.k;
            if (b0Var3 != null) {
                arrayList.add(b0Var3);
            }
            this.k = null;
            this.i = 0;
            Long lP = sentryOptions instanceof SentryAndroidOptions ? t.i(this.f22487a, (SentryAndroidOptions) sentryOptions).p() : null;
            String string = lP != null ? Long.toString(lP.longValue()) : "0";
            String[] strArr = Build.SUPPORTED_ABIS;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((io.sentry.b0) it.next()).k(Long.valueOf(bVarG.f22471a), Long.valueOf(this.m), Long.valueOf(bVarG.f22472b), Long.valueOf(this.n));
            }
            return new io.sentry.a0(bVarG.f22473c, this.o, arrayList, str, str2, str3, Long.toString(j), this.g.d(), (strArr == null || strArr.length <= 0) ? "" : strArr[0], new Callable() { // from class: io.sentry.android.core.j
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return k.e();
                }
            }, this.g.b(), this.g.c(), this.g.e(), this.g.f(), string, sentryOptions.getProguardUuid(), sentryOptions.getRelease(), sentryOptions.getEnvironment(), (bVarG.e || z) ? "timeout" : "normal", bVarG.d);
        }
        this.f22488b.c(SentryLevel.INFO, "Transaction %s (%s) finished, but was not currently being profiled. Skipping", str, str3);
        return null;
    }

    @Override // defpackage.mg1
    public synchronized void a(lg1 lg1Var) {
        if (this.i > 0 && this.k == null) {
            this.k = new io.sentry.b0(lg1Var, Long.valueOf(this.m), Long.valueOf(this.n));
        }
    }

    @Override // defpackage.mg1
    public synchronized io.sentry.a0 b(lg1 lg1Var, List<tr2> list, SentryOptions sentryOptions) {
        return g(lg1Var.getName(), lg1Var.d().toString(), lg1Var.n().k().toString(), false, list, sentryOptions);
    }

    @Override // defpackage.mg1
    public void close() {
        io.sentry.b0 b0Var = this.k;
        if (b0Var != null) {
            g(b0Var.i(), this.k.h(), this.k.j(), true, null, pe1.g().getOptions());
        } else {
            int i = this.i;
            if (i != 0) {
                this.i = i - 1;
            }
        }
        i iVar = this.l;
        if (iVar != null) {
            iVar.f();
        }
    }

    @Override // defpackage.mg1
    public boolean isRunning() {
        return this.i != 0;
    }

    @Override // defpackage.mg1
    public synchronized void start() {
        if (this.g.d() < 22) {
            return;
        }
        d();
        int i = this.i + 1;
        this.i = i;
        if (i == 1 && f()) {
            this.f22488b.c(SentryLevel.DEBUG, "Profiler started.", new Object[0]);
        } else {
            this.i--;
            this.f22488b.c(SentryLevel.WARNING, "A profile is already running. This profile will be ignored.", new Object[0]);
        }
    }

    public k(Context context, iq iqVar, gg3 gg3Var, mf1 mf1Var, String str, boolean z, int i, gg1 gg1Var) {
        this.h = false;
        this.i = 0;
        this.l = null;
        this.f22487a = (Context) tl2.c(p.h(context), "The application context is required");
        this.f22488b = (mf1) tl2.c(mf1Var, "ILogger is required");
        this.j = (gg3) tl2.c(gg3Var, "SentryFrameMetricsCollector is required");
        this.g = (iq) tl2.c(iqVar, "The BuildInfoProvider is required.");
        this.f22489c = str;
        this.d = z;
        this.e = i;
        this.f = (gg1) tl2.c(gg1Var, "The ISentryExecutorService is required.");
        this.o = b90.c();
    }
}
