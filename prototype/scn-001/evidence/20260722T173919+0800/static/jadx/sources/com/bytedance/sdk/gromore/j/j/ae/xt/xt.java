package com.bytedance.sdk.gromore.j.j.ae.xt;

import com.bytedance.msdk.cw.r.ae;
import com.bytedance.msdk.tl.i;
import com.bytedance.sdk.gromore.j.j.r.az;
import com.bytedance.sdk.gromore.j.j.r.m;
import com.bytedance.sdk.gromore.j.j.r.up;
import com.bytedance.sdk.gromore.j.j.r.ws;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements ws {
    private ae cw;
    private com.bytedance.msdk.xt.cw j;
    private com.bytedance.msdk.api.j.xt xt;

    public xt(ae aeVar, com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar) {
        this.j = cwVar;
        this.xt = xtVar;
        this.cw = aeVar;
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public boolean ae() {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.kt();
        }
        return false;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.xt> cw() {
        List<com.bytedance.msdk.api.cw> listQv;
        ArrayList arrayList = new ArrayList();
        ae aeVar = this.cw;
        if (aeVar != null && (listQv = aeVar.qv()) != null) {
            for (com.bytedance.msdk.api.cw cwVar : listQv) {
                if (cwVar != null) {
                    arrayList.add(new m(cwVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public void g() {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.i();
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public void j(az azVar) {
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public boolean j() {
        if (this.j == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.j);
        com.bytedance.msdk.up.m.j(arrayList, (List<com.bytedance.msdk.xt.cw>) null, (List<com.bytedance.msdk.xt.cw>) null, this.xt, 0);
        com.bytedance.msdk.api.j.xt xtVar = this.xt;
        if (xtVar != null) {
            return this.j.wq(xtVar.v());
        }
        return false;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt m() {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        return (cwVar == null || !cwVar.ya() || i.j()) ? new up() : new m(com.bytedance.msdk.tl.ws.j(this.xt, this.j, true));
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public void oq() {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.av();
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt r() {
        return (this.j == null || !com.bytedance.msdk.core.xt.xt().x()) ? new up() : new m(com.bytedance.msdk.tl.ws.j(this.xt, this.j, false));
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public boolean tl() {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.aq();
        }
        return false;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.xt> up() {
        List<com.bytedance.msdk.api.cw> listVl;
        ArrayList arrayList = new ArrayList();
        ae aeVar = this.cw;
        if (aeVar != null && (listVl = aeVar.vl()) != null) {
            for (com.bytedance.msdk.api.cw cwVar : listVl) {
                if (cwVar != null) {
                    arrayList.add(new m(cwVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.r> xt() {
        List<com.bytedance.msdk.api.xt> listOq;
        ArrayList arrayList = new ArrayList();
        ae aeVar = this.cw;
        if (aeVar != null && (listOq = aeVar.oq()) != null) {
            for (com.bytedance.msdk.api.xt xtVar : listOq) {
                if (xtVar != null) {
                    arrayList.add(new com.bytedance.sdk.gromore.j.j.r.j(xtVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public void j(boolean z) {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.r(z);
        }
    }
}
