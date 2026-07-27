package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import defpackage.b90;
import defpackage.hh3;
import defpackage.i8;
import defpackage.iq;
import defpackage.jd1;
import defpackage.lh3;
import defpackage.od1;
import defpackage.qx3;
import defpackage.tl2;
import defpackage.y44;
import defpackage.yp0;
import io.sentry.SentryLevel;
import io.sentry.SentryReplayEvent;
import io.sentry.android.core.p;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.g1;
import io.sentry.l0;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
final class s implements yp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f22510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final iq f22511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SentryAndroidOptions f22512c;
    private final Future<t> d;

    public s(Context context, iq iqVar, final SentryAndroidOptions sentryAndroidOptions) {
        this.f22510a = (Context) tl2.c(p.h(context), "The application context is required.");
        this.f22511b = (iq) tl2.c(iqVar, "The BuildInfoProvider is required.");
        this.f22512c = (SentryAndroidOptions) tl2.c(sentryAndroidOptions, "The options object is required.");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.d = executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: io.sentry.android.core.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f22508a.e(sentryAndroidOptions);
            }
        });
        executorServiceNewSingleThreadExecutor.shutdown();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void c(io.sentry.g1 r4) {
        /*
            java.util.List r4 = r4.p0()
            if (r4 == 0) goto L4d
            int r0 = r4.size()
            r1 = 1
            if (r0 <= r1) goto L4d
            int r0 = r4.size()
            int r0 = r0 - r1
            java.lang.Object r0 = r4.get(r0)
            qf3 r0 = (defpackage.qf3) r0
            java.lang.String r2 = r0.h()
            java.lang.String r3 = "java.lang"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L4d
            fh3 r0 = r0.i()
            if (r0 == 0) goto L4d
            java.util.List r0 = r0.d()
            if (r0 == 0) goto L4d
            java.util.Iterator r0 = r0.iterator()
        L34:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r0.next()
            eh3 r2 = (defpackage.eh3) r2
            java.lang.String r3 = "com.android.internal.os.RuntimeInit$MethodAndArgsCaller"
            java.lang.String r2 = r2.r()
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L34
            goto L4e
        L4d:
            r1 = 0
        L4e:
            if (r1 == 0) goto L53
            java.util.Collections.reverse(r4)
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.s.c(io.sentry.g1):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t e(SentryAndroidOptions sentryAndroidOptions) throws Exception {
        return t.i(this.f22510a, sentryAndroidOptions);
    }

    private void f(l0 l0Var) {
        String str;
        io.sentry.protocol.e operatingSystem = l0Var.C().getOperatingSystem();
        try {
            l0Var.C().setOperatingSystem(this.d.get().j());
        } catch (Throwable th) {
            this.f22512c.getLogger().b(SentryLevel.ERROR, "Failed to retrieve os system", th);
        }
        if (operatingSystem != null) {
            String strG = operatingSystem.g();
            if (strG == null || strG.isEmpty()) {
                str = "os_1";
            } else {
                str = "os_" + strG.trim().toLowerCase(Locale.ROOT);
            }
            l0Var.C().put(str, operatingSystem);
        }
    }

    private void h(l0 l0Var) {
        y44 y44VarQ = l0Var.Q();
        if (y44VarQ == null) {
            y44VarQ = new y44();
            l0Var.f0(y44VarQ);
        }
        if (y44VarQ.m() == null) {
            y44VarQ.q(w.a(this.f22510a));
        }
        if (y44VarQ.n() == null && this.f22512c.isSendDefaultPii()) {
            y44VarQ.r("{{auto}}");
        }
    }

    private void i(l0 l0Var, jd1 jd1Var) {
        io.sentry.protocol.a app = l0Var.C().getApp();
        if (app == null) {
            app = new io.sentry.protocol.a();
        }
        j(app, jd1Var);
        n(l0Var, app);
        l0Var.C().setApp(app);
    }

    private void j(io.sentry.protocol.a aVar, jd1 jd1Var) {
        Boolean boolB;
        aVar.n(p.j(this.f22510a));
        qx3 qx3VarK = AppStartMetrics.p().k(this.f22512c);
        if (qx3VarK.n()) {
            aVar.o(b90.n(qx3VarK.h()));
        }
        if (od1.i(jd1Var) || aVar.k() != null || (boolB = o.a().b()) == null) {
            return;
        }
        aVar.q(Boolean.valueOf(!boolB.booleanValue()));
    }

    private void k(l0 l0Var, boolean z, boolean z2) {
        h(l0Var);
        l(l0Var, z, z2);
        o(l0Var);
    }

    private void l(l0 l0Var, boolean z, boolean z2) {
        if (l0Var.C().getDevice() == null) {
            try {
                l0Var.C().setDevice(this.d.get().a(z, z2));
            } catch (Throwable th) {
                this.f22512c.getLogger().b(SentryLevel.ERROR, "Failed to retrieve device info", th);
            }
            f(l0Var);
        }
    }

    private void m(l0 l0Var, String str) {
        if (l0Var.E() == null) {
            l0Var.T(str);
        }
    }

    private void n(l0 l0Var, io.sentry.protocol.a aVar) {
        PackageInfo packageInfoQ = p.q(this.f22510a, 4096, this.f22512c.getLogger(), this.f22511b);
        if (packageInfoQ != null) {
            m(l0Var, p.s(packageInfoQ, this.f22511b));
            p.D(packageInfoQ, this.f22511b, aVar);
        }
    }

    private void o(l0 l0Var) {
        try {
            p.a aVarL = this.d.get().l();
            if (aVarL != null) {
                for (Map.Entry<String, String> entry : aVarL.a().entrySet()) {
                    l0Var.d0(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th) {
            this.f22512c.getLogger().b(SentryLevel.ERROR, "Error getting side loaded info.", th);
        }
    }

    private void p(g1 g1Var, jd1 jd1Var) {
        if (g1Var.t0() != null) {
            boolean zI = od1.i(jd1Var);
            for (hh3 hh3Var : g1Var.t0()) {
                boolean zD = i8.b().d(hh3Var);
                if (hh3Var.o() == null) {
                    hh3Var.r(Boolean.valueOf(zD));
                }
                if (!zI && hh3Var.p() == null) {
                    hh3Var.v(Boolean.valueOf(zD));
                }
            }
        }
    }

    private boolean q(l0 l0Var, jd1 jd1Var) {
        if (od1.u(jd1Var)) {
            return true;
        }
        this.f22512c.getLogger().c(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", l0Var.G());
        return false;
    }

    @Override // defpackage.yp0
    public g1 b(g1 g1Var, jd1 jd1Var) {
        boolean zQ = q(g1Var, jd1Var);
        if (zQ) {
            i(g1Var, jd1Var);
            p(g1Var, jd1Var);
        }
        k(g1Var, true, zQ);
        c(g1Var);
        return g1Var;
    }

    @Override // defpackage.yp0
    public lh3 d(lh3 lh3Var, jd1 jd1Var) {
        boolean zQ = q(lh3Var, jd1Var);
        if (zQ) {
            i(lh3Var, jd1Var);
        }
        k(lh3Var, false, zQ);
        return lh3Var;
    }

    @Override // defpackage.yp0
    public SentryReplayEvent g(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        boolean zQ = q(sentryReplayEvent, jd1Var);
        if (zQ) {
            i(sentryReplayEvent, jd1Var);
        }
        k(sentryReplayEvent, false, zQ);
        return sentryReplayEvent;
    }
}
