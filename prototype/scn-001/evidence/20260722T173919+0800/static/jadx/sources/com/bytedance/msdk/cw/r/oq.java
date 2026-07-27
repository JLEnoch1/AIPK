package com.bytedance.msdk.cw.r;

import android.app.Activity;
import android.content.Context;
import com.bytedance.msdk.tl.ws;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public abstract class oq extends xt {
    protected boolean i;
    private Object j;
    protected com.bytedance.msdk.j.xt.m mi;
    protected boolean w;

    public interface j {
        void j();
    }

    public oq(Context context) {
        super(context);
        this.i = false;
        this.w = false;
        this.j = null;
    }

    private boolean r(com.bytedance.msdk.xt.cw cwVar) {
        return !cwVar.dj() || cwVar.x() == 1;
    }

    private boolean xt(com.bytedance.msdk.xt.cw cwVar, Activity activity, Object obj, String str) {
        if (!cwVar.wq(this.up) || cwVar.qb()) {
            return false;
        }
        if (!tj()) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.xt(this.up, cwVar.qa()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + com.bytedance.msdk.xt.j.j(cwVar.pz()) + ",isReady()：" + cwVar.wq(this.up));
            j(cwVar, activity, obj, str);
            return true;
        }
        if (!r(cwVar) || com.bytedance.msdk.core.admanager.j.j(cwVar.ff(), cwVar.om(), cwVar.rh())) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播中，不能轮播的自定义adn跳过");
            return false;
        }
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.xt(this.up, cwVar.qa()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + com.bytedance.msdk.xt.j.j(cwVar.pz()) + ",isReady()：" + cwVar.wq(this.up));
        j(cwVar, activity, obj, str);
        return true;
    }

    public boolean a() {
        List<com.bytedance.msdk.core.oq.oq> listXt;
        try {
            listXt = xt();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            listXt = null;
        }
        return ws.j(this.cw.ae(), this.cw.oq(), this.cw.tl(), this.m, this.vl, this.up, this.m.up(), listXt);
    }

    public boolean ch() {
        return this.i;
    }

    public void cw(final com.bytedance.msdk.xt.cw cwVar) {
        if (this.m.sm()) {
            return;
        }
        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.oq.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.xt.cw cwVar2 = cwVar;
                if (cwVar2 == null || !cwVar2.lx() || !cwVar.fp() || (oq.this.r instanceof com.bytedance.msdk.api.r.j.xt.xt)) {
                    return;
                }
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.xt(oq.this.up, cwVar.qa()) + "在show时触发了预加载【" + cwVar.ff() + "】, loadSort: " + cwVar.wi() + ", showSort: " + cwVar.d());
                oq.this.w = true;
                com.bytedance.msdk.core.up.xt.r rVarJ = com.bytedance.msdk.core.up.xt.r.j();
                Context context = oq.this.tl.get();
                oq oqVar = oq.this;
                rVarJ.xt(context, oqVar.up, oqVar.m.up());
            }
        });
    }

    public void s() {
        com.bytedance.msdk.xt.cw cwVar;
        if (this.m.sm() || (cwVar = this.r) == null || cwVar.pz() == 4) {
            return;
        }
        com.bytedance.msdk.core.up.xt.r.j().j(this.tl.get(), this.up, this.m.up());
    }

    protected boolean tj() {
        return false;
    }

    public void j(boolean z) {
        this.i = z;
    }

    private boolean cw(com.bytedance.msdk.xt.cw cwVar, Activity activity, Object obj, String str) {
        if (!cwVar.wq(this.up) || cwVar.qb()) {
            return false;
        }
        if (tj()) {
            if (r(cwVar) && !com.bytedance.msdk.core.admanager.j.j(cwVar.ff(), cwVar.om(), cwVar.rh())) {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.xt(this.up, cwVar.qa()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + com.bytedance.msdk.xt.j.j(cwVar.pz()) + ",isReady()：" + cwVar.wq(this.up));
                xt(cwVar);
                j(cwVar, activity, obj, str);
                return true;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- cache 插全屏轮播中，不能轮播的自定义adn跳过");
            return false;
        }
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.xt(this.up, cwVar.qa()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + com.bytedance.msdk.xt.j.j(cwVar.pz()) + ",isReady()：" + cwVar.wq(this.up));
        xt(cwVar);
        j(cwVar, activity, obj, str);
        return true;
    }

    public void j(com.bytedance.msdk.cw.m.j.xt xtVar) {
        boolean z;
        com.bytedance.msdk.core.oq.xt xtVar2;
        if (this.r.om() == 10 || this.r.om() == 8 || this.r.om() == 7) {
            boolean z2 = (this.r.lx() && this.r.fp() && com.bytedance.msdk.core.up.xt.r.j().cw(this.up, this.m.up())) ? false : true;
            com.bytedance.msdk.api.j.xt xtVar3 = this.m;
            z = this.r.pz() == 4 ? false : (xtVar3 == null || !(xtVar3.f() == 10 || this.m.f() == 8) || (xtVar2 = this.ae) == null || xtVar2.jy() == 0) ? z2 : true;
        } else {
            z = true;
        }
        if (this.r.ll() && com.bytedance.msdk.core.up.j.j.j().r(this.up, this.r.qa(), this.m.up())) {
            com.bytedance.msdk.core.up.j.j.j().j(this.r.qa(), this.m, xtVar != null ? xtVar.p() : null, z, xtVar != null ? xtVar.h() : null, (com.bytedance.msdk.core.oq.g) null, this.tl.get());
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt
    public void j() {
        super.j();
        this.mi = null;
    }

    public void j(Activity activity, Object obj, String str, j jVar) {
        List<com.bytedance.msdk.core.oq.oq> listXt = null;
        if (!tj()) {
            com.bytedance.msdk.up.m.j(this.m);
            if (this.vl) {
                com.bytedance.msdk.up.m.j((List<com.bytedance.msdk.xt.cw>) null, this.m, 0);
                if (jVar != null) {
                    jVar.j();
                    return;
                }
                return;
            }
        }
        int iXt = xt.xt(this.up);
        if (iXt != 0) {
            com.bytedance.msdk.up.m.j((List<com.bytedance.msdk.xt.cw>) null, this.m, iXt);
            if (jVar != null) {
                jVar.j();
                return;
            }
            return;
        }
        boolean zJy = jy();
        List<com.bytedance.msdk.xt.cw> listKt = this.cw.kt();
        try {
            listXt = xt();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        List<com.bytedance.msdk.core.oq.oq> list = listXt;
        if (list == null || list.size() <= 0 || !j(list, listKt, zJy, activity, obj, str)) {
            if (listKt != null && listKt.size() > 0) {
                for (com.bytedance.msdk.xt.cw cwVar : listKt) {
                    if (cwVar != null && (!zJy || cwVar.fp())) {
                        if (xt(cwVar, activity, obj, str)) {
                            return;
                        }
                    }
                }
                if (zJy && this.r == null) {
                    for (com.bytedance.msdk.xt.cw cwVar2 : listKt) {
                        if (cwVar2 != null && xt(cwVar2, activity, obj, str)) {
                            return;
                        }
                    }
                }
            }
            com.bytedance.msdk.up.m.j(listKt, this.m, 0);
            if (jVar != null) {
                jVar.j();
            }
        }
    }

    public void j(com.bytedance.msdk.xt.cw cwVar, final Activity activity, final Object obj, final String str) {
        this.r = cwVar;
        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.oq.2
            @Override // java.lang.Runnable
            public void run() {
                oq oqVar = oq.this;
                if (oqVar.r != null) {
                    if (oqVar.j != null) {
                        oq oqVar2 = oq.this;
                        oqVar2.r.j(oqVar2.j);
                    }
                    oq oqVar3 = oq.this;
                    com.bytedance.msdk.api.r.j.xt xtVar = oqVar3.jy;
                    if (xtVar != null) {
                        oqVar3.r.j(xtVar);
                    }
                    oq oqVar4 = oq.this;
                    com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar2 = oqVar4.ws;
                    if (xtVar2 != null) {
                        oqVar4.r.j(xtVar2);
                    }
                    oq oqVar5 = oq.this;
                    oqVar5.cw.j(oqVar5.r);
                    oq.this.r.up(true);
                    oq oqVar6 = oq.this;
                    oqVar6.r.j(oqVar6.g);
                    oq oqVar7 = oq.this;
                    oqVar7.r.xt(oqVar7.mi);
                    if (oq.this.r.ll()) {
                        com.bytedance.msdk.core.up.j.j jVarJ = com.bytedance.msdk.core.up.j.j.j();
                        oq oqVar8 = oq.this;
                        if (jVarJ.r(oqVar8.up, oqVar8.r.qa(), oq.this.mi())) {
                            oq oqVar9 = oq.this;
                            com.bytedance.msdk.xt.cw cwVar2 = oqVar9.r;
                            com.bytedance.msdk.cw.tl.up.j(cwVar2, oqVar9.up, cwVar2.qa());
                        }
                    }
                    List<com.bytedance.msdk.xt.cw> listKt = oq.this.cw.kt();
                    com.bytedance.msdk.core.up.j.j jVarJ2 = com.bytedance.msdk.core.up.j.j.j();
                    oq oqVar10 = oq.this;
                    String str2 = oqVar10.up;
                    com.bytedance.msdk.api.j.xt xtVar3 = oqVar10.m;
                    jVarJ2.j(listKt, str2, xtVar3, xtVar3.up(), oq.this.r);
                    StringBuilder sb = new StringBuilder();
                    sb.append(com.bytedance.msdk.j.up.up.j(oq.this.up, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW));
                    sb.append("展示的广告类型：");
                    sb.append(com.bytedance.msdk.xt.j.j(oq.this.r.pz()));
                    sb.append(",slotId：");
                    sb.append(oq.this.r.qa());
                    sb.append(",slotType:");
                    sb.append(oq.this.r.xw());
                    sb.append(",isReady()：");
                    oq oqVar11 = oq.this;
                    sb.append(oqVar11.r.wq(oqVar11.up));
                    sb.append("，是否为缓存广告:");
                    sb.append(oq.this.r.fp());
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, sb.toString());
                    oq.this.r.j(activity, obj, str);
                    com.bytedance.msdk.core.tl.jy.j().xt(oq.this.up);
                    com.bytedance.msdk.core.tl.vl vlVarJ = com.bytedance.msdk.core.tl.vl.j();
                    oq oqVar12 = oq.this;
                    vlVarJ.xt(oqVar12.up, oqVar12.r.qa());
                    oq.this.vl = true;
                    if (oq.this.r != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(oq.this.r);
                        if (oq.this.m.f() == 7 || oq.this.m.f() == 10) {
                            com.bytedance.msdk.cw.up.j jVarJ3 = com.bytedance.msdk.cw.up.j.j();
                            com.bytedance.msdk.api.j.xt xtVar4 = oq.this.m;
                            jVarJ3.j(xtVar4, com.bytedance.msdk.cw.up.j.j(xtVar4, arrayList, listKt));
                        }
                        oq.this.j((List<com.bytedance.msdk.xt.cw>) arrayList);
                    }
                    oq oqVar13 = oq.this;
                    com.bytedance.msdk.up.m.j(oqVar13.r, oqVar13.m, false, oqVar13.tj() ? 1 : 0);
                }
            }
        });
    }

    private boolean j(List<com.bytedance.msdk.core.oq.oq> list, List<com.bytedance.msdk.xt.cw> list2, boolean z, Activity activity, Object obj, String str) {
        com.bytedance.msdk.xt.cw cwVar;
        com.bytedance.msdk.xt.cw cwVar2;
        HashMap<String, com.bytedance.msdk.xt.cw> mapXt = xt(list2);
        for (com.bytedance.msdk.core.oq.oq oqVar : list) {
            if (oqVar != null) {
                String strW = oqVar.w();
                com.bytedance.msdk.xt.cw cwVar3 = mapXt.get(strW);
                if (cwVar3 != null) {
                    if (z) {
                        if (cwVar3.fp() && xt(cwVar3, activity, obj, str)) {
                            return true;
                        }
                    } else if (xt(cwVar3, activity, obj, str)) {
                        return true;
                    }
                }
                if (oqVar.kt() && com.bytedance.msdk.core.up.j.j.j().r(this.up, strW, this.m.up()) && com.bytedance.msdk.core.up.j.j.j().j(strW, this.m, false) == 3) {
                    com.bytedance.msdk.core.up.j.j jVarJ = com.bytedance.msdk.core.up.j.j.j();
                    com.bytedance.msdk.api.j.xt xtVar = this.m;
                    List<com.bytedance.msdk.core.up.xt.ae> listJ = jVarJ.j(strW, xtVar, xtVar.up());
                    if (listJ != null && listJ.size() > 0 && (cwVar2 = listJ.get(0).j) != null) {
                        if (z) {
                            if (cwVar2.fp() && cw(cwVar2, activity, obj, str)) {
                                return true;
                            }
                        } else if (cw(cwVar2, activity, obj, str)) {
                            return true;
                        }
                    }
                }
            }
        }
        if (z && this.r == null) {
            for (com.bytedance.msdk.core.oq.oq oqVar2 : list) {
                if (oqVar2 != null) {
                    String strW2 = oqVar2.w();
                    com.bytedance.msdk.xt.cw cwVar4 = mapXt.get(strW2);
                    if (cwVar4 != null && xt(cwVar4, activity, obj, str)) {
                        return true;
                    }
                    if (oqVar2.kt() && com.bytedance.msdk.core.up.j.j.j().r(this.up, strW2, this.m.up()) && com.bytedance.msdk.core.up.j.j.j().j(strW2, this.m, false) == 3) {
                        com.bytedance.msdk.core.up.j.j jVarJ2 = com.bytedance.msdk.core.up.j.j.j();
                        com.bytedance.msdk.api.j.xt xtVar2 = this.m;
                        List<com.bytedance.msdk.core.up.xt.ae> listJ2 = jVarJ2.j(strW2, xtVar2, xtVar2.up());
                        if (listJ2 != null && listJ2.size() > 0 && (cwVar = listJ2.get(0).j) != null && cw(cwVar, activity, obj, str)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void j(Object obj) {
        this.j = obj;
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            cwVar.j(obj);
        }
    }
}
