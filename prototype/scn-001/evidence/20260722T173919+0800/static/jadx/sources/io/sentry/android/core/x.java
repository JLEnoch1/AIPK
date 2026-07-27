package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.bd;
import defpackage.ap0;
import defpackage.b90;
import defpackage.e12;
import defpackage.hg1;
import defpackage.if3;
import defpackage.iq;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.pe1;
import defpackage.qx3;
import defpackage.xc3;
import defpackage.y44;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.android.core.x;
import io.sentry.e1;
import io.sentry.g1;
import io.sentry.o;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class x {
    public static mg3 d(byte[] bArr, boolean z) {
        pe1 pe1VarG = pe1.g();
        SentryOptions options = pe1VarG.getOptions();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                hg1 serializer = options.getSerializer();
                if3 if3VarA = options.getEnvelopeReader().a(byteArrayInputStream);
                if (if3VarA == null) {
                    byteArrayInputStream.close();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                Session.State state = null;
                boolean z2 = false;
                for (e1 e1Var : if3VarA.c()) {
                    arrayList.add(e1Var);
                    g1 g1VarF = e1Var.F(serializer);
                    if (g1VarF != null) {
                        if (g1VarF.x0()) {
                            state = Session.State.Crashed;
                        }
                        if (g1VarF.x0() || g1VarF.y0()) {
                            z2 = true;
                        }
                    }
                }
                Session sessionL = l(pe1VarG, options, state, z2);
                if (sessionL != null) {
                    arrayList.add(e1.C(serializer, sessionL));
                    f(options, (z && pe1VarG.getOptions().getMainThreadChecker().a()) ? false : true);
                    if (z) {
                        pe1VarG.v();
                    }
                }
                mg3 mg3VarD = pe1VarG.D(new if3(if3VarA.b(), arrayList));
                byteArrayInputStream.close();
                return mg3VarD;
            } finally {
            }
        } catch (Throwable th) {
            options.getLogger().b(SentryLevel.ERROR, "Failed to capture envelope", th);
            return null;
        }
        options.getLogger().b(SentryLevel.ERROR, "Failed to capture envelope", th);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(SentryOptions sentryOptions) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            sentryOptions.getLogger().c(SentryLevel.INFO, "Cache dir is not set, not deleting the current session.", new Object[0]);
        } else if (!sentryOptions.isEnableAutoSessionTracking()) {
            sentryOptions.getLogger().c(SentryLevel.DEBUG, "Session tracking is disabled, bailing from deleting current session file.", new Object[0]);
        } else {
            if (ap0.B(cacheDirPath).delete()) {
                return;
            }
            sentryOptions.getLogger().c(SentryLevel.WARNING, "Failed to delete the current session file.", new Object[0]);
        }
    }

    private static void f(final SentryOptions sentryOptions, boolean z) {
        if (z) {
            e(sentryOptions);
            return;
        }
        try {
            sentryOptions.getExecutorService().submit(new Runnable() { // from class: ln1
                @Override // java.lang.Runnable
                public final void run() {
                    x.e(sentryOptions);
                }
            });
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.WARNING, "Submission of deletion of the current session file rejected.", th);
        }
    }

    public static io.sentry.o g() {
        final AtomicReference atomicReference = new AtomicReference();
        pe1.g().x(new xc3() { // from class: nn1
            @Override // defpackage.xc3
            public final void a(o oVar) {
                x.i(atomicReference, oVar);
            }
        });
        return (io.sentry.o) atomicReference.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(AtomicReference atomicReference, io.sentry.o oVar) {
        atomicReference.set(oVar.m785clone());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(Session.State state, boolean z, AtomicReference atomicReference, SentryOptions sentryOptions, io.sentry.o oVar) {
        Session sessionY = oVar.y();
        if (sessionY == null) {
            sentryOptions.getLogger().c(SentryLevel.INFO, "Session is null on updateSession", new Object[0]);
        } else if (sessionY.update(state, null, z, null)) {
            if (sessionY.l() == Session.State.Crashed) {
                sessionY.c();
                oVar.F();
            }
            atomicReference.set(sessionY);
        }
    }

    public static Map<String, Object> k(Context context, SentryAndroidOptions sentryAndroidOptions, io.sentry.o oVar) {
        HashMap map = new HashMap();
        if (oVar == null) {
            return map;
        }
        try {
            mf1 logger = sentryAndroidOptions.getLogger();
            e12 e12Var = new e12(map);
            t tVarI = t.i(context, sentryAndroidOptions);
            oVar.k().setDevice(tVarI.a(true, true));
            oVar.k().setOperatingSystem(tVarI.j());
            y44 y44VarO = oVar.o();
            if (y44VarO == null) {
                y44VarO = new y44();
                oVar.e(y44VarO);
            }
            if (y44VarO.m() == null) {
                try {
                    y44VarO.q(w.a(context));
                } catch (RuntimeException e) {
                    logger.b(SentryLevel.ERROR, "Could not retrieve installation ID", e);
                }
            }
            io.sentry.protocol.a app = oVar.k().getApp();
            if (app == null) {
                app = new io.sentry.protocol.a();
            }
            app.n(p.j(context));
            qx3 qx3VarK = AppStartMetrics.p().k(sentryAndroidOptions);
            if (qx3VarK.n()) {
                app.o(b90.n(qx3VarK.h()));
            }
            iq iqVar = new iq(sentryAndroidOptions.getLogger());
            PackageInfo packageInfoQ = p.q(context, 4096, sentryAndroidOptions.getLogger(), iqVar);
            if (packageInfoQ != null) {
                p.D(packageInfoQ, iqVar, app);
            }
            oVar.k().setApp(app);
            e12Var.f(bd.m).d(logger, oVar.o());
            e12Var.f("contexts").d(logger, oVar.k());
            e12Var.f("tags").d(logger, oVar.getTags());
            e12Var.f("extras").d(logger, oVar.getExtras());
            e12Var.f("fingerprint").d(logger, oVar.n());
            e12Var.f(MapBundleKey.MapObjKey.OBJ_LEVEL).d(logger, oVar.z());
            e12Var.f("breadcrumbs").d(logger, oVar.i());
            return map;
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().b(SentryLevel.ERROR, "Could not serialize scope.", th);
            return new HashMap();
        }
    }

    private static Session l(lf1 lf1Var, final SentryOptions sentryOptions, final Session.State state, final boolean z) {
        final AtomicReference atomicReference = new AtomicReference();
        lf1Var.x(new xc3() { // from class: mn1
            @Override // defpackage.xc3
            public final void a(o oVar) {
                x.j(state, z, atomicReference, sentryOptions, oVar);
            }
        });
        return (Session) atomicReference.get();
    }
}
