package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext.a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class u<B extends CoroutineContext.a, E extends B> implements CoroutineContext.b<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e31<CoroutineContext.a, E> f26640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext.b<?> f26641b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.CoroutineContext$b<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [e31<? super kotlin.coroutines.CoroutineContext$a, ? extends E extends B>, e31<kotlin.coroutines.CoroutineContext$a, E extends B>, java.lang.Object] */
    public u(CoroutineContext.b<B> bVar, e31<? super CoroutineContext.a, ? extends E> e31Var) {
        pn1.f(bVar, "baseKey");
        pn1.f(e31Var, "safeCast");
        this.f26640a = e31Var;
        this.f26641b = bVar instanceof u ? (CoroutineContext.b<B>) ((u) bVar).f26641b : bVar;
    }

    public final boolean a(CoroutineContext.b<?> bVar) {
        pn1.f(bVar, "key");
        return bVar == this || this.f26641b == bVar;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lkotlin/coroutines/CoroutineContext$a;)TE; */
    public final CoroutineContext.a b(CoroutineContext.a aVar) {
        pn1.f(aVar, "element");
        return (CoroutineContext.a) this.f26640a.invoke(aVar);
    }
}
