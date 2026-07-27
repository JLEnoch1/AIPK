package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5251b;

    public l1() {
        this.f5251b = -1;
    }

    public l1(e eVar) {
        super(eVar);
        this.f5251b = -1;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        p pVarB = pVar.b();
        if (this.f5251b < 0) {
            Enumeration enumerationElements = this.f5276a.elements();
            int iE = 0;
            while (enumerationElements.hasMoreElements()) {
                iE += ((d) enumerationElements.nextElement()).c().h().e();
            }
            this.f5251b = iE;
        }
        int i = this.f5251b;
        pVar.a(48);
        pVar.b(i);
        Enumeration enumerationElements2 = this.f5276a.elements();
        while (enumerationElements2.hasMoreElements()) {
            pVarB.a((d) enumerationElements2.nextElement());
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() throws IOException {
        if (this.f5251b < 0) {
            Enumeration enumerationElements = this.f5276a.elements();
            int iE = 0;
            while (enumerationElements.hasMoreElements()) {
                iE += ((d) enumerationElements.nextElement()).c().h().e();
            }
            this.f5251b = iE;
        }
        int i = this.f5251b;
        return u1.a(i) + 1 + i;
    }
}
