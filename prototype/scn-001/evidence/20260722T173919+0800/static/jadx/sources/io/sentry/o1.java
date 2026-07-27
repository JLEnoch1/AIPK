package io.sentry;

import defpackage.gf2;
import defpackage.gf3;
import defpackage.ig1;
import defpackage.kw1;
import defpackage.lf1;
import defpackage.mg3;
import defpackage.nn3;
import defpackage.oy3;
import defpackage.qz3;
import defpackage.tl2;
import defpackage.xt1;
import defpackage.y12;
import io.sentry.o1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class o1 implements ig1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private gf3 f22719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private gf3 f22720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p1 f22721c;
    private final m1 d;
    private Throwable e;
    private final lf1 f;
    private boolean g;
    private final AtomicBoolean h;
    private final nn3 i;
    private q1 j;
    private final Map<String, Object> k;
    private final Map<String, y12> l;
    private final xt1<kw1> m;

    o1(mg3 mg3Var, r1 r1Var, m1 m1Var, String str, lf1 lf1Var, gf3 gf3Var, nn3 nn3Var, q1 q1Var) {
        this.g = false;
        this.h = new AtomicBoolean(false);
        this.k = new ConcurrentHashMap();
        this.l = new ConcurrentHashMap();
        this.m = new xt1<>(new xt1.a() { // from class: kn3
            @Override // xt1.a
            public final Object a() {
                return o1.F();
            }
        });
        this.f22721c = new p1(mg3Var, new r1(), str, r1Var, m1Var.H());
        this.d = (m1) tl2.c(m1Var, "transaction is required");
        this.f = (lf1) tl2.c(lf1Var, "hub is required");
        this.i = nn3Var;
        this.j = q1Var;
        if (gf3Var != null) {
            this.f22719a = gf3Var;
        } else {
            this.f22719a = lf1Var.getOptions().getDateProvider().now();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ kw1 F() {
        return new kw1();
    }

    private void I(gf3 gf3Var) {
        this.f22719a = gf3Var;
    }

    private List<o1> s() {
        ArrayList arrayList = new ArrayList();
        for (o1 o1Var : this.d.I()) {
            if (o1Var.x() != null && o1Var.x().equals(A())) {
                arrayList.add(o1Var);
            }
        }
        return arrayList;
    }

    public r1 A() {
        return this.f22721c.h();
    }

    public Map<String, String> B() {
        return this.f22721c.j();
    }

    public mg3 C() {
        return this.f22721c.k();
    }

    public Boolean D() {
        return this.f22721c.e();
    }

    public Boolean E() {
        return this.f22721c.f();
    }

    void G(q1 q1Var) {
        this.j = q1Var;
    }

    public ig1 H(String str, String str2, gf3 gf3Var, Instrumenter instrumenter, nn3 nn3Var) {
        return this.g ? gf2.q() : this.d.W(this.f22721c.h(), str, str2, gf3Var, instrumenter, nn3Var);
    }

    @Override // defpackage.ig1
    public void b(SpanStatus spanStatus, gf3 gf3Var) {
        gf3 gf3Var2;
        if (this.g || !this.h.compareAndSet(false, true)) {
            return;
        }
        this.f22721c.o(spanStatus);
        if (gf3Var == null) {
            gf3Var = this.f.getOptions().getDateProvider().now();
        }
        this.f22720b = gf3Var;
        if (this.i.c() || this.i.b()) {
            gf3 gf3VarP = null;
            gf3 gf3VarO = null;
            for (o1 o1Var : this.d.G().A().equals(A()) ? this.d.C() : s()) {
                if (gf3VarP == null || o1Var.p().e(gf3VarP)) {
                    gf3VarP = o1Var.p();
                }
                if (gf3VarO == null || (o1Var.o() != null && o1Var.o().d(gf3VarO))) {
                    gf3VarO = o1Var.o();
                }
            }
            if (this.i.c() && gf3VarP != null && this.f22719a.e(gf3VarP)) {
                I(gf3VarP);
            }
            if (this.i.b() && gf3VarO != null && ((gf3Var2 = this.f22720b) == null || gf3Var2.d(gf3VarO))) {
                c(gf3VarO);
            }
        }
        Throwable th = this.e;
        if (th != null) {
            this.f.w(th, this, this.d.getName());
        }
        q1 q1Var = this.j;
        if (q1Var != null) {
            q1Var.a(this);
        }
        this.g = true;
    }

    @Override // defpackage.ig1
    public boolean c(gf3 gf3Var) {
        if (this.f22720b == null) {
            return false;
        }
        this.f22720b = gf3Var;
        return true;
    }

    @Override // defpackage.ig1
    public void e(String str, Number number) {
        if (isFinished()) {
            this.f.getOptions().getLogger().c(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.l.put(str, new y12(number, null));
        if (this.d.G() != this) {
            this.d.U(str, number);
        }
    }

    @Override // defpackage.ig1
    public void finish() {
        j(this.f22721c.i());
    }

    @Override // defpackage.ig1
    public String getDescription() {
        return this.f22721c.a();
    }

    @Override // defpackage.ig1
    public SpanStatus getStatus() {
        return this.f22721c.i();
    }

    @Override // defpackage.ig1
    public void i(String str, Object obj) {
        this.k.put(str, obj);
    }

    @Override // defpackage.ig1
    public boolean isFinished() {
        return this.g;
    }

    @Override // defpackage.ig1
    public void j(SpanStatus spanStatus) {
        b(spanStatus, this.f.getOptions().getDateProvider().now());
    }

    @Override // defpackage.ig1
    public void k(String str, Number number, MeasurementUnit measurementUnit) {
        if (isFinished()) {
            this.f.getOptions().getLogger().c(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.l.put(str, new y12(number, measurementUnit.apiName()));
        if (this.d.G() != this) {
            this.d.V(str, number, measurementUnit);
        }
    }

    @Override // defpackage.ig1
    public p1 n() {
        return this.f22721c;
    }

    @Override // defpackage.ig1
    public gf3 o() {
        return this.f22720b;
    }

    @Override // defpackage.ig1
    public gf3 p() {
        return this.f22719a;
    }

    public Map<String, Object> r() {
        return this.k;
    }

    @Override // defpackage.ig1
    public void setDescription(String str) {
        this.f22721c.l(str);
    }

    public kw1 t() {
        return this.m.a();
    }

    public Map<String, y12> u() {
        return this.l;
    }

    public String v() {
        return this.f22721c.b();
    }

    nn3 w() {
        return this.i;
    }

    public r1 x() {
        return this.f22721c.d();
    }

    public oy3 y() {
        return this.f22721c.g();
    }

    q1 z() {
        return this.j;
    }

    public o1(qz3 qz3Var, m1 m1Var, lf1 lf1Var, gf3 gf3Var, nn3 nn3Var) {
        this.g = false;
        this.h = new AtomicBoolean(false);
        this.k = new ConcurrentHashMap();
        this.l = new ConcurrentHashMap();
        this.m = new xt1<>(new xt1.a() { // from class: kn3
            @Override // xt1.a
            public final Object a() {
                return o1.F();
            }
        });
        this.f22721c = (p1) tl2.c(qz3Var, "context is required");
        this.d = (m1) tl2.c(m1Var, "sentryTracer is required");
        this.f = (lf1) tl2.c(lf1Var, "hub is required");
        this.j = null;
        if (gf3Var != null) {
            this.f22719a = gf3Var;
        } else {
            this.f22719a = lf1Var.getOptions().getDateProvider().now();
        }
        this.i = nn3Var;
    }
}
