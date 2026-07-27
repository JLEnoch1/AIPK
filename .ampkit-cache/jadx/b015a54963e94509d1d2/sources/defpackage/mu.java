package defpackage;

import defpackage.wp1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.b;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public class mu<T> extends gj0<T> implements lu<T>, g50 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(mu.class, "_decision");
    private static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(mu.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;
    private final o40<T> d;
    private final CoroutineContext e;
    private zj0 f;

    /* JADX WARN: Multi-variable type inference failed */
    public mu(o40<? super T> o40Var, int i) {
        super(i);
        this.d = o40Var;
        this.e = o40Var.getContext();
        this._decision = 0;
        this._state = h3.f21732a;
    }

    private final zj0 B() {
        wp1 wp1Var = (wp1) getContext().get(wp1.e0);
        if (wp1Var == null) {
            return null;
        }
        zj0 zj0VarD = wp1.a.d(wp1Var, true, false, new mw(this), 2, null);
        this.f = zj0VarD;
        return zj0VarD;
    }

    private final boolean D() {
        return hj0.c(this.f21584c) && ((dj0) this.d).n();
    }

    private final ju E(e31<? super Throwable, k34> e31Var) {
        return e31Var instanceof ju ? (ju) e31Var : new tn1(e31Var);
    }

    private final void F(e31<? super Throwable, k34> e31Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + e31Var + ", already has " + obj).toString());
    }

    private final void I() {
        Throwable thT;
        o40<T> o40Var = this.d;
        dj0 dj0Var = o40Var instanceof dj0 ? (dj0) o40Var : null;
        if (dj0Var == null || (thT = dj0Var.t(this)) == null) {
            return;
        }
        r();
        n(thT);
    }

    private final void K(Object obj, int i, e31<? super Throwable, k34> e31Var) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof wf2)) {
                if (obj2 instanceof tu) {
                    tu tuVar = (tu) obj2;
                    if (tuVar.c()) {
                        if (e31Var != null) {
                            m(e31Var, tuVar.f24064a);
                            return;
                        }
                        return;
                    }
                }
                i(obj);
                throw new KotlinNothingValueException();
            }
        } while (!i0.a(h, this, obj2, M((wf2) obj2, obj, i, e31Var, null)));
        t();
        u(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void L(mu muVar, Object obj, int i, e31 e31Var, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            e31Var = null;
        }
        muVar.K(obj, i, e31Var);
    }

    private final Object M(wf2 wf2Var, Object obj, int i, e31<? super Throwable, k34> e31Var, Object obj2) {
        if (obj instanceof m00) {
            return obj;
        }
        if (!hj0.b(i) && obj2 == null) {
            return obj;
        }
        if (e31Var != null || (((wf2Var instanceof ju) && !(wf2Var instanceof ql)) || obj2 != null)) {
            return new k00(obj, wf2Var instanceof ju ? (ju) wf2Var : null, e31Var, obj2, null, 16, null);
        }
        return obj;
    }

    private final boolean N() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!g.compareAndSet(this, 0, 2));
        return true;
    }

    private final sr3 O(Object obj, Object obj2, e31<? super Throwable, k34> e31Var) {
        Object obj3;
        do {
            obj3 = this._state;
            if (!(obj3 instanceof wf2)) {
                if ((obj3 instanceof k00) && obj2 != null && ((k00) obj3).d == obj2) {
                    return nu.f24645a;
                }
                return null;
            }
        } while (!i0.a(h, this, obj3, M((wf2) obj3, obj, this.f21584c, e31Var, obj2)));
        t();
        return nu.f24645a;
    }

    private final boolean P() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!g.compareAndSet(this, 0, 1));
        return true;
    }

    private final Void i(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void k(e31<? super Throwable, k34> e31Var, Throwable th) {
        try {
            e31Var.invoke(th);
        } catch (Throwable th2) {
            b50.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    private final boolean q(Throwable th) {
        if (D()) {
            return ((dj0) this.d).q(th);
        }
        return false;
    }

    private final void t() {
        if (D()) {
            return;
        }
        r();
    }

    private final void u(int i) {
        if (N()) {
            return;
        }
        hj0.a(this, i);
    }

    private final String z() {
        Object objY = y();
        return objY instanceof wf2 ? "Active" : objY instanceof tu ? "Cancelled" : "Completed";
    }

    public void A() {
        zj0 zj0VarB = B();
        if (zj0VarB != null && C()) {
            zj0VarB.dispose();
            this.f = qf2.f25541a;
        }
    }

    public boolean C() {
        return !(y() instanceof wf2);
    }

    protected String G() {
        return "CancellableContinuation";
    }

    public final void H(Throwable th) {
        if (q(th)) {
            return;
        }
        n(th);
        t();
    }

    public final boolean J() {
        Object obj = this._state;
        if ((obj instanceof k00) && ((k00) obj).d != null) {
            r();
            return false;
        }
        this._decision = 0;
        this._state = h3.f21732a;
        return true;
    }

    @Override // defpackage.gj0
    public void a(Object obj, Throwable th) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof wf2) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof m00) {
                return;
            }
            if (obj2 instanceof k00) {
                k00 k00Var = (k00) obj2;
                if (!(!k00Var.c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (i0.a(h, this, obj2, k00.b(k00Var, null, null, null, null, th, 15, null))) {
                    k00Var.d(this, th);
                    return;
                }
            } else if (i0.a(h, this, obj2, new k00(obj2, null, null, null, th, 14, null))) {
                return;
            }
        }
    }

    @Override // defpackage.gj0
    public final o40<T> b() {
        return this.d;
    }

    @Override // defpackage.lu
    public Object c(T t, Object obj) {
        return O(t, obj, null);
    }

    @Override // defpackage.gj0
    public Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gj0
    public <T> T e(Object obj) {
        return obj instanceof k00 ? (T) ((k00) obj).f23209a : obj;
    }

    @Override // defpackage.gj0
    public Object g() {
        return y();
    }

    @Override // defpackage.g50
    public g50 getCallerFrame() {
        o40<T> o40Var = this.d;
        if (o40Var instanceof g50) {
            return (g50) o40Var;
        }
        return null;
    }

    @Override // defpackage.lu, defpackage.o40
    public CoroutineContext getContext() {
        return this.e;
    }

    @Override // defpackage.g50
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.lu
    public Object h(Throwable th) {
        return O(new m00(th, false, 2, null), null, null);
    }

    public final void j(ju juVar, Throwable th) {
        try {
            juVar.a(th);
        } catch (Throwable th2) {
            b50.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.lu
    public void l(e31<? super Throwable, k34> e31Var) {
        ju juVarE = E(e31Var);
        while (true) {
            Object obj = this._state;
            if (obj instanceof h3) {
                if (i0.a(h, this, obj, juVarE)) {
                    return;
                }
            } else if (obj instanceof ju) {
                F(e31Var, obj);
            } else {
                boolean z = obj instanceof m00;
                if (z) {
                    m00 m00Var = (m00) obj;
                    if (!m00Var.b()) {
                        F(e31Var, obj);
                    }
                    if (obj instanceof tu) {
                        if (!z) {
                            m00Var = null;
                        }
                        k(e31Var, m00Var != null ? m00Var.f24064a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof k00) {
                    k00 k00Var = (k00) obj;
                    if (k00Var.f23210b != null) {
                        F(e31Var, obj);
                    }
                    if (juVarE instanceof ql) {
                        return;
                    }
                    if (k00Var.c()) {
                        k(e31Var, k00Var.e);
                        return;
                    } else {
                        if (i0.a(h, this, obj, k00.b(k00Var, null, juVarE, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (juVarE instanceof ql) {
                        return;
                    }
                    if (i0.a(h, this, obj, new k00(obj, juVarE, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    public final void m(e31<? super Throwable, k34> e31Var, Throwable th) {
        try {
            e31Var.invoke(th);
        } catch (Throwable th2) {
            b50.a(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public boolean n(Throwable th) {
        Object obj;
        boolean z;
        do {
            obj = this._state;
            if (!(obj instanceof wf2)) {
                return false;
            }
            z = obj instanceof ju;
        } while (!i0.a(h, this, obj, new tu(this, th, z)));
        ju juVar = z ? (ju) obj : null;
        if (juVar != null) {
            j(juVar, th);
        }
        t();
        u(this.f21584c);
        return true;
    }

    @Override // defpackage.lu
    public void o(T t, e31<? super Throwable, k34> e31Var) {
        K(t, this.f21584c, e31Var);
    }

    @Override // defpackage.lu
    public void p(CoroutineDispatcher coroutineDispatcher, T t) {
        o40<T> o40Var = this.d;
        dj0 dj0Var = o40Var instanceof dj0 ? (dj0) o40Var : null;
        L(this, t, (dj0Var != null ? dj0Var.d : null) == coroutineDispatcher ? 4 : this.f21584c, null, 4, null);
    }

    public final void r() {
        zj0 zj0Var = this.f;
        if (zj0Var == null) {
            return;
        }
        zj0Var.dispose();
        this.f = qf2.f25541a;
    }

    @Override // defpackage.o40
    public void resumeWith(Object obj) {
        L(this, p00.b(obj, this), this.f21584c, null, 4, null);
    }

    @Override // defpackage.lu
    public Object s(T t, Object obj, e31<? super Throwable, k34> e31Var) {
        return O(t, obj, e31Var);
    }

    public String toString() {
        return G() + '(' + n90.c(this.d) + "){" + z() + "}@" + n90.b(this);
    }

    @Override // defpackage.lu
    public void v(Object obj) {
        u(this.f21584c);
    }

    public Throwable w(wp1 wp1Var) {
        return wp1Var.q();
    }

    public final Object x() {
        wp1 wp1Var;
        boolean zD = D();
        if (P()) {
            if (this.f == null) {
                B();
            }
            if (zD) {
                I();
            }
            return b.d();
        }
        if (zD) {
            I();
        }
        Object objY = y();
        if (objY instanceof m00) {
            throw ((m00) objY).f24064a;
        }
        if (!hj0.b(this.f21584c) || (wp1Var = (wp1) getContext().get(wp1.e0)) == null || wp1Var.isActive()) {
            return e(objY);
        }
        CancellationException cancellationExceptionQ = wp1Var.q();
        a(objY, cancellationExceptionQ);
        throw cancellationExceptionQ;
    }

    public final Object y() {
        return this._state;
    }
}
