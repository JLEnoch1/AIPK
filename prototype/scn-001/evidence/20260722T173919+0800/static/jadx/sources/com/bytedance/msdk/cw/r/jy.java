package com.bytedance.msdk.cw.r;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.msdk.api.r.av;
import com.bytedance.msdk.tl.mi;
import com.bytedance.msdk.tl.ws;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public class jy extends xt implements com.bytedance.msdk.j.xt.up {
    private View av;
    private com.bytedance.msdk.api.r.j.g.cw i;
    private boolean j;
    private com.bytedance.msdk.api.r.j.g.r mi;
    private com.bytedance.msdk.api.r.j.g.xt w;
    private boolean xt;

    public jy(Context context) {
        super(context);
        this.j = false;
        this.xt = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(ViewGroup viewGroup) {
        boolean z;
        boolean z2;
        List<com.bytedance.msdk.core.up.xt.ae> listJ;
        com.bytedance.msdk.xt.cw cwVar;
        com.bytedance.msdk.up.m.j(this.m);
        List<com.bytedance.msdk.core.oq.oq> listXt = null;
        if (this.vl) {
            com.bytedance.msdk.up.m.j((List<com.bytedance.msdk.xt.cw>) null, this.m, 0);
            cw(new com.bytedance.msdk.api.j(40052, com.bytedance.msdk.api.j.j(40052)));
            return;
        }
        int iXt = xt.xt(this.up);
        if (iXt != 0) {
            com.bytedance.msdk.up.m.j((List<com.bytedance.msdk.xt.cw>) null, this.m, iXt);
            cw(new com.bytedance.msdk.api.j(iXt, com.bytedance.msdk.api.j.j(iXt)));
            return;
        }
        List<com.bytedance.msdk.xt.cw> listKt = this.cw.kt();
        if (viewGroup == null) {
            com.bytedance.msdk.up.m.j(listKt, this.m, 0);
            cw(new com.bytedance.msdk.api.j(40052, com.bytedance.msdk.api.j.j(40052)));
            return;
        }
        try {
            listXt = xt();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        if (listXt == null || listXt.size() <= 0) {
            z = false;
            z2 = false;
        } else {
            HashMap<String, com.bytedance.msdk.xt.cw> mapXt = xt(listKt);
            for (com.bytedance.msdk.core.oq.oq oqVar : listXt) {
                if (oqVar != null) {
                    String strW = oqVar.w();
                    com.bytedance.msdk.xt.cw cwVar2 = mapXt.get(strW);
                    if (cwVar2 != null && cwVar2.wq(this.up) && !cwVar2.qb()) {
                        j(cwVar2, viewGroup);
                    } else if (oqVar.kt() && com.bytedance.msdk.core.up.j.j.j().r(this.up, strW, mi()) && com.bytedance.msdk.core.up.j.j.j().j(strW, this.m, false) == 3 && (listJ = com.bytedance.msdk.core.up.j.j.j().j(strW, this.m, mi())) != null && listJ.size() > 0 && (cwVar = listJ.get(0).j) != null && cwVar.wq(this.up) && !cwVar.qb()) {
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW) + "adSlotId：" + cwVar.qa() + "，广告类型：" + com.bytedance.msdk.xt.j.j(cwVar.pz()) + ",isReady()：" + cwVar.wq(this.up));
                        xt(cwVar);
                        j(cwVar, viewGroup);
                    }
                    z = true;
                    z2 = true;
                    break;
                }
            }
            z = false;
            z2 = false;
        }
        if (!z && listKt != null && listKt.size() > 0) {
            Iterator<com.bytedance.msdk.xt.cw> it = listKt.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.bytedance.msdk.xt.cw next = it.next();
                if (next != null && next.wq(this.up) && !next.qb()) {
                    j(next, viewGroup);
                    z2 = true;
                    break;
                }
            }
        }
        if (!z2) {
            com.bytedance.msdk.up.m.j(listKt, this.m, 0);
            cw(new com.bytedance.msdk.api.j(40052, com.bytedance.msdk.api.j.j(40052)));
            return;
        }
        this.vl = true;
        if (this.r != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.r);
            j(arrayList);
        }
        com.bytedance.msdk.up.m.j(this.r, this.m, false, 0);
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void ae() {
        com.bytedance.msdk.api.r.j.g.cw cwVar = this.i;
        if (cwVar != null) {
            cwVar.j();
        }
    }

    @Override // com.bytedance.msdk.j.xt.up
    public void cw() {
        com.bytedance.msdk.api.r.j.g.r rVar = this.mi;
        if (rVar != null) {
            rVar.cw();
        }
    }

    public View f() {
        SoftReference<Context> softReference = this.tl;
        Context context = softReference != null ? softReference.get() : null;
        if (this.av == null && context != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            xt(frameLayout);
            this.av = frameLayout;
            j(this.r);
        }
        return this.av;
    }

    @Override // com.bytedance.msdk.j.xt.up
    public Activity getActivity() {
        com.bytedance.msdk.api.r.j.g.r rVar = this.mi;
        if (rVar != null) {
            return rVar.getActivity();
        }
        return null;
    }

    @Override // com.bytedance.msdk.j.xt.up
    public void k_() {
        com.bytedance.msdk.api.r.j.g.r rVar = this.mi;
        if (rVar != null) {
            rVar.j();
        }
    }

    @Override // com.bytedance.msdk.j.xt.up
    public void l_() {
        com.bytedance.msdk.api.r.j.g.r rVar = this.mi;
        if (rVar != null) {
            rVar.xt();
        }
    }

    public View m() {
        return null;
    }

    @Override // com.bytedance.msdk.api.r.j.g.xt
    public void r() {
        String strXt;
        long jCurrentTimeMillis;
        com.bytedance.msdk.api.r.j.g.xt xtVar = this.w;
        if (xtVar != null) {
            xtVar.r();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strXt = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.core.xt.j.up(this.m.v());
        com.bytedance.msdk.xt.cw cwVar = this.r;
        com.bytedance.msdk.up.m.xt(cwVar, this.m, 0, strXt, jCurrentTimeMillis, cwVar.gq());
    }

    public boolean tj() {
        List<com.bytedance.msdk.core.oq.oq> listXt;
        try {
            listXt = xt();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            listXt = null;
        }
        return ws.j(this.cw.ae(), this.cw.oq(), this.cw.tl(), this.m, this.vl, this.up, this.m.up(), listXt);
    }

    @Override // com.bytedance.msdk.api.r.j.g.xt
    public void up() {
        String strXt;
        long jCurrentTimeMillis;
        com.bytedance.msdk.api.r.j.g.xt xtVar = this.w;
        if (xtVar != null) {
            xtVar.up();
        }
        com.bytedance.msdk.core.tl.jy.j().ae(this.up);
        if (this.r != null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up, "show_listen") + "adSlotId：" + this.r.qa() + "，广告类型：" + com.bytedance.msdk.xt.j.j(this.r.pz()));
            com.bytedance.msdk.core.tl.qv.j().xt(this.up, this.r.qa());
        }
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            com.bytedance.msdk.core.cw.cw.j(cwVar.zz(), this.up, this.r.qa());
        }
        v();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strXt = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.up.m.j(this.r, this.m, 0, strXt, jCurrentTimeMillis, false);
        com.bytedance.msdk.core.xt.j.ae(this.m.v());
        com.bytedance.msdk.core.xt.j.cw(this.m.v());
        com.bytedance.msdk.core.g.r.j(1, this.m.v(), this.r.om(), this.r.t());
        com.bytedance.msdk.core.ae.cw.j(this.up, this.r);
    }

    protected void v() {
        if (this.r.ll() && com.bytedance.msdk.core.up.j.j.j().r(this.up, this.r.qa(), mi())) {
            com.bytedance.msdk.core.up.j.j.j().j(this.r.qa(), this.m, this.cw.p(), true, this.cw.h(), this.cw.wq(), this.tl.get());
        }
    }

    public void x() {
        this.xt = true;
    }

    private void cw(final com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.jy.3
            @Override // java.lang.Runnable
            public void run() {
                if (jy.this.w != null) {
                    jy.this.w.j(jVar);
                }
            }
        });
    }

    public void j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.api.r.qv qvVar, com.bytedance.msdk.api.r.j.g.cw cwVar) {
        j(xtVar);
        this.cw.j(qvVar);
        this.i = cwVar;
        this.g = this;
        this.cw.p().put("ad_load_timeout", Integer.valueOf(xtVar.i()));
        if (com.bytedance.msdk.core.xt.xt().l()) {
            com.bytedance.msdk.api.r.oq.j(new av() { // from class: com.bytedance.msdk.cw.r.jy.1
                @Override // com.bytedance.msdk.api.r.av
                public void j() {
                    jy.this.g();
                }
            });
        } else {
            g();
        }
    }

    public void j(com.bytedance.msdk.api.r.j.g.xt xtVar) {
        this.w = xtVar;
    }

    public void j(com.bytedance.msdk.api.r.j.g.r rVar) {
        this.mi = rVar;
    }

    public void j(final ViewGroup viewGroup) {
        final String[] strArr = new String[1];
        final boolean zLa = com.bytedance.msdk.core.xt.xt().la();
        if (zLa) {
            strArr[0] = mi.j();
        }
        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.jy.2
            @Override // java.lang.Runnable
            public void run() {
                jy.this.xt(viewGroup);
                if (zLa) {
                    jy jyVar = jy.this;
                    com.bytedance.msdk.up.m.j(jyVar.r, jyVar.m, strArr[0], 2);
                }
            }
        });
    }

    private void j(com.bytedance.msdk.xt.cw cwVar, ViewGroup viewGroup) {
        this.r = cwVar;
        if (this.xt) {
            cwVar.sf();
        }
        com.bytedance.msdk.api.r.j.xt xtVar = this.jy;
        if (xtVar != null) {
            this.r.j(xtVar);
        }
        com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar2 = this.ws;
        if (xtVar2 != null) {
            this.r.j(xtVar2);
        }
        this.cw.j(this.r);
        this.r.up(true);
        this.r.j(this.g);
        if (this.r.ll() && com.bytedance.msdk.core.up.j.j.j().r(this.up, this.r.qa(), mi())) {
            com.bytedance.msdk.xt.cw cwVar2 = this.r;
            com.bytedance.msdk.cw.tl.up.j(cwVar2, this.up, cwVar2.qa());
        }
        com.bytedance.msdk.core.up.j.j.j().j(this.cw.kt(), this.up, this.m, mi(), this.r);
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW) + "展示的广告类型：" + com.bytedance.msdk.xt.j.j(this.r.pz()) + ",slotId：" + this.r.qa() + ",slotType:" + this.r.xw());
        com.bytedance.msdk.core.tl.jy jyVarJ = com.bytedance.msdk.core.tl.jy.j();
        StringBuilder sb = new StringBuilder();
        sb.append(this.up);
        jyVarJ.xt(sb.toString());
        com.bytedance.msdk.core.tl.vl.j().xt(this.up, this.r.qa());
        this.r.j(viewGroup);
    }

    @Override // com.bytedance.msdk.cw.r.xt
    public void j() {
        if (this.r == null) {
            com.bytedance.msdk.core.up.j.j jVarJ = com.bytedance.msdk.core.up.j.j.j();
            List<com.bytedance.msdk.xt.cw> listKt = this.cw.kt();
            String str = this.up;
            com.bytedance.msdk.api.j.xt xtVar = this.m;
            jVarJ.j(listKt, str, xtVar, xtVar.up(), this.r);
        }
        super.j();
    }

    @Override // com.bytedance.msdk.api.r.j.g.xt
    public void j(@NonNull com.bytedance.msdk.api.j jVar) {
        String strXt;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strXt = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.up.m.j(this.r, this.m, jVar, 1, 0, strXt, jCurrentTimeMillis);
        cw(jVar);
    }

    @Override // com.bytedance.msdk.api.r.j.g.xt
    public void j(int i) {
        com.bytedance.msdk.api.r.j.g.xt xtVar = this.w;
        if (xtVar != null) {
            xtVar.j(1);
        }
        com.bytedance.msdk.core.up.xt.r.j().j(this.tl.get(), this.up, mi());
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void xt(@NonNull com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.api.r.j.g.cw cwVar = this.i;
        if (cwVar != null) {
            cwVar.j(jVar);
        }
    }

    @Override // com.bytedance.msdk.api.r.j.g.xt
    public void xt(int i) {
        com.bytedance.msdk.api.r.j.g.xt xtVar = this.w;
        if (xtVar != null) {
            xtVar.xt(i);
        }
        com.bytedance.msdk.core.up.xt.r.j().j(this.tl.get(), this.up, mi());
    }

    public void j(ViewGroup viewGroup, Activity activity) {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            cwVar.j(viewGroup, activity);
        }
    }
}
