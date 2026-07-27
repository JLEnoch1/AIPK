package com.bytedance.msdk.cw.cw.j;

import android.util.Pair;
import com.bytedance.msdk.cw.cw.j.j;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class m implements j {
    @Override // com.bytedance.msdk.cw.cw.j.j
    public void j(j.InterfaceC0242j interfaceC0242j) {
        com.bytedance.msdk.cw.m.j.xt xtVarJ = interfaceC0242j.j();
        String strV = xtVarJ.mi().v();
        com.bytedance.msdk.core.oq.xt xtVarVl = xtVarJ.vl();
        if (xtVarVl != null && xtVarVl.oq()) {
            if (!com.bytedance.msdk.core.tl.jy.j().tl(String.valueOf(strV))) {
                com.bytedance.msdk.j.up.cw.xt("TMe", "广告位 请求触发次数拦截............");
                Pair<String, String> pairM = com.bytedance.msdk.core.tl.jy.j().m(strV);
                com.bytedance.msdk.api.xt.xt xtVar = new com.bytedance.msdk.api.xt.xt(840041, com.bytedance.msdk.api.j.j(840041), pairM != null ? (String) pairM.second : "", pairM != null ? (String) pairM.first : "");
                j(xtVarJ, xtVar.j);
                xtVarJ.j(xtVar);
                return;
            }
            if (!com.bytedance.msdk.core.tl.jy.j().cw(String.valueOf(strV)) && !xtVarJ.v()) {
                com.bytedance.msdk.j.up.cw.xt("TMe", "广告位 请求触发时间间隔拦截............");
                com.bytedance.msdk.core.tl.g gVarUp = com.bytedance.msdk.core.tl.jy.j().up(String.valueOf(strV));
                String strJ = com.bytedance.msdk.api.j.j(840042);
                StringBuilder sb = new StringBuilder();
                sb.append(com.bytedance.msdk.core.tl.jy.j().j(strV));
                com.bytedance.msdk.api.xt.cw cwVar = new com.bytedance.msdk.api.xt.cw(840042, strJ, sb.toString(), gVarUp != null ? gVarUp.oq() : "");
                j(xtVarJ, cwVar.j);
                xtVarJ.j(cwVar);
                return;
            }
        }
        interfaceC0242j.j(interfaceC0242j.j());
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void xt(j.InterfaceC0242j interfaceC0242j) {
        interfaceC0242j.j((String) null);
    }

    private void j(com.bytedance.msdk.cw.m.j.xt xtVar, int i) {
        com.bytedance.msdk.up.m.j(xtVar.mi(), (String) null, !xtVar.v(), xtVar.wq().j, i, (Map<String, Object>) null);
    }
}
