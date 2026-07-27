package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class xi6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static vi6 f27773a;

    public static synchronized fi6 a(vh6 vh6Var) {
        if (f27773a == null) {
            f27773a = new vi6(null);
        }
        return (fi6) f27773a.b(vh6Var);
    }

    public static synchronized fi6 b(String str) {
        return a(vh6.d("vision-common").c());
    }
}
