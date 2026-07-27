package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.oq;

/* JADX INFO: loaded from: classes3.dex */
public class m extends com.bytedance.sdk.openadsdk.core.xt.xt {
    protected int jy;
    private com.bytedance.sdk.openadsdk.core.tj.x oq;
    private boolean qv;
    protected int vl;
    protected int ws;

    public m(Context context, n nVar, String str, int i) {
        super(context, nVar, str, i);
        this.vl = 0;
        this.jy = -1;
        this.ws = -1;
        this.qv = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.r
    public void cw() {
        this.jy = 1;
        this.qv = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
    public void j(View view, com.bytedance.sdk.openadsdk.core.tj.qv qvVar) {
        com.bytedance.sdk.openadsdk.core.xt.j.cw.j jVar = (com.bytedance.sdk.openadsdk.core.xt.j.cw.j) j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class);
        jVar.j(j(jVar.cw()));
        super.j(view, qvVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.r
    public void r() {
        this.ws = 1;
        this.qv = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.r
    public void up(int i) {
        this.vl = i;
    }

    private com.bytedance.sdk.openadsdk.core.tj.oq j(String str) {
        int i;
        int i2;
        char c2;
        int iCw;
        int iCw2;
        View viewAe = this.ae.ae();
        int[] iArrJ = ed.j(viewAe);
        if (iArrJ == null || iArrJ.length != 2) {
            i = 0;
            i2 = 0;
        } else {
            i = iArrJ[0];
            i2 = iArrJ[1];
            if (this.vl == 0 && this.qv) {
                this.ae.j((ed.cw(this.m, r8.ws()) + i) - 0.5f);
                this.ae.xt((ed.cw(this.m, r8.az()) + i2) - 0.5f);
                this.ae.cw((ed.cw(this.m, r8.av()) + i) - 0.5f);
                this.ae.r((ed.cw(this.m, r8.i()) + i2) - 0.5f);
            }
        }
        float fM = ed.m(this.m);
        int iTl = ed.tl(this.m);
        float fAe = ed.ae(this.m);
        int[] iArrJ2 = {-1, -1};
        int[] iArrCw = {-1, -1};
        com.bytedance.sdk.openadsdk.core.tj.x xVar = this.oq;
        if (xVar != null && this.qv) {
            this.ae.j(xVar.up);
            this.ae.xt(this.oq.m);
            if (this.vl == 0) {
                iArrJ2[0] = ed.cw(this.m, this.oq.ae) + i;
                iArrJ2[1] = ed.cw(this.m, this.oq.tl) + i2;
                iCw2 = ed.cw(this.m, this.oq.g);
                iCw = ed.cw(this.m, this.oq.oq);
                c2 = 1;
            } else {
                com.bytedance.sdk.openadsdk.core.tj.x xVar2 = this.oq;
                iArrJ2[0] = xVar2.ae;
                c2 = 1;
                iArrJ2[1] = xVar2.tl;
                int i3 = xVar2.g;
                iCw = xVar2.oq;
                iCw2 = i3;
            }
            iArrCw[0] = iCw2;
            iArrCw[c2] = iCw;
            View viewM = this.ae.m();
            if (iCw2 == 0 && iCw == 0 && viewM != null) {
                iArrJ2 = ed.j(viewM);
                iArrCw = ed.cw(viewM);
            }
        }
        this.vl = 0;
        return new oq.j().m(this.ae.ws()).up(this.ae.az()).r(this.ae.av()).cw(this.ae.i()).xt(this.ae.vl()).j(this.ae.jy()).xt(iArrJ).j(iArrJ2).cw(ed.cw(viewAe)).r(iArrCw).cw(this.ae.xt()).r(this.ae.cw()).up(this.ae.r()).xt(com.bytedance.sdk.openadsdk.core.oq.i().cw() ? 1 : 2).j(this.ae.oq()).j(str).j(fM).j(iTl).m(this.jy).ae(this.ws).xt(fAe).j();
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.r
    public void j(com.bytedance.sdk.openadsdk.core.tj.x xVar) {
        this.oq = xVar;
    }
}
