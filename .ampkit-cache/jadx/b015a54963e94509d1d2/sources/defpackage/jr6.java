package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class jr6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static hr6 f23154a;

    public static synchronized qq6 a(gq6 gq6Var) {
        if (f23154a == null) {
            f23154a = new hr6(null);
        }
        return (qq6) f23154a.b(gq6Var);
    }

    public static synchronized qq6 b(String str) {
        return a(gq6.d("common").c());
    }
}
