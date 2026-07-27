package kotlin.coroutines;

import com.umeng.analytics.pro.f;
import defpackage.pn1;
import defpackage.q40;
import defpackage.s31;

/* JADX INFO: loaded from: classes5.dex */
public interface CoroutineContext {

    public static final class DefaultImpls {
        public static CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
            pn1.f(coroutineContext2, f.X);
            return coroutineContext2 == EmptyCoroutineContext.INSTANCE ? coroutineContext : (CoroutineContext) coroutineContext2.fold(coroutineContext, new s31<CoroutineContext, a, CoroutineContext>() { // from class: kotlin.coroutines.CoroutineContext.plus.1
                @Override // defpackage.s31
                public final CoroutineContext invoke(CoroutineContext coroutineContext3, a aVar) {
                    CombinedContext combinedContext;
                    pn1.f(coroutineContext3, "acc");
                    pn1.f(aVar, "element");
                    CoroutineContext coroutineContextMinusKey = coroutineContext3.minusKey(aVar.getKey());
                    EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                    if (coroutineContextMinusKey == emptyCoroutineContext) {
                        return aVar;
                    }
                    q40.b bVar = q40.b0;
                    q40 q40Var = (q40) coroutineContextMinusKey.get(bVar);
                    if (q40Var == null) {
                        combinedContext = new CombinedContext(coroutineContextMinusKey, aVar);
                    } else {
                        CoroutineContext coroutineContextMinusKey2 = coroutineContextMinusKey.minusKey(bVar);
                        if (coroutineContextMinusKey2 == emptyCoroutineContext) {
                            return new CombinedContext(aVar, q40Var);
                        }
                        combinedContext = new CombinedContext(new CombinedContext(coroutineContextMinusKey2, aVar), q40Var);
                    }
                    return combinedContext;
                }
            });
        }
    }

    public interface a extends CoroutineContext {

        /* JADX INFO: renamed from: kotlin.coroutines.CoroutineContext$a$a, reason: collision with other inner class name */
        public static final class C0699a {
            public static <R> R a(a aVar, R r, s31<? super R, ? super a, ? extends R> s31Var) {
                pn1.f(s31Var, "operation");
                return s31Var.invoke(r, aVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends a> E b(a aVar, b<E> bVar) {
                pn1.f(bVar, "key");
                if (!pn1.a(aVar.getKey(), bVar)) {
                    return null;
                }
                pn1.d(aVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return aVar;
            }

            public static CoroutineContext c(a aVar, b<?> bVar) {
                pn1.f(bVar, "key");
                return pn1.a(aVar.getKey(), bVar) ? EmptyCoroutineContext.INSTANCE : aVar;
            }

            public static CoroutineContext d(a aVar, CoroutineContext coroutineContext) {
                pn1.f(coroutineContext, f.X);
                return DefaultImpls.a(aVar, coroutineContext);
            }
        }

        @Override // kotlin.coroutines.CoroutineContext
        <E extends a> E get(b<E> bVar);

        b<?> getKey();
    }

    public interface b<E extends a> {
    }

    <R> R fold(R r, s31<? super R, ? super a, ? extends R> s31Var);

    <E extends a> E get(b<E> bVar);

    CoroutineContext minusKey(b<?> bVar);

    CoroutineContext plus(CoroutineContext coroutineContext);
}
