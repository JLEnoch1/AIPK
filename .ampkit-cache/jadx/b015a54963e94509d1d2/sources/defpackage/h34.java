package defpackage;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.b;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes5.dex */
public final class h34 {
    public static final <T> void a(e31<? super o40<? super T>, ? extends Object> e31Var, o40<? super T> o40Var) {
        o40 o40VarA = m90.a(o40Var);
        try {
            CoroutineContext context = o40Var.getContext();
            Object objC = ThreadContextKt.c(context, null);
            try {
                Object objInvoke = ((e31) s14.d(e31Var, 1)).invoke(o40VarA);
                if (objInvoke != b.d()) {
                    o40VarA.resumeWith(Result.m788constructorimpl(objInvoke));
                }
            } finally {
                ThreadContextKt.a(context, objC);
            }
        } catch (Throwable th) {
            Result.a aVar = Result.Companion;
            o40VarA.resumeWith(Result.m788constructorimpl(p83.a(th)));
        }
    }

    public static final <R, T> void b(s31<? super R, ? super o40<? super T>, ? extends Object> s31Var, R r, o40<? super T> o40Var) {
        o40 o40VarA = m90.a(o40Var);
        try {
            CoroutineContext context = o40Var.getContext();
            Object objC = ThreadContextKt.c(context, null);
            try {
                Object objInvoke = ((s31) s14.d(s31Var, 2)).invoke(r, o40VarA);
                if (objInvoke != b.d()) {
                    o40VarA.resumeWith(Result.m788constructorimpl(objInvoke));
                }
            } finally {
                ThreadContextKt.a(context, objC);
            }
        } catch (Throwable th) {
            Result.a aVar = Result.Companion;
            o40VarA.resumeWith(Result.m788constructorimpl(p83.a(th)));
        }
    }

    public static final <T> void c(e31<? super o40<? super T>, ? extends Object> e31Var, o40<? super T> o40Var) {
        o40 o40VarA = m90.a(o40Var);
        try {
            Object objInvoke = ((e31) s14.d(e31Var, 1)).invoke(o40VarA);
            if (objInvoke != b.d()) {
                o40VarA.resumeWith(Result.m788constructorimpl(objInvoke));
            }
        } catch (Throwable th) {
            Result.a aVar = Result.Companion;
            o40VarA.resumeWith(Result.m788constructorimpl(p83.a(th)));
        }
    }

    public static final <R, T> void d(s31<? super R, ? super o40<? super T>, ? extends Object> s31Var, R r, o40<? super T> o40Var) {
        o40 o40VarA = m90.a(o40Var);
        try {
            Object objInvoke = ((s31) s14.d(s31Var, 2)).invoke(r, o40VarA);
            if (objInvoke != b.d()) {
                o40VarA.resumeWith(Result.m788constructorimpl(objInvoke));
            }
        } catch (Throwable th) {
            Result.a aVar = Result.Companion;
            o40VarA.resumeWith(Result.m788constructorimpl(p83.a(th)));
        }
    }

    public static final <T, R> Object e(yc3<? super T> yc3Var, R r, s31<? super R, ? super o40<? super T>, ? extends Object> s31Var) {
        Object m00Var;
        try {
            m00Var = ((s31) s14.d(s31Var, 2)).invoke(r, yc3Var);
        } catch (Throwable th) {
            m00Var = new m00(th, false, 2, null);
        }
        if (m00Var == b.d()) {
            return b.d();
        }
        Object objI0 = yc3Var.i0(m00Var);
        if (objI0 == jq1.f23145b) {
            return b.d();
        }
        if (objI0 instanceof m00) {
            throw ((m00) objI0).f24064a;
        }
        return jq1.h(objI0);
    }

    public static final <T, R> Object f(yc3<? super T> yc3Var, R r, s31<? super R, ? super o40<? super T>, ? extends Object> s31Var) throws Throwable {
        Object m00Var;
        try {
            m00Var = ((s31) s14.d(s31Var, 2)).invoke(r, yc3Var);
        } catch (Throwable th) {
            m00Var = new m00(th, false, 2, null);
        }
        if (m00Var == b.d()) {
            return b.d();
        }
        Object objI0 = yc3Var.i0(m00Var);
        if (objI0 == jq1.f23145b) {
            return b.d();
        }
        if (objI0 instanceof m00) {
            Throwable th2 = ((m00) objI0).f24064a;
            if (((th2 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th2).coroutine == yc3Var) ? false : true) {
                throw th2;
            }
            if (m00Var instanceof m00) {
                throw ((m00) m00Var).f24064a;
            }
        } else {
            m00Var = jq1.h(objI0);
        }
        return m00Var;
    }
}
