package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class r95 extends gj5 {
    public r95(boolean z, int i, wx4 wx4Var) {
        super(z, i, wx4Var);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        vd5 vd5VarL = this.f21589c.b().l();
        if (!this.f21588b) {
            pd5Var.c(vd5VarL.j() ? 160 : 128, this.f21587a);
            pd5Var.g(vd5VarL);
        } else {
            pd5Var.c(160, this.f21587a);
            pd5Var.i(vd5VarL.i());
            pd5Var.f(vd5VarL);
        }
    }

    @Override // defpackage.vd5
    public int i() {
        int i = this.f21589c.b().l().i();
        if (this.f21588b) {
            return ue5.a(i) + ue5.c(this.f21587a) + i;
        }
        return ue5.c(this.f21587a) + (i - 1);
    }

    @Override // defpackage.vd5
    public boolean j() {
        if (this.f21588b) {
            return true;
        }
        return this.f21589c.b().l().j();
    }
}
