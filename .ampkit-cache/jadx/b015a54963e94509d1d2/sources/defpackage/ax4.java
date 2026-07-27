package defpackage;

import defpackage.pd5;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class ax4 extends gj5 {
    public ax4(boolean z, int i, wx4 wx4Var) {
        super(z, i, wx4Var);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        vd5 vd5VarK = this.f21589c.b().k();
        if (!this.f21588b) {
            pd5Var.c(vd5VarK.j() ? 160 : 128, this.f21587a);
            vd5VarK.g(new pd5.a(pd5Var, pd5Var.f25217a));
        } else {
            pd5Var.c(160, this.f21587a);
            pd5Var.i(vd5VarK.i());
            pd5Var.f(vd5VarK);
        }
    }

    @Override // defpackage.vd5
    public int i() {
        int i = this.f21589c.b().k().i();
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
        return this.f21589c.b().k().j();
    }
}
