package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class fj6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static fj6 f20850a;

    private fj6() {
    }

    public static synchronized fj6 a() {
        if (f20850a == null) {
            f20850a = new fj6();
        }
        return f20850a;
    }

    public static final boolean b() {
        return dj6.a("mlkit-dev-profiling");
    }
}
