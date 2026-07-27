package com.bytedance.sdk.component.cw.xt.j.cw;

import com.bytedance.sdk.component.cw.j.w;
import com.bytedance.sdk.component.cw.xt.kt;
import com.bytedance.sdk.component.cw.xt.l;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.s;
import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes2.dex */
public final class xt implements kt {
    private final boolean j;

    static final class j extends com.bytedance.sdk.component.cw.j.ae {
        long j;

        j(w wVar) {
            super(wVar);
        }

        @Override // com.bytedance.sdk.component.cw.j.ae, com.bytedance.sdk.component.cw.j.w
        public void a_(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            super.a_(cwVar, j);
            this.j += j;
        }
    }

    public xt(boolean z) {
        this.j = z;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt
    public p j(kt.j jVar) throws IOException {
        l lVar;
        ae aeVar = (ae) jVar;
        cw cwVarAe = aeVar.ae();
        com.bytedance.sdk.component.cw.xt.j.xt.ae aeVarM = aeVar.m();
        com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar = (com.bytedance.sdk.component.cw.xt.j.xt.cw) aeVar.up();
        s sVarJ = aeVar.j();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sVarJ != null && (lVar = sVarJ.m) != null) {
            lVar.j(jCurrentTimeMillis);
        }
        aeVar.call();
        cwVarAe.j(sVarJ);
        aeVar.call();
        p.j jVarJ = null;
        if (m.cw(sVarJ.xt()) && sVarJ.r() != null) {
            if ("100-continue".equalsIgnoreCase(sVarJ.j("Expect"))) {
                cwVarAe.j();
                aeVar.call();
                jVarJ = cwVarAe.j(true);
            }
            if (jVarJ == null) {
                aeVar.call();
                com.bytedance.sdk.component.cw.j.r rVarJ = com.bytedance.sdk.component.cw.j.vl.j(new j(cwVarAe.j(sVarJ, sVarJ.r().xt())));
                sVarJ.r().j(rVarJ);
                rVarJ.close();
                aeVar.call();
            } else if (!cwVar.up()) {
                aeVarM.r();
            }
        }
        cwVarAe.xt();
        if (jVarJ == null) {
            aeVar.call();
            jVarJ = cwVarAe.j(false);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        l lVar2 = sVarJ.m;
        if (lVar2 != null) {
            lVar2.xt(jCurrentTimeMillis2);
        }
        p pVarJ = jVarJ.j(sVarJ).j(aeVarM.xt().r()).j(jCurrentTimeMillis).xt(jCurrentTimeMillis2).j();
        aeVar.call();
        int iCw = pVarJ.cw();
        p pVarJ2 = (this.j && iCw == 101) ? pVarJ.g().j(com.bytedance.sdk.component.cw.xt.j.cw.cw).j() : pVarJ.g().j(cwVarAe.j(pVarJ)).j();
        if ("close".equalsIgnoreCase(pVarJ2.j().j("Connection")) || "close".equalsIgnoreCase(pVarJ2.j("Connection"))) {
            aeVarM.r();
        }
        if ((iCw != 204 && iCw != 205) || pVarJ2.tl().xt() <= 0) {
            return pVarJ2;
        }
        throw new ProtocolException("HTTP " + iCw + " had non-zero Content-Length: " + pVarJ2.tl().xt());
    }
}
