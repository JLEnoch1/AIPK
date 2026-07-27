package defpackage;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class to3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f26545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f26546b;

    static {
        Object objM788constructorimpl;
        Object objM788constructorimpl2;
        try {
            Result.a aVar = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        if (Result.m791exceptionOrNullimpl(objM788constructorimpl) != null) {
            objM788constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f26545a = (String) objM788constructorimpl;
        try {
            objM788constructorimpl2 = Result.m788constructorimpl(to3.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.a aVar3 = Result.Companion;
            objM788constructorimpl2 = Result.m788constructorimpl(p83.a(th2));
        }
        if (Result.m791exceptionOrNullimpl(objM788constructorimpl2) != null) {
            objM788constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f26546b = (String) objM788constructorimpl2;
    }

    public static final <E extends Throwable> E a(E e) {
        return e;
    }
}
