package com.bytedance.sdk.gromore.j.j.ae.j;

import com.bytedance.msdk.cw.r.qv;
import com.bytedance.sdk.gromore.j.j.r;
import com.bytedance.sdk.gromore.j.j.r.az;
import com.bytedance.sdk.gromore.j.j.r.m;
import com.bytedance.sdk.gromore.j.j.r.up;
import com.bytedance.sdk.gromore.j.j.r.ws;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements ws {
    private qv j;

    public xt(qv qvVar) {
        this.j = qvVar;
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public boolean ae() {
        return false;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.xt> cw() {
        List<com.bytedance.msdk.api.cw> listG;
        ArrayList arrayList = new ArrayList();
        qv qvVar = this.j;
        if (qvVar != null && (listG = qvVar.g()) != null) {
            for (com.bytedance.msdk.api.cw cwVar : listG) {
                if (cwVar != null) {
                    arrayList.add(new m(cwVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public void g() {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.j();
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public void j(az azVar) {
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public void j(boolean z) {
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public boolean j() {
        qv qvVar = this.j;
        if (qvVar != null) {
            return qvVar.r();
        }
        return false;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt m() {
        qv qvVar = this.j;
        return qvVar != null ? new m(qvVar.vl()) : new up();
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public void oq() {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.xt();
        }
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public com.bytedance.sdk.gromore.j.j.xt r() {
        qv qvVar = this.j;
        return qvVar != null ? new m(qvVar.oq()) : new up();
    }

    @Override // com.bytedance.sdk.gromore.j.j.r.ws
    public boolean tl() {
        return false;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<com.bytedance.sdk.gromore.j.j.xt> up() {
        List<com.bytedance.msdk.api.cw> listQv;
        ArrayList arrayList = new ArrayList();
        qv qvVar = this.j;
        if (qvVar != null && (listQv = qvVar.qv()) != null) {
            for (com.bytedance.msdk.api.cw cwVar : listQv) {
                if (cwVar != null) {
                    arrayList.add(new m(cwVar));
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.gromore.j.j.cw
    public List<r> xt() {
        List<com.bytedance.msdk.api.xt> listTl;
        ArrayList arrayList = new ArrayList();
        qv qvVar = this.j;
        if (qvVar != null && (listTl = qvVar.tl()) != null) {
            for (com.bytedance.msdk.api.xt xtVar : listTl) {
                if (xtVar != null) {
                    arrayList.add(new com.bytedance.sdk.gromore.j.j.r.j(xtVar));
                }
            }
        }
        return arrayList;
    }
}
