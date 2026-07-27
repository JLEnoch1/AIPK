package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class o35 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f24717a = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f24718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f24719c;
    public BigInteger d;
    public BigInteger e;
    public BigInteger f;
    public BigInteger g;
    public BigInteger h;
    public BigInteger i;

    public o35(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.f24718b = bigInteger;
        this.f24719c = bigInteger2;
        this.d = bigInteger3;
        this.e = bigInteger4;
        this.f = bigInteger5;
        this.g = bigInteger6;
        this.h = bigInteger7;
        this.i = bigInteger8;
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        i75Var.f22122a.addElement(new yc5(this.f24717a));
        i75Var.f22122a.addElement(new yc5(this.f24718b));
        i75Var.f22122a.addElement(new yc5(this.f24719c));
        i75Var.f22122a.addElement(new yc5(this.d));
        i75Var.f22122a.addElement(new yc5(this.e));
        i75Var.f22122a.addElement(new yc5(this.f));
        i75Var.f22122a.addElement(new yc5(this.g));
        i75Var.f22122a.addElement(new yc5(this.h));
        i75Var.f22122a.addElement(new yc5(this.i));
        return new h25(i75Var);
    }
}
