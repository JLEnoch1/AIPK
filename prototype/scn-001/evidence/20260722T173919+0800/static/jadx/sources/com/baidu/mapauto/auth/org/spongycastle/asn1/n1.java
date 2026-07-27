package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends w {
    public n1(boolean z, int i, d dVar) {
        super(z, i, dVar);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        r rVarH = this.f5292c.c().h();
        if (!this.f5291b) {
            pVar.a(rVarH.f() ? 160 : 128, this.f5290a);
            pVar.a(rVarH);
        } else {
            pVar.a(160, this.f5290a);
            pVar.b(rVarH.e());
            pVar.a((d) rVarH);
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() throws IOException {
        int iE = this.f5292c.c().h().e();
        if (this.f5291b) {
            return u1.a(iE) + u1.b(this.f5290a) + iE;
        }
        return u1.b(this.f5290a) + (iE - 1);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        if (this.f5291b) {
            return true;
        }
        return this.f5292c.c().h().f();
    }
}
