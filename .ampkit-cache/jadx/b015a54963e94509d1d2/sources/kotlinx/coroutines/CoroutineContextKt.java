package kotlinx.coroutines;

import defpackage.e50;
import defpackage.fj0;
import defpackage.g50;
import defpackage.jj0;
import defpackage.o40;
import defpackage.q40;
import defpackage.s31;
import defpackage.z40;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
public final class CoroutineContextKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, final boolean z) {
        boolean zC = c(coroutineContext);
        boolean zC2 = c(coroutineContext2);
        if (!zC && !zC2) {
            return coroutineContext.plus(coroutineContext2);
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = coroutineContext2;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(emptyCoroutineContext, new s31<CoroutineContext, CoroutineContext.a, CoroutineContext>() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$folded$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [T, kotlin.coroutines.CoroutineContext] */
            @Override // defpackage.s31
            public final CoroutineContext invoke(CoroutineContext coroutineContext4, CoroutineContext.a aVar) {
                if (!(aVar instanceof z40)) {
                    return coroutineContext4.plus(aVar);
                }
                CoroutineContext.a aVar2 = ref$ObjectRef.element.get(aVar.getKey());
                if (aVar2 != null) {
                    Ref$ObjectRef<CoroutineContext> ref$ObjectRef2 = ref$ObjectRef;
                    ref$ObjectRef2.element = ref$ObjectRef2.element.minusKey(aVar.getKey());
                    return coroutineContext4.plus(((z40) aVar).d(aVar2));
                }
                z40 z40VarW = (z40) aVar;
                if (z) {
                    z40VarW = z40VarW.w();
                }
                return coroutineContext4.plus(z40VarW);
            }
        });
        if (zC2) {
            ref$ObjectRef.element = ((CoroutineContext) ref$ObjectRef.element).fold(emptyCoroutineContext, new s31<CoroutineContext, CoroutineContext.a, CoroutineContext>() { // from class: kotlinx.coroutines.CoroutineContextKt$foldCopies$1
                @Override // defpackage.s31
                public final CoroutineContext invoke(CoroutineContext coroutineContext4, CoroutineContext.a aVar) {
                    return aVar instanceof z40 ? coroutineContext4.plus(((z40) aVar).w()) : coroutineContext4.plus(aVar);
                }
            });
        }
        return coroutineContext3.plus((CoroutineContext) ref$ObjectRef.element);
    }

    public static final String b(CoroutineContext coroutineContext) {
        return null;
    }

    private static final boolean c(CoroutineContext coroutineContext) {
        return ((Boolean) coroutineContext.fold(Boolean.FALSE, new s31<Boolean, CoroutineContext.a, Boolean>() { // from class: kotlinx.coroutines.CoroutineContextKt$hasCopyableElements$1
            public final Boolean invoke(boolean z, CoroutineContext.a aVar) {
                return Boolean.valueOf(z || (aVar instanceof z40));
            }

            @Override // defpackage.s31
            public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool, CoroutineContext.a aVar) {
                return invoke(bool.booleanValue(), aVar);
            }
        })).booleanValue();
    }

    public static final CoroutineContext d(e50 e50Var, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextA = a(e50Var.getCoroutineContext(), coroutineContext, true);
        return (coroutineContextA == jj0.a() || coroutineContextA.get(q40.b0) != null) ? coroutineContextA : coroutineContextA.plus(jj0.a());
    }

    public static final CoroutineContext e(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
        return !c(coroutineContext2) ? coroutineContext.plus(coroutineContext2) : a(coroutineContext, coroutineContext2, false);
    }

    public static final f<?> f(g50 g50Var) {
        while (!(g50Var instanceof fj0) && (g50Var = g50Var.getCallerFrame()) != null) {
            if (g50Var instanceof f) {
                return (f) g50Var;
            }
        }
        return null;
    }

    public static final f<?> g(o40<?> o40Var, CoroutineContext coroutineContext, Object obj) {
        if (!(o40Var instanceof g50)) {
            return null;
        }
        if (!(coroutineContext.get(g.f23645a) != null)) {
            return null;
        }
        f<?> fVarF = f((g50) o40Var);
        if (fVarF != null) {
            fVarF.L0(coroutineContext, obj);
        }
        return fVarF;
    }
}
