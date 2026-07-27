package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class or6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static or6 f24918a;

    private or6() {
    }

    public static synchronized or6 a() {
        if (f24918a == null) {
            f24918a = new or6();
        }
        return f24918a;
    }

    public static void b() {
        mr6.a();
    }
}
