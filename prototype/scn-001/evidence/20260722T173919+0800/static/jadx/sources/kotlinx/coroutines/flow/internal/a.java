package kotlinx.coroutines.flow.internal;

import defpackage.m90;
import defpackage.my0;
import defpackage.o40;
import defpackage.s14;
import defpackage.s31;
import defpackage.ue3;
import defpackage.uf2;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final <T, V> Object b(CoroutineContext coroutineContext, V v, Object obj, s31<? super V, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) {
        Object objC = ThreadContextKt.c(coroutineContext, obj);
        try {
            Object objInvoke = ((s31) s14.d(s31Var, 2)).invoke(v, new d(o40Var, coroutineContext));
            ThreadContextKt.a(coroutineContext, objC);
            if (objInvoke == kotlin.coroutines.intrinsics.b.d()) {
                m90.c(o40Var);
            }
            return objInvoke;
        } catch (Throwable th) {
            ThreadContextKt.a(coroutineContext, objC);
            throw th;
        }
    }

    public static /* synthetic */ Object c(CoroutineContext coroutineContext, Object obj, Object obj2, s31 s31Var, o40 o40Var, int i, Object obj3) {
        if ((i & 4) != 0) {
            obj2 = ThreadContextKt.b(coroutineContext);
        }
        return b(coroutineContext, obj, obj2, s31Var, o40Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> my0<T> d(my0<? super T> my0Var, CoroutineContext coroutineContext) {
        return my0Var instanceof ue3 ? true : my0Var instanceof uf2 ? my0Var : new UndispatchedContextCollector(my0Var, coroutineContext);
    }
}
