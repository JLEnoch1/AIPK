package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class op4 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xh5 f24901a;

    public op4(int i, BigInteger bigInteger, re5 re5Var, l65 l65Var) {
        byte[] bArrA = tu4.a((i + 7) / 8, bigInteger);
        i75 i75Var = new i75();
        i75Var.c(new yc5(1L));
        i75Var.c(new am5(bArrA));
        if (l65Var != null) {
            i75Var.c(new t75(true, 0, l65Var));
        }
        this.f24901a = new h25(i75Var);
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        return this.f24901a;
    }
}
