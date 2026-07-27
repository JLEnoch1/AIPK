package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes6.dex */
public class d65 extends gj5 {
    public d65(boolean z, int i, wx4 wx4Var) {
        super(z, i, wx4Var);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        Enumeration enumerationElements;
        pd5Var.c(160, this.f21587a);
        pd5Var.b(128);
        if (this.f21588b) {
            pd5Var.f(this.f21589c);
        } else {
            wx4 wx4Var = this.f21589c;
            if (wx4Var instanceof ec5) {
                enumerationElements = wx4Var instanceof pn4 ? ((pn4) wx4Var).o() : new pn4(((ec5) wx4Var).m()).o();
            } else if (wx4Var instanceof pe5) {
                enumerationElements = ((pe5) wx4Var).o();
            } else {
                if (!(wx4Var instanceof xf5)) {
                    StringBuilder sbA = ko4.a("not implemented: ");
                    sbA.append(this.f21589c.getClass().getName());
                    throw new RuntimeException(sbA.toString());
                }
                enumerationElements = ((xf5) wx4Var).f27751a.elements();
            }
            while (enumerationElements.hasMoreElements()) {
                pd5Var.f((wx4) enumerationElements.nextElement());
            }
        }
        pd5Var.b(0);
        pd5Var.b(0);
    }

    @Override // defpackage.vd5
    public int i() {
        int i = this.f21589c.b().i();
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
