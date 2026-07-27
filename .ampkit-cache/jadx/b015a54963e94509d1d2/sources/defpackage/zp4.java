package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class zp4 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public me5 f28755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l65 f28756b;

    public zp4(me5 me5Var, l65 l65Var) {
        this.f28755a = me5Var;
        this.f28756b = l65Var;
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        i75Var.f22122a.addElement(this.f28755a);
        l65 l65Var = this.f28756b;
        if (l65Var != null) {
            i75Var.f22122a.addElement(l65Var);
        }
        return new h25(i75Var);
    }
}
