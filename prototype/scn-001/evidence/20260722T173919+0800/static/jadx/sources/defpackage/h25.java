package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class h25 extends xh5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21728b;

    public h25() {
        this.f21728b = -1;
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5 tg5VarA = tg5Var.a();
        int iT = t();
        tg5Var.b(48);
        tg5Var.i(iT);
        Enumeration enumerationElements = this.f27760a.elements();
        while (enumerationElements.hasMoreElements()) {
            tg5VarA.f((l65) enumerationElements.nextElement());
        }
    }

    @Override // defpackage.bh5
    public int k() {
        int iT = t();
        return wl5.a(iT) + 1 + iT;
    }

    public final int t() {
        if (this.f21728b < 0) {
            Enumeration enumerationElements = this.f27760a.elements();
            int iK = 0;
            while (enumerationElements.hasMoreElements()) {
                iK += ((l65) enumerationElements.nextElement()).b().m().k();
            }
            this.f21728b = iK;
        }
        return this.f21728b;
    }

    public h25(i75 i75Var) {
        super(i75Var);
        this.f21728b = -1;
    }

    public h25(l65[] l65VarArr) {
        super(l65VarArr);
        this.f21728b = -1;
    }
}
