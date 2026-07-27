package defpackage;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.f;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes5.dex */
public final class hj0 {
    public static final <T> void a(gj0<? super T> gj0Var, int i) {
        o40<? super T> o40VarB = gj0Var.b();
        boolean z = i == 4;
        if (z || !(o40VarB instanceof dj0) || b(i) != b(gj0Var.f21584c)) {
            d(gj0Var, o40VarB, z);
            return;
        }
        CoroutineDispatcher coroutineDispatcher = ((dj0) o40VarB).d;
        CoroutineContext context = o40VarB.getContext();
        if (coroutineDispatcher.isDispatchNeeded(context)) {
            coroutineDispatcher.dispatch(context, gj0Var);
        } else {
            e(gj0Var);
        }
    }

    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final boolean c(int i) {
        return i == 2;
    }

    public static final <T> void d(gj0<? super T> gj0Var, o40<? super T> o40Var, boolean z) {
        Object objE;
        Object objG = gj0Var.g();
        Throwable thD = gj0Var.d(objG);
        if (thD != null) {
            Result.a aVar = Result.Companion;
            objE = p83.a(thD);
        } else {
            Result.a aVar2 = Result.Companion;
            objE = gj0Var.e(objG);
        }
        Object objM788constructorimpl = Result.m788constructorimpl(objE);
        if (!z) {
            o40Var.resumeWith(objM788constructorimpl);
            return;
        }
        dj0 dj0Var = (dj0) o40Var;
        o40<T> o40Var2 = dj0Var.e;
        Object obj = dj0Var.g;
        CoroutineContext context = o40Var2.getContext();
        Object objC = ThreadContextKt.c(context, obj);
        f<?> fVarG = objC != ThreadContextKt.f23656a ? CoroutineContextKt.g(o40Var2, context, objC) : null;
        try {
            dj0Var.e.resumeWith(objM788constructorimpl);
            k34 k34Var = k34.f23233a;
        } finally {
            if (fVarG == null || fVarG.K0()) {
                ThreadContextKt.a(context, objC);
            }
        }
    }

    private static final void e(gj0<?> gj0Var) {
        rp0 rp0VarB = rw3.f26019a.b();
        if (rp0VarB.b0()) {
            rp0VarB.S(gj0Var);
            return;
        }
        rp0VarB.U(true);
        try {
            d(gj0Var, gj0Var.b(), true);
            do {
            } while (rp0VarB.o0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
