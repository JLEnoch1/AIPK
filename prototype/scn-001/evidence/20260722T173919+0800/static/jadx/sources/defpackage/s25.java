package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class s25 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yc5 f26073a = new yc5(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public yc5 f26074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[][] f26075c;
    public byte[][] d;
    public byte[] e;

    public s25(int i, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f26074b = new yc5(i);
        eo4.b(null);
        throw null;
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        yc5 yc5Var = this.f26073a;
        if (yc5Var != null) {
            i75Var.f22122a.addElement(yc5Var);
        } else {
            i75Var.f22122a.addElement(null);
        }
        i75Var.f22122a.addElement(this.f26074b);
        i75 i75Var2 = new i75();
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[][] bArr = this.f26075c;
            if (i2 >= bArr.length) {
                break;
            }
            i75Var2.f22122a.addElement(new am5(bArr[i2]));
            i2++;
        }
        i75Var.f22122a.addElement(new h25(i75Var2));
        i75 i75Var3 = new i75();
        while (true) {
            byte[][] bArr2 = this.d;
            if (i >= bArr2.length) {
                i75Var.f22122a.addElement(new h25(i75Var3));
                i75 i75Var4 = new i75();
                i75Var4.f22122a.addElement(new am5(this.e));
                i75Var.f22122a.addElement(new h25(i75Var4));
                return new h25(i75Var);
            }
            i75Var3.f22122a.addElement(new am5(bArr2[i]));
            i++;
        }
    }
}
