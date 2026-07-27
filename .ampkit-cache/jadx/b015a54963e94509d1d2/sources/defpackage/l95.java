package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class l95 extends tj5 {
    public l95(i75 i75Var) {
        super(i75Var, false);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.b(49);
        tg5Var.b(128);
        Enumeration enumerationElements = this.f26520a.elements();
        while (enumerationElements.hasMoreElements()) {
            tg5Var.f((l65) enumerationElements.nextElement());
        }
        tg5Var.b(0);
        tg5Var.b(0);
    }

    @Override // defpackage.bh5
    public int k() {
        Enumeration enumerationElements = this.f26520a.elements();
        int iK = 0;
        while (enumerationElements.hasMoreElements()) {
            iK += ((l65) enumerationElements.nextElement()).b().k();
        }
        return iK + 2 + 2;
    }
}
