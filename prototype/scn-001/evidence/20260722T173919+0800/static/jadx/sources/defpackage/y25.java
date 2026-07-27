package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class y25 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h75 f28273a = new h75(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h75 f28274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[][] f28275c;
    public byte[][] d;
    public byte[] e;

    public y25(int i, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f28274b = new h75(i);
        fp4.b(null);
        throw null;
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        q25 q25Var = new q25();
        h75 h75Var = this.f28273a;
        if (h75Var != null) {
            q25Var.f25443a.addElement(h75Var);
        } else {
            q25Var.f25443a.addElement(null);
        }
        q25Var.f25443a.addElement(this.f28274b);
        q25 q25Var2 = new q25();
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[][] bArr = this.f28275c;
            if (i2 >= bArr.length) {
                break;
            }
            q25Var2.f25443a.addElement(new xg5(bArr[i2]));
            i2++;
        }
        q25Var.f25443a.addElement(new ak5(q25Var2));
        q25 q25Var3 = new q25();
        while (true) {
            byte[][] bArr2 = this.d;
            if (i >= bArr2.length) {
                q25Var.f25443a.addElement(new ak5(q25Var3));
                q25 q25Var4 = new q25();
                q25Var4.f25443a.addElement(new xg5(this.e));
                q25Var.f25443a.addElement(new ak5(q25Var4));
                return new ak5(q25Var);
            }
            q25Var3.f25443a.addElement(new xg5(bArr2[i]));
            i++;
        }
    }
}
