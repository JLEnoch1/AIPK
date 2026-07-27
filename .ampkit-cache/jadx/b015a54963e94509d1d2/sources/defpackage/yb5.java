package defpackage;

import com.icinfo.asn1.ASN1Exception;
import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class yb5 extends qn4 {
    public yb5(boolean z, int i, l65 l65Var) {
        super(z, i, l65Var);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        Enumeration enumerationElements;
        tg5Var.c(160, this.f25643a);
        tg5Var.b(128);
        if (this.f25644b) {
            tg5Var.f(this.f25645c);
        } else {
            l65 l65Var = this.f25645c;
            if (l65Var instanceof xe5) {
                enumerationElements = l65Var instanceof z45 ? ((z45) l65Var).s() : new z45(((xe5) l65Var).o()).s();
            } else if (l65Var instanceof xh5) {
                enumerationElements = ((xh5) l65Var).s();
            } else {
                if (!(l65Var instanceof tj5)) {
                    StringBuilder sbA = ko4.a("not implemented: ");
                    sbA.append(this.f25645c.getClass().getName());
                    throw new ASN1Exception(sbA.toString());
                }
                enumerationElements = ((tj5) l65Var).f26520a.elements();
            }
            while (enumerationElements.hasMoreElements()) {
                tg5Var.f((l65) enumerationElements.nextElement());
            }
        }
        tg5Var.b(0);
        tg5Var.b(0);
    }

    @Override // defpackage.bh5
    public int k() {
        int iK = this.f25645c.b().k();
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
