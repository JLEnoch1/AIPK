package defpackage;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public final class xx3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<wx3> f27897a = new SparseArray<>();

    public wx3 a(int i) {
        wx3 wx3Var = this.f27897a.get(i);
        if (wx3Var != null) {
            return wx3Var;
        }
        wx3 wx3Var2 = new wx3(9223372036854775806L);
        this.f27897a.put(i, wx3Var2);
        return wx3Var2;
    }

    public void b() {
        this.f27897a.clear();
    }
}
