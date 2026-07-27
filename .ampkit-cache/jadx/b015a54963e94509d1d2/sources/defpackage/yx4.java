package defpackage;

import java.util.Vector;

/* JADX INFO: loaded from: classes6.dex */
public class yx4 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yc5 f28550a = new yc5(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[][] f28551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f28552c;
    public byte[][] d;
    public byte[] e;
    public byte[] f;
    public nq4[] g;

    public yx4(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, nq4[] nq4VarArr) {
        eo4.b(null);
        throw null;
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        yc5 yc5Var = this.f28550a;
        if (yc5Var != null) {
            i75Var.f22122a.addElement(yc5Var);
        } else {
            i75Var.f22122a.addElement(null);
        }
        i75 i75Var2 = new i75();
        int i = 0;
        while (true) {
            byte[][] bArr = this.f28551b;
            if (i >= bArr.length) {
                break;
            }
            i75Var2.f22122a.addElement(new am5(bArr[i]));
            i++;
        }
        i75Var.f22122a.addElement(new h25(i75Var2));
        i75 i75Var3 = new i75();
        i75Var3.f22122a.addElement(new am5(this.f28552c));
        i75Var.f22122a.addElement(new h25(i75Var3));
        i75 i75Var4 = new i75();
        int i2 = 0;
        while (true) {
            byte[][] bArr2 = this.d;
            if (i2 >= bArr2.length) {
                break;
            }
            i75Var4.f22122a.addElement(new am5(bArr2[i2]));
            i2++;
        }
        i75Var.f22122a.addElement(new h25(i75Var4));
        i75 i75Var5 = new i75();
        i75Var5.f22122a.addElement(new am5(this.e));
        i75Var.f22122a.addElement(new h25(i75Var5));
        i75 i75Var6 = new i75();
        i75Var6.f22122a.addElement(new am5(this.f));
        i75Var.f22122a.addElement(new h25(i75Var6));
        i75 i75Var7 = new i75();
        if (this.g.length <= 0) {
            i75Var.f22122a.addElement(new h25(i75Var7));
            return new h25(i75Var);
        }
        new Vector();
        nq4 nq4Var = this.g[0];
        throw null;
    }
}
