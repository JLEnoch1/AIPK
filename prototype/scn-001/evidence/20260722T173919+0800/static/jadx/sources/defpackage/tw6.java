package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class tw6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static tw6 f26613a;

    private tw6() {
    }

    public static synchronized tw6 a() {
        if (f26613a == null) {
            f26613a = new tw6();
        }
        return f26613a;
    }
}
