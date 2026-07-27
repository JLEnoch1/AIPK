package defpackage;

import defpackage.tg5;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class t75 extends qn4 {
    public static final byte[] d = new byte[0];

    public t75(boolean z, int i, l65 l65Var) {
        super(z, i, l65Var);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        bh5 bh5VarM = this.f25645c.b().m();
        if (!this.f25644b) {
            tg5Var.c(bh5VarM.l() ? 160 : 128, this.f25643a);
            bh5VarM.i(new tg5.a(tg5Var, tg5Var.f26490a));
        } else {
            tg5Var.c(160, this.f25643a);
            tg5Var.i(bh5VarM.k());
            tg5Var.f(bh5VarM);
        }
    }

    @Override // defpackage.bh5
    public int k() {
        int iK = this.f25645c.b().m().k();
        if (this.f25644b) {
            return wl5.a(iK) + wl5.c(this.f25643a) + iK;
        }
        return wl5.c(this.f25643a) + (iK - 1);
    }

    @Override // defpackage.bh5
    public boolean l() {
        if (this.f25644b) {
            return true;
        }
        return this.f25645c.b().m().l();
    }
}
