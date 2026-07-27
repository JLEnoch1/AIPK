package com.bytedance.sdk.gromore.j.j.ae.cw;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements com.bytedance.sdk.gromore.j.j.up.cw {
    private com.bytedance.msdk.cw.r.tl j;

    public xt(com.bytedance.msdk.cw.r.tl tlVar) {
        this.j = tlVar;
    }

    @Override // com.bytedance.sdk.gromore.j.j.up.cw
    public void ae() {
        com.bytedance.msdk.cw.r.tl tlVar = this.j;
        if (tlVar != null) {
            tlVar.j();
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.xt> cw() {
        List<com.bytedance.msdk.api.cw> listQv;
        ArrayList arrayList = new ArrayList();
        com.bytedance.msdk.cw.r.tl tlVar = this.j;
        if (tlVar != null && (listQv = tlVar.qv()) != null) {
            for (com.bytedance.msdk.api.cw cwVar : listQv) {
                if (cwVar != null) {
                    arrayList.add(new com.bytedance.sdk.gromore.j.j.r.m(cwVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public boolean j() {
        com.bytedance.msdk.cw.r.tl tlVar = this.j;
        if (tlVar != null) {
            return tlVar.a();
        }
        return false;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt m() {
        com.bytedance.msdk.cw.r.tl tlVar = this.j;
        return tlVar != null ? new com.bytedance.sdk.gromore.j.j.r.m(tlVar.az()) : new com.bytedance.sdk.gromore.j.j.r.up();
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt r() {
        com.bytedance.msdk.cw.r.tl tlVar = this.j;
        return tlVar != null ? new com.bytedance.sdk.gromore.j.j.r.m(tlVar.av()) : new com.bytedance.sdk.gromore.j.j.r.up();
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.xt> up() {
        List<com.bytedance.msdk.api.cw> listVl;
        ArrayList arrayList = new ArrayList();
        com.bytedance.msdk.cw.r.tl tlVar = this.j;
        if (tlVar != null && (listVl = tlVar.vl()) != null) {
            for (com.bytedance.msdk.api.cw cwVar : listVl) {
                if (cwVar != null) {
                    arrayList.add(new com.bytedance.sdk.gromore.j.j.r.m(cwVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.r> xt() {
        List<com.bytedance.msdk.api.xt> listOq;
        ArrayList arrayList = new ArrayList();
        com.bytedance.msdk.cw.r.tl tlVar = this.j;
        if (tlVar != null && (listOq = tlVar.oq()) != null) {
            for (com.bytedance.msdk.api.xt xtVar : listOq) {
                if (xtVar != null) {
                    arrayList.add(new com.bytedance.sdk.gromore.j.j.r.j(xtVar));
                }
            }
        }
        return arrayList;
    }
}
