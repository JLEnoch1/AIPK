package io.sentry;

import defpackage.bi3;
import defpackage.c43;
import defpackage.gg1;
import defpackage.gm1;
import defpackage.if3;
import defpackage.ig1;
import defpackage.iq0;
import defpackage.jd1;
import defpackage.kf1;
import defpackage.lf1;
import defpackage.lg1;
import defpackage.lh3;
import defpackage.mg1;
import defpackage.mg3;
import defpackage.ob3;
import defpackage.od1;
import defpackage.oy3;
import defpackage.qz3;
import defpackage.tl2;
import defpackage.uz3;
import defpackage.vp2;
import defpackage.vz3;
import defpackage.xc3;
import defpackage.y44;
import defpackage.ye1;
import defpackage.za2;
import defpackage.zh3;
import io.sentry.clientreport.DiscardReason;
import io.sentry.e0;
import io.sentry.o;
import io.sentry.s1;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements lf1, za2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile mg3 f22709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryOptions f22710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f22711c;
    private final s1 d;
    private final u1 e;
    private final Map<Throwable, vp2<WeakReference<ig1>, String>> f;
    private final vz3 g;
    private final za2 h;

    public n(SentryOptions sentryOptions) {
        this(sentryOptions, E(sentryOptions));
    }

    private static s1.a E(SentryOptions sentryOptions) {
        J(sentryOptions);
        return new s1.a(sentryOptions, new o0(sentryOptions), new e0(sentryOptions));
    }

    private lg1 F(qz3 qz3Var, uz3 uz3Var) {
        final lg1 lg1VarQ;
        tl2.c(qz3Var, "transactionContext is required");
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
            lg1VarQ = x.q();
        } else if (!this.f22710b.getInstrumenter().equals(qz3Var.s())) {
            this.f22710b.getLogger().c(SentryLevel.DEBUG, "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s", qz3Var.s(), this.f22710b.getInstrumenter());
            lg1VarQ = x.q();
        } else if (this.f22710b.isTracingEnabled()) {
            uz3Var.e();
            oy3 oy3VarB = this.e.b(new ob3(qz3Var, null));
            qz3Var.n(oy3VarB);
            m1 m1Var = new m1(qz3Var, this, uz3Var, this.g);
            if (oy3VarB.d().booleanValue() && oy3VarB.b().booleanValue()) {
                mg1 transactionProfiler = this.f22710b.getTransactionProfiler();
                if (!transactionProfiler.isRunning()) {
                    transactionProfiler.start();
                    transactionProfiler.a(m1Var);
                } else if (uz3Var.j()) {
                    transactionProfiler.a(m1Var);
                }
            }
            lg1VarQ = m1Var;
        } else {
            this.f22710b.getLogger().c(SentryLevel.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
            lg1VarQ = x.q();
        }
        if (uz3Var.k()) {
            x(new xc3() { // from class: oe1
                @Override // defpackage.xc3
                public final void a(o oVar) {
                    oVar.D(lg1VarQ);
                }
            });
        }
        return lg1VarQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(gg1 gg1Var) {
        gg1Var.a(this.f22710b.getShutdownTimeoutMillis());
    }

    private static void J(SentryOptions sentryOptions) {
        tl2.c(sentryOptions, "SentryOptions is required.");
        if (sentryOptions.getDsn() == null || sentryOptions.getDsn().isEmpty()) {
            throw new IllegalArgumentException("Hub requires a DSN to be instantiated. Considering using the NoOpHub if no DSN is available.");
        }
    }

    private void i(g1 g1Var) {
        vp2<WeakReference<ig1>, String> vp2Var;
        ig1 ig1Var;
        if (!this.f22710b.isTracingEnabled() || g1Var.O() == null || (vp2Var = this.f.get(iq0.a(g1Var.O()))) == null) {
            return;
        }
        WeakReference<ig1> weakReferenceA = vp2Var.a();
        if (g1Var.C().getTrace() == null && weakReferenceA != null && (ig1Var = weakReferenceA.get()) != null) {
            g1Var.C().setTrace(ig1Var.n());
        }
        String strB = vp2Var.b();
        if (g1Var.v0() != null || strB == null) {
            return;
        }
        g1Var.G0(strB);
    }

    private o j(o oVar, xc3 xc3Var) {
        if (xc3Var != null) {
            try {
                o oVarM785clone = oVar.m785clone();
                xc3Var.a(oVarM785clone);
                return oVarM785clone;
            } catch (Throwable th) {
                this.f22710b.getLogger().b(SentryLevel.ERROR, "Error in the 'ScopeCallback' callback.", th);
            }
        }
        return oVar;
    }

    private mg3 m(g1 g1Var, jd1 jd1Var, xc3 xc3Var) {
        mg3 mg3VarB = mg3.f24224b;
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.", new Object[0]);
            return mg3VarB;
        }
        if (g1Var == null) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "captureEvent called with null parameter.", new Object[0]);
            return mg3VarB;
        }
        try {
            i(g1Var);
            s1.a aVarA = this.d.a();
            mg3VarB = aVarA.a().b(g1Var, j(aVarA.c(), xc3Var), jd1Var);
            this.f22709a = mg3VarB;
            return mg3VarB;
        } catch (Throwable th) {
            this.f22710b.getLogger().b(SentryLevel.ERROR, "Error while capturing event with id: " + g1Var.G(), th);
            return mg3VarB;
        }
    }

    @Override // defpackage.lf1
    public /* synthetic */ mg3 A(lh3 lh3Var, t1 t1Var, jd1 jd1Var) {
        return kf1.b(this, lh3Var, t1Var, jd1Var);
    }

    @Override // defpackage.lf1
    public mg3 B(g1 g1Var, jd1 jd1Var) {
        return m(g1Var, jd1Var, null);
    }

    @Override // defpackage.lf1
    @ApiStatus.Internal
    public mg3 C(lh3 lh3Var, t1 t1Var, jd1 jd1Var, a0 a0Var) {
        tl2.c(lh3Var, "transaction is required");
        mg3 mg3Var = mg3.f24224b;
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return mg3Var;
        }
        if (!lh3Var.r0()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", lh3Var.G());
            return mg3Var;
        }
        if (Boolean.TRUE.equals(Boolean.valueOf(lh3Var.s0()))) {
            try {
                s1.a aVarA = this.d.a();
                return aVarA.a().c(lh3Var, t1Var, aVarA.c(), jd1Var, a0Var);
            } catch (Throwable th) {
                this.f22710b.getLogger().b(SentryLevel.ERROR, "Error while capturing transaction with id: " + lh3Var.G(), th);
                return mg3Var;
            }
        }
        this.f22710b.getLogger().c(SentryLevel.DEBUG, "Transaction %s was dropped due to sampling decision.", lh3Var.G());
        if (this.f22710b.getBackpressureMonitor().a() > 0) {
            ye1 clientReportRecorder = this.f22710b.getClientReportRecorder();
            DiscardReason discardReason = DiscardReason.BACKPRESSURE;
            clientReportRecorder.a(discardReason, DataCategory.Transaction);
            this.f22710b.getClientReportRecorder().b(discardReason, DataCategory.Span, lh3Var.q0().size() + 1);
            return mg3Var;
        }
        ye1 clientReportRecorder2 = this.f22710b.getClientReportRecorder();
        DiscardReason discardReason2 = DiscardReason.SAMPLE_RATE;
        clientReportRecorder2.a(discardReason2, DataCategory.Transaction);
        this.f22710b.getClientReportRecorder().b(discardReason2, DataCategory.Span, lh3Var.q0().size() + 1);
        return mg3Var;
    }

    @Override // defpackage.lf1
    public /* synthetic */ mg3 D(if3 if3Var) {
        return kf1.a(this, if3Var);
    }

    @Override // defpackage.lf1
    public void a(String str) {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'removeExtra' call is a no-op.", new Object[0]);
        } else if (str == null) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "removeExtra called with null parameter.", new Object[0]);
        } else {
            this.d.a().c().a(str);
        }
    }

    @Override // defpackage.lf1
    public void b(String str) {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'removeTag' call is a no-op.", new Object[0]);
        } else if (str == null) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "removeTag called with null parameter.", new Object[0]);
        } else {
            this.d.a().c().b(str);
        }
    }

    @Override // defpackage.lf1
    public void c(String str, String str2) {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'setTag' call is a no-op.", new Object[0]);
        } else if (str == null || str2 == null) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "setTag called with null parameter.", new Object[0]);
        } else {
            this.d.a().c().c(str, str2);
        }
    }

    @Override // defpackage.lf1
    public void d(String str, String str2) {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'setExtra' call is a no-op.", new Object[0]);
        } else if (str == null || str2 == null) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "setExtra called with null parameter.", new Object[0]);
        } else {
            this.d.a().c().d(str, str2);
        }
    }

    @Override // defpackage.lf1
    public void e(y44 y44Var) {
        if (isEnabled()) {
            this.d.a().c().e(y44Var);
        } else {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'setUser' call is a no-op.", new Object[0]);
        }
    }

    @Override // defpackage.lf1
    public SentryOptions getOptions() {
        return this.d.a().b();
    }

    @Override // defpackage.lf1
    public boolean isEnabled() {
        return this.f22711c;
    }

    @Override // defpackage.lf1
    public boolean k() {
        return this.d.a().a().k();
    }

    @Override // defpackage.lf1
    public void l(boolean z) {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'close' call is a no-op.", new Object[0]);
            return;
        }
        try {
            for (gm1 gm1Var : this.f22710b.getIntegrations()) {
                if (gm1Var instanceof Closeable) {
                    try {
                        ((Closeable) gm1Var).close();
                    } catch (IOException e) {
                        this.f22710b.getLogger().c(SentryLevel.WARNING, "Failed to close the integration {}.", gm1Var, e);
                    }
                }
            }
            x(new xc3() { // from class: me1
                @Override // defpackage.xc3
                public final void a(o oVar) {
                    oVar.clear();
                }
            });
            this.f22710b.getTransactionProfiler().close();
            this.f22710b.getTransactionPerformanceCollector().close();
            final gg1 executorService = this.f22710b.getExecutorService();
            if (z) {
                executorService.submit(new Runnable() { // from class: ne1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24554a.H(executorService);
                    }
                });
            } else {
                executorService.a(this.f22710b.getShutdownTimeoutMillis());
            }
            this.d.a().a().l(z);
        } catch (Throwable th) {
            this.f22710b.getLogger().b(SentryLevel.ERROR, "Error while closing the Hub.", th);
        }
        this.f22711c = false;
    }

    @Override // defpackage.lf1
    @ApiStatus.Internal
    public c43 n() {
        return this.d.a().a().n();
    }

    @Override // defpackage.lf1
    public void o(long j) {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'flush' call is a no-op.", new Object[0]);
            return;
        }
        try {
            this.d.a().a().o(j);
        } catch (Throwable th) {
            this.f22710b.getLogger().b(SentryLevel.ERROR, "Error in the 'client.flush'.", th);
        }
    }

    @Override // defpackage.lf1
    public void p() {
        if (isEnabled()) {
            this.d.a().c().p();
        } else {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'clearBreadcrumbs' call is a no-op.", new Object[0]);
        }
    }

    @Override // defpackage.lf1
    @ApiStatus.Internal
    public lg1 q() {
        if (isEnabled()) {
            return this.d.a().c().q();
        }
        this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'getTransaction' call is a no-op.", new Object[0]);
        return null;
    }

    @Override // defpackage.lf1
    public void r(c cVar) {
        t(cVar, new jd1());
    }

    @Override // defpackage.lf1
    public void s() {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'endSession' call is a no-op.", new Object[0]);
            return;
        }
        s1.a aVarA = this.d.a();
        Session sessionS = aVarA.c().s();
        if (sessionS != null) {
            aVarA.a().a(sessionS, od1.e(new zh3()));
        }
    }

    @Override // defpackage.lf1
    public void t(c cVar, jd1 jd1Var) {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.", new Object[0]);
        } else if (cVar == null) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "addBreadcrumb called with null parameter.", new Object[0]);
        } else {
            this.d.a().c().t(cVar, jd1Var);
        }
    }

    @Override // defpackage.lf1
    @ApiStatus.Internal
    public mg3 u(if3 if3Var, jd1 jd1Var) {
        tl2.c(if3Var, "SentryEnvelope is required.");
        mg3 mg3Var = mg3.f24224b;
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.", new Object[0]);
            return mg3Var;
        }
        try {
            mg3 mg3VarU = this.d.a().a().u(if3Var, jd1Var);
            return mg3VarU != null ? mg3VarU : mg3Var;
        } catch (Throwable th) {
            this.f22710b.getLogger().b(SentryLevel.ERROR, "Error while capturing envelope.", th);
            return mg3Var;
        }
    }

    @Override // defpackage.lf1
    public void v() {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'startSession' call is a no-op.", new Object[0]);
            return;
        }
        s1.a aVarA = this.d.a();
        e0.d dVarV = aVarA.c().v();
        if (dVarV == null) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Session could not be started.", new Object[0]);
            return;
        }
        if (dVarV.b() != null) {
            aVarA.a().a(dVarV.b(), od1.e(new zh3()));
        }
        aVarA.a().a(dVarV.a(), od1.e(new bi3()));
    }

    @Override // defpackage.lf1
    @ApiStatus.Internal
    public void w(Throwable th, ig1 ig1Var, String str) {
        tl2.c(th, "throwable is required");
        tl2.c(ig1Var, "span is required");
        tl2.c(str, "transactionName is required");
        Throwable thA = iq0.a(th);
        if (this.f.containsKey(thA)) {
            return;
        }
        this.f.put(thA, new vp2<>(new WeakReference(ig1Var), str));
    }

    @Override // defpackage.lf1
    public void x(xc3 xc3Var) {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            xc3Var.a(this.d.a().c());
        } catch (Throwable th) {
            this.f22710b.getLogger().b(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    @Override // defpackage.lf1
    public lg1 y(qz3 qz3Var, uz3 uz3Var) {
        return F(qz3Var, uz3Var);
    }

    @Override // defpackage.lf1
    public mg3 z(SentryReplayEvent sentryReplayEvent, jd1 jd1Var) {
        mg3 mg3Var = mg3.f24224b;
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", new Object[0]);
            return mg3Var;
        }
        try {
            s1.a aVarA = this.d.a();
            return aVarA.a().d(sentryReplayEvent, aVarA.c(), jd1Var);
        } catch (Throwable th) {
            this.f22710b.getLogger().b(SentryLevel.ERROR, "Error while capturing replay", th);
            return mg3Var;
        }
    }

    private n(SentryOptions sentryOptions, s1 s1Var) {
        this.f = Collections.synchronizedMap(new WeakHashMap());
        J(sentryOptions);
        this.f22710b = sentryOptions;
        this.e = new u1(sentryOptions);
        this.d = s1Var;
        this.f22709a = mg3.f24224b;
        this.g = sentryOptions.getTransactionPerformanceCollector();
        this.f22711c = true;
        this.h = new za2(this);
    }

    @Override // defpackage.lf1
    public lf1 clone() {
        if (!isEnabled()) {
            this.f22710b.getLogger().c(SentryLevel.WARNING, "Disabled Hub cloned.", new Object[0]);
        }
        return new n(this.f22710b, new s1(this.d));
    }

    private n(SentryOptions sentryOptions, s1.a aVar) {
        this(sentryOptions, new s1(sentryOptions.getLogger(), aVar));
    }
}
