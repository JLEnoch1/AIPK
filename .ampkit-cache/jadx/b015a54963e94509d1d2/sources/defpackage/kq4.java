package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class kq4 extends pa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public pe5 f23697a;

    public kq4(BigInteger bigInteger, zb5 zb5Var, wx4 wx4Var) {
        byte[] bArrA = wt4.a(bigInteger);
        q25 q25Var = new q25();
        q25Var.c(new h75(1L));
        q25Var.c(new xg5(bArrA));
        if (wx4Var != null) {
            q25Var.c(new ax4(true, 0, wx4Var));
        }
        this.f23697a = new ak5(q25Var);
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        return this.f23697a;
    }
}
