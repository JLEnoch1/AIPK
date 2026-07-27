package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import defpackage.bh0;
import defpackage.c9;
import defpackage.d8;
import defpackage.df3;
import defpackage.gg3;
import defpackage.i8;
import defpackage.iq;
import defpackage.j8;
import defpackage.mf1;
import defpackage.mg1;
import defpackage.mn3;
import defpackage.n60;
import defpackage.o8;
import defpackage.oe3;
import defpackage.pv1;
import defpackage.tf;
import defpackage.tl2;
import defpackage.uf;
import defpackage.ve2;
import defpackage.x7;
import defpackage.xt1;
import defpackage.y7;
import io.sentry.SentryLevel;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.replay.DefaultReplayBreadcrumbConverter;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.compose.gestures.ComposeGestureTargetLocator;
import io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter;
import io.sentry.h0;
import io.sentry.i0;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
final class h {
    static File d(Context context) {
        return new File(context.getCacheDir(), "sentry");
    }

    private static String e(PackageInfo packageInfo, String str) {
        return packageInfo.packageName + "@" + packageInfo.versionName + "+" + str;
    }

    static void f(SentryAndroidOptions sentryAndroidOptions, Context context, iq iqVar, pv1 pv1Var, d dVar) {
        if (sentryAndroidOptions.getCacheDirPath() != null && (sentryAndroidOptions.getEnvelopeDiskCache() instanceof ve2)) {
            sentryAndroidOptions.setEnvelopeDiskCache(new d8(sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getConnectionStatusProvider() instanceof io.sentry.s) {
            sentryAndroidOptions.setConnectionStatusProvider(new x7(context, sentryAndroidOptions.getLogger(), iqVar));
        }
        if (sentryAndroidOptions.getCacheDirPath() != null) {
            sentryAndroidOptions.addScopeObserver(new io.sentry.cache.c(sentryAndroidOptions));
            sentryAndroidOptions.addOptionsObserver(new io.sentry.cache.b(sentryAndroidOptions));
        }
        sentryAndroidOptions.addEventProcessor(new io.sentry.d(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new s(context, iqVar, sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new c0(sentryAndroidOptions, dVar));
        sentryAndroidOptions.addEventProcessor(new ScreenshotEventProcessor(sentryAndroidOptions, iqVar));
        sentryAndroidOptions.addEventProcessor(new ViewHierarchyEventProcessor(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new n(context, sentryAndroidOptions, iqVar));
        sentryAndroidOptions.setTransportGate(new l(sentryAndroidOptions));
        synchronized (AppStartMetrics.p()) {
            mg1 mg1VarH = AppStartMetrics.p().h();
            if (mg1VarH != null) {
                sentryAndroidOptions.setTransactionProfiler(mg1VarH);
                AppStartMetrics.p().z(null);
            } else {
                sentryAndroidOptions.setTransactionProfiler(new k(context, sentryAndroidOptions, iqVar, (gg3) tl2.c(sentryAndroidOptions.getFrameMetricsCollector(), "options.getFrameMetricsCollector is required")));
            }
        }
        sentryAndroidOptions.setModulesLoader(new uf(context, sentryAndroidOptions.getLogger()));
        sentryAndroidOptions.setDebugMetaLoader(new tf(context, sentryAndroidOptions.getLogger()));
        boolean zB = pv1Var.b("androidx.core.view.ScrollingView", sentryAndroidOptions);
        boolean zB2 = pv1Var.b("androidx.compose.ui.node.Owner", sentryAndroidOptions);
        if (sentryAndroidOptions.getGestureTargetLocators().isEmpty()) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new o8(zB));
            if (zB2 && pv1Var.b("io.sentry.compose.gestures.ComposeGestureTargetLocator", sentryAndroidOptions)) {
                arrayList.add(new ComposeGestureTargetLocator(sentryAndroidOptions.getLogger()));
            }
            sentryAndroidOptions.setGestureTargetLocators(arrayList);
        }
        if (sentryAndroidOptions.getViewHierarchyExporters().isEmpty() && zB2 && pv1Var.b("io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter", sentryAndroidOptions)) {
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(new ComposeViewHierarchyExporter(sentryAndroidOptions.getLogger()));
            sentryAndroidOptions.setViewHierarchyExporters(arrayList2);
        }
        sentryAndroidOptions.setMainThreadChecker(i8.b());
        if (sentryAndroidOptions.getPerformanceCollectors().isEmpty()) {
            sentryAndroidOptions.addPerformanceCollector(new j8());
            sentryAndroidOptions.addPerformanceCollector(new y7(sentryAndroidOptions.getLogger(), iqVar));
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                sentryAndroidOptions.addPerformanceCollector(new mn3(sentryAndroidOptions, (gg3) tl2.c(sentryAndroidOptions.getFrameMetricsCollector(), "options.getFrameMetricsCollector is required")));
            }
        }
        sentryAndroidOptions.setTransactionPerformanceCollector(new bh0(sentryAndroidOptions));
    }

    static void g(Context context, final SentryAndroidOptions sentryAndroidOptions, iq iqVar, pv1 pv1Var, d dVar, boolean z, boolean z2, boolean z3) {
        xt1 xt1Var = new xt1(new xt1.a() { // from class: io.sentry.android.core.e
            @Override // xt1.a
            public final Object a() {
                return h.h(sentryAndroidOptions);
            }
        });
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new h0(new oe3() { // from class: io.sentry.android.core.f
            @Override // defpackage.oe3
            public final String a() {
                return sentryAndroidOptions.getCacheDirPath();
            }
        }), xt1Var));
        sentryAndroidOptions.addIntegration(new NdkIntegration(pv1Var.c("io.sentry.android.ndk.SentryNdk", sentryAndroidOptions.getLogger())));
        sentryAndroidOptions.addIntegration(EnvelopeFileObserverIntegration.h());
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new i0(new oe3() { // from class: io.sentry.android.core.g
            @Override // defpackage.oe3
            public final String a() {
                return sentryAndroidOptions.getOutboxPath();
            }
        }), xt1Var));
        sentryAndroidOptions.addIntegration(new AppLifecycleIntegration());
        sentryAndroidOptions.addIntegration(c9.a(context, iqVar));
        if (context instanceof Application) {
            Application application = (Application) context;
            sentryAndroidOptions.addIntegration(new ActivityLifecycleIntegration(application, iqVar, dVar));
            sentryAndroidOptions.addIntegration(new ActivityBreadcrumbsIntegration(application));
            sentryAndroidOptions.addIntegration(new CurrentActivityIntegration(application));
            sentryAndroidOptions.addIntegration(new UserInteractionIntegration(application, pv1Var));
            if (z) {
                sentryAndroidOptions.addIntegration(new FragmentLifecycleIntegration(application, true, true));
            }
        } else {
            sentryAndroidOptions.getLogger().c(SentryLevel.WARNING, "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed.", new Object[0]);
        }
        if (z2) {
            sentryAndroidOptions.addIntegration(new SentryTimberIntegration());
        }
        sentryAndroidOptions.addIntegration(new AppComponentsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new SystemEventsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new NetworkBreadcrumbsIntegration(context, iqVar, sentryAndroidOptions.getLogger()));
        if (z3) {
            ReplayIntegration replayIntegration = new ReplayIntegration(context, n60.b());
            replayIntegration.t0(new DefaultReplayBreadcrumbConverter());
            sentryAndroidOptions.addIntegration(replayIntegration);
            sentryAndroidOptions.setReplayController(replayIntegration);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean h(SentryAndroidOptions sentryAndroidOptions) {
        return Boolean.valueOf(d8.R(sentryAndroidOptions));
    }

    static void k(SentryAndroidOptions sentryAndroidOptions, Context context, mf1 mf1Var, iq iqVar) {
        tl2.c(context, "The context is required.");
        Context contextH = p.h(context);
        tl2.c(sentryAndroidOptions, "The options object is required.");
        tl2.c(mf1Var, "The ILogger object is required.");
        sentryAndroidOptions.setLogger(mf1Var);
        sentryAndroidOptions.setDateProvider(new df3());
        sentryAndroidOptions.setFlushTimeoutMillis(4000L);
        sentryAndroidOptions.setFrameMetricsCollector(new gg3(contextH, mf1Var, iqVar));
        a0.a(contextH, sentryAndroidOptions, iqVar);
        sentryAndroidOptions.setCacheDirPath(d(contextH).getAbsolutePath());
        l(sentryAndroidOptions, contextH, iqVar);
    }

    private static void l(SentryAndroidOptions sentryAndroidOptions, Context context, iq iqVar) {
        PackageInfo packageInfoR = p.r(context, iqVar);
        if (packageInfoR != null) {
            if (sentryAndroidOptions.getRelease() == null) {
                sentryAndroidOptions.setRelease(e(packageInfoR, p.s(packageInfoR, iqVar)));
            }
            String str = packageInfoR.packageName;
            if (str != null && !str.startsWith("android.")) {
                sentryAndroidOptions.addInAppInclude(str);
            }
        }
        if (sentryAndroidOptions.getDistinctId() == null) {
            try {
                sentryAndroidOptions.setDistinctId(w.a(context));
            } catch (RuntimeException e) {
                sentryAndroidOptions.getLogger().b(SentryLevel.ERROR, "Could not generate distinct Id.", e);
            }
        }
    }
}
