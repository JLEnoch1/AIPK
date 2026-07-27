package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public interface q40 extends CoroutineContext.a {
    public static final b b0 = b.f25450a;

    public static final class a {
        public static <E extends CoroutineContext.a> E a(q40 q40Var, CoroutineContext.b<E> bVar) {
            pn1.f(bVar, "key");
            if (!(bVar instanceof u)) {
                if (q40.b0 != bVar) {
                    return null;
                }
                pn1.d(q40Var, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return q40Var;
            }
            u uVar = (u) bVar;
            if (!uVar.a(q40Var.getKey())) {
                return null;
            }
            E e = (E) uVar.b(q40Var);
            if (e instanceof CoroutineContext.a) {
                return e;
            }
            return null;
        }

        public static CoroutineContext b(q40 q40Var, CoroutineContext.b<?> bVar) {
            pn1.f(bVar, "key");
            if (!(bVar instanceof u)) {
                return q40.b0 == bVar ? EmptyCoroutineContext.INSTANCE : q40Var;
            }
            u uVar = (u) bVar;
            return (!uVar.a(q40Var.getKey()) || uVar.b(q40Var) == null) ? q40Var : EmptyCoroutineContext.INSTANCE;
        }
    }

    public static final class b implements CoroutineContext.b<q40> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f25450a = new b();

        private b() {
        }
    }

    <T> o40<T> interceptContinuation(o40<? super T> o40Var);

    void releaseInterceptedContinuation(o40<?> o40Var);
}
