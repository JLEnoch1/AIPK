package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class qq4 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public lb5 f25672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public wx4 f25673b;

    public qq4(pe5 pe5Var) {
        this.f25672a = (lb5) pe5Var.m(0);
        this.f25673b = pe5Var.m(1);
    }

    public static qq4 f(Object obj) {
        if (obj instanceof qq4) {
            return (qq4) obj;
        }
        if (obj != null) {
            return new qq4(pe5.n(obj));
        }
        throw new IllegalArgumentException("null value in getInstance()");
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        q25 q25Var = new q25();
        q25Var.f25443a.addElement(this.f25672a);
        q25Var.f25443a.addElement(this.f25673b);
        return new ak5(q25Var);
    }
}
