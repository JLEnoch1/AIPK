package com.bytedance.sdk.gromore.j.j.ae.cw;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m implements com.bytedance.sdk.gromore.j.j.up.cw {
    private com.bytedance.msdk.cw.r.j j;

    public m(com.bytedance.msdk.cw.r.j jVar) {
        this.j = jVar;
    }

    @Override // com.bytedance.sdk.gromore.j.j.up.cw
    public void ae() {
        com.bytedance.msdk.cw.r.j jVar = this.j;
        if (jVar != null) {
            jVar.j();
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.xt> cw() {
        List<com.bytedance.msdk.api.cw> listQv;
        ArrayList arrayList = new ArrayList();
        com.bytedance.msdk.cw.r.j jVar = this.j;
        if (jVar != null && (listQv = jVar.qv()) != null) {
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
        com.bytedance.msdk.cw.r.j jVar = this.j;
        if (jVar != null) {
            return jVar.a();
        }
        return false;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt m() {
        com.bytedance.msdk.cw.r.j jVar = this.j;
        return jVar != null ? new com.bytedance.sdk.gromore.j.j.r.m(jVar.az()) : new com.bytedance.sdk.gromore.j.j.r.up();
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt r() {
        com.bytedance.msdk.cw.r.j jVar = this.j;
        return jVar != null ? new com.bytedance.sdk.gromore.j.j.r.m(jVar.av()) : new com.bytedance.sdk.gromore.j.j.r.up();
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.xt> up() {
        List<com.bytedance.msdk.api.cw> listVl;
        ArrayList arrayList = new ArrayList();
        com.bytedance.msdk.cw.r.j jVar = this.j;
        if (jVar != null && (listVl = jVar.vl()) != null) {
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
        com.bytedance.msdk.cw.r.j jVar = this.j;
        if (jVar != null && (listOq = jVar.oq()) != null) {
            for (com.bytedance.msdk.api.xt xtVar : listOq) {
                if (xtVar != null) {
                    arrayList.add(new com.bytedance.sdk.gromore.j.j.r.j(xtVar));
                }
            }
        }
        return arrayList;
    }
}
