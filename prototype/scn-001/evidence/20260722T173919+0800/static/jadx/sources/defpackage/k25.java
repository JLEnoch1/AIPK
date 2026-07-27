package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class k25 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe5 f23227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zp4 f23228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public tj5 f23229c = null;

    public k25(zp4 zp4Var, l65 l65Var, tj5 tj5Var) {
        this.f23227a = new am5(l65Var.b().a("DER"));
        this.f23228b = zp4Var;
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        i75Var.f22122a.addElement(new yc5(0L));
        i75Var.f22122a.addElement(this.f23228b);
        i75Var.f22122a.addElement(this.f23227a);
        tj5 tj5Var = this.f23229c;
        if (tj5Var != null) {
            i75Var.f22122a.addElement(new t75(false, 0, tj5Var));
        }
        return new h25(i75Var);
    }
}
