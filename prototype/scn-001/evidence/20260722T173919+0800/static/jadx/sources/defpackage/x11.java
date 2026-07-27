package defpackage;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public final class x11 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x11 f27617a = new x11();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SparseArray<v11> f27618b = new SparseArray<>();

    private x11() {
    }

    public final v11 a(int i) {
        return f27618b.get(i);
    }

    public final void b(v11 v11Var) {
        pn1.f(v11Var, "handler");
        f27618b.append(v11Var.getType(), v11Var);
    }
}
