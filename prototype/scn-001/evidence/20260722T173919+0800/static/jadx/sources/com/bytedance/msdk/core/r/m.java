package com.bytedance.msdk.core.r;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.msdk.core.jy.j;
import com.bytedance.msdk.core.oq.ae;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.oq.tl;
import com.bytedance.msdk.core.r.r;
import com.bytedance.msdk.tl.p;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m implements r {
    @Override // com.bytedance.msdk.core.r.r
    public void j(Map<String, com.bytedance.msdk.cw.j.j> map, Context context, final cw cwVar, @NonNull final r.j jVar) {
        if (cwVar != null && cwVar.j != null && cwVar.r != null && !p.j(cwVar.xt)) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(cwVar.j.v()) + "开启server bidding网络请求......：");
            com.bytedance.msdk.up.m.j(cwVar.j, (JSONObject) null);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final int[] iArr = {4};
            com.bytedance.msdk.core.jy.j.j().j(map, context, cwVar.j, cwVar.xt, cwVar.cw, cwVar.r, cwVar.up, cwVar.m, new j.InterfaceC0236j() { // from class: com.bytedance.msdk.core.r.m.1
                @Override // com.bytedance.msdk.core.jy.j.InterfaceC0236j
                public void j(ae aeVar) {
                    m mVar = m.this;
                    long j = jCurrentTimeMillis;
                    cw cwVar2 = cwVar;
                    mVar.j(j, cwVar2.j, cwVar2.r, iArr[0], aeVar, jVar);
                }

                @Override // com.bytedance.msdk.core.jy.j.InterfaceC0236j
                public void j(com.bytedance.msdk.api.j jVar2) {
                    m.this.j(jCurrentTimeMillis, iArr[0], jVar2, cwVar.j, jVar);
                }
            });
            return;
        }
        jVar.j(null);
    }

    public void j(String str, final long j, final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.core.oq.xt xtVar2, @NonNull final r.j jVar) {
        com.bytedance.msdk.core.jy.j.j().j(str, new j.InterfaceC0236j() { // from class: com.bytedance.msdk.core.r.m.2
            @Override // com.bytedance.msdk.core.jy.j.InterfaceC0236j
            public void j(ae aeVar) {
                m.this.j(j, xtVar, xtVar2, 4, aeVar, jVar);
            }

            @Override // com.bytedance.msdk.core.jy.j.InterfaceC0236j
            public void j(com.bytedance.msdk.api.j jVar2) {
                m.this.j(j, 4, jVar2, xtVar, jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.core.oq.xt xtVar2, int i, ae aeVar, r.j jVar) {
        int i2;
        xt xtVar3;
        int i3;
        oq oqVarM;
        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVar.v()) + "server bidding网络请求响返回.............");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (xtVar2 != null && aeVar != null && !p.j(aeVar.r())) {
            List<tl> listR = aeVar.r();
            xtVar3 = new xt();
            xtVar3.vl = aeVar.j();
            xtVar3.jy = aeVar.xt();
            xtVar3.ws = aeVar.cw();
            xtVar3.qv = aeVar.ae();
            xtVar3.g = listR.size();
            xtVar3.j = aeVar.g();
            xtVar3.oq = xtVar2.m();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            sb.append("winners : {");
            for (tl tlVar : listR) {
                if (tlVar != null && (oqVarM = xtVar2.m(tlVar.ae())) != null) {
                    oq oqVarUp = oqVarM.up();
                    sb.append(" [ AdnName:" + oqVarUp.az() + ",slotId:" + oqVarUp.w() + ",loadSort:" + oqVarUp.x() + ",showSort:" + oqVarUp.ch() + "] ");
                    oqVarUp.j(tlVar);
                    arrayList.add(oqVarUp);
                }
            }
            sb.append("}");
            if (p.j(arrayList)) {
                i2 = p.j(aeVar.g()) ? i : 2;
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVar.v()) + "server bidding网络请求响应失败......：数据有返回，但没有返回winner数据......");
            } else {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVar.v()) + "server bidding网络请求响应成功......：" + sb.toString());
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList.addAll(arrayList);
                List<oq> listJ = j(aeVar.g(), xtVar2, xtVar3);
                if (listJ != null && listJ.size() > 0) {
                    com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVar.v()) + "server bidding网络请求响应成功......waterfall+server bidding物料......");
                    copyOnWriteArrayList.addAll(listJ);
                    i3 = 1;
                } else {
                    com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVar.v()) + "server bidding网络请求响应成功......server bidding物料......");
                    i3 = 3;
                }
                xtVar3.xt = copyOnWriteArrayList;
                i2 = i3;
            }
        } else {
            i2 = (aeVar == null || p.j(aeVar.g())) ? i : 2;
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVar.v()) + "server bidding网络请求响应失败......没有返回serverBiddingModel相关数据");
            xtVar3 = null;
        }
        if (aeVar != null) {
            String strM = aeVar.m();
            if (!TextUtils.isEmpty(strM)) {
                if (xtVar3 == null) {
                    xtVar3 = new xt();
                }
                xtVar3.r = strM;
            }
            if (aeVar.tl()) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVar.v()) + "server bidding发现config过期了，需要重新拉取配置......：");
                if (xtVar3 == null) {
                    xtVar3 = new xt();
                }
                xtVar3.cw = true;
            }
            if (!p.j(aeVar.up())) {
                if (xtVar3 == null) {
                    xtVar3 = new xt();
                }
                xtVar3.up = aeVar.up();
            }
        }
        if (xtVar3 == null) {
            xtVar3 = new xt();
        }
        xtVar3.m = i2;
        xtVar3.ae = jCurrentTimeMillis;
        if (jVar != null) {
            jVar.j(xtVar3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j, int i, com.bytedance.msdk.api.j jVar, com.bytedance.msdk.api.j.xt xtVar, r.j jVar2) {
        int i2 = (jVar == null || jVar.j != -1) ? 5 : 4;
        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVar.v()) + "server bidding网络请求响应失败......onFail  result:" + i2);
        xt xtVar2 = new xt();
        xtVar2.m = i2;
        xtVar2.ae = System.currentTimeMillis() - j;
        xtVar2.tl = jVar;
        if (jVar2 != null) {
            jVar2.j(xtVar2);
        }
    }

    private List<oq> j(List<oq> list, com.bytedance.msdk.core.oq.xt xtVar, xt xtVar2) {
        List<oq> listOl;
        if (list == null || list.size() == 0 || xtVar == null) {
            return null;
        }
        boolean zBooleanValue = xtVar.up().get("serverBidding_timeout") instanceof Boolean ? ((Boolean) xtVar.up().get("serverBidding_timeout")).booleanValue() : false;
        if (xtVar.m() == 4 && !zBooleanValue) {
            com.bytedance.msdk.core.oq.xt xtVarJ = com.bytedance.msdk.ae.j.cw.j().j(xtVar.rn(), xtVar.wq(), 102);
            if (xtVarJ == null) {
                return null;
            }
            listOl = com.bytedance.msdk.core.g.cw.j(xtVarJ, xtVarJ.rn(), xtVar2 == null ? 0.0d : xtVar2.vl, xtVar2 != null ? xtVar2.ws : 0.0d);
            xtVar.up().putAll(xtVarJ.up());
        } else {
            listOl = xtVar.ol();
        }
        if (listOl != null && listOl.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (oq oqVar : listOl) {
                Iterator<oq> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        oq next = it.next();
                        if (oqVar != null && next != null && oqVar.mi() == 0 && !TextUtils.isEmpty(oqVar.w()) && oqVar.w().equals(next.w())) {
                            arrayList.add(oqVar);
                            break;
                        }
                    }
                }
            }
            return arrayList;
        }
        return null;
    }
}
