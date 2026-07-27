package io.sentry;

import defpackage.gf2;
import defpackage.gf3;
import defpackage.ig1;
import defpackage.jd1;
import defpackage.kw1;
import defpackage.lf1;
import defpackage.lg1;
import defpackage.lh3;
import defpackage.mg3;
import defpackage.nn3;
import defpackage.oy3;
import defpackage.qz3;
import defpackage.sz3;
import defpackage.tl2;
import defpackage.uz3;
import defpackage.vz3;
import defpackage.xc3;
import defpackage.y44;
import io.sentry.e0;
import io.sentry.m1;
import io.sentry.o;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.TransactionNameSource;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class m1 implements lg1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o1 f22699b;
    private final lf1 d;
    private String e;
    private volatile TimerTask g;
    private volatile TimerTask h;
    private volatile Timer i;
    private final io.sentry.b m;
    private TransactionNameSource n;
    private final Instrumenter o;
    private final vz3 q;
    private final uz3 r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mg3 f22698a = new mg3();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<o1> f22700c = new CopyOnWriteArrayList();
    private c f = c.f22703c;
    private final Object j = new Object();
    private final AtomicBoolean k = new AtomicBoolean(false);
    private final AtomicBoolean l = new AtomicBoolean(false);
    private final Contexts p = new Contexts();

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1.this.S();
        }
    }

    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1.this.R();
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f22703c = d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f22704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SpanStatus f22705b;

        private c(boolean z, SpanStatus spanStatus) {
            this.f22704a = z;
            this.f22705b = spanStatus;
        }

        static c c(SpanStatus spanStatus) {
            return new c(true, spanStatus);
        }

        private static c d() {
            return new c(false, null);
        }
    }

    m1(qz3 qz3Var, lf1 lf1Var, uz3 uz3Var, vz3 vz3Var) {
        this.i = null;
        tl2.c(qz3Var, "context is required");
        tl2.c(lf1Var, "hub is required");
        this.f22699b = new o1(qz3Var, this, lf1Var, uz3Var.h(), uz3Var);
        this.e = qz3Var.t();
        this.o = qz3Var.s();
        this.d = lf1Var;
        this.q = vz3Var;
        this.n = qz3Var.v();
        this.r = uz3Var;
        if (qz3Var.r() != null) {
            this.m = qz3Var.r();
        } else {
            this.m = new io.sentry.b(lf1Var.getOptions().getLogger());
        }
        if (vz3Var != null) {
            vz3Var.d(this);
        }
        if (uz3Var.g() == null && uz3Var.f() == null) {
            return;
        }
        this.i = new Timer(true);
        T();
        m();
    }

    private ig1 A(String str, String str2, gf3 gf3Var, Instrumenter instrumenter, nn3 nn3Var) {
        if (this.f22699b.isFinished()) {
            return gf2.q();
        }
        if (!this.o.equals(instrumenter)) {
            return gf2.q();
        }
        if (this.f22700c.size() < this.d.getOptions().getMaxSpans()) {
            return this.f22699b.H(str, str2, gf3Var, instrumenter, nn3Var);
        }
        this.d.getOptions().getLogger().c(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
        return gf2.q();
    }

    private boolean J() {
        ArrayList<o1> arrayList = new ArrayList(this.f22700c);
        if (arrayList.isEmpty()) {
            return true;
        }
        for (o1 o1Var : arrayList) {
            if (!o1Var.isFinished() && o1Var.o() == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(o1 o1Var) {
        vz3 vz3Var = this.q;
        if (vz3Var != null) {
            vz3Var.b(o1Var);
        }
        c cVar = this.f;
        if (this.r.g() == null) {
            if (cVar.f22704a) {
                j(cVar.f22705b);
            }
        } else if (!this.r.l() || J()) {
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(q1 q1Var, AtomicReference atomicReference, o1 o1Var) {
        if (q1Var != null) {
            q1Var.a(o1Var);
        }
        sz3 sz3VarI = this.r.i();
        if (sz3VarI != null) {
            sz3VarI.a(this);
        }
        vz3 vz3Var = this.q;
        if (vz3Var != null) {
            atomicReference.set(vz3Var.j(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(o oVar, lg1 lg1Var) {
        if (lg1Var == this) {
            oVar.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(final o oVar) {
        oVar.H(new e0.c() { // from class: kh3
            @Override // io.sentry.e0.c
            public final void a(lg1 lg1Var) {
                this.f23368a.O(oVar, lg1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q(AtomicReference atomicReference, AtomicReference atomicReference2, o oVar) {
        atomicReference.set(oVar.o());
        atomicReference2.set(oVar.A());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        SpanStatus status = getStatus();
        if (status == null) {
            status = SpanStatus.DEADLINE_EXCEEDED;
        }
        g(status, this.r.g() != null, null);
        this.l.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        SpanStatus status = getStatus();
        if (status == null) {
            status = SpanStatus.OK;
        }
        j(status);
        this.k.set(false);
    }

    private void T() {
        Long lF = this.r.f();
        if (lF != null) {
            synchronized (this.j) {
                if (this.i != null) {
                    x();
                    this.l.set(true);
                    this.h = new b();
                    try {
                        this.i.schedule(this.h, lF.longValue());
                    } catch (Throwable th) {
                        this.d.getOptions().getLogger().b(SentryLevel.WARNING, "Failed to schedule finish timer", th);
                        R();
                    }
                }
            }
        }
    }

    private void Y() {
        synchronized (this) {
            if (this.m.r()) {
                final AtomicReference atomicReference = new AtomicReference();
                final AtomicReference atomicReference2 = new AtomicReference();
                this.d.x(new xc3() { // from class: jh3
                    @Override // defpackage.xc3
                    public final void a(o oVar) {
                        m1.Q(atomicReference, atomicReference2, oVar);
                    }
                });
                this.m.G(this, (y44) atomicReference.get(), (mg3) atomicReference2.get(), this.d.getOptions(), H());
                this.m.a();
            }
        }
    }

    private void x() {
        synchronized (this.j) {
            if (this.h != null) {
                this.h.cancel();
                this.l.set(false);
                this.h = null;
            }
        }
    }

    private void y() {
        synchronized (this.j) {
            if (this.g != null) {
                this.g.cancel();
                this.k.set(false);
                this.g = null;
            }
        }
    }

    private ig1 z(r1 r1Var, String str, String str2, gf3 gf3Var, Instrumenter instrumenter, nn3 nn3Var) {
        if (this.f22699b.isFinished()) {
            return gf2.q();
        }
        if (!this.o.equals(instrumenter)) {
            return gf2.q();
        }
        if (this.f22700c.size() >= this.d.getOptions().getMaxSpans()) {
            this.d.getOptions().getLogger().c(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
            return gf2.q();
        }
        tl2.c(r1Var, "parentSpanId is required");
        tl2.c(str, "operation is required");
        y();
        o1 o1Var = new o1(this.f22699b.C(), r1Var, this, str, this.d, gf3Var, nn3Var, new q1() { // from class: io.sentry.l1
            @Override // io.sentry.q1
            public final void a(o1 o1Var2) {
                this.f22693a.M(o1Var2);
            }
        });
        o1Var.setDescription(str2);
        o1Var.i("thread.id", String.valueOf(Thread.currentThread().getId()));
        o1Var.i("thread.name", this.d.getOptions().getMainThreadChecker().a() ? "main" : Thread.currentThread().getName());
        this.f22700c.add(o1Var);
        vz3 vz3Var = this.q;
        if (vz3Var != null) {
            vz3Var.a(o1Var);
        }
        return o1Var;
    }

    public void B(SpanStatus spanStatus, gf3 gf3Var, boolean z, jd1 jd1Var) {
        gf3 gf3VarO = this.f22699b.o();
        if (gf3Var == null) {
            gf3Var = gf3VarO;
        }
        if (gf3Var == null) {
            gf3Var = this.d.getOptions().getDateProvider().now();
        }
        for (o1 o1Var : this.f22700c) {
            if (o1Var.w().a()) {
                o1Var.b(spanStatus != null ? spanStatus : n().g, gf3Var);
            }
        }
        this.f = c.c(spanStatus);
        if (this.f22699b.isFinished()) {
            return;
        }
        if (!this.r.l() || J()) {
            final AtomicReference atomicReference = new AtomicReference();
            final q1 q1VarZ = this.f22699b.z();
            this.f22699b.G(new q1() { // from class: io.sentry.k1
                @Override // io.sentry.q1
                public final void a(o1 o1Var2) {
                    this.f22686a.N(q1VarZ, atomicReference, o1Var2);
                }
            });
            this.f22699b.b(this.f.f22705b, gf3Var);
            Boolean bool = Boolean.TRUE;
            a0 a0VarB = (bool.equals(L()) && bool.equals(K())) ? this.d.getOptions().getTransactionProfiler().b(this, (List) atomicReference.get(), this.d.getOptions()) : null;
            if (atomicReference.get() != null) {
                ((List) atomicReference.get()).clear();
            }
            this.d.x(new xc3() { // from class: ih3
                @Override // defpackage.xc3
                public final void a(o oVar) {
                    this.f22234a.P(oVar);
                }
            });
            lh3 lh3Var = new lh3(this);
            if (this.i != null) {
                synchronized (this.j) {
                    if (this.i != null) {
                        y();
                        x();
                        this.i.cancel();
                        this.i = null;
                    }
                }
            }
            if (z && this.f22700c.isEmpty() && this.r.g() != null) {
                this.d.getOptions().getLogger().c(SentryLevel.DEBUG, "Dropping idle transaction %s because it has no child spans", this.e);
            } else {
                lh3Var.o0().putAll(this.f22699b.u());
                this.d.C(lh3Var, h(), jd1Var, a0VarB);
            }
        }
    }

    public List<o1> C() {
        return this.f22700c;
    }

    @ApiStatus.Internal
    public Contexts D() {
        return this.p;
    }

    public Map<String, Object> E() {
        return this.f22699b.r();
    }

    public kw1 F() {
        return this.f22699b.t();
    }

    o1 G() {
        return this.f22699b;
    }

    public oy3 H() {
        return this.f22699b.y();
    }

    public List<o1> I() {
        return this.f22700c;
    }

    public Boolean K() {
        return this.f22699b.D();
    }

    public Boolean L() {
        return this.f22699b.E();
    }

    @ApiStatus.Internal
    public void U(String str, Number number) {
        if (this.f22699b.u().containsKey(str)) {
            return;
        }
        e(str, number);
    }

    @ApiStatus.Internal
    public void V(String str, Number number, MeasurementUnit measurementUnit) {
        if (this.f22699b.u().containsKey(str)) {
            return;
        }
        k(str, number, measurementUnit);
    }

    ig1 W(r1 r1Var, String str, String str2, gf3 gf3Var, Instrumenter instrumenter, nn3 nn3Var) {
        return z(r1Var, str, str2, gf3Var, instrumenter, nn3Var);
    }

    public ig1 X(String str, String str2, gf3 gf3Var, Instrumenter instrumenter, nn3 nn3Var) {
        return A(str, str2, gf3Var, instrumenter, nn3Var);
    }

    @Override // defpackage.ig1
    public ig1 a(String str, String str2, gf3 gf3Var, Instrumenter instrumenter) {
        return X(str, str2, gf3Var, instrumenter, new nn3());
    }

    @Override // defpackage.ig1
    @ApiStatus.Internal
    public void b(SpanStatus spanStatus, gf3 gf3Var) {
        B(spanStatus, gf3Var, true, null);
    }

    @Override // defpackage.ig1
    public boolean c(gf3 gf3Var) {
        return this.f22699b.c(gf3Var);
    }

    @Override // defpackage.lg1
    public mg3 d() {
        return this.f22698a;
    }

    @Override // defpackage.ig1
    public void e(String str, Number number) {
        this.f22699b.e(str, number);
    }

    @Override // defpackage.lg1
    public TransactionNameSource f() {
        return this.n;
    }

    @Override // defpackage.ig1
    public void finish() {
        j(getStatus());
    }

    @Override // defpackage.lg1
    public void g(SpanStatus spanStatus, boolean z, jd1 jd1Var) {
        if (isFinished()) {
            return;
        }
        gf3 gf3VarNow = this.d.getOptions().getDateProvider().now();
        List<o1> list = this.f22700c;
        ListIterator<o1> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            o1 o1VarPrevious = listIterator.previous();
            o1VarPrevious.G(null);
            o1VarPrevious.b(spanStatus, gf3VarNow);
        }
        B(spanStatus, gf3VarNow, z, jd1Var);
    }

    @Override // defpackage.ig1
    public String getDescription() {
        return this.f22699b.getDescription();
    }

    @Override // defpackage.lg1
    public String getName() {
        return this.e;
    }

    @Override // defpackage.ig1
    public SpanStatus getStatus() {
        return this.f22699b.getStatus();
    }

    @Override // defpackage.ig1
    public t1 h() {
        if (!this.d.getOptions().isTraceSampling()) {
            return null;
        }
        Y();
        return this.m.H();
    }

    @Override // defpackage.ig1
    public void i(String str, Object obj) {
        if (this.f22699b.isFinished()) {
            this.d.getOptions().getLogger().c(SentryLevel.DEBUG, "The transaction is already finished. Data %s cannot be set", str);
        } else {
            this.f22699b.i(str, obj);
        }
    }

    @Override // defpackage.ig1
    public boolean isFinished() {
        return this.f22699b.isFinished();
    }

    @Override // defpackage.ig1
    public void j(SpanStatus spanStatus) {
        b(spanStatus, null);
    }

    @Override // defpackage.ig1
    public void k(String str, Number number, MeasurementUnit measurementUnit) {
        this.f22699b.k(str, number, measurementUnit);
    }

    @Override // defpackage.lg1
    public o1 l() {
        ArrayList arrayList = new ArrayList(this.f22700c);
        if (arrayList.isEmpty()) {
            return null;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!((o1) arrayList.get(size)).isFinished()) {
                return (o1) arrayList.get(size);
            }
        }
        return null;
    }

    @Override // defpackage.lg1
    public void m() {
        Long lG;
        synchronized (this.j) {
            if (this.i != null && (lG = this.r.g()) != null) {
                y();
                this.k.set(true);
                this.g = new a();
                try {
                    this.i.schedule(this.g, lG.longValue());
                } catch (Throwable th) {
                    this.d.getOptions().getLogger().b(SentryLevel.WARNING, "Failed to schedule finish timer", th);
                    S();
                }
            }
        }
    }

    @Override // defpackage.ig1
    public p1 n() {
        return this.f22699b.n();
    }

    @Override // defpackage.ig1
    public gf3 o() {
        return this.f22699b.o();
    }

    @Override // defpackage.ig1
    public gf3 p() {
        return this.f22699b.p();
    }

    @Override // defpackage.ig1
    public void setDescription(String str) {
        if (this.f22699b.isFinished()) {
            this.d.getOptions().getLogger().c(SentryLevel.DEBUG, "The transaction is already finished. Description %s cannot be set", str);
        } else {
            this.f22699b.setDescription(str);
        }
    }
}
