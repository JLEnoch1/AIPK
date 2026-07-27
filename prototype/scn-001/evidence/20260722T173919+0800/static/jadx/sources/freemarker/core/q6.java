package freemarker.core;

import defpackage.aw1;

/* JADX INFO: loaded from: classes5.dex */
final class q6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private aw1[] f21153a = new aw1[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21154b;

    q6() {
    }

    public aw1 a(int i) {
        return this.f21153a[i];
    }

    void b() {
        aw1[] aw1VarArr = this.f21153a;
        int i = this.f21154b - 1;
        this.f21154b = i;
        aw1VarArr[i] = null;
    }

    void c(aw1 aw1Var) {
        int i = this.f21154b + 1;
        this.f21154b = i;
        aw1[] aw1VarArr = this.f21153a;
        if (aw1VarArr.length < i) {
            aw1[] aw1VarArr2 = new aw1[i * 2];
            for (int i2 = 0; i2 < aw1VarArr.length; i2++) {
                aw1VarArr2[i2] = aw1VarArr[i2];
            }
            this.f21153a = aw1VarArr2;
            aw1VarArr = aw1VarArr2;
        }
        aw1VarArr[i - 1] = aw1Var;
    }

    public int d() {
        return this.f21154b;
    }
}
