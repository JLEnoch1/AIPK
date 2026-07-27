package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class vp4 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public me5 f27181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l65 f27182b;

    public vp4(xh5 xh5Var) {
        this.f27181a = (me5) xh5Var.o(0);
        this.f27182b = xh5Var.o(1);
    }

    public static vp4 f(Object obj) {
        if (obj instanceof vp4) {
            return (vp4) obj;
        }
        if (obj != null) {
            return new vp4(xh5.p(obj));
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        i75Var.f22122a.addElement(this.f27181a);
        i75Var.f22122a.addElement(this.f27182b);
        return new h25(i75Var);
    }
}
