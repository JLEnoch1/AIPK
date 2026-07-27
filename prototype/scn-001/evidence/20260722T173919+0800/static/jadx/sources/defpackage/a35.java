package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class a35 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public lp4 f1165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zb5 f1166b;

    public a35(lp4 lp4Var, wx4 wx4Var) {
        this.f1166b = new zb5(wx4Var);
        this.f1165a = lp4Var;
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        q25 q25Var = new q25();
        q25Var.f25443a.addElement(this.f1165a);
        q25Var.f25443a.addElement(this.f1166b);
        return new ak5(q25Var);
    }
}
