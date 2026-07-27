package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class q80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final n80 f25475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Runnable f25476b;

    q80(n80 n80Var, Runnable runnable) {
        this.f25475a = n80Var;
        this.f25476b = runnable;
    }

    public Integer a() {
        n80 n80Var = this.f25475a;
        if (n80Var != null) {
            return Integer.valueOf(n80Var.a());
        }
        return null;
    }

    public boolean b() {
        n80 n80Var = this.f25475a;
        return n80Var != null && n80Var.b();
    }
}
