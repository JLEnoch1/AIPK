package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class lp4 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public lb5 f23978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public wx4 f23979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23980c = true;

    public lp4(lb5 lb5Var, wx4 wx4Var) {
        this.f23978a = lb5Var;
        this.f23979b = wx4Var;
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        q25 q25Var = new q25();
        q25Var.f25443a.addElement(this.f23978a);
        if (this.f23980c) {
            wx4 wx4Var = this.f23979b;
            if (wx4Var != null) {
                q25Var.f25443a.addElement(wx4Var);
            } else {
                q25Var.f25443a.addElement(mf5.f24219a);
            }
        }
        return new ak5(q25Var);
    }
}
