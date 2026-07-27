package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class zt4 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yc5 f28781a = new yc5(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public px4 f28782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public sx4 f28783c;
    public tj5 d;

    public zt4(px4 px4Var, sx4 sx4Var, tj5 tj5Var) {
        this.f28782b = px4Var;
        this.f28783c = sx4Var;
        this.d = tj5Var;
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        i75Var.f22122a.addElement(this.f28781a);
        i75Var.f22122a.addElement(this.f28782b);
        i75Var.f22122a.addElement(this.f28783c);
        tj5 tj5Var = this.d;
        if (tj5Var != null) {
            i75Var.f22122a.addElement(new t75(false, 0, tj5Var));
        }
        return new h25(i75Var);
    }
}
