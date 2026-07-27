package io.sentry.android.core;

import android.os.Looper;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import defpackage.dh3;
import defpackage.jd1;
import defpackage.lh3;
import defpackage.mg3;
import defpackage.q4;
import defpackage.qx3;
import defpackage.tl2;
import defpackage.xp0;
import defpackage.y12;
import defpackage.yp0;
import io.sentry.MeasurementUnit;
import io.sentry.SentryReplayEvent;
import io.sentry.SpanStatus;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.g1;
import io.sentry.p1;
import io.sentry.r1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
final class c0 implements yp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22447a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f22448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SentryAndroidOptions f22449c;

    c0(SentryAndroidOptions sentryAndroidOptions, d dVar) {
        this.f22449c = (SentryAndroidOptions) tl2.c(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f22448b = (d) tl2.c(dVar, "ActivityFramesTracker is required");
    }

    private void a(AppStartMetrics appStartMetrics, lh3 lh3Var) {
        p1 trace;
        r1 r1VarE;
        if (appStartMetrics.l() == AppStartMetrics.AppStartType.UNKNOWN || (trace = lh3Var.C().getTrace()) == null) {
            return;
        }
        mg3 mg3VarK = trace.k();
        for (dh3 dh3Var : lh3Var.q0()) {
            if (dh3Var.d().contentEquals("app.start.cold") || dh3Var.d().contentEquals("app.start.warm")) {
                r1VarE = dh3Var.e();
                break;
            }
        }
        r1VarE = null;
        if (appStartMetrics.l() == AppStartMetrics.AppStartType.COLD) {
            long jN = appStartMetrics.n();
            qx3 qx3VarJ = appStartMetrics.j();
            if (qx3VarJ.n() && Math.abs(jN - qx3VarJ.k()) <= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                qx3 qx3Var = new qx3();
                qx3Var.s(qx3VarJ.k());
                qx3Var.r(qx3VarJ.i());
                qx3Var.t(jN);
                qx3Var.q("Process Initialization");
                lh3Var.q0().add(h(qx3Var, r1VarE, mg3VarK, "process.load"));
            }
            List<qx3> listO = appStartMetrics.o();
            if (!listO.isEmpty()) {
                Iterator<qx3> it = listO.iterator();
                while (it.hasNext()) {
                    lh3Var.q0().add(h(it.next(), r1VarE, mg3VarK, "contentprovider.load"));
                }
            }
            qx3 qx3VarM = appStartMetrics.m();
            if (qx3VarM.o()) {
                lh3Var.q0().add(h(qx3VarM, r1VarE, mg3VarK, "application.load"));
            }
        }
        for (q4 q4Var : appStartMetrics.g()) {
            if (q4Var.c().n() && q4Var.c().o()) {
                lh3Var.q0().add(h(q4Var.c(), r1VarE, mg3VarK, "activity.load"));
            }
            if (q4Var.d().n() && q4Var.d().o()) {
                lh3Var.q0().add(h(q4Var.d(), r1VarE, mg3VarK, "activity.load"));
            }
        }
    }

    private boolean c(lh3 lh3Var) {
        for (dh3 dh3Var : lh3Var.q0()) {
            if (dh3Var.d().contentEquals("app.start.cold") || dh3Var.d().contentEquals("app.start.warm")) {
                return true;
            }
        }
        p1 trace = lh3Var.C().getTrace();
        return trace != null && (trace.b().equals("app.start.cold") || trace.b().equals("app.start.warm"));
    }

    private static boolean e(double d, dh3 dh3Var) {
        return d >= dh3Var.f().doubleValue() && (dh3Var.g() == null || d <= dh3Var.g().doubleValue());
    }

    private void f(lh3 lh3Var) {
        Object obj;
        dh3 dh3Var = null;
        dh3 dh3Var2 = null;
        for (dh3 dh3Var3 : lh3Var.q0()) {
            if ("ui.load.initial_display".equals(dh3Var3.d())) {
                dh3Var = dh3Var3;
            } else if ("ui.load.full_display".equals(dh3Var3.d())) {
                dh3Var2 = dh3Var3;
            }
            if (dh3Var != null && dh3Var2 != null) {
                break;
            }
        }
        if (dh3Var == null && dh3Var2 == null) {
            return;
        }
        for (dh3 dh3Var4 : lh3Var.q0()) {
            if (dh3Var4 != dh3Var && dh3Var4 != dh3Var2) {
                Map<String, Object> mapB = dh3Var4.b();
                boolean z = false;
                boolean z2 = dh3Var != null && e(dh3Var4.f().doubleValue(), dh3Var) && (mapB == null || (obj = mapB.get("thread.name")) == null || "main".equals(obj));
                if (dh3Var2 != null && e(dh3Var4.f().doubleValue(), dh3Var2)) {
                    z = true;
                }
                if (z2 || z) {
                    Map<String, Object> mapB2 = dh3Var4.b();
                    if (mapB2 == null) {
                        mapB2 = new ConcurrentHashMap<>();
                        dh3Var4.h(mapB2);
                    }
                    if (z2) {
                        mapB2.put("ui.contributes_to_ttid", Boolean.TRUE);
                    }
                    if (z) {
                        mapB2.put("ui.contributes_to_ttfd", Boolean.TRUE);
                    }
                }
            }
        }
    }

    private static dh3 h(qx3 qx3Var, r1 r1Var, mg3 mg3Var, String str) {
        HashMap map = new HashMap(2);
        map.put("thread.id", Long.valueOf(Looper.getMainLooper().getThread().getId()));
        map.put("thread.name", "main");
        Boolean bool = Boolean.TRUE;
        map.put("ui.contributes_to_ttid", bool);
        map.put("ui.contributes_to_ttfd", bool);
        return new dh3(Double.valueOf(qx3Var.j()), Double.valueOf(qx3Var.g()), mg3Var, new r1(), r1Var, str, qx3Var.c(), SpanStatus.OK, "auto.ui", new ConcurrentHashMap(), new ConcurrentHashMap(), null, map);
    }

    @Override // defpackage.yp0
    public g1 b(g1 g1Var, jd1 jd1Var) {
        return g1Var;
    }

    @Override // defpackage.yp0
    public synchronized lh3 d(lh3 lh3Var, jd1 jd1Var) {
        Map<String, y12> mapQ;
        if (!this.f22449c.isTracingEnabled()) {
            return lh3Var;
        }
        AppStartMetrics appStartMetricsP = AppStartMetrics.p();
        if (c(lh3Var)) {
            if (appStartMetricsP.B()) {
                long jD = appStartMetricsP.k(this.f22449c).d();
                if (jD != 0) {
                    lh3Var.o0().put(appStartMetricsP.l() == AppStartMetrics.AppStartType.COLD ? "app_start_cold" : "app_start_warm", new y12(Float.valueOf(jD), MeasurementUnit.Duration.MILLISECOND.apiName()));
                    a(appStartMetricsP, lh3Var);
                    appStartMetricsP.w();
                }
            }
            io.sentry.protocol.a app = lh3Var.C().getApp();
            if (app == null) {
                app = new io.sentry.protocol.a();
                lh3Var.C().setApp(app);
            }
            app.s(appStartMetricsP.l() == AppStartMetrics.AppStartType.COLD ? "cold" : "warm");
        }
        f(lh3Var);
        mg3 mg3VarG = lh3Var.G();
        p1 trace = lh3Var.C().getTrace();
        if (mg3VarG != null && trace != null && trace.b().contentEquals("ui.load") && (mapQ = this.f22448b.q(mg3VarG)) != null) {
            lh3Var.o0().putAll(mapQ);
        }
        return lh3Var;
    }

    @Override // defpackage.yp0
    public /* synthetic */ SentryReplayEvent g(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        return xp0.b(this, sentryReplayEvent, jd1Var);
    }
}
