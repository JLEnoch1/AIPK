package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class b75 extends xh5 {
    public b75() {
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.b(48);
        tg5Var.b(128);
        Enumeration enumerationElements = this.f27760a.elements();
        while (enumerationElements.hasMoreElements()) {
            tg5Var.f((l65) enumerationElements.nextElement());
        }
        tg5Var.b(0);
        tg5Var.b(0);
    }

    @Override // defpackage.bh5
    public int k() {
        Enumeration enumerationElements = this.f27760a.elements();
        int iK = 0;
        while (enumerationElements.hasMoreElements()) {
            iK += ((l65) enumerationElements.nextElement()).b().k();
        }
        return iK + 2 + 2;
    }

    public b75(i75 i75Var) {
        super(i75Var);
    }
}
