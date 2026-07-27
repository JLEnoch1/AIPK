package freemarker.core;

import defpackage.oy;

/* JADX INFO: loaded from: classes5.dex */
class x7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final x7 f21191c = new x7(null, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w7[] f21192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21193b;

    x7(w7[] w7VarArr, int i) {
        this.f21192a = w7VarArr;
        this.f21193b = i;
    }

    w7 a() {
        int i = this.f21193b;
        if (i == 0) {
            return new a8(oy.f25082c, false);
        }
        w7 w7Var = this.f21192a[0];
        if (i == 1) {
            return w7Var;
        }
        w6 w6Var = new w6();
        w6Var.n0(this);
        w6Var.A(w7Var.y(), w7Var, d());
        return w6Var;
    }

    w7[] b() {
        return this.f21192a;
    }

    int c() {
        return this.f21193b;
    }

    w7 d() {
        w7[] w7VarArr = this.f21192a;
        if (w7VarArr != null) {
            return w7VarArr[this.f21193b - 1];
        }
        return null;
    }
}
