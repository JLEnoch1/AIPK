package com.bytedance.sdk.gromore.j.j.ae.up;

import com.bytedance.msdk.cw.r.vl;
import com.bytedance.sdk.gromore.j.j.r;
import com.bytedance.sdk.gromore.j.j.r.m;
import com.bytedance.sdk.gromore.j.j.r.up;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements com.bytedance.sdk.gromore.j.j.up.cw {
    private vl j;

    public xt(vl vlVar) {
        this.j = vlVar;
    }

    @Override // com.bytedance.sdk.gromore.j.j.up.cw
    public void ae() {
        vl vlVar = this.j;
        if (vlVar != null) {
            vlVar.j();
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.xt> cw() {
        List<com.bytedance.msdk.api.cw> listQv;
        ArrayList arrayList = new ArrayList();
        vl vlVar = this.j;
        if (vlVar != null && (listQv = vlVar.qv()) != null) {
            for (com.bytedance.msdk.api.cw cwVar : listQv) {
                if (cwVar != null) {
                    arrayList.add(new m(cwVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public boolean j() {
        vl vlVar = this.j;
        if (vlVar != null) {
            return vlVar.a();
        }
        return false;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt m() {
        vl vlVar = this.j;
        return vlVar != null ? new m(vlVar.az()) : new up();
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt r() {
        vl vlVar = this.j;
        return vlVar != null ? new m(vlVar.av()) : new up();
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.xt> up() {
        List<com.bytedance.msdk.api.cw> listVl;
        ArrayList arrayList = new ArrayList();
        vl vlVar = this.j;
        if (vlVar != null && (listVl = vlVar.vl()) != null) {
            for (com.bytedance.msdk.api.cw cwVar : listVl) {
                if (cwVar != null) {
                    arrayList.add(new m(cwVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<r> xt() {
        List<com.bytedance.msdk.api.xt> listOq;
        ArrayList arrayList = new ArrayList();
        vl vlVar = this.j;
        if (vlVar != null && (listOq = vlVar.oq()) != null) {
            for (com.bytedance.msdk.api.xt xtVar : listOq) {
                if (xtVar != null) {
                    arrayList.add(new com.bytedance.sdk.gromore.j.j.r.j(xtVar));
                }
            }
        }
        return arrayList;
    }
}
