package defpackage;

import kotlin.Result;

/* JADX INFO: loaded from: classes5.dex */
public final class bv0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f2271a;

    static {
        Object objM788constructorimpl;
        try {
            Result.a aVar = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        f2271a = Result.m795isSuccessimpl(objM788constructorimpl);
    }

    public static final boolean a() {
        return f2271a;
    }
}
