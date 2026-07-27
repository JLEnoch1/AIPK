package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes6.dex */
public class bm5 extends xf5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2188c;

    public bm5() {
        this.f2188c = -1;
    }

    public bm5(q25 q25Var) {
        super(q25Var, true);
        this.f2188c = -1;
    }

    public bm5(q25 q25Var, boolean z) {
        super(q25Var, z);
        this.f2188c = -1;
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5 pd5VarA = pd5Var.a();
        int iS = s();
        pd5Var.b(49);
        pd5Var.i(iS);
        Enumeration enumerationElements = this.f27751a.elements();
        while (enumerationElements.hasMoreElements()) {
            pd5VarA.f((wx4) enumerationElements.nextElement());
        }
    }

    @Override // defpackage.vd5
    public int i() {
        int iS = s();
        return ue5.a(iS) + 1 + iS;
    }

    public final int s() {
        if (this.f2188c < 0) {
            Enumeration enumerationElements = this.f27751a.elements();
            int i = 0;
            while (enumerationElements.hasMoreElements()) {
                i += ((wx4) enumerationElements.nextElement()).b().k().i();
            }
            this.f2188c = i;
        }
        return this.f2188c;
    }
}
