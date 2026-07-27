package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes5.dex */
public final class dj0<T> extends gj0<T> implements g50, o40<T> {
    private static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(dj0.class, Object.class, "_reusableCancellableContinuation");
    private volatile /* synthetic */ Object _reusableCancellableContinuation;
    public final CoroutineDispatcher d;
    public final o40<T> e;
    public Object f;
    public final Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public dj0(CoroutineDispatcher coroutineDispatcher, o40<? super T> o40Var) {
        super(-1);
        this.d = coroutineDispatcher;
        this.e = o40Var;
        this.f = ej0.f20507a;
        this.g = ThreadContextKt.b(getContext());
        this._reusableCancellableContinuation = null;
    }

    private final mu<?> m() {
        Object obj = this._reusableCancellableContinuation;
        if (obj instanceof mu) {
            return (mu) obj;
        }
        return null;
    }

    @Override // defpackage.gj0
    public void a(Object obj, Throwable th) {
        if (obj instanceof n00) {
            ((n00) obj).f24454b.invoke(th);
        }
    }

    @Override // defpackage.gj0
    public o40<T> b() {
        return this;
    }

    @Override // defpackage.gj0
    public Object g() {
        Object obj = this.f;
        this.f = ej0.f20507a;
        return obj;
    }

    @Override // defpackage.g50
    public g50 getCallerFrame() {
        o40<T> o40Var = this.e;
        if (o40Var instanceof g50) {
            return (g50) o40Var;
        }
        return null;
    }

    @Override // defpackage.o40
    public CoroutineContext getContext() {
        return this.e.getContext();
    }

    @Override // defpackage.g50
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public final void i() {
        while (this._reusableCancellableContinuation == ej0.f20508b) {
        }
    }

    public final mu<T> j() {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            if (obj == null) {
                this._reusableCancellableContinuation = ej0.f20508b;
                return null;
            }
            if (obj instanceof mu) {
                if (i0.a(h, this, obj, ej0.f20508b)) {
                    return (mu) obj;
                }
            } else if (obj != ej0.f20508b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void k(CoroutineContext coroutineContext, T t) {
        this.f = t;
        this.f21584c = 1;
        this.d.dispatchYield(coroutineContext, this);
    }

    public final boolean n() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean q(Throwable th) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            sr3 sr3Var = ej0.f20508b;
            if (pn1.a(obj, sr3Var)) {
                if (i0.a(h, this, sr3Var, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (i0.a(h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void r() {
        i();
        mu<?> muVarM = m();
        if (muVarM != null) {
            muVarM.r();
        }
    }

    @Override // defpackage.o40
    public void resumeWith(Object obj) {
        CoroutineContext context = this.e.getContext();
        Object objD = p00.d(obj, null, 1, null);
        if (this.d.isDispatchNeeded(context)) {
            this.f = objD;
            this.f21584c = 0;
            this.d.dispatch(context, this);
            return;
        }
        rp0 rp0VarB = rw3.f26019a.b();
        if (rp0VarB.b0()) {
            this.f = objD;
            this.f21584c = 0;
            rp0VarB.S(this);
            return;
        }
        rp0VarB.U(true);
        try {
            CoroutineContext context2 = getContext();
            Object objC = ThreadContextKt.c(context2, this.g);
            try {
                this.e.resumeWith(obj);
                k34 k34Var = k34.f23233a;
                while (rp0VarB.o0()) {
                }
            } finally {
                ThreadContextKt.a(context2, objC);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final Throwable t(lu<?> luVar) {
        sr3 sr3Var;
        do {
            Object obj = this._reusableCancellableContinuation;
            sr3Var = ej0.f20508b;
            if (obj != sr3Var) {
                if (obj instanceof Throwable) {
                    if (i0.a(h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!i0.a(h, this, sr3Var, luVar));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.d + ", " + n90.c(this.e) + ']';
    }
}
