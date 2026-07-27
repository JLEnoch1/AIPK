package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class r25 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f25796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f25797b;

    public r25(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f25796a = bigInteger;
        this.f25797b = bigInteger2;
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        q25 q25Var = new q25();
        q25Var.f25443a.addElement(new h75(this.f25796a));
        q25Var.f25443a.addElement(new h75(this.f25797b));
        return new ak5(q25Var);
    }
}
