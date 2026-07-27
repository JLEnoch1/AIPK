package defpackage;

import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class ex4 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h75 f20626a = new h75(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[][] f20627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f20628c;
    public byte[][] d;
    public byte[] e;
    public byte[] f;
    public cp4[] g;

    public ex4(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, cp4[] cp4VarArr) {
        fp4.b(null);
        throw null;
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        q25 q25Var = new q25();
        h75 h75Var = this.f20626a;
        if (h75Var != null) {
            q25Var.f25443a.addElement(h75Var);
        } else {
            q25Var.f25443a.addElement(null);
        }
        q25 q25Var2 = new q25();
        int i = 0;
        while (true) {
            byte[][] bArr = this.f20627b;
            if (i >= bArr.length) {
                break;
            }
            q25Var2.f25443a.addElement(new xg5(bArr[i]));
            i++;
        }
        q25Var.f25443a.addElement(new ak5(q25Var2));
        q25 q25Var3 = new q25();
        q25Var3.f25443a.addElement(new xg5(this.f20628c));
        q25Var.f25443a.addElement(new ak5(q25Var3));
        q25 q25Var4 = new q25();
        int i2 = 0;
        while (true) {
            byte[][] bArr2 = this.d;
            if (i2 >= bArr2.length) {
                break;
            }
            q25Var4.f25443a.addElement(new xg5(bArr2[i2]));
            i2++;
        }
        q25Var.f25443a.addElement(new ak5(q25Var4));
        q25 q25Var5 = new q25();
        q25Var5.f25443a.addElement(new xg5(this.e));
        q25Var.f25443a.addElement(new ak5(q25Var5));
        q25 q25Var6 = new q25();
        q25Var6.f25443a.addElement(new xg5(this.f));
        q25Var.f25443a.addElement(new ak5(q25Var6));
        q25 q25Var7 = new q25();
        if (this.g.length <= 0) {
            q25Var.f25443a.addElement(new ak5(q25Var7));
            return new ak5(q25Var);
        }
        new Vector();
        cp4 cp4Var = this.g[0];
        throw null;
    }
}
