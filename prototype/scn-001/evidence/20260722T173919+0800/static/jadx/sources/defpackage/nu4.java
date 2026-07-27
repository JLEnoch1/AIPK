package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class nu4 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ec5 f24647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public lp4 f24648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xf5 f24649c = null;

    public nu4(lp4 lp4Var, wx4 wx4Var, xf5 xf5Var) {
        this.f24647a = new xg5(wx4Var.b().a("DER"));
        this.f24648b = lp4Var;
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        q25 q25Var = new q25();
        q25Var.f25443a.addElement(new h75(0L));
        q25Var.f25443a.addElement(this.f24648b);
        q25Var.f25443a.addElement(this.f24647a);
        xf5 xf5Var = this.f24649c;
        if (xf5Var != null) {
            q25Var.f25443a.addElement(new ax4(false, 0, xf5Var));
        }
        return new ak5(q25Var);
    }
}
