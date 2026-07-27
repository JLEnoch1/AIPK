package kotlin.coroutines.jvm.internal;

import defpackage.l00;
import defpackage.o40;
import defpackage.pn1;
import defpackage.q40;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final CoroutineContext _context;
    private transient o40<Object> intercepted;

    public ContinuationImpl(o40<Object> o40Var, CoroutineContext coroutineContext) {
        super(o40Var);
        this._context = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, defpackage.o40
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this._context;
        pn1.c(coroutineContext);
        return coroutineContext;
    }

    public final o40<Object> intercepted() {
        o40<Object> o40VarInterceptContinuation = this.intercepted;
        if (o40VarInterceptContinuation == null) {
            q40 q40Var = (q40) getContext().get(q40.b0);
            if (q40Var == null || (o40VarInterceptContinuation = q40Var.interceptContinuation(this)) == null) {
                o40VarInterceptContinuation = this;
            }
            this.intercepted = o40VarInterceptContinuation;
        }
        return o40VarInterceptContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    protected void releaseIntercepted() {
        o40<?> o40Var = this.intercepted;
        if (o40Var != null && o40Var != this) {
            CoroutineContext.a aVar = getContext().get(q40.b0);
            pn1.c(aVar);
            ((q40) aVar).releaseInterceptedContinuation(o40Var);
        }
        this.intercepted = l00.f23770a;
    }

    public ContinuationImpl(o40<Object> o40Var) {
        this(o40Var, o40Var != null ? o40Var.getContext() : null);
    }
}
