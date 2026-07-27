package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class xx4 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f27898a = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f27899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f27900c;
    public BigInteger d;
    public BigInteger e;
    public BigInteger f;
    public BigInteger g;
    public BigInteger h;
    public BigInteger i;

    public xx4(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.f27899b = bigInteger;
        this.f27900c = bigInteger2;
        this.d = bigInteger3;
        this.e = bigInteger4;
        this.f = bigInteger5;
        this.g = bigInteger6;
        this.h = bigInteger7;
        this.i = bigInteger8;
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        q25 q25Var = new q25();
        q25Var.f25443a.addElement(new h75(this.f27898a));
        q25Var.f25443a.addElement(new h75(this.f27899b));
        q25Var.f25443a.addElement(new h75(this.f27900c));
        q25Var.f25443a.addElement(new h75(this.d));
        q25Var.f25443a.addElement(new h75(this.e));
        q25Var.f25443a.addElement(new h75(this.f));
        q25Var.f25443a.addElement(new h75(this.g));
        q25Var.f25443a.addElement(new h75(this.h));
        q25Var.f25443a.addElement(new h75(this.i));
        return new ak5(q25Var);
    }
}
