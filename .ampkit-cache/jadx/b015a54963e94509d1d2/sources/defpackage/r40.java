package defpackage;

import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: loaded from: classes5.dex */
public final class r40 {
    public static final <T> void a(e31<? super o40<? super T>, ? extends Object> e31Var, o40<? super T> o40Var) {
        pn1.f(e31Var, "<this>");
        pn1.f(o40Var, "completion");
        o40 o40VarC = IntrinsicsKt__IntrinsicsJvmKt.c(IntrinsicsKt__IntrinsicsJvmKt.a(e31Var, o40Var));
        Result.a aVar = Result.Companion;
        o40VarC.resumeWith(Result.m788constructorimpl(k34.f23233a));
    }

    public static final <R, T> void b(s31<? super R, ? super o40<? super T>, ? extends Object> s31Var, R r, o40<? super T> o40Var) {
        pn1.f(s31Var, "<this>");
        pn1.f(o40Var, "completion");
        o40 o40VarC = IntrinsicsKt__IntrinsicsJvmKt.c(IntrinsicsKt__IntrinsicsJvmKt.b(s31Var, r, o40Var));
        Result.a aVar = Result.Companion;
        o40VarC.resumeWith(Result.m788constructorimpl(k34.f23233a));
    }
}
