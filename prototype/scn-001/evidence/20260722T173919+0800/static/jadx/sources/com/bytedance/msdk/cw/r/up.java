package com.bytedance.msdk.cw.r;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.msdk.core.up.xt.r;
import com.bytedance.msdk.tl.la;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class up extends xt implements com.bytedance.msdk.core.up.xt.cw {
    private List<com.bytedance.msdk.core.oq.oq> av;
    private final int j;
    private r.cw xt;

    public up(Context context, int i) {
        super(context);
        this.j = i;
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void ae() {
        super.ae();
        r.cw cwVar = this.xt;
        if (cwVar != null) {
            com.bytedance.msdk.core.oq.xt xtVar = this.ae;
            cwVar.j(xtVar != null ? xtVar.rn() : "", true, 0, this.cw.tl());
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt
    protected com.bytedance.msdk.cw.cw.j.ae g() {
        ArrayList arrayList = new ArrayList();
        int i = this.j;
        if (i == 3) {
            arrayList.add(new com.bytedance.msdk.cw.cw.j.g());
        } else if (i == 4) {
            arrayList.add(new com.bytedance.msdk.cw.cw.j.oq(this.cw, this.ae, this.av));
        } else {
            arrayList.add(new com.bytedance.msdk.cw.cw.j.xt());
        }
        com.bytedance.msdk.cw.cw.j.ae aeVar = new com.bytedance.msdk.cw.cw.j.ae(arrayList);
        aeVar.j(this.cw);
        return aeVar;
    }

    @Override // com.bytedance.msdk.core.up.xt.cw
    public void j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.xt.cw cwVar, r.cw cwVar2) {
        this.xt = cwVar2;
        j(xtVar);
        this.cw.j(true);
        this.cw.r(true);
        this.cw.mi().j(xtVar.j());
        com.bytedance.msdk.core.oq.xt xtVarJ = j(this.ae, cwVar);
        this.ae = xtVarJ;
        this.cw.j(xtVarJ);
        this.m.m(1);
        com.bytedance.msdk.core.oq.xt xtVarJ2 = com.bytedance.msdk.core.cw.cw.j(this.m, this.ae);
        if (xtVarJ2 != null) {
            this.ae = xtVarJ2;
            this.cw.j(xtVarJ2);
        }
        com.bytedance.msdk.core.oq.xt xtVar2 = this.ae;
        if (xtVar2 == null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 预缓存补充请求未发起，mRitConfig为null");
            r.cw cwVar3 = this.xt;
            if (cwVar3 != null) {
                cwVar3.j(this.up, false, 0, null);
                return;
            }
            return;
        }
        List<com.bytedance.msdk.core.oq.oq> listOl = xtVar2.ol();
        if (listOl == null || listOl.size() <= 0) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 预缓存补充请求未发起，过滤后的waterfall为空");
            r.cw cwVar4 = this.xt;
            if (cwVar4 != null) {
                cwVar4.j(this.up, false, 0, null);
                return;
            }
            return;
        }
        this.ae.m((long) (r6.c() * this.ae.cw()));
        this.ae.up((long) (r6.ed() * this.ae.xt()));
        this.ae.xt(false);
        this.ae.j(false);
        List<com.bytedance.msdk.core.oq.oq> listOl2 = this.ae.ol();
        this.av = listOl2;
        la.j(listOl2, this.az);
        if (com.bytedance.msdk.j.up.cw.xt()) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- 预缓存补充请求，过滤后的waterfall：");
            for (com.bytedance.msdk.core.oq.oq oqVar : this.av) {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up) + "waterfall: " + oqVar.az() + "adnSlotId: " + oqVar.w() + ", loadSort: " + oqVar.x() + ", showSort: " + oqVar.ch() + ", eCpm: " + oqVar.v());
            }
        }
        g();
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void xt(@NonNull com.bytedance.msdk.api.j jVar) {
        super.xt(jVar);
        r.cw cwVar = this.xt;
        if (cwVar != null) {
            int i = 20005;
            if (jVar != null && jVar.j == 10003) {
                i = 10003;
            }
            com.bytedance.msdk.core.oq.xt xtVar = this.ae;
            cwVar.j(xtVar != null ? xtVar.rn() : "", false, i, null);
        }
    }

    private com.bytedance.msdk.core.oq.xt j(com.bytedance.msdk.core.oq.xt xtVar, com.bytedance.msdk.xt.cw cwVar) {
        if (xtVar == null || cwVar == null) {
            return null;
        }
        double dT = cwVar.t();
        com.bytedance.msdk.j.up.cw.xt("TMe", "筛选预缓存 ecpm ".concat(String.valueOf(dT)));
        com.bytedance.msdk.core.oq.xt xtVarClone = xtVar.clone();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (com.bytedance.msdk.core.oq.oq oqVar : xtVarClone.ol()) {
            if (oqVar != null && oqVar.uf() && oqVar.v() > dT) {
                copyOnWriteArrayList.add(oqVar);
            }
        }
        if (xtVarClone.qv()) {
            xtVarClone.xt(copyOnWriteArrayList);
        } else {
            xtVarClone.j(copyOnWriteArrayList);
        }
        return xtVarClone;
    }
}
