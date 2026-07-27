package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes6.dex */
public class e75 extends pe5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20405b;

    public e75() {
        this.f20405b = -1;
    }

    public e75(q25 q25Var) {
        super(q25Var);
        this.f20405b = -1;
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5 pd5VarH = pd5Var.h();
        int iQ = q();
        pd5Var.b(48);
        pd5Var.i(iQ);
        Enumeration enumerationElements = this.f25226a.elements();
        while (enumerationElements.hasMoreElements()) {
            pd5VarH.f((wx4) enumerationElements.nextElement());
        }
    }

    @Override // defpackage.vd5
    public int i() {
        int iQ = q();
        return ue5.a(iQ) + 1 + iQ;
    }

    public final int q() {
        if (this.f20405b < 0) {
            Enumeration enumerationElements = this.f25226a.elements();
            int i = 0;
            while (enumerationElements.hasMoreElements()) {
                i += ((wx4) enumerationElements.nextElement()).b().l().i();
            }
            this.f20405b = i;
        }
        return this.f20405b;
    }
}
