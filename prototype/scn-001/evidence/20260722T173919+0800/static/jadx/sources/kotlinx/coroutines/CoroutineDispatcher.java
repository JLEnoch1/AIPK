package kotlinx.coroutines;

import defpackage.ce0;
import defpackage.dj0;
import defpackage.e31;
import defpackage.n90;
import defpackage.o40;
import defpackage.pu1;
import defpackage.q40;
import defpackage.qu1;
import defpackage.t;
import defpackage.u;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CoroutineDispatcher extends t implements q40 {
    public static final Key Key = new Key(null);

    public static final class Key extends u<q40, CoroutineDispatcher> {
        private Key() {
            super(q40.b0, new e31<CoroutineContext.a, CoroutineDispatcher>() { // from class: kotlinx.coroutines.CoroutineDispatcher.Key.1
                @Override // defpackage.e31
                public final CoroutineDispatcher invoke(CoroutineContext.a aVar) {
                    if (aVar instanceof CoroutineDispatcher) {
                        return (CoroutineDispatcher) aVar;
                    }
                    return null;
                }
            });
        }

        public /* synthetic */ Key(ce0 ce0Var) {
            this();
        }
    }

    public CoroutineDispatcher() {
        super(q40.b0);
    }

    public abstract void dispatch(CoroutineContext coroutineContext, Runnable runnable);

    public void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        dispatch(coroutineContext, runnable);
    }

    @Override // defpackage.t, kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.a> E get(CoroutineContext.b<E> bVar) {
        return (E) q40.a.a(this, bVar);
    }

    @Override // defpackage.q40
    public final <T> o40<T> interceptContinuation(o40<? super T> o40Var) {
        return new dj0(this, o40Var);
    }

    public boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return true;
    }

    public CoroutineDispatcher limitedParallelism(int i) {
        qu1.a(i);
        return new pu1(this, i);
    }

    @Override // defpackage.t, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.b<?> bVar) {
        return q40.a.b(this, bVar);
    }

    public final CoroutineDispatcher plus(CoroutineDispatcher coroutineDispatcher) {
        return coroutineDispatcher;
    }

    @Override // defpackage.q40
    public final void releaseInterceptedContinuation(o40<?> o40Var) {
        ((dj0) o40Var).r();
    }

    public String toString() {
        return n90.a(this) + '@' + n90.b(this);
    }
}
