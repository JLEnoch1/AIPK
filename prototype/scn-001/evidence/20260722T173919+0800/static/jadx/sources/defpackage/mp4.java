package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class mp4 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zt4 f24297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zp4 f24298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public re5 f24299c;

    public mp4(zt4 zt4Var, zp4 zp4Var, re5 re5Var) {
        this.f24297a = zt4Var;
        this.f24298b = zp4Var;
        this.f24299c = re5Var;
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        i75Var.f22122a.addElement(this.f24297a);
        i75Var.f22122a.addElement(this.f24298b);
        i75Var.f22122a.addElement(this.f24299c);
        return new h25(i75Var);
    }
}
