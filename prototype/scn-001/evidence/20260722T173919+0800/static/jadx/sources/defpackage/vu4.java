package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class vu4 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xf5 f27224a;

    public vu4(xf5 xf5Var) {
        this.f27224a = xf5Var;
    }

    public static vu4 f(Object obj) {
        if (obj instanceof vu4) {
            return (vu4) obj;
        }
        if (obj != null) {
            return new vu4(xf5.o(obj));
        }
        return null;
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        return this.f27224a;
    }

    public qq4 g() {
        if (this.f27224a.f27751a.size() == 0) {
            return null;
        }
        return qq4.f(this.f27224a.m(0));
    }

    public qq4[] h() {
        int size = this.f27224a.f27751a.size();
        qq4[] qq4VarArr = new qq4[size];
        for (int i = 0; i != size; i++) {
            qq4VarArr[i] = qq4.f(this.f27224a.m(i));
        }
        return qq4VarArr;
    }

    public boolean i() {
        return this.f27224a.f27751a.size() > 1;
    }
}
