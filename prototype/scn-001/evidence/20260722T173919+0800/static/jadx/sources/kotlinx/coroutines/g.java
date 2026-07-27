package kotlinx.coroutines;

import defpackage.s31;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
final class g implements CoroutineContext.a, CoroutineContext.b<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f23645a = new g();

    private g() {
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, s31<? super R, ? super CoroutineContext.a, ? extends R> s31Var) {
        return (R) CoroutineContext.a.C0699a.a(this, r, s31Var);
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.a> E get(CoroutineContext.b<E> bVar) {
        return (E) CoroutineContext.a.C0699a.b(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.a
    public CoroutineContext.b<?> getKey() {
        return this;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.b<?> bVar) {
        return CoroutineContext.a.C0699a.c(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.a.C0699a.d(this, coroutineContext);
    }
}
