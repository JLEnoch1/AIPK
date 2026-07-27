package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.f;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes5.dex */
public final class ej0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final sr3 f20507a = new sr3("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sr3 f20508b = new sr3("REUSABLE_CLAIMED");

    /* JADX WARN: Finally extract failed */
    public static final <T> void b(o40<? super T> o40Var, Object obj, e31<? super Throwable, k34> e31Var) {
        boolean z;
        if (!(o40Var instanceof dj0)) {
            o40Var.resumeWith(obj);
            return;
        }
        dj0 dj0Var = (dj0) o40Var;
        Object objC = p00.c(obj, e31Var);
        if (dj0Var.d.isDispatchNeeded(dj0Var.getContext())) {
            dj0Var.f = objC;
            dj0Var.f21584c = 1;
            dj0Var.d.dispatch(dj0Var.getContext(), dj0Var);
            return;
        }
        rp0 rp0VarB = rw3.f26019a.b();
        if (rp0VarB.b0()) {
            dj0Var.f = objC;
            dj0Var.f21584c = 1;
            rp0VarB.S(dj0Var);
            return;
        }
        rp0VarB.U(true);
        try {
            wp1 wp1Var = (wp1) dj0Var.getContext().get(wp1.e0);
            if (wp1Var == null || wp1Var.isActive()) {
                z = false;
            } else {
                CancellationException cancellationExceptionQ = wp1Var.q();
                dj0Var.a(objC, cancellationExceptionQ);
                Result.a aVar = Result.Companion;
                dj0Var.resumeWith(Result.m788constructorimpl(p83.a(cancellationExceptionQ)));
                z = true;
            }
            if (!z) {
                o40<T> o40Var2 = dj0Var.e;
                Object obj2 = dj0Var.g;
                CoroutineContext context = o40Var2.getContext();
                Object objC2 = ThreadContextKt.c(context, obj2);
                f<?> fVarG = objC2 != ThreadContextKt.f23656a ? CoroutineContextKt.g(o40Var2, context, objC2) : null;
                try {
                    dj0Var.e.resumeWith(obj);
                    k34 k34Var = k34.f23233a;
                    if (fVarG == null || fVarG.K0()) {
                        ThreadContextKt.a(context, objC2);
                    }
                } catch (Throwable th) {
                    if (fVarG == null || fVarG.K0()) {
                        ThreadContextKt.a(context, objC2);
                    }
                    throw th;
                }
            }
            while (rp0VarB.o0()) {
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static /* synthetic */ void c(o40 o40Var, Object obj, e31 e31Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            e31Var = null;
        }
        b(o40Var, obj, e31Var);
    }

    public static final boolean d(dj0<? super k34> dj0Var) {
        k34 k34Var = k34.f23233a;
        rp0 rp0VarB = rw3.f26019a.b();
        if (rp0VarB.k0()) {
            return false;
        }
        if (rp0VarB.b0()) {
            dj0Var.f = k34Var;
            dj0Var.f21584c = 1;
            rp0VarB.S(dj0Var);
            return true;
        }
        rp0VarB.U(true);
        try {
            dj0Var.run();
            do {
            } while (rp0VarB.o0());
        } finally {
            try {
            } finally {
            }
        }
        return false;
    }
}
