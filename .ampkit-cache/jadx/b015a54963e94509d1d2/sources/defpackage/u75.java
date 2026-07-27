package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes6.dex */
public class u75 extends xf5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26723c;

    public u75() {
        this.f26723c = -1;
    }

    public u75(q25 q25Var) {
        super(q25Var, false);
        this.f26723c = -1;
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5 pd5VarH = pd5Var.h();
        int iS = s();
        pd5Var.b(49);
        pd5Var.i(iS);
        Enumeration enumerationElements = this.f27751a.elements();
        while (enumerationElements.hasMoreElements()) {
            pd5VarH.f((wx4) enumerationElements.nextElement());
        }
    }

    @Override // defpackage.vd5
    public int i() {
        int iS = s();
        return ue5.a(iS) + 1 + iS;
    }

    public final int s() {
        if (this.f26723c < 0) {
            Enumeration enumerationElements = this.f27751a.elements();
            int i = 0;
            while (enumerationElements.hasMoreElements()) {
                i += ((wx4) enumerationElements.nextElement()).b().l().i();
            }
            this.f26723c = i;
        }
        return this.f26723c;
    }
}
