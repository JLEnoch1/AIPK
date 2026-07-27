package com.bytedance.sdk.component.cw.xt.j.j;

import com.bytedance.sdk.component.cw.j.mi;
import com.bytedance.sdk.component.cw.j.vl;
import com.bytedance.sdk.component.cw.j.w;
import com.bytedance.sdk.component.cw.xt.h;
import com.bytedance.sdk.component.cw.xt.j.cw.tl;
import com.bytedance.sdk.component.cw.xt.j.j.cw;
import com.bytedance.sdk.component.cw.xt.kt;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.s;
import com.bytedance.sdk.component.cw.xt.w;
import com.bytedance.sdk.component.cw.xt.x;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements kt {
    final m j;

    public j(m mVar) {
        this.j = mVar;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt
    public p j(kt.j jVar) throws IOException {
        m mVar = this.j;
        p pVarJ = mVar != null ? mVar.j(jVar.j()) : null;
        cw cwVarJ = new cw.j(System.currentTimeMillis(), jVar.j(), pVarJ).j();
        s sVar = cwVarJ.j;
        p pVar = cwVarJ.xt;
        if (pVarJ != null && pVar == null) {
            com.bytedance.sdk.component.cw.xt.j.cw.j(pVarJ.tl());
        }
        if (sVar == null && pVar == null) {
            return new p.j().j(jVar.j()).j(x.HTTP_1_1).j(504).j("Unsatisfiable Request (only-if-cached)").j(com.bytedance.sdk.component.cw.xt.j.cw.cw).j(-1L).xt(System.currentTimeMillis()).j();
        }
        if (sVar == null) {
            return pVar.g().xt(j(pVar)).j();
        }
        try {
            p pVarJ2 = jVar.j(sVar);
            if (pVarJ2 == null && pVarJ != null) {
            }
            if (pVar != null) {
                if (pVarJ2.cw() == 304) {
                    p pVarJ3 = pVar.g().j(j(pVar.ae(), pVarJ2.ae())).j(pVarJ2.jy()).xt(pVarJ2.ws()).xt(j(pVar)).j(j(pVarJ2)).j();
                    pVarJ2.tl().close();
                    this.j.update(pVar, pVarJ3);
                    return pVarJ3;
                }
                com.bytedance.sdk.component.cw.xt.j.cw.j(pVar.tl());
            }
            p pVarJ4 = pVarJ2.g().xt(j(pVar)).j(j(pVarJ2)).j();
            if (this.j != null) {
                if (com.bytedance.sdk.component.cw.xt.j.cw.up.cw(pVarJ4) && cw.j(pVarJ4, sVar)) {
                    return j(this.j.j(pVarJ4), pVarJ4);
                }
                com.bytedance.sdk.component.cw.xt.j.cw.m.j(sVar.xt());
            }
            return pVarJ4;
        } finally {
            if (pVarJ != null) {
                com.bytedance.sdk.component.cw.xt.j.cw.j(pVarJ.tl());
            }
        }
    }

    private static p j(p pVar) {
        return (pVar == null || pVar.tl() == null) ? pVar : pVar.g().j((h) null).j();
    }

    private p j(final xt xtVar, p pVar) throws IOException {
        w wVarJ;
        if (xtVar == null || (wVarJ = xtVar.j()) == null) {
            return pVar;
        }
        final com.bytedance.sdk.component.cw.j.up upVarCw = pVar.tl().cw();
        final com.bytedance.sdk.component.cw.j.r rVarJ = vl.j(wVarJ);
        return pVar.g().j(new tl(pVar.j("Content-Type"), pVar.tl().xt(), vl.j(new mi() { // from class: com.bytedance.sdk.component.cw.xt.j.j.j.1
            boolean j;

            @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.j && !com.bytedance.sdk.component.cw.xt.j.cw.j(this, 100, TimeUnit.MILLISECONDS)) {
                    this.j = true;
                }
                upVarCw.close();
            }

            @Override // com.bytedance.sdk.component.cw.j.mi
            public long j(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
                try {
                    long j2 = upVarCw.j(cwVar, j);
                    if (j2 != -1) {
                        cwVar.j(rVarJ.cw(), cwVar.xt() - j2, j2);
                        rVarJ.tj();
                        return j2;
                    }
                    if (!this.j) {
                        this.j = true;
                        rVarJ.close();
                    }
                    return -1L;
                } catch (IOException e) {
                    if (!this.j) {
                        this.j = true;
                    }
                    throw e;
                }
            }

            @Override // com.bytedance.sdk.component.cw.j.mi
            public com.bytedance.sdk.component.cw.j.kt j() {
                return upVarCw.j();
            }
        }))).j();
    }

    private static com.bytedance.sdk.component.cw.xt.w j(com.bytedance.sdk.component.cw.xt.w wVar, com.bytedance.sdk.component.cw.xt.w wVar2) {
        w.j jVar = new w.j();
        int iJ = wVar.j();
        for (int i = 0; i < iJ; i++) {
            String strJ = wVar.j(i);
            String strXt = wVar.xt(i);
            if ((!"Warning".equalsIgnoreCase(strJ) || !strXt.startsWith("1")) && (!j(strJ) || wVar2.j(strJ) == null)) {
                com.bytedance.sdk.component.cw.xt.j.j.j.j(jVar, strJ, strXt);
            }
        }
        int iJ2 = wVar2.j();
        for (int i2 = 0; i2 < iJ2; i2++) {
            String strJ2 = wVar2.j(i2);
            if (!"Content-Length".equalsIgnoreCase(strJ2) && j(strJ2)) {
                com.bytedance.sdk.component.cw.xt.j.j.j.j(jVar, strJ2, wVar2.xt(i2));
            }
        }
        return jVar.j();
    }

    static boolean j(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
