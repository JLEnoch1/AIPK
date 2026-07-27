package com.bytedance.sdk.component.m.r;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class m extends j {
    private byte[] xt(com.bytedance.sdk.component.m.cw.cw cwVar, String str) {
        com.bytedance.sdk.component.m.cw cwVarCw = cwVar.kt().cw(cwVar.tj());
        if (cwVarCw == null) {
            return null;
        }
        return cwVarCw.j(str);
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public String j() {
        return "disk_cache";
    }

    @Override // com.bytedance.sdk.component.m.r.g
    public void j(com.bytedance.sdk.component.m.cw.cw cwVar) {
        String strM = cwVar.m();
        com.bytedance.sdk.component.m.xt xtVarTj = cwVar.tj();
        byte[] bArrJ = (cwVar.f() || xtVarTj.m()) ? j(cwVar, strM) : xt(cwVar, strM);
        if (bArrJ == null) {
            cwVar.j(new qv());
            return;
        }
        cwVar.j(new xt(bArrJ, null));
        if (xtVarTj.ae()) {
            cwVar.kt().xt(xtVarTj).j(strM, bArrJ);
        }
    }

    private byte[] j(com.bytedance.sdk.component.m.cw.cw cwVar, String str) {
        cwVar.kt().cw(cwVar.tj());
        Collection<com.bytedance.sdk.component.m.cw> collectionCw = cwVar.kt().cw();
        if (collectionCw == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.m.cw> it = collectionCw.iterator();
        while (it.hasNext()) {
            byte[] bArrJ = it.next().j(str);
            if (bArrJ != null) {
                return bArrJ;
            }
        }
        return null;
    }
}
