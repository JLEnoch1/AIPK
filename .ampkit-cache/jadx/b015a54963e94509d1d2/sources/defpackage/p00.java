package defpackage;

import kotlin.Result;

/* JADX INFO: loaded from: classes5.dex */
public final class p00 {
    public static final <T> Object a(Object obj, o40<? super T> o40Var) {
        if (!(obj instanceof m00)) {
            return Result.m788constructorimpl(obj);
        }
        Result.a aVar = Result.Companion;
        return Result.m788constructorimpl(p83.a(((m00) obj).f24064a));
    }

    public static final <T> Object b(Object obj, lu<?> luVar) {
        Throwable thM791exceptionOrNullimpl = Result.m791exceptionOrNullimpl(obj);
        return thM791exceptionOrNullimpl == null ? obj : new m00(thM791exceptionOrNullimpl, false, 2, null);
    }

    public static final <T> Object c(Object obj, e31<? super Throwable, k34> e31Var) {
        Throwable thM791exceptionOrNullimpl = Result.m791exceptionOrNullimpl(obj);
        return thM791exceptionOrNullimpl == null ? e31Var != null ? new n00(obj, e31Var) : obj : new m00(thM791exceptionOrNullimpl, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, e31 e31Var, int i, Object obj2) {
        if ((i & 1) != 0) {
            e31Var = null;
        }
        return c(obj, e31Var);
    }
}
