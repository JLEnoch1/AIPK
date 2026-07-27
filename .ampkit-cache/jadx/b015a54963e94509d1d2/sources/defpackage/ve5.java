package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class ve5 extends tj5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27078c;

    public ve5() {
        this.f27078c = -1;
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5 tg5VarH = tg5Var.h();
        int iU = u();
        tg5Var.b(49);
        tg5Var.i(iU);
        Enumeration enumerationElements = this.f26520a.elements();
        while (enumerationElements.hasMoreElements()) {
            tg5VarH.f((l65) enumerationElements.nextElement());
        }
    }

    @Override // defpackage.bh5
    public int k() {
        int iU = u();
        return wl5.a(iU) + 1 + iU;
    }

    public final int u() {
        if (this.f27078c < 0) {
            Enumeration enumerationElements = this.f26520a.elements();
            int iK = 0;
            while (enumerationElements.hasMoreElements()) {
                iK += ((l65) enumerationElements.nextElement()).b().n().k();
            }
            this.f27078c = iK;
        }
        return this.f27078c;
    }

    public ve5(i75 i75Var) {
        super(i75Var, false);
        this.f27078c = -1;
    }
}
