package io.sentry.android.replay;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.umeng.analytics.pro.f;
import defpackage.af1;
import defpackage.c31;
import defpackage.c43;
import defpackage.d63;
import defpackage.e31;
import defpackage.e40;
import defpackage.ef2;
import defpackage.ey3;
import defpackage.f63;
import defpackage.gd3;
import defpackage.gg1;
import defpackage.gm1;
import defpackage.gr0;
import defpackage.hm1;
import defpackage.jd1;
import defpackage.k34;
import defpackage.k63;
import defpackage.lf1;
import defpackage.mg3;
import defpackage.mw0;
import defpackage.od1;
import defpackage.pb3;
import defpackage.pn1;
import defpackage.pt1;
import defpackage.q43;
import defpackage.rj;
import defpackage.s31;
import defpackage.sg3;
import defpackage.ut1;
import defpackage.w02;
import defpackage.xc3;
import defpackage.ym2;
import io.sentry.DataCategory;
import io.sentry.IConnectionStatusProvider;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.a;
import io.sentry.android.replay.capture.BufferCaptureStrategy;
import io.sentry.android.replay.capture.CaptureStrategy;
import io.sentry.android.replay.capture.SessionCaptureStrategy;
import io.sentry.android.replay.gestures.GestureRecorder;
import io.sentry.cache.c;
import io.sentry.o;
import io.sentry.util.Random;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.p;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class ReplayIntegration implements gm1, Closeable, gd3, ey3, f63, ComponentCallbacks, IConnectionStatusProvider.a, c43.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final af1 f22537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c31<q43> f22538c;
    private final e31<Boolean, io.sentry.android.replay.a> d;
    private final e31<mg3, ReplayCache> e;
    private SentryOptions f;
    private lf1 g;
    private q43 h;
    private GestureRecorder i;
    private final ut1 j;
    private final ut1 k;
    private final ut1 l;
    private final AtomicBoolean m;
    private final AtomicBoolean n;
    private CaptureStrategy o;
    private d63 p;
    private e31<? super Boolean, ? extends CaptureStrategy> q;
    private w02 r;
    private c31<GestureRecorder> s;
    private final k63 t;

    private static final class a implements rj {
        @Override // defpackage.rj
        public boolean a() {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22539a;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            pn1.f(runnable, "r");
            StringBuilder sb = new StringBuilder();
            sb.append("SentryReplayIntegration-");
            int i = this.f22539a;
            this.f22539a = i + 1;
            sb.append(i);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReplayIntegration(Context context, af1 af1Var, c31<? extends q43> c31Var, e31<? super Boolean, io.sentry.android.replay.a> e31Var, e31<? super mg3, ReplayCache> e31Var2) {
        pn1.f(context, f.X);
        pn1.f(af1Var, "dateProvider");
        this.f22536a = context;
        this.f22537b = af1Var;
        this.f22538c = c31Var;
        this.d = e31Var;
        this.e = e31Var2;
        this.j = kotlin.b.a(new c31<Random>() { // from class: io.sentry.android.replay.ReplayIntegration$random$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final Random invoke() {
                return new Random();
            }
        });
        this.k = kotlin.b.a(new c31<RootViewsSpy>() { // from class: io.sentry.android.replay.ReplayIntegration$rootViewsSpy$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final RootViewsSpy invoke() {
                return RootViewsSpy.e.b();
            }
        });
        this.l = kotlin.b.a(new c31<ScheduledExecutorService>() { // from class: io.sentry.android.replay.ReplayIntegration$replayExecutor$2
            @Override // defpackage.c31
            public final ScheduledExecutorService invoke() {
                return Executors.newSingleThreadScheduledExecutor(new ReplayIntegration.b());
            }
        });
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        ef2 ef2VarA = ef2.a();
        pn1.e(ef2VarA, "getInstance()");
        this.p = ef2VarA;
        this.r = new w02(null, 1, null);
        this.t = new k63();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        c43 c43VarN;
        c43 c43VarN2;
        if (this.o instanceof SessionCaptureStrategy) {
            SentryOptions sentryOptions = this.f;
            if (sentryOptions == null) {
                pn1.x("options");
                sentryOptions = null;
            }
            if (sentryOptions.getConnectionStatusProvider().b() != IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                lf1 lf1Var = this.g;
                if (!((lf1Var == null || (c43VarN2 = lf1Var.n()) == null || !c43VarN2.w(DataCategory.All)) ? false : true)) {
                    lf1 lf1Var2 = this.g;
                    if (!((lf1Var2 == null || (c43VarN = lf1Var2.n()) == null || !c43VarN.w(DataCategory.Replay)) ? false : true)) {
                        return;
                    }
                }
            }
            l0();
        }
    }

    private final void F(String str) {
        File[] fileArrListFiles;
        SentryOptions sentryOptions = this.f;
        if (sentryOptions == null) {
            pn1.x("options");
            sentryOptions = null;
        }
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null || (fileArrListFiles = new File(cacheDirPath).listFiles()) == null) {
            return;
        }
        pn1.e(fileArrListFiles, "listFiles()");
        for (File file : fileArrListFiles) {
            String name = file.getName();
            pn1.e(name, "name");
            if (p.z(name, "replay_", false, 2, null)) {
                String string = T().toString();
                pn1.e(string, "replayId.toString()");
                if (!StringsKt__StringsKt.C(name, string, false, 2, null) && (!(!p.p(str)) || !StringsKt__StringsKt.C(name, str, false, 2, null))) {
                    mw0.a(file);
                }
            }
        }
    }

    static /* synthetic */ void H(ReplayIntegration replayIntegration, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        replayIntegration.F(str);
    }

    private final void I() {
        SentryOptions sentryOptions = this.f;
        SentryOptions sentryOptions2 = null;
        if (sentryOptions == null) {
            pn1.x("options");
            sentryOptions = null;
        }
        gg1 executorService = sentryOptions.getExecutorService();
        pn1.e(executorService, "options.executorService");
        SentryOptions sentryOptions3 = this.f;
        if (sentryOptions3 == null) {
            pn1.x("options");
        } else {
            sentryOptions2 = sentryOptions3;
        }
        gr0.g(executorService, sentryOptions2, "ReplayIntegration.finalize_previous_replay", new Runnable() { // from class: i63
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                ReplayIntegration.J(this.f22110a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(ReplayIntegration replayIntegration) throws IOException {
        SentryOptions sentryOptions;
        pn1.f(replayIntegration, "this$0");
        SentryOptions sentryOptions2 = replayIntegration.f;
        if (sentryOptions2 == null) {
            pn1.x("options");
            sentryOptions2 = null;
        }
        c cVarFindPersistingScopeObserver = sentryOptions2.findPersistingScopeObserver();
        if (cVarFindPersistingScopeObserver != null) {
            SentryOptions sentryOptions3 = replayIntegration.f;
            if (sentryOptions3 == null) {
                pn1.x("options");
                sentryOptions3 = null;
            }
            String str = (String) cVarFindPersistingScopeObserver.L(sentryOptions3, "replay.json", String.class);
            if (str != null) {
                mg3 mg3Var = new mg3(str);
                if (pn1.a(mg3Var, mg3.f24224b)) {
                    H(replayIntegration, null, 1, null);
                    return;
                }
                ReplayCache.a aVar = ReplayCache.j;
                SentryOptions sentryOptions4 = replayIntegration.f;
                if (sentryOptions4 == null) {
                    pn1.x("options");
                    sentryOptions4 = null;
                }
                pt1 pt1VarC = aVar.c(sentryOptions4, mg3Var, replayIntegration.e);
                if (pt1VarC == null) {
                    H(replayIntegration, null, 1, null);
                    return;
                }
                SentryOptions sentryOptions5 = replayIntegration.f;
                if (sentryOptions5 == null) {
                    pn1.x("options");
                    sentryOptions5 = null;
                }
                Object objL = cVarFindPersistingScopeObserver.L(sentryOptions5, "breadcrumbs.json", List.class);
                List<io.sentry.c> list = objL instanceof List ? (List) objL : null;
                CaptureStrategy.Companion companion = CaptureStrategy.f22589a;
                lf1 lf1Var = replayIntegration.g;
                SentryOptions sentryOptions6 = replayIntegration.f;
                if (sentryOptions6 == null) {
                    pn1.x("options");
                    sentryOptions = null;
                } else {
                    sentryOptions = sentryOptions6;
                }
                CaptureStrategy.b bVarC = companion.c(lf1Var, sentryOptions, pt1VarC.b(), pt1VarC.h(), mg3Var, pt1VarC.d(), pt1VarC.e().c(), pt1VarC.e().d(), pt1VarC.f(), pt1VarC.a(), pt1VarC.e().b(), pt1VarC.e().a(), pt1VarC.g(), list, new LinkedList(pt1VarC.c()));
                if (bVarC instanceof CaptureStrategy.b.a) {
                    jd1 jd1VarE = od1.e(new a());
                    lf1 lf1Var2 = replayIntegration.g;
                    pn1.e(jd1VarE, "hint");
                    ((CaptureStrategy.b.a) bVarC).a(lf1Var2, jd1VarE);
                }
                replayIntegration.F(str);
                return;
            }
        }
        H(replayIntegration, null, 1, null);
    }

    private final Random M() {
        return (Random) this.j.getValue();
    }

    private final ScheduledExecutorService S() {
        return (ScheduledExecutorService) this.l.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void k0(Ref$ObjectRef ref$ObjectRef, o oVar) {
        pn1.f(ref$ObjectRef, "$screen");
        pn1.f(oVar, "it");
        String strM = oVar.m();
        ref$ObjectRef.element = strM != null ? StringsKt__StringsKt.v0(strM, '.', null, 2, null) : 0;
    }

    private final synchronized void l0() {
        if (this.m.get()) {
            k63 k63Var = this.t;
            ReplayState replayState = ReplayState.PAUSED;
            if (k63Var.b(replayState)) {
                q43 q43Var = this.h;
                if (q43Var != null) {
                    q43Var.pause();
                }
                CaptureStrategy captureStrategy = this.o;
                if (captureStrategy != null) {
                    captureStrategy.pause();
                }
                this.t.d(replayState);
            }
        }
    }

    private final void o0() {
        if (this.h instanceof ym2) {
            CopyOnWriteArrayList<ym2> copyOnWriteArrayListH = U().h();
            q43 q43Var = this.h;
            pn1.d(q43Var, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            copyOnWriteArrayListH.add((ym2) q43Var);
        }
        U().h().add(this.i);
    }

    private final synchronized void p0() {
        c43 c43VarN;
        c43 c43VarN2;
        if (this.m.get()) {
            k63 k63Var = this.t;
            ReplayState replayState = ReplayState.RESUMED;
            if (k63Var.b(replayState)) {
                if (!this.n.get()) {
                    SentryOptions sentryOptions = this.f;
                    if (sentryOptions == null) {
                        pn1.x("options");
                        sentryOptions = null;
                    }
                    if (sentryOptions.getConnectionStatusProvider().b() != IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                        lf1 lf1Var = this.g;
                        boolean z = true;
                        if (!((lf1Var == null || (c43VarN2 = lf1Var.n()) == null || !c43VarN2.w(DataCategory.All)) ? false : true)) {
                            lf1 lf1Var2 = this.g;
                            if (lf1Var2 == null || (c43VarN = lf1Var2.n()) == null || !c43VarN.w(DataCategory.Replay)) {
                                z = false;
                            }
                            if (!z) {
                                CaptureStrategy captureStrategy = this.o;
                                if (captureStrategy != null) {
                                    captureStrategy.resume();
                                }
                                q43 q43Var = this.h;
                                if (q43Var != null) {
                                    q43Var.resume();
                                }
                                this.t.d(replayState);
                            }
                        }
                    }
                }
            }
        }
    }

    private final void v0() {
        if (this.h instanceof ym2) {
            CopyOnWriteArrayList<ym2> copyOnWriteArrayListH = U().h();
            q43 q43Var = this.h;
            pn1.d(q43Var, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            copyOnWriteArrayListH.remove((ym2) q43Var);
        }
        U().h().remove(this.i);
    }

    public final File P() {
        CaptureStrategy captureStrategy = this.o;
        if (captureStrategy != null) {
            return captureStrategy.j();
        }
        return null;
    }

    public mg3 T() {
        mg3 mg3VarB;
        CaptureStrategy captureStrategy = this.o;
        if (captureStrategy != null && (mg3VarB = captureStrategy.b()) != null) {
            return mg3VarB;
        }
        mg3 mg3Var = mg3.f24224b;
        pn1.e(mg3Var, "EMPTY_ID");
        return mg3Var;
    }

    public final RootViewsSpy U() {
        return (RootViewsSpy) this.k.getValue();
    }

    public boolean V() {
        return this.t.a().compareTo(ReplayState.STARTED) >= 0 && this.t.a().compareTo(ReplayState.STOPPED) < 0;
    }

    @Override // io.sentry.IConnectionStatusProvider.a
    public void b(IConnectionStatusProvider.ConnectionStatus connectionStatus) {
        pn1.f(connectionStatus, "status");
        if (this.o instanceof SessionCaptureStrategy) {
            if (connectionStatus == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                l0();
            } else {
                p0();
            }
        }
    }

    public void b0(final File file, final long j) {
        pn1.f(file, "screenshot");
        CaptureStrategy captureStrategy = this.o;
        if (captureStrategy != null) {
            CaptureStrategy.a.a(captureStrategy, null, new s31<ReplayCache, Long, k34>() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // defpackage.s31
                public /* bridge */ /* synthetic */ k34 invoke(ReplayCache replayCache, Long l) {
                    invoke(replayCache, l.longValue());
                    return k34.f23233a;
                }

                public final void invoke(ReplayCache replayCache, long j2) {
                    pn1.f(replayCache, "$this$onScreenshotRecorded");
                    ReplayCache.m(replayCache, file, j, null, 4, null);
                    this.E();
                }
            }, 1, null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        c43 c43VarN;
        if (this.m.get() && this.t.b(ReplayState.CLOSED)) {
            SentryOptions sentryOptions = this.f;
            SentryOptions sentryOptions2 = null;
            if (sentryOptions == null) {
                pn1.x("options");
                sentryOptions = null;
            }
            sentryOptions.getConnectionStatusProvider().d(this);
            lf1 lf1Var = this.g;
            if (lf1Var != null && (c43VarN = lf1Var.n()) != null) {
                c43VarN.M(this);
            }
            SentryOptions sentryOptions3 = this.f;
            if (sentryOptions3 == null) {
                pn1.x("options");
                sentryOptions3 = null;
            }
            if (sentryOptions3.getSessionReplay().q()) {
                try {
                    this.f22536a.unregisterComponentCallbacks(this);
                } catch (Throwable unused) {
                }
            }
            stop();
            q43 q43Var = this.h;
            if (q43Var != null) {
                q43Var.close();
            }
            this.h = null;
            U().close();
            ScheduledExecutorService scheduledExecutorServiceS = S();
            pn1.e(scheduledExecutorServiceS, "replayExecutor");
            SentryOptions sentryOptions4 = this.f;
            if (sentryOptions4 == null) {
                pn1.x("options");
            } else {
                sentryOptions2 = sentryOptions4;
            }
            gr0.d(scheduledExecutorServiceS, sentryOptions2);
            this.t.d(ReplayState.CLOSED);
        }
    }

    @Override // c43.b
    public void d(c43 c43Var) {
        pn1.f(c43Var, "rateLimiter");
        if (this.o instanceof SessionCaptureStrategy) {
            if (c43Var.w(DataCategory.All) || c43Var.w(DataCategory.Replay)) {
                l0();
            } else {
                p0();
            }
        }
    }

    @Override // defpackage.gd3
    public void g(final Bitmap bitmap) {
        pn1.f(bitmap, "bitmap");
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        lf1 lf1Var = this.g;
        if (lf1Var != null) {
            lf1Var.x(new xc3() { // from class: j63
                @Override // defpackage.xc3
                public final void a(o oVar) {
                    ReplayIntegration.k0(ref$ObjectRef, oVar);
                }
            });
        }
        CaptureStrategy captureStrategy = this.o;
        if (captureStrategy != null) {
            captureStrategy.g(bitmap, new s31<ReplayCache, Long, k34>() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // defpackage.s31
                public /* bridge */ /* synthetic */ k34 invoke(ReplayCache replayCache, Long l) throws IOException {
                    invoke(replayCache, l.longValue());
                    return k34.f23233a;
                }

                public final void invoke(ReplayCache replayCache, long j) throws IOException {
                    pn1.f(replayCache, "$this$onScreenshotRecorded");
                    replayCache.q(bitmap, j, ref$ObjectRef.element);
                    this.E();
                }
            });
        }
    }

    @Override // defpackage.f63
    public synchronized void h(Boolean bool) {
        if (this.m.get() && V()) {
            mg3 mg3Var = mg3.f24224b;
            CaptureStrategy captureStrategy = this.o;
            SentryOptions sentryOptions = null;
            if (mg3Var.equals(captureStrategy != null ? captureStrategy.b() : null)) {
                SentryOptions sentryOptions2 = this.f;
                if (sentryOptions2 == null) {
                    pn1.x("options");
                } else {
                    sentryOptions = sentryOptions2;
                }
                sentryOptions.getLogger().c(SentryLevel.DEBUG, "Replay id is not set, not capturing for event", new Object[0]);
                return;
            }
            CaptureStrategy captureStrategy2 = this.o;
            if (captureStrategy2 != null) {
                captureStrategy2.d(pn1.a(bool, Boolean.TRUE), new e31<Date, k34>() { // from class: io.sentry.android.replay.ReplayIntegration$captureReplay$1
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public /* bridge */ /* synthetic */ k34 invoke(Date date) {
                        invoke2(date);
                        return k34.f23233a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Date date) {
                        pn1.f(date, "newTimestamp");
                        CaptureStrategy captureStrategy3 = this.this$0.o;
                        if (captureStrategy3 != null) {
                            CaptureStrategy captureStrategy4 = this.this$0.o;
                            Integer numValueOf = captureStrategy4 != null ? Integer.valueOf(captureStrategy4.e()) : null;
                            pn1.c(numValueOf);
                            captureStrategy3.c(numValueOf.intValue() + 1);
                        }
                        CaptureStrategy captureStrategy5 = this.this$0.o;
                        if (captureStrategy5 == null) {
                            return;
                        }
                        captureStrategy5.i(date);
                    }
                });
            }
            CaptureStrategy captureStrategy3 = this.o;
            this.o = captureStrategy3 != null ? captureStrategy3.h() : null;
        }
    }

    @Override // defpackage.gm1
    public void m(lf1 lf1Var, SentryOptions sentryOptions) {
        q43 windowRecorder;
        GestureRecorder gestureRecorder;
        pn1.f(lf1Var, "hub");
        pn1.f(sentryOptions, "options");
        this.f = sentryOptions;
        if (Build.VERSION.SDK_INT < 26) {
            sentryOptions.getLogger().c(SentryLevel.INFO, "Session replay is only supported on API 26 and above", new Object[0]);
            return;
        }
        if (!sentryOptions.getSessionReplay().o() && !sentryOptions.getSessionReplay().p()) {
            sentryOptions.getLogger().c(SentryLevel.INFO, "Session replay is disabled, no sample rate specified", new Object[0]);
            return;
        }
        this.g = lf1Var;
        c31<q43> c31Var = this.f22538c;
        if (c31Var == null || (windowRecorder = c31Var.invoke()) == null) {
            w02 w02Var = this.r;
            ScheduledExecutorService scheduledExecutorServiceS = S();
            pn1.e(scheduledExecutorServiceS, "replayExecutor");
            windowRecorder = new WindowRecorder(sentryOptions, this, w02Var, scheduledExecutorServiceS);
        }
        this.h = windowRecorder;
        c31<GestureRecorder> c31Var2 = this.s;
        if (c31Var2 == null || (gestureRecorder = c31Var2.invoke()) == null) {
            gestureRecorder = new GestureRecorder(sentryOptions, this);
        }
        this.i = gestureRecorder;
        this.m.set(true);
        sentryOptions.getConnectionStatusProvider().c(this);
        c43 c43VarN = lf1Var.n();
        if (c43VarN != null) {
            c43VarN.h(this);
        }
        if (sentryOptions.getSessionReplay().q()) {
            try {
                this.f22536a.registerComponentCallbacks(this);
            } catch (Throwable th) {
                sentryOptions.getLogger().b(SentryLevel.INFO, "ComponentCallbacks is not available, orientation changes won't be handled by Session replay", th);
            }
        }
        hm1.a("Replay");
        sg3.c().b("maven:io.sentry:sentry-android-replay", "7.22.4");
        I();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        io.sentry.android.replay.a aVarB;
        q43 q43Var;
        pn1.f(configuration, "newConfig");
        if (this.m.get() && V()) {
            q43 q43Var2 = this.h;
            if (q43Var2 != null) {
                q43Var2.stop();
            }
            e31<Boolean, io.sentry.android.replay.a> e31Var = this.d;
            if (e31Var == null || (aVarB = e31Var.invoke(Boolean.TRUE)) == null) {
                a.C0691a c0691a = io.sentry.android.replay.a.g;
                Context context = this.f22536a;
                SentryOptions sentryOptions = this.f;
                if (sentryOptions == null) {
                    pn1.x("options");
                    sentryOptions = null;
                }
                SentryReplayOptions sessionReplay = sentryOptions.getSessionReplay();
                pn1.e(sessionReplay, "options.sessionReplay");
                aVarB = c0691a.b(context, sessionReplay);
            }
            CaptureStrategy captureStrategy = this.o;
            if (captureStrategy != null) {
                captureStrategy.a(aVarB);
            }
            q43 q43Var3 = this.h;
            if (q43Var3 != null) {
                q43Var3.start(aVarB);
            }
            if (this.t.a() != ReplayState.PAUSED || (q43Var = this.h) == null) {
                return;
            }
            q43Var.pause();
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // defpackage.ey3
    public void onTouchEvent(MotionEvent motionEvent) {
        CaptureStrategy captureStrategy;
        pn1.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (this.m.get() && this.t.c() && (captureStrategy = this.o) != null) {
            captureStrategy.onTouchEvent(motionEvent);
        }
    }

    @Override // defpackage.f63
    public void pause() {
        this.n.set(true);
        l0();
    }

    @Override // defpackage.f63
    public d63 q() {
        return this.p;
    }

    @Override // defpackage.f63
    public void resume() {
        this.n.set(false);
        p0();
    }

    @Override // defpackage.f63
    public synchronized void start() {
        io.sentry.android.replay.a aVarB;
        CaptureStrategy bufferCaptureStrategy;
        CaptureStrategy captureStrategyInvoke;
        if (this.m.get()) {
            k63 k63Var = this.t;
            ReplayState replayState = ReplayState.STARTED;
            SentryOptions sentryOptions = null;
            if (!k63Var.b(replayState)) {
                SentryOptions sentryOptions2 = this.f;
                if (sentryOptions2 == null) {
                    pn1.x("options");
                } else {
                    sentryOptions = sentryOptions2;
                }
                sentryOptions.getLogger().c(SentryLevel.DEBUG, "Session replay is already being recorded, not starting a new one", new Object[0]);
                return;
            }
            Random randomM = M();
            SentryOptions sentryOptions3 = this.f;
            if (sentryOptions3 == null) {
                pn1.x("options");
                sentryOptions3 = null;
            }
            boolean zA = pb3.a(randomM, sentryOptions3.getSessionReplay().k());
            if (!zA) {
                SentryOptions sentryOptions4 = this.f;
                if (sentryOptions4 == null) {
                    pn1.x("options");
                    sentryOptions4 = null;
                }
                if (!sentryOptions4.getSessionReplay().p()) {
                    SentryOptions sentryOptions5 = this.f;
                    if (sentryOptions5 == null) {
                        pn1.x("options");
                    } else {
                        sentryOptions = sentryOptions5;
                    }
                    sentryOptions.getLogger().c(SentryLevel.INFO, "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified", new Object[0]);
                    return;
                }
            }
            e31<Boolean, io.sentry.android.replay.a> e31Var = this.d;
            if (e31Var == null || (aVarB = e31Var.invoke(Boolean.FALSE)) == null) {
                a.C0691a c0691a = io.sentry.android.replay.a.g;
                Context context = this.f22536a;
                SentryOptions sentryOptions6 = this.f;
                if (sentryOptions6 == null) {
                    pn1.x("options");
                    sentryOptions6 = null;
                }
                SentryReplayOptions sessionReplay = sentryOptions6.getSessionReplay();
                pn1.e(sessionReplay, "options.sessionReplay");
                aVarB = c0691a.b(context, sessionReplay);
            }
            e31<? super Boolean, ? extends CaptureStrategy> e31Var2 = this.q;
            if (e31Var2 == null || (captureStrategyInvoke = e31Var2.invoke(Boolean.valueOf(zA))) == null) {
                if (zA) {
                    SentryOptions sentryOptions7 = this.f;
                    if (sentryOptions7 == null) {
                        pn1.x("options");
                        sentryOptions7 = null;
                    }
                    lf1 lf1Var = this.g;
                    af1 af1Var = this.f22537b;
                    ScheduledExecutorService scheduledExecutorServiceS = S();
                    pn1.e(scheduledExecutorServiceS, "replayExecutor");
                    bufferCaptureStrategy = new SessionCaptureStrategy(sentryOptions7, lf1Var, af1Var, scheduledExecutorServiceS, this.e);
                } else {
                    SentryOptions sentryOptions8 = this.f;
                    if (sentryOptions8 == null) {
                        pn1.x("options");
                        sentryOptions8 = null;
                    }
                    lf1 lf1Var2 = this.g;
                    af1 af1Var2 = this.f22537b;
                    Random randomM2 = M();
                    ScheduledExecutorService scheduledExecutorServiceS2 = S();
                    pn1.e(scheduledExecutorServiceS2, "replayExecutor");
                    bufferCaptureStrategy = new BufferCaptureStrategy(sentryOptions8, lf1Var2, af1Var2, randomM2, scheduledExecutorServiceS2, this.e);
                }
                captureStrategyInvoke = bufferCaptureStrategy;
            }
            this.o = captureStrategyInvoke;
            CaptureStrategy.a.b(captureStrategyInvoke, aVarB, 0, null, null, 14, null);
            q43 q43Var = this.h;
            if (q43Var != null) {
                q43Var.start(aVarB);
            }
            o0();
            this.t.d(replayState);
        }
    }

    @Override // defpackage.f63
    public synchronized void stop() {
        if (this.m.get()) {
            k63 k63Var = this.t;
            ReplayState replayState = ReplayState.STOPPED;
            if (k63Var.b(replayState)) {
                v0();
                q43 q43Var = this.h;
                if (q43Var != null) {
                    q43Var.stop();
                }
                GestureRecorder gestureRecorder = this.i;
                if (gestureRecorder != null) {
                    gestureRecorder.c();
                }
                CaptureStrategy captureStrategy = this.o;
                if (captureStrategy != null) {
                    captureStrategy.stop();
                }
                this.o = null;
                this.t.d(replayState);
            }
        }
    }

    public void t0(d63 d63Var) {
        pn1.f(d63Var, "converter");
        this.p = d63Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration(Context context, af1 af1Var) {
        this(e40.a(context), af1Var, null, null, null);
        pn1.f(context, f.X);
        pn1.f(af1Var, "dateProvider");
    }
}
