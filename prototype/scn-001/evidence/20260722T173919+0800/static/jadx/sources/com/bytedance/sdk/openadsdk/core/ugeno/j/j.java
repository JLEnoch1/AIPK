package com.bytedance.sdk.openadsdk.core.ugeno.j;

import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements xt {
    public static boolean cw(n nVar) {
        return up(nVar) == 5;
    }

    private int r(n nVar) {
        if (nVar == null) {
            return -1;
        }
        return nVar.ve();
    }

    private static int up(n nVar) {
        int iTl;
        if (nVar == null) {
            return -1;
        }
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr = nVar.rr();
        int iKt = xtVarRr != null ? xtVarRr.kt() : -1;
        return ((iKt <= 0 || iKt >= 10) && (iTl = uf.tl(nVar)) > 0 && iTl < 10) ? iTl : iKt;
    }

    public static boolean xt(n nVar) {
        if (nVar == null) {
            return false;
        }
        return (hh.cw(nVar) == 2) && cw(nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.j.xt
    public String j(n nVar) {
        int iUp = up(nVar);
        int iR = r(nVar);
        if (iUp <= 0 || iUp > 9 || iR == -1) {
            return null;
        }
        return j(nVar, iUp, iR);
    }

    protected abstract String j(n nVar, int i, int i2);

    public static xt j(n nVar, jy jyVar) {
        if (nVar == null || up(nVar) != 5) {
            return null;
        }
        if ((jyVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.xt) && ((com.bytedance.sdk.openadsdk.core.ugeno.express.xt) jyVar).wq()) {
            return new com.bytedance.sdk.openadsdk.core.ugeno.j.xt.j();
        }
        return new com.bytedance.sdk.openadsdk.core.ugeno.j.j.j();
    }
}
