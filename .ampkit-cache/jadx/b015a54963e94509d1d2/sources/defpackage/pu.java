package defpackage;

import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: loaded from: classes5.dex */
public final class pu {
    private static final void a(o40<?> o40Var, Throwable th) throws Throwable {
        Result.a aVar = Result.Companion;
        o40Var.resumeWith(Result.m788constructorimpl(p83.a(th)));
        throw th;
    }

    public static final void b(o40<? super k34> o40Var, o40<?> o40Var2) throws Throwable {
        try {
            o40 o40VarC = IntrinsicsKt__IntrinsicsJvmKt.c(o40Var);
            Result.a aVar = Result.Companion;
            ej0.c(o40VarC, Result.m788constructorimpl(k34.f23233a), null, 2, null);
        } catch (Throwable th) {
            a(o40Var2, th);
        }
    }

    public static final <T> void c(e31<? super o40<? super T>, ? extends Object> e31Var, o40<? super T> o40Var) throws Throwable {
        try {
            o40 o40VarC = IntrinsicsKt__IntrinsicsJvmKt.c(IntrinsicsKt__IntrinsicsJvmKt.a(e31Var, o40Var));
            Result.a aVar = Result.Companion;
            ej0.c(o40VarC, Result.m788constructorimpl(k34.f23233a), null, 2, null);
        } catch (Throwable th) {
            a(o40Var, th);
        }
    }

    public static final <R, T> void d(s31<? super R, ? super o40<? super T>, ? extends Object> s31Var, R r, o40<? super T> o40Var, e31<? super Throwable, k34> e31Var) throws Throwable {
        try {
            o40 o40VarC = IntrinsicsKt__IntrinsicsJvmKt.c(IntrinsicsKt__IntrinsicsJvmKt.b(s31Var, r, o40Var));
            Result.a aVar = Result.Companion;
            ej0.b(o40VarC, Result.m788constructorimpl(k34.f23233a), e31Var);
        } catch (Throwable th) {
            a(o40Var, th);
        }
    }

    public static /* synthetic */ void e(s31 s31Var, Object obj, o40 o40Var, e31 e31Var, int i, Object obj2) throws Throwable {
        if ((i & 4) != 0) {
            e31Var = null;
        }
        d(s31Var, obj, o40Var, e31Var);
    }
}
