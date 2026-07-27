package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import defpackage.a31;
import defpackage.a8;
import defpackage.fx;
import defpackage.gf3;
import defpackage.gm1;
import defpackage.hm1;
import defpackage.ig1;
import defpackage.iq;
import defpackage.lf1;
import defpackage.lg1;
import defpackage.ox0;
import defpackage.oy3;
import defpackage.q4;
import defpackage.qx3;
import defpackage.qz3;
import defpackage.sy3;
import defpackage.sz3;
import defpackage.tl2;
import defpackage.ug3;
import defpackage.uz3;
import defpackage.xc3;
import io.sentry.Instrumenter;
import io.sentry.MeasurementUnit;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SpanStatus;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.e0;
import io.sentry.o;
import io.sentry.protocol.TransactionNameSource;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.VisibleForTesting;

/* JADX INFO: loaded from: classes5.dex */
public final class ActivityLifecycleIntegration implements gm1, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f22378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final iq f22379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private lf1 f22380c;
    private SentryAndroidOptions d;
    private boolean g;
    private ig1 j;
    private final d r;
    private boolean e = false;
    private boolean f = false;
    private boolean h = false;
    private a31 i = null;
    private final WeakHashMap<Activity, ig1> k = new WeakHashMap<>();
    private final WeakHashMap<Activity, ig1> l = new WeakHashMap<>();
    private final WeakHashMap<Activity, q4> m = new WeakHashMap<>();
    private gf3 n = new ug3(new Date(0), 0);
    private long o = 0;
    private Future<?> p = null;
    private final WeakHashMap<Activity, lg1> q = new WeakHashMap<>();

    public ActivityLifecycleIntegration(Application application, iq iqVar, d dVar) {
        this.f22378a = (Application) tl2.c(application, "Application is required");
        this.f22379b = (iq) tl2.c(iqVar, "BuildInfoProvider is required");
        this.r = (d) tl2.c(dVar, "ActivityFramesTracker is required");
        if (iqVar.d() >= 29) {
            this.g = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(io.sentry.o oVar, lg1 lg1Var, lg1 lg1Var2) {
        if (lg1Var2 == null) {
            oVar.D(lg1Var);
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.d;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", lg1Var.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C0(lg1 lg1Var, io.sentry.o oVar, lg1 lg1Var2) {
        if (lg1Var2 == lg1Var) {
            oVar.u();
        }
    }

    private void F() {
        Future<?> future = this.p;
        if (future != null) {
            future.cancel(false);
            this.p = null;
        }
    }

    private void H() {
        this.h = false;
        this.m.clear();
    }

    private void J() {
        gf3 gf3VarE = AppStartMetrics.p().k(this.d).e();
        if (!this.e || gf3VarE == null) {
            return;
        }
        S(this.j, gf3VarE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(WeakReference weakReference, String str, lg1 lg1Var) {
        Activity activity = (Activity) weakReference.get();
        if (activity != null) {
            this.r.n(activity, lg1Var.d());
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.d;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().c(SentryLevel.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void M0(ig1 ig1Var, ig1 ig1Var2) {
        if (ig1Var == null || ig1Var.isFinished()) {
            return;
        }
        ig1Var.setDescription(o0(ig1Var));
        gf3 gf3VarO = ig1Var2 != null ? ig1Var2.o() : null;
        if (gf3VarO == null) {
            gf3VarO = ig1Var.p();
        }
        T(ig1Var, gf3VarO, SpanStatus.DEADLINE_EXCEEDED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void K0(ig1 ig1Var, ig1 ig1Var2) {
        AppStartMetrics appStartMetricsP = AppStartMetrics.p();
        qx3 qx3VarJ = appStartMetricsP.j();
        qx3 qx3VarQ = appStartMetricsP.q();
        if (qx3VarJ.n() && qx3VarJ.m()) {
            qx3VarJ.v();
        }
        if (qx3VarQ.n() && qx3VarQ.m()) {
            qx3VarQ.v();
        }
        J();
        SentryAndroidOptions sentryAndroidOptions = this.d;
        if (sentryAndroidOptions == null || ig1Var2 == null) {
            P(ig1Var2);
            return;
        }
        gf3 gf3VarNow = sentryAndroidOptions.getDateProvider().now();
        long millis = TimeUnit.NANOSECONDS.toMillis(gf3VarNow.c(ig1Var2.p()));
        Long lValueOf = Long.valueOf(millis);
        MeasurementUnit.Duration duration = MeasurementUnit.Duration.MILLISECOND;
        ig1Var2.k("time_to_initial_display", lValueOf, duration);
        if (ig1Var != null && ig1Var.isFinished()) {
            ig1Var.c(gf3VarNow);
            ig1Var2.k("time_to_full_display", Long.valueOf(millis), duration);
        }
        S(ig1Var2, gf3VarNow);
    }

    private void P(ig1 ig1Var) {
        if (ig1Var == null || ig1Var.isFinished()) {
            return;
        }
        ig1Var.finish();
    }

    private void P0(ig1 ig1Var) {
        if (ig1Var != null) {
            ig1Var.n().m("auto.ui.activity");
        }
    }

    private void Q0(Activity activity) {
        gf3 gf3VarH;
        Boolean boolValueOf;
        gf3 gf3Var;
        final WeakReference weakReference = new WeakReference(activity);
        if (this.f22380c == null || y0(activity)) {
            return;
        }
        if (!this.e) {
            this.q.put(activity, io.sentry.x.q());
            sy3.h(this.f22380c);
            return;
        }
        R0();
        final String strB0 = b0(activity);
        qx3 qx3VarK = AppStartMetrics.p().k(this.d);
        oy3 oy3Var = null;
        if (p.u() && qx3VarK.n()) {
            gf3VarH = qx3VarK.h();
            boolValueOf = Boolean.valueOf(AppStartMetrics.p().l() == AppStartMetrics.AppStartType.COLD);
        } else {
            gf3VarH = null;
            boolValueOf = null;
        }
        uz3 uz3Var = new uz3();
        uz3Var.n(30000L);
        if (this.d.isEnableActivityLifecycleTracingAutoFinish()) {
            uz3Var.o(this.d.getIdleTimeout());
            uz3Var.d(true);
        }
        uz3Var.r(true);
        uz3Var.q(new sz3() { // from class: m4
            @Override // defpackage.sz3
            public final void a(lg1 lg1Var) {
                this.f24089a.L0(weakReference, strB0, lg1Var);
            }
        });
        if (this.h || gf3VarH == null || boolValueOf == null) {
            gf3Var = this.n;
        } else {
            oy3 oy3VarI = AppStartMetrics.p().i();
            AppStartMetrics.p().A(null);
            oy3Var = oy3VarI;
            gf3Var = gf3VarH;
        }
        uz3Var.p(gf3Var);
        uz3Var.m(oy3Var != null);
        final lg1 lg1VarY = this.f22380c.y(new qz3(strB0, TransactionNameSource.COMPONENT, "ui.load", oy3Var), uz3Var);
        P0(lg1VarY);
        if (!this.h && gf3VarH != null && boolValueOf != null) {
            ig1 ig1VarA = lg1VarY.a(l0(boolValueOf.booleanValue()), k0(boolValueOf.booleanValue()), gf3VarH, Instrumenter.SENTRY);
            this.j = ig1VarA;
            P0(ig1VarA);
            J();
        }
        String strT0 = t0(strB0);
        Instrumenter instrumenter = Instrumenter.SENTRY;
        final ig1 ig1VarA2 = lg1VarY.a("ui.load.initial_display", strT0, gf3Var, instrumenter);
        this.k.put(activity, ig1VarA2);
        P0(ig1VarA2);
        if (this.f && this.i != null && this.d != null) {
            final ig1 ig1VarA3 = lg1VarY.a("ui.load.full_display", p0(strB0), gf3Var, instrumenter);
            P0(ig1VarA3);
            try {
                this.l.put(activity, ig1VarA3);
                this.p = this.d.getExecutorService().b(new Runnable() { // from class: n4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24481a.M0(ig1VarA3, ig1VarA2);
                    }
                }, 25000L);
            } catch (RejectedExecutionException e) {
                this.d.getLogger().b(SentryLevel.ERROR, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?", e);
            }
        }
        this.f22380c.x(new xc3() { // from class: o4
            @Override // defpackage.xc3
            public final void a(o oVar) {
                this.f24722a.N0(lg1VarY, oVar);
            }
        });
        this.q.put(activity, lg1VarY);
    }

    private void R0() {
        for (Map.Entry<Activity, lg1> entry : this.q.entrySet()) {
            V(entry.getValue(), this.k.get(entry.getKey()), this.l.get(entry.getKey()));
        }
    }

    private void S(ig1 ig1Var, gf3 gf3Var) {
        T(ig1Var, gf3Var, null);
    }

    private void S0(Activity activity, boolean z) {
        if (this.e && z) {
            V(this.q.get(activity), null, null);
        }
    }

    private void T(ig1 ig1Var, gf3 gf3Var, SpanStatus spanStatus) {
        if (ig1Var == null || ig1Var.isFinished()) {
            return;
        }
        if (spanStatus == null) {
            spanStatus = ig1Var.getStatus() != null ? ig1Var.getStatus() : SpanStatus.OK;
        }
        ig1Var.b(spanStatus, gf3Var);
    }

    private void U(ig1 ig1Var, SpanStatus spanStatus) {
        if (ig1Var == null || ig1Var.isFinished()) {
            return;
        }
        ig1Var.j(spanStatus);
    }

    private void V(final lg1 lg1Var, ig1 ig1Var, ig1 ig1Var2) {
        if (lg1Var == null || lg1Var.isFinished()) {
            return;
        }
        U(ig1Var, SpanStatus.DEADLINE_EXCEEDED);
        M0(ig1Var2, ig1Var);
        F();
        SpanStatus status = lg1Var.getStatus();
        if (status == null) {
            status = SpanStatus.OK;
        }
        lg1Var.j(status);
        lf1 lf1Var = this.f22380c;
        if (lf1Var != null) {
            lf1Var.x(new xc3() { // from class: i4
                @Override // defpackage.xc3
                public final void a(o oVar) {
                    this.f22089a.F0(lg1Var, oVar);
                }
            });
        }
    }

    private String b0(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    private String k0(boolean z) {
        return z ? "Cold Start" : "Warm Start";
    }

    private String l0(boolean z) {
        return z ? "app.start.cold" : "app.start.warm";
    }

    private String o0(ig1 ig1Var) {
        String description = ig1Var.getDescription();
        if (description != null && description.endsWith(" - Deadline Exceeded")) {
            return description;
        }
        return ig1Var.getDescription() + " - Deadline Exceeded";
    }

    private String p0(String str) {
        return str + " full display";
    }

    private String t0(String str) {
        return str + " initial display";
    }

    private boolean v0(SentryAndroidOptions sentryAndroidOptions) {
        return sentryAndroidOptions.isTracingEnabled() && sentryAndroidOptions.isEnableAutoActivityLifecycleTracing();
    }

    private boolean y0(Activity activity) {
        return this.q.containsKey(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void N0(final io.sentry.o oVar, final lg1 lg1Var) {
        oVar.H(new e0.c() { // from class: p4
            @Override // io.sentry.e0.c
            public final void a(lg1 lg1Var2) {
                this.f25116a.A0(oVar, lg1Var, lg1Var2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void F0(final io.sentry.o oVar, final lg1 lg1Var) {
        oVar.H(new e0.c() { // from class: l4
            @Override // io.sentry.e0.c
            public final void a(lg1 lg1Var2) {
                ActivityLifecycleIntegration.C0(lg1Var, oVar, lg1Var2);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f22378a.unregisterActivityLifecycleCallbacks(this);
        SentryAndroidOptions sentryAndroidOptions = this.d;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "ActivityLifecycleIntegration removed.", new Object[0]);
        }
        this.r.p();
    }

    @Override // defpackage.gm1
    public void m(lf1 lf1Var, SentryOptions sentryOptions) {
        this.d = (SentryAndroidOptions) tl2.c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f22380c = (lf1) tl2.c(lf1Var, "Hub is required");
        this.e = v0(this.d);
        this.i = this.d.getFullyDisplayedReporter();
        this.f = this.d.isEnableTimeToFullDisplayTracing();
        this.f22378a.registerActivityLifecycleCallbacks(this);
        this.d.getLogger().c(SentryLevel.DEBUG, "ActivityLifecycleIntegration installed.", new Object[0]);
        hm1.a("ActivityLifecycle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        a31 a31Var;
        SentryAndroidOptions sentryAndroidOptions;
        if (!this.g) {
            onActivityPreCreated(activity, bundle);
        }
        if (this.f22380c != null && (sentryAndroidOptions = this.d) != null && sentryAndroidOptions.isEnableScreenTracking()) {
            final String strA = fx.a(activity);
            this.f22380c.x(new xc3() { // from class: j4
                @Override // defpackage.xc3
                public final void a(o oVar) {
                    oVar.C(strA);
                }
            });
        }
        Q0(activity);
        final ig1 ig1Var = this.l.get(activity);
        this.h = true;
        if (this.e && ig1Var != null && (a31Var = this.i) != null) {
            a31Var.b(new a31.a() { // from class: k4
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityDestroyed(Activity activity) {
        this.m.remove(activity);
        if (this.e) {
            U(this.j, SpanStatus.CANCELLED);
            ig1 ig1Var = this.k.get(activity);
            ig1 ig1Var2 = this.l.get(activity);
            U(ig1Var, SpanStatus.DEADLINE_EXCEEDED);
            M0(ig1Var2, ig1Var);
            F();
            S0(activity, true);
            this.j = null;
            this.k.remove(activity);
            this.l.remove(activity);
        }
        this.q.remove(activity);
        if (this.q.isEmpty() && !activity.isChangingConfigurations()) {
            H();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityPaused(Activity activity) {
        if (!this.g) {
            onActivityPrePaused(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        if (this.j == null) {
            this.m.remove(activity);
            return;
        }
        q4 q4Var = this.m.get(activity);
        if (q4Var != null) {
            q4Var.c().v();
            q4Var.c().q(activity.getClass().getName() + ".onCreate");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        q4 q4VarRemove = this.m.remove(activity);
        if (this.j == null || q4VarRemove == null) {
            return;
        }
        q4VarRemove.d().v();
        q4VarRemove.d().q(activity.getClass().getName() + ".onStart");
        AppStartMetrics.p().e(q4VarRemove);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        if (this.h) {
            return;
        }
        lf1 lf1Var = this.f22380c;
        this.n = lf1Var != null ? lf1Var.getOptions().getDateProvider().now() : a8.a();
        this.o = SystemClock.uptimeMillis();
        q4 q4Var = new q4();
        q4Var.c().s(this.o);
        this.m.put(activity, q4Var);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPrePaused(Activity activity) {
        this.h = true;
        lf1 lf1Var = this.f22380c;
        this.n = lf1Var != null ? lf1Var.getOptions().getDateProvider().now() : a8.a();
        this.o = SystemClock.uptimeMillis();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreStarted(Activity activity) {
        q4 q4Var;
        if (this.j == null || (q4Var = this.m.get(activity)) == null) {
            return;
        }
        q4Var.d().s(SystemClock.uptimeMillis());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        if (!this.g) {
            onActivityPostStarted(activity);
        }
        if (this.e) {
            final ig1 ig1Var = this.k.get(activity);
            final ig1 ig1Var2 = this.l.get(activity);
            if (activity.getWindow() != null) {
                ox0.f(activity, new Runnable() { // from class: g4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21440a.J0(ig1Var2, ig1Var);
                    }
                }, this.f22379b);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: h4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f21739a.K0(ig1Var2, ig1Var);
                    }
                });
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (!this.g) {
            onActivityPostCreated(activity, null);
            onActivityPreStarted(activity);
        }
        if (this.e) {
            this.r.e(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
