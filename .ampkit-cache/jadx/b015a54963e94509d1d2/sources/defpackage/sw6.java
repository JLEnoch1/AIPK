package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class sw6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static lw6 f26336a;

    public static synchronized bw6 a(tv6 tv6Var) {
        if (f26336a == null) {
            f26336a = new lw6(null);
        }
        return (bw6) f26336a.b(tv6Var);
    }

    public static synchronized bw6 b(String str) {
        return a(tv6.d(str).c());
    }
}
