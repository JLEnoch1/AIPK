package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import defpackage.gm1;
import defpackage.h8;
import defpackage.iq;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.pv1;
import defpackage.qx3;
import defpackage.ro2;
import defpackage.xc3;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.e0;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.j0;
import io.sentry.o;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f22460a = SystemClock.uptimeMillis();

    private static void d(SentryOptions sentryOptions, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (gm1 gm1Var : sentryOptions.getIntegrations()) {
            if (z && (gm1Var instanceof FragmentLifecycleIntegration)) {
                arrayList2.add(gm1Var);
            }
            if (z2 && (gm1Var instanceof SentryTimberIntegration)) {
                arrayList.add(gm1Var);
            }
        }
        if (arrayList2.size() > 1) {
            for (int i = 0; i < arrayList2.size() - 1; i++) {
                sentryOptions.getIntegrations().remove((gm1) arrayList2.get(i));
            }
        }
        if (arrayList.size() > 1) {
            for (int i2 = 0; i2 < arrayList.size() - 1; i2++) {
                sentryOptions.getIntegrations().remove((gm1) arrayList.get(i2));
            }
        }
    }

    public static void e(Context context, mf1 mf1Var) {
        f(context, mf1Var, new j0.a() { // from class: af3
            @Override // io.sentry.j0.a
            public final void a(SentryOptions sentryOptions) {
                e0.h((SentryAndroidOptions) sentryOptions);
            }
        });
    }

    @SuppressLint({"NewApi"})
    public static synchronized void f(final Context context, final mf1 mf1Var, final j0.a<SentryAndroidOptions> aVar) {
        try {
            try {
                j0.q(ro2.a(SentryAndroidOptions.class), new j0.a() { // from class: bf3
                    @Override // io.sentry.j0.a
                    public final void a(SentryOptions sentryOptions) {
                        e0.i(mf1Var, context, aVar, (SentryAndroidOptions) sentryOptions);
                    }
                }, true);
                lf1 lf1VarO = j0.o();
                if (p.u()) {
                    if (lf1VarO.getOptions().isEnableAutoSessionTracking()) {
                        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        lf1VarO.x(new xc3() { // from class: cf3
                            @Override // defpackage.xc3
                            public final void a(o oVar) {
                                e0.j(atomicBoolean, oVar);
                            }
                        });
                        if (!atomicBoolean.get()) {
                            lf1VarO.v();
                        }
                    }
                    lf1VarO.getOptions().getReplayController().start();
                }
            } catch (InstantiationException e) {
                mf1Var.b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e);
            } catch (NoSuchMethodException e2) {
                mf1Var.b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e2);
                throw new RuntimeException("Failed to initialize Sentry's SDK", e2);
            }
        } catch (IllegalAccessException e3) {
            mf1Var.b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e3);
            throw new RuntimeException("Failed to initialize Sentry's SDK", e3);
        } catch (InvocationTargetException e4) {
            mf1Var.b(SentryLevel.FATAL, "Fatal error during SentryAndroid.init(...)", e4);
            throw new RuntimeException("Failed to initialize Sentry's SDK", e4);
        }
    }

    public static void g(Context context, j0.a<SentryAndroidOptions> aVar) {
        f(context, new h8(), aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(SentryAndroidOptions sentryAndroidOptions) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(mf1 mf1Var, Context context, j0.a aVar, SentryAndroidOptions sentryAndroidOptions) {
        pv1 pv1Var = new pv1();
        boolean zB = pv1Var.b("timber.log.Timber", sentryAndroidOptions);
        boolean z = pv1Var.b("androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks", sentryAndroidOptions) && pv1Var.b("io.sentry.android.fragment.FragmentLifecycleIntegration", sentryAndroidOptions);
        boolean z2 = zB && pv1Var.b("io.sentry.android.timber.SentryTimberIntegration", sentryAndroidOptions);
        boolean zB2 = pv1Var.b("io.sentry.android.replay.ReplayIntegration", sentryAndroidOptions);
        iq iqVar = new iq(mf1Var);
        pv1 pv1Var2 = new pv1();
        d dVar = new d(pv1Var2, sentryAndroidOptions);
        h.k(sentryAndroidOptions, context, mf1Var, iqVar);
        h.g(context, sentryAndroidOptions, iqVar, pv1Var2, dVar, z, z2, zB2);
        try {
            aVar.a(sentryAndroidOptions);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().b(SentryLevel.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
        AppStartMetrics appStartMetricsP = AppStartMetrics.p();
        if (sentryAndroidOptions.isEnablePerformanceV2() && iqVar.d() >= 24) {
            qx3 qx3VarJ = appStartMetricsP.j();
            if (qx3VarJ.l()) {
                qx3VarJ.s(Process.getStartUptimeMillis());
            }
        }
        if (context.getApplicationContext() instanceof Application) {
            appStartMetricsP.y((Application) context.getApplicationContext());
        }
        qx3 qx3VarQ = appStartMetricsP.q();
        if (qx3VarQ.l()) {
            qx3VarQ.s(f22460a);
        }
        h.f(sentryAndroidOptions, context, iqVar, pv1Var2, dVar);
        d(sentryAndroidOptions, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(AtomicBoolean atomicBoolean, io.sentry.o oVar) {
        Session sessionY = oVar.y();
        if (sessionY == null || sessionY.k() == null) {
            return;
        }
        atomicBoolean.set(true);
    }
}
