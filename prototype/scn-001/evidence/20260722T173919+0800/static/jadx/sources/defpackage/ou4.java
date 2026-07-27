package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class ou4 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f25044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f25045c;
    public int[] d;

    static {
        BigInteger.valueOf(0L);
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        i75 i75Var2 = new i75();
        i75 i75Var3 = new i75();
        int i = 0;
        while (true) {
            if (i >= this.f25044b.length) {
                i75 i75Var4 = new i75();
                i75Var4.f22122a.addElement(new yc5(this.f25043a));
                i75Var4.f22122a.addElement(new h25(i75Var));
                i75Var4.f22122a.addElement(new h25(i75Var2));
                i75Var4.f22122a.addElement(new h25(i75Var3));
                return new h25(i75Var4);
            }
            i75Var.f22122a.addElement(new yc5(r4[i]));
            i75Var2.f22122a.addElement(new yc5(this.f25045c[i]));
            i75Var3.f22122a.addElement(new yc5(this.d[i]));
            i++;
        }
    }
}
