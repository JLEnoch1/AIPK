package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class gb2 extends w90 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21510c;

    public gb2(j43 j43Var) {
        super(j43Var);
        this.f21510c = true;
    }

    @Override // defpackage.w90
    protected vl e(m02 m02Var) {
        if (this.f21510c) {
            this.f21510c = false;
            return new vl(new qe1(m02Var.f()));
        }
        this.f21510c = true;
        return new vl(new qe1(m02Var));
    }
}
