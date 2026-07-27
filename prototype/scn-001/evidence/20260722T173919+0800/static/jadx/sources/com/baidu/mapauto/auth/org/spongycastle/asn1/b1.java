package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5221c;

    public b1() {
        this.f5221c = -1;
    }

    public b1(e eVar) {
        super(eVar);
        this.f5221c = -1;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        x0 x0VarA = pVar.a();
        if (this.f5221c < 0) {
            Enumeration enumerationElements = this.f5283a.elements();
            int iE = 0;
            while (enumerationElements.hasMoreElements()) {
                iE += ((d) enumerationElements.nextElement()).c().g().e();
            }
            this.f5221c = iE;
        }
        int i = this.f5221c;
        pVar.a(49);
        pVar.b(i);
        Enumeration enumerationElements2 = this.f5283a.elements();
        while (enumerationElements2.hasMoreElements()) {
            x0VarA.a((d) enumerationElements2.nextElement());
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() throws IOException {
        if (this.f5221c < 0) {
            Enumeration enumerationElements = this.f5283a.elements();
            int iE = 0;
            while (enumerationElements.hasMoreElements()) {
                iE += ((d) enumerationElements.nextElement()).c().g().e();
            }
            this.f5221c = iE;
        }
        int i = this.f5221c;
        return u1.a(i) + 1 + i;
    }
}
