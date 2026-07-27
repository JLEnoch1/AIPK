package com.bytedance.msdk.cw.cw.j;

import com.bytedance.msdk.core.up.xt.r;
import com.bytedance.msdk.cw.cw.j.j;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class tl implements j {
    private int j = 0;

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void xt(j.InterfaceC0242j interfaceC0242j) {
        interfaceC0242j.j((String) null);
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void j(j.InterfaceC0242j interfaceC0242j) {
        String strRn = interfaceC0242j.j().vl().rn();
        com.bytedance.msdk.api.j.xt xtVarMi = interfaceC0242j.j().mi();
        boolean zV = interfaceC0242j.j().v();
        if (com.bytedance.msdk.core.up.xt.r.j().cw(strRn, xtVarMi.up())) {
            boolean z = com.bytedance.msdk.core.up.xt.r.j().j(strRn) == null;
            if (!zV && !z && j(strRn, xtVarMi, interfaceC0242j.j())) {
                interfaceC0242j.j().cw(true);
                j(xtVarMi, strRn, interfaceC0242j.j().vl(), interfaceC0242j.j());
                return;
            }
            com.bytedance.msdk.core.up.xt.r.j().j(strRn, xtVarMi);
        }
        interfaceC0242j.j(interfaceC0242j.j());
    }

    private boolean j(String str, com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.cw.m.j.xt xtVar2) {
        List<com.bytedance.msdk.core.up.xt.ae> listR;
        com.bytedance.msdk.core.oq.xt xtVarVl = xtVar2.vl();
        if (com.bytedance.msdk.core.up.xt.r.j().j(str, xtVar, xtVarVl != null ? xtVarVl.hh() : null) && (listR = com.bytedance.msdk.core.up.xt.r.j().r(str)) != null && listR.size() > 0) {
            for (com.bytedance.msdk.core.up.xt.ae aeVar : listR) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(aeVar.j);
                xtVar2.j(arrayList);
            }
            if (xtVar2.ae().size() > 0 || xtVar2.oq().size() > 0 || xtVar2.tl().size() > 0) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(str) + "--==-- hit cache!!! -----");
                return true;
            }
        }
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(str) + "--==-- not hit cache!!! -----");
        return false;
    }

    private void j(com.bytedance.msdk.api.j.xt xtVar, String str, com.bytedance.msdk.core.oq.xt xtVar2, final com.bytedance.msdk.cw.m.j.xt xtVar3) {
        com.bytedance.msdk.api.j.xt xtVarXt = com.bytedance.msdk.core.up.xt.r.j().xt(str);
        if (xtVarXt != null) {
            xtVar.j(xtVarXt.j());
            xtVar.xt(xtVarXt.cw());
        }
        com.bytedance.msdk.core.up.xt.r.j().j(str, xtVar);
        com.bytedance.msdk.up.m.j(xtVar3.mi(), xtVar2.hh(), !xtVar3.v(), xtVar3.wq().j, 0, (Map<String, Object>) null);
        com.bytedance.msdk.xt.cw cwVar = null;
        com.bytedance.msdk.cw.tl.j.j(xtVar3, null, false);
        com.bytedance.msdk.core.up.xt.xt xtVarCw = com.bytedance.msdk.core.up.xt.r.j().cw(str);
        if (xtVarCw != null) {
            xtVar3.j(xtVarCw.r() != null ? xtVarCw.r().wq() : null);
            xtVar3.j(xtVarCw.cw());
        }
        final int iXt = com.bytedance.msdk.core.up.xt.r.j().xt(str, xtVar.up());
        if (iXt == 2) {
            this.j = 1;
            xtVar3.j(1);
            xtVar3.r();
            return;
        }
        if (iXt != 3 && iXt != 4) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==-- 预缓存reqType错误：reqType = ".concat(String.valueOf(iXt)));
            return;
        }
        if (xtVar.tl() == 1) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==-- 激励再得情况，不进行预缓存补充，直接对外给出回调");
            this.j = 2;
            xtVar3.j(2);
            xtVar3.r();
            return;
        }
        long jUp = com.bytedance.msdk.core.up.xt.r.up(str);
        long jCurrentTimeMillis = System.currentTimeMillis() - jUp;
        if (jUp != -1 && jCurrentTimeMillis < xtVar2.r()) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==-- 预缓存补充请求无需发起，时间间隔不够，interval：" + jCurrentTimeMillis + ", config interval: " + xtVar2.r());
            this.j = 3;
            xtVar3.j(3);
            xtVar3.r();
            return;
        }
        List<com.bytedance.msdk.xt.cw> listKt = xtVar3.kt();
        if (listKt != null && listKt.size() > 0) {
            cwVar = listKt.get(0);
        }
        com.bytedance.msdk.xt.cw cwVar2 = cwVar;
        final double dJ = j(str, xtVar.f());
        if (cwVar2 != null && !cwVar2.px() && cwVar2.t() < dJ) {
            com.bytedance.msdk.core.up.xt.r.j().j(xtVar3.getContext(), str, iXt, xtVar, cwVar2, new r.cw() { // from class: com.bytedance.msdk.cw.cw.j.tl.1
                @Override // com.bytedance.msdk.core.up.xt.r.cw
                public void j(String str2, boolean z, int i, List<com.bytedance.msdk.xt.cw> list) {
                    tl.this.j(str2, z, i, list, iXt, dJ, xtVar3);
                }
            });
            return;
        }
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==-- 预缓存补充请求无需发起，已经命中最优");
        this.j = 4;
        xtVar3.j(4);
        xtVar3.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, boolean z, int i, List<com.bytedance.msdk.xt.cw> list, int i2, double d, com.bytedance.msdk.cw.m.j.xt xtVar) {
        if (z) {
            if (i2 == 4) {
                com.bytedance.msdk.xt.cw cwVar = (list == null || list.size() <= 0) ? null : list.get(0);
                if (cwVar != null && cwVar.t() >= d) {
                    this.j = 6;
                } else {
                    this.j = 7;
                }
            } else if (i2 == 3) {
                this.j = 5;
            }
        } else if (i == 10003) {
            this.j = 9;
        } else if (i == 10086) {
            this.j = 8;
        }
        xtVar.j(this.j);
        xtVar.j(list);
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==-- 预缓存补充请求结束，对外给出回调");
        xtVar.r();
    }

    private double j(String str, int i) {
        com.bytedance.msdk.core.oq.xt xtVarJ = com.bytedance.msdk.ae.j.cw.j().j(str, i, 102);
        double dV = 0.0d;
        if (xtVarJ == null) {
            return 0.0d;
        }
        for (com.bytedance.msdk.core.oq.oq oqVar : xtVarJ.ol()) {
            if (oqVar.uf() && oqVar.v() > dV) {
                dV = oqVar.v();
            }
        }
        return dV;
    }
}
