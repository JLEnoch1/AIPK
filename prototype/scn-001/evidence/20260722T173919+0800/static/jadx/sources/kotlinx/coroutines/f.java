package kotlinx.coroutines;

import defpackage.k14;
import defpackage.k34;
import defpackage.o40;
import defpackage.p00;
import defpackage.q40;
import defpackage.yc3;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes5.dex */
public final class f<T> extends yc3<T> {
    private ThreadLocal<Pair<CoroutineContext, Object>> d;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(CoroutineContext coroutineContext, o40<? super T> o40Var) {
        g gVar = g.f23645a;
        super(coroutineContext.get(gVar) == null ? coroutineContext.plus(gVar) : coroutineContext, o40Var);
        this.d = new ThreadLocal<>();
        if (o40Var.getContext().get(q40.b0) instanceof CoroutineDispatcher) {
            return;
        }
        Object objC = ThreadContextKt.c(coroutineContext, null);
        ThreadContextKt.a(coroutineContext, objC);
        L0(coroutineContext, objC);
    }

    @Override // defpackage.yc3, defpackage.s
    protected void F0(Object obj) {
        Pair<CoroutineContext, Object> pair = this.d.get();
        if (pair != null) {
            ThreadContextKt.a(pair.component1(), pair.component2());
            this.d.set(null);
        }
        Object objA = p00.a(obj, this.f28376c);
        o40<T> o40Var = this.f28376c;
        CoroutineContext context = o40Var.getContext();
        Object objC = ThreadContextKt.c(context, null);
        f<?> fVarG = objC != ThreadContextKt.f23656a ? CoroutineContextKt.g(o40Var, context, objC) : null;
        try {
            this.f28376c.resumeWith(objA);
            k34 k34Var = k34.f23233a;
        } finally {
            if (fVarG == null || fVarG.K0()) {
                ThreadContextKt.a(context, objC);
            }
        }
    }

    public final boolean K0() {
        if (this.d.get() == null) {
            return false;
        }
        this.d.set(null);
        return true;
    }

    public final void L0(CoroutineContext coroutineContext, Object obj) {
        this.d.set(k14.a(coroutineContext, obj));
    }
}
