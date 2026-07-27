package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class d55 extends tj5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20027c;

    public d55() {
        this.f20027c = -1;
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5 tg5VarA = tg5Var.a();
        int iU = u();
        tg5Var.b(49);
        tg5Var.i(iU);
        Enumeration enumerationElements = this.f26520a.elements();
        while (enumerationElements.hasMoreElements()) {
            tg5VarA.f((l65) enumerationElements.nextElement());
        }
    }

    @Override // defpackage.bh5
    public int k() {
        int iU = u();
        return wl5.a(iU) + 1 + iU;
    }

    public final int u() {
        if (this.f20027c < 0) {
            Enumeration enumerationElements = this.f26520a.elements();
            int iK = 0;
            while (enumerationElements.hasMoreElements()) {
                iK += ((l65) enumerationElements.nextElement()).b().m().k();
            }
            this.f20027c = iK;
        }
        return this.f20027c;
    }

    public d55(l65 l65Var) {
        super(l65Var);
        this.f20027c = -1;
    }

    public d55(i75 i75Var) {
        super(i75Var, true);
        this.f20027c = -1;
    }

    public d55(i75 i75Var, boolean z) {
        super(i75Var, z);
        this.f20027c = -1;
    }
}
