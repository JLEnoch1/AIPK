package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.oq;

/* JADX INFO: loaded from: classes3.dex */
public class up extends com.bytedance.sdk.openadsdk.core.xt.j {
    protected int jy;
    private com.bytedance.sdk.openadsdk.core.tj.x oq;
    private boolean qv;
    protected int vl;
    protected int ws;

    public up(Context context, n nVar, String str, int i) {
        super(context, nVar, str, i);
        this.vl = 0;
        this.jy = -1;
        this.ws = -1;
        this.qv = true;
        if (nVar == null) {
            return;
        }
        com.bytedance.sdk.component.qv.up.j.j().j(nVar.hashCode() + nVar.ej()).put("is_express_ad", Boolean.TRUE);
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

    protected com.bytedance.sdk.openadsdk.core.tj.oq j(String str) {
        int i;
        int i2;
        String str2;
        String str3;
        String str4;
        String str5;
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
        int[] iArrJ2 = {-1, -1};
        int[] iArrCw = new int[2];
        com.bytedance.sdk.openadsdk.core.tj.x xVar = this.oq;
        if (xVar == null || !this.qv) {
            str2 = "";
            str3 = str;
            str4 = "";
            str5 = str4;
        } else {
            this.ae.j(xVar.up);
            this.ae.xt(this.oq.m);
            if (this.vl == 0) {
                iArrJ2[0] = ed.cw(this.m, this.oq.ae) + i;
                iArrJ2[1] = ed.cw(this.m, this.oq.tl) + i2;
                iCw2 = ed.cw(this.m, this.oq.g);
                iCw = ed.cw(this.m, this.oq.oq);
            } else {
                com.bytedance.sdk.openadsdk.core.tj.x xVar2 = this.oq;
                iArrJ2[0] = xVar2.ae;
                iArrJ2[1] = xVar2.tl;
                int i3 = xVar2.g;
                iCw = xVar2.oq;
                iCw2 = i3;
            }
            str3 = TextUtils.isEmpty(str) ? this.oq.qv : str;
            com.bytedance.sdk.openadsdk.core.tj.x xVar3 = this.oq;
            str2 = xVar3.vl;
            str5 = xVar3.jy;
            str4 = xVar3.ws;
            iArrCw[0] = iCw2;
            iArrCw[1] = iCw;
            View viewM = this.ae.m();
            if (iCw2 == 0 && iCw == 0 && viewM != null) {
                iArrJ2 = ed.j(viewM);
                iArrCw = ed.cw(viewM);
            }
        }
        this.vl = 0;
        return new oq.j().m(this.ae.ws()).up(this.ae.az()).r(this.ae.av()).cw(this.ae.i()).xt(this.ae.vl()).j(this.ae.jy()).xt(iArrJ).j(iArrJ2).cw(ed.cw(viewAe)).r(iArrCw).cw(this.ae.xt()).r(this.ae.cw()).up(this.ae.r()).xt(com.bytedance.sdk.openadsdk.core.oq.i().cw() ? 1 : 2).j(this.ae.oq()).j(str3).xt(str5).cw(str2).r(str4).j(ed.m(this.m)).j(ed.tl(this.m)).m(this.jy).ae(this.ws).xt(ed.ae(this.m)).up(this.ae.w()).tl(this.ae.mi()).j();
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.r
    public void j(com.bytedance.sdk.openadsdk.core.tj.x xVar) {
        this.oq = xVar;
    }
}
