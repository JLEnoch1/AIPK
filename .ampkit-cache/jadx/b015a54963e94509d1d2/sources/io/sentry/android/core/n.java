package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.DisplayMetrics;
import androidx.annotation.WorkerThread;
import defpackage.ch3;
import defpackage.fh3;
import defpackage.gh3;
import defpackage.hh3;
import defpackage.iq;
import defpackage.jd1;
import defpackage.ld3;
import defpackage.lh3;
import defpackage.m50;
import defpackage.m63;
import defpackage.od1;
import defpackage.rf3;
import defpackage.rj;
import defpackage.sj;
import defpackage.xp0;
import defpackage.y44;
import defpackage.z12;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.core.p;
import io.sentry.g1;
import io.sentry.l0;
import io.sentry.p1;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.Device;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
@WorkerThread
public final class n implements sj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryAndroidOptions f22496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final iq f22497c;
    private final rf3 d;
    private final io.sentry.cache.c e;

    public n(Context context, SentryAndroidOptions sentryAndroidOptions, iq iqVar) {
        this.f22495a = p.h(context);
        this.f22496b = sentryAndroidOptions;
        this.f22497c = iqVar;
        this.e = sentryAndroidOptions.findPersistingScopeObserver();
        this.d = new rf3(new gh3(sentryAndroidOptions));
    }

    private void A(l0 l0Var) {
        if (l0Var.I() == null) {
            l0Var.Y("java");
        }
    }

    private void B(l0 l0Var) {
        if (l0Var.J() == null) {
            l0Var.Z((String) io.sentry.cache.b.a(this.f22496b, "release.json", String.class));
        }
    }

    private void C(g1 g1Var) {
        String str = (String) m(this.f22496b, "replay.json", String.class);
        if (!new File(this.f22496b.getCacheDirPath(), "replay_" + str).exists()) {
            if (!n(g1Var)) {
                return;
            }
            File[] fileArrListFiles = new File(this.f22496b.getCacheDirPath()).listFiles();
            String strSubstring = null;
            if (fileArrListFiles != null) {
                long jLastModified = Long.MIN_VALUE;
                for (File file : fileArrListFiles) {
                    if (file.isDirectory() && file.getName().startsWith("replay_") && file.lastModified() > jLastModified && file.lastModified() <= g1Var.u0().getTime()) {
                        jLastModified = file.lastModified();
                        strSubstring = file.getName().substring(7);
                    }
                }
            }
            str = strSubstring;
        }
        if (str == null) {
            return;
        }
        io.sentry.cache.c.O(this.f22496b, str, "replay.json");
        g1Var.C().put(Contexts.REPLAY_ID, str);
    }

    private void D(l0 l0Var) {
        if (l0Var.K() == null) {
            l0Var.a0((m63) m(this.f22496b, "request.json", m63.class));
        }
    }

    private void E(l0 l0Var) {
        Map map = (Map) m(this.f22496b, "tags.json", Map.class);
        if (map == null) {
            return;
        }
        if (l0Var.N() == null) {
            l0Var.e0(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!l0Var.N().containsKey(entry.getKey())) {
                l0Var.d0((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    private void F(l0 l0Var) {
        if (l0Var.L() == null) {
            l0Var.b0((ld3) io.sentry.cache.b.a(this.f22496b, "sdk-version.json", ld3.class));
        }
    }

    private void G(l0 l0Var) {
        try {
            p.a aVarL = t.i(this.f22495a, this.f22496b).l();
            if (aVarL != null) {
                for (Map.Entry<String, String> entry : aVarL.a().entrySet()) {
                    l0Var.d0(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable th) {
            this.f22496b.getLogger().b(SentryLevel.ERROR, "Error getting side loaded info.", th);
        }
    }

    private void H(g1 g1Var) {
        l(g1Var);
        G(g1Var);
    }

    private void I(g1 g1Var) {
        p1 p1Var = (p1) m(this.f22496b, "trace.json", p1.class);
        if (g1Var.C().getTrace() != null || p1Var == null || p1Var.h() == null || p1Var.k() == null) {
            return;
        }
        g1Var.C().setTrace(p1Var);
    }

    private void J(g1 g1Var) {
        String str = (String) m(this.f22496b, "transaction.json", String.class);
        if (g1Var.v0() == null) {
            g1Var.G0(str);
        }
    }

    private void K(l0 l0Var) {
        if (l0Var.Q() == null) {
            l0Var.f0((y44) m(this.f22496b, "user.json", y44.class));
        }
    }

    private void a(g1 g1Var, Object obj) {
        B(g1Var);
        u(g1Var);
        t(g1Var);
        r(g1Var);
        F(g1Var);
        o(g1Var, obj);
        z(g1Var);
    }

    private void c(g1 g1Var, Object obj) {
        D(g1Var);
        K(g1Var);
        E(g1Var);
        p(g1Var);
        w(g1Var);
        q(g1Var);
        J(g1Var);
        x(g1Var, obj);
        y(g1Var);
        I(g1Var);
        C(g1Var);
    }

    private hh3 e(List<hh3> list) {
        if (list == null) {
            return null;
        }
        for (hh3 hh3Var : list) {
            String strM = hh3Var.m();
            if (strM != null && strM.equals("main")) {
                return hh3Var;
            }
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    private Device f() {
        Device device = new Device();
        if (this.f22496b.isSendDefaultPii()) {
            device.g0(p.l(this.f22495a));
        }
        device.c0(Build.MANUFACTURER);
        device.Q(Build.BRAND);
        device.V(p.n(this.f22496b.getLogger()));
        device.e0(Build.MODEL);
        device.f0(Build.ID);
        device.M(p.k(this.f22497c));
        ActivityManager.MemoryInfo memoryInfoP = p.p(this.f22495a, this.f22496b.getLogger());
        if (memoryInfoP != null) {
            device.d0(i(memoryInfoP));
        }
        device.p0(this.f22497c.f());
        DisplayMetrics displayMetricsM = p.m(this.f22495a, this.f22496b.getLogger());
        if (displayMetricsM != null) {
            device.o0(Integer.valueOf(displayMetricsM.widthPixels));
            device.n0(Integer.valueOf(displayMetricsM.heightPixels));
            device.l0(Float.valueOf(displayMetricsM.density));
            device.m0(Integer.valueOf(displayMetricsM.densityDpi));
        }
        if (device.J() == null) {
            device.Y(h());
        }
        List<Integer> listC = m50.a().c();
        if (!listC.isEmpty()) {
            device.k0(Double.valueOf(((Integer) Collections.max(listC)).doubleValue()));
            device.j0(Integer.valueOf(listC.size()));
        }
        return device;
    }

    private String h() {
        try {
            return w.a(this.f22495a);
        } catch (Throwable th) {
            this.f22496b.getLogger().b(SentryLevel.ERROR, "Error getting installationId.", th);
            return null;
        }
    }

    private Long i(ActivityManager.MemoryInfo memoryInfo) {
        return Long.valueOf(memoryInfo.totalMem);
    }

    private boolean j(Object obj) {
        if (obj instanceof defpackage.o) {
            return "anr_background".equals(((defpackage.o) obj).h());
        }
        return false;
    }

    private void k(l0 l0Var) {
        String str;
        io.sentry.protocol.e operatingSystem = l0Var.C().getOperatingSystem();
        l0Var.C().setOperatingSystem(t.i(this.f22495a, this.f22496b).j());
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

    private void l(l0 l0Var) {
        y44 y44VarQ = l0Var.Q();
        if (y44VarQ == null) {
            y44VarQ = new y44();
            l0Var.f0(y44VarQ);
        }
        if (y44VarQ.m() == null) {
            y44VarQ.q(h());
        }
        if (y44VarQ.n() == null && this.f22496b.isSendDefaultPii()) {
            y44VarQ.r("{{auto}}");
        }
    }

    private <T> T m(SentryOptions sentryOptions, String str, Class<T> cls) {
        io.sentry.cache.c cVar = this.e;
        if (cVar == null) {
            return null;
        }
        return (T) cVar.L(sentryOptions, str, cls);
    }

    private boolean n(g1 g1Var) {
        String str = (String) io.sentry.cache.b.a(this.f22496b, "replay-error-sample-rate.json", String.class);
        if (str == null) {
            return false;
        }
        try {
            if (Double.parseDouble(str) >= ch3.a().nextDouble()) {
                return true;
            }
            this.f22496b.getLogger().c(SentryLevel.DEBUG, "Not capturing replay for ANR %s due to not being sampled.", g1Var.G());
            return false;
        } catch (Throwable th) {
            this.f22496b.getLogger().b(SentryLevel.ERROR, "Error parsing replay sample rate.", th);
            return false;
        }
    }

    private void o(l0 l0Var, Object obj) {
        io.sentry.protocol.a app = l0Var.C().getApp();
        if (app == null) {
            app = new io.sentry.protocol.a();
        }
        app.n(p.j(this.f22495a));
        app.q(Boolean.valueOf(!j(obj)));
        PackageInfo packageInfoR = p.r(this.f22495a, this.f22497c);
        if (packageInfoR != null) {
            app.m(packageInfoR.packageName);
        }
        String strJ = l0Var.J() != null ? l0Var.J() : (String) io.sentry.cache.b.a(this.f22496b, "release.json", String.class);
        if (strJ != null) {
            try {
                String strSubstring = strJ.substring(strJ.indexOf(64) + 1, strJ.indexOf(43));
                String strSubstring2 = strJ.substring(strJ.indexOf(43) + 1);
                app.p(strSubstring);
                app.l(strSubstring2);
            } catch (Throwable unused) {
                this.f22496b.getLogger().c(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", strJ);
            }
        }
        l0Var.C().setApp(app);
    }

    private void p(l0 l0Var) {
        List<io.sentry.c> list = (List) m(this.f22496b, "breadcrumbs.json", List.class);
        if (list == null) {
            return;
        }
        if (l0Var.B() == null) {
            l0Var.R(list);
        } else {
            l0Var.B().addAll(list);
        }
    }

    private void q(l0 l0Var) {
        Contexts contexts = (Contexts) m(this.f22496b, "contexts.json", Contexts.class);
        if (contexts == null) {
            return;
        }
        Contexts contextsC = l0Var.C();
        for (Map.Entry<String, Object> entry : new Contexts(contexts).entrySet()) {
            Object value = entry.getValue();
            if (!AgooConstants.MESSAGE_TRACE.equals(entry.getKey()) || !(value instanceof p1)) {
                if (!contextsC.containsKey(entry.getKey())) {
                    contextsC.put(entry.getKey(), value);
                }
            }
        }
    }

    private void r(l0 l0Var) {
        io.sentry.protocol.c cVarD = l0Var.D();
        if (cVarD == null) {
            cVarD = new io.sentry.protocol.c();
        }
        if (cVarD.c() == null) {
            cVarD.d(new ArrayList());
        }
        List<DebugImage> listC = cVarD.c();
        if (listC != null) {
            String str = (String) io.sentry.cache.b.a(this.f22496b, "proguard-uuid.json", String.class);
            if (str != null) {
                DebugImage debugImage = new DebugImage();
                debugImage.setType(DebugImage.PROGUARD);
                debugImage.setUuid(str);
                listC.add(debugImage);
            }
            l0Var.S(cVarD);
        }
    }

    private void s(l0 l0Var) {
        if (l0Var.C().getDevice() == null) {
            l0Var.C().setDevice(f());
        }
    }

    private void t(l0 l0Var) {
        String str;
        if (l0Var.E() == null) {
            l0Var.T((String) io.sentry.cache.b.a(this.f22496b, "dist.json", String.class));
        }
        if (l0Var.E() != null || (str = (String) io.sentry.cache.b.a(this.f22496b, "release.json", String.class)) == null) {
            return;
        }
        try {
            l0Var.T(str.substring(str.indexOf(43) + 1));
        } catch (Throwable unused) {
            this.f22496b.getLogger().c(SentryLevel.WARNING, "Failed to parse release from scope cache: %s", str);
        }
    }

    private void u(l0 l0Var) {
        if (l0Var.F() == null) {
            String environment = (String) io.sentry.cache.b.a(this.f22496b, "environment.json", String.class);
            if (environment == null) {
                environment = this.f22496b.getEnvironment();
            }
            l0Var.U(environment);
        }
    }

    private void v(g1 g1Var, Object obj) {
        z12 z12Var = new z12();
        if (((rj) obj).a()) {
            z12Var.j("AppExitInfo");
        } else {
            z12Var.j("HistoricalAppExitInfo");
        }
        String str = "ANR";
        if (j(obj)) {
            str = "Background ANR";
        }
        ApplicationNotResponding applicationNotResponding = new ApplicationNotResponding(str, Thread.currentThread());
        hh3 hh3VarE = e(g1Var.t0());
        if (hh3VarE == null) {
            hh3VarE = new hh3();
            hh3VarE.y(new fh3());
        }
        g1Var.z0(this.d.e(hh3VarE, z12Var, applicationNotResponding));
    }

    private void w(l0 l0Var) {
        Map map = (Map) m(this.f22496b, "extras.json", Map.class);
        if (map == null) {
            return;
        }
        if (l0Var.H() == null) {
            l0Var.X(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!l0Var.H().containsKey(entry.getKey())) {
                l0Var.H().put((String) entry.getKey(), entry.getValue());
            }
        }
    }

    private void x(g1 g1Var, Object obj) {
        List<String> list = (List) m(this.f22496b, "fingerprint.json", List.class);
        if (g1Var.q0() == null) {
            g1Var.A0(list);
        }
        boolean zJ = j(obj);
        if (g1Var.q0() == null) {
            String[] strArr = new String[2];
            strArr[0] = "{{ default }}";
            strArr[1] = zJ ? "background-anr" : "foreground-anr";
            g1Var.A0(Arrays.asList(strArr));
        }
    }

    private void y(g1 g1Var) {
        SentryLevel sentryLevel = (SentryLevel) m(this.f22496b, "level.json", SentryLevel.class);
        if (g1Var.r0() == null) {
            g1Var.B0(sentryLevel);
        }
    }

    private void z(l0 l0Var) {
        Map map = (Map) io.sentry.cache.b.a(this.f22496b, "tags.json", Map.class);
        if (map == null) {
            return;
        }
        if (l0Var.N() == null) {
            l0Var.e0(new HashMap(map));
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!l0Var.N().containsKey(entry.getKey())) {
                l0Var.d0((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    @Override // defpackage.yp0
    public g1 b(g1 g1Var, jd1 jd1Var) {
        Object objG = od1.g(jd1Var);
        if (!(objG instanceof rj)) {
            this.f22496b.getLogger().c(SentryLevel.WARNING, "The event is not Backfillable, but has been passed to BackfillingEventProcessor, skipping.", new Object[0]);
            return g1Var;
        }
        v(g1Var, objG);
        A(g1Var);
        k(g1Var);
        s(g1Var);
        if (!((rj) objG).a()) {
            this.f22496b.getLogger().c(SentryLevel.DEBUG, "The event is Backfillable, but should not be enriched, skipping.", new Object[0]);
            return g1Var;
        }
        c(g1Var, objG);
        a(g1Var, objG);
        H(g1Var);
        return g1Var;
    }

    @Override // defpackage.yp0
    public lh3 d(lh3 lh3Var, jd1 jd1Var) {
        return lh3Var;
    }

    @Override // defpackage.yp0
    public /* synthetic */ SentryReplayEvent g(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        return xp0.b(this, sentryReplayEvent, jd1Var);
    }
}
