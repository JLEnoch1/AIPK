package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class pt4 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f25319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f25320c;
    public int[] d;

    static {
        BigInteger.valueOf(0L);
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        q25 q25Var = new q25();
        q25 q25Var2 = new q25();
        q25 q25Var3 = new q25();
        int i = 0;
        while (true) {
            if (i >= this.f25319b.length) {
                q25 q25Var4 = new q25();
                q25Var4.f25443a.addElement(new h75(this.f25318a));
                q25Var4.f25443a.addElement(new ak5(q25Var));
                q25Var4.f25443a.addElement(new ak5(q25Var2));
                q25Var4.f25443a.addElement(new ak5(q25Var3));
                return new ak5(q25Var4);
            }
            q25Var.f25443a.addElement(new h75(r4[i]));
            q25Var2.f25443a.addElement(new h75(this.f25320c[i]));
            q25Var3.f25443a.addElement(new h75(this.d[i]));
            i++;
        }
    }
}
