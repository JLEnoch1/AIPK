package defpackage;

import kotlin.Result;

/* JADX INFO: loaded from: classes5.dex */
public final class p83 {
    public static final Object a(Throwable th) {
        pn1.f(th, "exception");
        return new Result.Failure(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }
}
