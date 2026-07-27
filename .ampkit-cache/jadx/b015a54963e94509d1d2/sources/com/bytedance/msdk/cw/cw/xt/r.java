package com.bytedance.msdk.cw.cw.xt;

import android.util.Pair;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.tl.g;
import com.bytedance.msdk.core.tl.qv;
import com.bytedance.msdk.core.tl.vl;
import com.bytedance.msdk.core.tl.ws;
import com.bytedance.msdk.cw.cw.xt.j;

/* JADX INFO: loaded from: classes2.dex */
public class r implements j {
    @Override // com.bytedance.msdk.cw.cw.xt.j
    public void j(j.InterfaceC0243j interfaceC0243j) {
        com.bytedance.msdk.api.j jVar;
        com.bytedance.msdk.cw.m.xt.xt xtVarJ = interfaceC0243j.j();
        com.bytedance.msdk.cw.m.j.xt xtVarXt = interfaceC0243j.xt();
        oq oqVarTl = xtVarJ.tl();
        String strV = xtVarXt.mi().v();
        if (oqVarTl != null) {
            if (oqVarTl.r() && !qv.j().cw(strV, oqVarTl.w())) {
                com.bytedance.msdk.j.up.cw.xt("TMe", "adn 请求触发次数拦截............");
                Pair<String, String> pairJ = qv.j().j(strV, oqVarTl.w());
                com.bytedance.msdk.api.j xtVar = pairJ != null ? new com.bytedance.msdk.api.xt.xt(41041, com.bytedance.msdk.api.j.j(41041), (String) pairJ.second, (String) pairJ.first) : new com.bytedance.msdk.api.j(41041, com.bytedance.msdk.api.j.j(41041));
                com.bytedance.msdk.up.m.j(oqVarTl, xtVarXt.mi(), com.bytedance.msdk.core.up.j.j.j().j(oqVarTl.w()), xtVarJ.up(), 2, xtVarJ.cw(), xtVarJ.ae(), xtVarJ.m(), xtVar, -1L, xtVarXt.wq().up, false);
                com.bytedance.msdk.up.m.j(xtVar, xtVarXt.mi(), oqVarTl, xtVarJ.cw(), xtVarJ.ae(), xtVarJ.m(), com.bytedance.msdk.core.up.j.j.j().j(oqVarTl.w()), 0L, (String) null, (String) null, (String) null, 0L);
                xtVarJ.j(xtVar, oqVarTl);
                return;
            }
            if (oqVarTl.r() && !vl.j().cw(strV, oqVarTl.w())) {
                com.bytedance.msdk.j.up.cw.xt("TMe", "adn 请求触发时间间隔拦截............");
                g gVarR = vl.j().r(strV, oqVarTl.w());
                if (gVarR != null) {
                    String strJ = com.bytedance.msdk.api.j.j(41042);
                    StringBuilder sb = new StringBuilder();
                    sb.append(vl.j().j(strV, oqVarTl.w()));
                    jVar = new com.bytedance.msdk.api.xt.cw(41042, strJ, sb.toString(), gVarR.oq());
                } else {
                    jVar = new com.bytedance.msdk.api.j(41042, com.bytedance.msdk.api.j.j(41042));
                }
                com.bytedance.msdk.api.j jVar2 = jVar;
                com.bytedance.msdk.up.m.j(oqVarTl, xtVarXt.mi(), com.bytedance.msdk.core.up.j.j.j().j(oqVarTl.w()), xtVarJ.up(), 2, xtVarJ.cw(), xtVarJ.ae(), xtVarJ.m(), jVar2, -1L, xtVarXt.wq().up, false);
                com.bytedance.msdk.up.m.j(jVar2, xtVarXt.mi(), oqVarTl, xtVarJ.cw(), xtVarJ.ae(), xtVarJ.m(), com.bytedance.msdk.core.up.j.j.j().j(oqVarTl.w()), 0L, (String) null, (String) null, (String) null, 0L);
                xtVarJ.j(jVar2, oqVarTl);
                return;
            }
            if (ws.j().j(strV, oqVarTl.i())) {
                com.bytedance.msdk.api.j jVarJ = ws.j().j(strV, oqVarTl.az(), oqVarTl.w());
                if (jVarJ != null) {
                    com.bytedance.msdk.j.up.cw.xt("TMe", "adn 请求触发了rit级别的错误码拦截............");
                    com.bytedance.msdk.up.m.j(oqVarTl, xtVarXt.mi(), com.bytedance.msdk.core.up.j.j.j().j(oqVarTl.w()), xtVarJ.up(), 2, xtVarJ.cw(), xtVarJ.ae(), xtVarJ.m(), jVarJ, -1L, xtVarXt.wq().up, false);
                    com.bytedance.msdk.up.m.j(jVarJ, xtVarXt.mi(), oqVarTl, xtVarJ.cw(), xtVarJ.ae(), xtVarJ.m(), com.bytedance.msdk.core.up.j.j.j().j(oqVarTl.w()), 0L, (String) null, (String) null, (String) null, 0L);
                    xtVarJ.j(jVarJ, oqVarTl);
                    return;
                }
            } else {
                com.bytedance.msdk.api.j jVarJ2 = com.bytedance.msdk.core.tl.cw.j().j(oqVarTl.az(), oqVarTl.w());
                if (jVarJ2 != null) {
                    com.bytedance.msdk.j.up.cw.xt("TMe", "adn 请求触发了错误码拦截............");
                    com.bytedance.msdk.up.m.j(oqVarTl, xtVarXt.mi(), com.bytedance.msdk.core.up.j.j.j().j(oqVarTl.w()), xtVarJ.up(), 2, xtVarJ.cw(), xtVarJ.ae(), xtVarJ.m(), jVarJ2, -1L, xtVarXt.wq().up, false);
                    com.bytedance.msdk.up.m.j(jVarJ2, xtVarXt.mi(), oqVarTl, xtVarJ.cw(), xtVarJ.ae(), xtVarJ.m(), com.bytedance.msdk.core.up.j.j.j().j(oqVarTl.w()), 0L, (String) null, (String) null, (String) null, 0L);
                    xtVarJ.j(jVarJ2, oqVarTl);
                    return;
                }
            }
        }
        interfaceC0243j.j(this);
    }
}
