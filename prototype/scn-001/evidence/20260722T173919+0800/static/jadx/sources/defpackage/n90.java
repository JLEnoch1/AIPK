package defpackage;

import kotlin.Result;

/* JADX INFO: loaded from: classes5.dex */
public final class n90 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(o40<?> o40Var) {
        Object objM788constructorimpl;
        if (o40Var instanceof dj0) {
            return o40Var.toString();
        }
        try {
            Result.a aVar = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(o40Var + '@' + b(o40Var));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        if (Result.m791exceptionOrNullimpl(objM788constructorimpl) != null) {
            objM788constructorimpl = o40Var.getClass().getName() + '@' + b(o40Var);
        }
        return (String) objM788constructorimpl;
    }
}
