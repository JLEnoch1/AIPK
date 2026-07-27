package com.bytedance.sdk.component.tl.xt.j;

import android.content.Context;
import com.bytedance.sdk.component.tl.xt.j.j.xt.ae;
import com.bytedance.sdk.component.tl.xt.j.j.xt.tl;
import com.bytedance.sdk.component.utils.vl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class r implements up {
    private com.bytedance.sdk.component.tl.xt.r.xt.j ae;
    private com.bytedance.sdk.component.tl.xt.j.j.xt.up cw;
    private com.bytedance.sdk.component.tl.xt.r.xt.j g;
    private com.bytedance.sdk.component.tl.xt.j.j.xt.r j;
    private com.bytedance.sdk.component.tl.j.up jy;
    private tl m;
    private com.bytedance.sdk.component.tl.xt.r.xt.j oq;
    private com.bytedance.sdk.component.tl.xt.r.xt.j qv;
    private ae r;
    private com.bytedance.sdk.component.tl.xt.r.xt.j tl;
    private com.bytedance.sdk.component.tl.xt.j.j.xt.j up;
    private com.bytedance.sdk.component.tl.xt.r.xt.j vl;
    private List<com.bytedance.sdk.component.tl.xt.j.j.xt.xt> ws = new ArrayList();
    private com.bytedance.sdk.component.tl.xt.j.j.xt.m xt;

    public r(com.bytedance.sdk.component.tl.j.up upVar) {
        this.jy = upVar;
        Context context = upVar.getContext();
        if (com.bytedance.sdk.component.tl.xt.xt.j.j(upVar)) {
            com.bytedance.sdk.component.tl.xt.r.xt.j jVarAe = this.jy.ae();
            this.ae = jVarAe;
            com.bytedance.sdk.component.tl.xt.j.j.xt.r rVar = new com.bytedance.sdk.component.tl.xt.j.j.xt.r(context, jVarAe, this.jy);
            this.j = rVar;
            this.ws.add(rVar);
        }
        if (com.bytedance.sdk.component.tl.xt.xt.j.up(upVar)) {
            if (this.jy.j() != null) {
                this.g = this.jy.j();
            } else {
                this.g = this.jy.tl();
            }
            com.bytedance.sdk.component.tl.xt.j.j.xt.up upVar2 = new com.bytedance.sdk.component.tl.xt.j.j.xt.up(context, this.g, this.jy);
            this.cw = upVar2;
            this.ws.add(upVar2);
        }
        if (com.bytedance.sdk.component.tl.xt.xt.j.xt(upVar)) {
            com.bytedance.sdk.component.tl.xt.r.xt.j jVarTl = this.jy.tl();
            this.tl = jVarTl;
            com.bytedance.sdk.component.tl.xt.j.j.xt.m mVar = new com.bytedance.sdk.component.tl.xt.j.j.xt.m(context, jVarTl, this.jy);
            this.xt = mVar;
            this.ws.add(mVar);
        }
        if (com.bytedance.sdk.component.tl.xt.xt.j.cw(upVar)) {
            com.bytedance.sdk.component.tl.xt.r.xt.j jVarTl2 = this.jy.tl();
            this.oq = jVarTl2;
            ae aeVar = new ae(context, jVarTl2, this.jy);
            this.r = aeVar;
            this.ws.add(aeVar);
        }
        if (com.bytedance.sdk.component.tl.xt.xt.j.r(upVar)) {
            com.bytedance.sdk.component.tl.xt.r.xt.j jVarG = this.jy.g();
            this.qv = jVarG;
            com.bytedance.sdk.component.tl.xt.j.j.xt.j jVar = new com.bytedance.sdk.component.tl.xt.j.j.xt.j(context, jVarG, this.jy);
            this.up = jVar;
            this.ws.add(jVar);
        }
        if (com.bytedance.sdk.component.tl.xt.xt.j.m(upVar)) {
            com.bytedance.sdk.component.tl.xt.r.xt.j jVarM = this.jy.m();
            this.vl = jVarM;
            tl tlVar = new tl(context, jVarM, this.jy);
            this.m = tlVar;
            this.ws.add(tlVar);
        }
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public List<com.bytedance.sdk.component.tl.j.xt> j(int i, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z, String str) {
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public void j(com.bytedance.sdk.component.tl.j.xt xtVar) {
        if (xtVar == null) {
            return;
        }
        try {
            xtVar.xt(System.currentTimeMillis());
            Iterator<com.bytedance.sdk.component.tl.xt.j.j.xt.xt> it = this.ws.iterator();
            while (it.hasNext()) {
                it.next().xt(xtVar);
            }
        } catch (Throwable th) {
            vl.j(th);
            com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.j(), 1, this.jy);
        }
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public xt j(int i, List<com.bytedance.sdk.component.tl.j.xt> list, int i2) {
        Iterator<com.bytedance.sdk.component.tl.xt.j.j.xt.xt> it = this.ws.iterator();
        xt xtVarJ = null;
        while (it.hasNext()) {
            xtVarJ = it.next().j(i, list);
            if (xtVarJ.j()) {
                break;
            }
        }
        return xtVarJ;
    }

    public List<com.bytedance.sdk.component.tl.j.xt> j(com.bytedance.sdk.component.tl.j.xt xtVar, int i, int i2, boolean z) {
        Iterator<com.bytedance.sdk.component.tl.xt.j.j.xt.xt> it = this.ws.iterator();
        while (it.hasNext()) {
            List<com.bytedance.sdk.component.tl.j.xt> listJ = it.next().j(i2, i, xtVar, z);
            if (listJ != null && listJ.size() != 0) {
                return listJ;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public List<com.bytedance.sdk.component.tl.j.xt> j(int i, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z, List<String> list) {
        Iterator<com.bytedance.sdk.component.tl.xt.j.j.xt.xt> it = this.ws.iterator();
        while (it.hasNext()) {
            List<com.bytedance.sdk.component.tl.j.xt> listJ = it.next().j(i, xtVar, z, list, "db");
            if (listJ != null && listJ.size() != 0) {
                return listJ;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public boolean j(int i, String str, com.bytedance.sdk.component.tl.j.xt xtVar) {
        Iterator<com.bytedance.sdk.component.tl.xt.j.j.xt.xt> it = this.ws.iterator();
        while (it.hasNext()) {
            if (it.next().j(i, str, xtVar)) {
                return true;
            }
        }
        return false;
    }
}
