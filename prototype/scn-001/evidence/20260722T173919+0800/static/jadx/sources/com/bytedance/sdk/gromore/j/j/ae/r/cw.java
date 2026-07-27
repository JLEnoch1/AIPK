package com.bytedance.sdk.gromore.j.j.ae.r;

import com.bytedance.msdk.cw.r.g;
import com.bytedance.msdk.tl.i;
import com.bytedance.sdk.gromore.j.j.r.az;
import com.bytedance.sdk.gromore.j.j.r.ws;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements ws {
    private g cw;
    private com.bytedance.msdk.xt.cw j;
    private com.bytedance.msdk.api.j.xt xt;

    public cw(g gVar, com.bytedance.msdk.xt.cw cwVar, com.bytedance.msdk.api.j.xt xtVar) {
        this.j = cwVar;
        this.xt = xtVar;
        this.cw = gVar;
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
        g gVar = this.cw;
        if (gVar != null && (listQv = gVar.qv()) != null) {
            for (com.bytedance.msdk.api.cw cwVar : listQv) {
                if (cwVar != null) {
                    arrayList.add(new com.bytedance.sdk.gromore.j.j.r.m(cwVar));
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

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public boolean j() {
        if (this.xt == null || this.j == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.j);
        com.bytedance.msdk.up.m.j(arrayList, (List<com.bytedance.msdk.xt.cw>) null, (List<com.bytedance.msdk.xt.cw>) null, this.xt, 0);
        return this.j.wq(this.xt.v());
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt m() {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        return (cwVar == null || !cwVar.ya() || i.j()) ? new com.bytedance.sdk.gromore.j.j.r.up() : new com.bytedance.sdk.gromore.j.j.r.m(com.bytedance.msdk.tl.ws.j(this.xt, this.j, true));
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
        com.bytedance.msdk.api.j.xt xtVar;
        return (this.j == null || (xtVar = this.xt) == null) ? new com.bytedance.sdk.gromore.j.j.r.up() : (xtVar.sm() || com.bytedance.msdk.core.xt.xt().x()) ? new com.bytedance.sdk.gromore.j.j.r.m(com.bytedance.msdk.tl.ws.j(this.xt, this.j, false)) : new com.bytedance.sdk.gromore.j.j.r.up();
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
        g gVar = this.cw;
        if (gVar != null && (listVl = gVar.vl()) != null) {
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
        g gVar = this.cw;
        if (gVar != null && (listOq = gVar.oq()) != null) {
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

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public void j(final az azVar) {
        com.bytedance.msdk.xt.cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(new com.bytedance.msdk.api.r.j.r() { // from class: com.bytedance.sdk.gromore.j.j.ae.r.cw.1
                @Override // com.bytedance.msdk.api.r.j.r
                public void j() {
                    az azVar2 = azVar;
                    if (azVar2 != null) {
                        azVar2.j();
                    }
                }
            });
        }
    }
}
