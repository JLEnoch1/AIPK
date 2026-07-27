package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class c55 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BigInteger f2410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f2411b;

    public c55(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f2410a = bigInteger;
        this.f2411b = bigInteger2;
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        i75 i75Var = new i75();
        i75Var.f22122a.addElement(new yc5(this.f2410a));
        i75Var.f22122a.addElement(new yc5(this.f2411b));
        return new h25(i75Var);
    }
}
