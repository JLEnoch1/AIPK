package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.b;

/* JADX INFO: loaded from: classes5.dex */
public final class eh4 {
    public static final Object a(o40<? super k34> o40Var) {
        Object objD;
        CoroutineContext context = o40Var.getContext();
        eq1.h(context);
        o40 o40VarC = IntrinsicsKt__IntrinsicsJvmKt.c(o40Var);
        dj0 dj0Var = o40VarC instanceof dj0 ? (dj0) o40VarC : null;
        if (dj0Var == null) {
            objD = k34.f23233a;
        } else {
            if (dj0Var.d.isDispatchNeeded(context)) {
                dj0Var.k(context, k34.f23233a);
            } else {
                dh4 dh4Var = new dh4();
                CoroutineContext coroutineContextPlus = context.plus(dh4Var);
                k34 k34Var = k34.f23233a;
                dj0Var.k(coroutineContextPlus, k34Var);
                objD = (!dh4Var.f20175a || ej0.d(dj0Var)) ? b.d() : k34Var;
            }
            objD = b.d();
        }
        if (objD == b.d()) {
            m90.c(o40Var);
        }
        return objD == b.d() ? objD : k34.f23233a;
    }
}
