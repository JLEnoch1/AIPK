package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public class ay4 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f1941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f1942b;

    public ay4(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f1941a = bigInteger;
        this.f1942b = bigInteger2;
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        q25 q25Var = new q25();
        q25Var.f25443a.addElement(new h75(this.f1941a));
        q25Var.f25443a.addElement(new h75(this.f1942b));
        return new ak5(q25Var);
    }
}
