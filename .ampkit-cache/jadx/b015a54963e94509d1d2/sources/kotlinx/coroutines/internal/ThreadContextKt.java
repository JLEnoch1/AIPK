package kotlinx.coroutines.internal;

import defpackage.nw3;
import defpackage.pn1;
import defpackage.s31;
import defpackage.sr3;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public final class ThreadContextKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sr3 f23656a = new sr3("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s31<Object, CoroutineContext.a, Object> f23657b = new s31<Object, CoroutineContext.a, Object>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$countAll$1
        @Override // defpackage.s31
        public final Object invoke(Object obj, CoroutineContext.a aVar) {
            if (!(aVar instanceof nw3)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? aVar : Integer.valueOf(iIntValue + 1);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s31<nw3<?>, CoroutineContext.a, nw3<?>> f23658c = new s31<nw3<?>, CoroutineContext.a, nw3<?>>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$findOne$1
        @Override // defpackage.s31
        public final nw3<?> invoke(nw3<?> nw3Var, CoroutineContext.a aVar) {
            if (nw3Var != null) {
                return nw3Var;
            }
            if (aVar instanceof nw3) {
                return (nw3) aVar;
            }
            return null;
        }
    };
    private static final s31<c, CoroutineContext.a, c> d = new s31<c, CoroutineContext.a, c>() { // from class: kotlinx.coroutines.internal.ThreadContextKt$updateState$1
        @Override // defpackage.s31
        public final c invoke(c cVar, CoroutineContext.a aVar) {
            if (aVar instanceof nw3) {
                nw3<?> nw3Var = (nw3) aVar;
                cVar.a(nw3Var, nw3Var.I(cVar.f23662a));
            }
            return cVar;
        }
    };

    public static final void a(CoroutineContext coroutineContext, Object obj) {
        if (obj == f23656a) {
            return;
        }
        if (obj instanceof c) {
            ((c) obj).b(coroutineContext);
            return;
        }
        Object objFold = coroutineContext.fold(null, f23658c);
        if (objFold == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
        ((nw3) objFold).r(coroutineContext, obj);
    }

    public static final Object b(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, f23657b);
        pn1.c(objFold);
        return objFold;
    }

    public static final Object c(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        return obj == 0 ? f23656a : obj instanceof Integer ? coroutineContext.fold(new c(coroutineContext, ((Number) obj).intValue()), d) : ((nw3) obj).I(coroutineContext);
    }
}
