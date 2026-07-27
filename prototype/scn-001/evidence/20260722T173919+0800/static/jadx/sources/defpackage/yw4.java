package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes6.dex */
public class yw4 extends pe5 {
    public yw4() {
    }

    public yw4(q25 q25Var) {
        super(q25Var);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.b(48);
        pd5Var.b(128);
        Enumeration enumerationElements = this.f25226a.elements();
        while (enumerationElements.hasMoreElements()) {
            pd5Var.f((wx4) enumerationElements.nextElement());
        }
        pd5Var.b(0);
        pd5Var.b(0);
    }

    @Override // defpackage.vd5
    public int i() {
        Enumeration enumerationElements = this.f25226a.elements();
        int i = 0;
        while (enumerationElements.hasMoreElements()) {
            i += ((wx4) enumerationElements.nextElement()).b().i();
        }
        return i + 2 + 2;
    }
}
