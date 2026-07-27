package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class sx4 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zp4 f26341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public re5 f26342b;

    public sx4(zp4 zp4Var, l65 l65Var) {
        this.f26342b = new re5(l65Var);
        this.f26341a = zp4Var;
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        i75Var.f22122a.addElement(this.f26341a);
        i75Var.f22122a.addElement(this.f26342b);
        return new h25(i75Var);
    }

    public sx4(zp4 zp4Var, byte[] bArr) {
        this.f26342b = new re5(bArr);
        this.f26341a = zp4Var;
    }
}
