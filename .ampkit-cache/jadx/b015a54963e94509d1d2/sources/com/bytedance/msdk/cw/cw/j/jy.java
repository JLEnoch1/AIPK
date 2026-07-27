package com.bytedance.msdk.cw.cw.j;

import android.text.TextUtils;
import com.bytedance.msdk.cw.cw.j.j;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class jy implements j {
    @Override // com.bytedance.msdk.cw.cw.j.j
    public void j(j.InterfaceC0242j interfaceC0242j) {
        com.bytedance.msdk.cw.m.j.xt xtVarJ = interfaceC0242j.j();
        com.bytedance.msdk.api.j.xt xtVarMi = xtVarJ.mi();
        String strJ = com.bytedance.msdk.core.az.j.j(xtVarMi.uf());
        if (!TextUtils.isEmpty(strJ)) {
            xtVarMi.r(2);
            com.bytedance.msdk.core.oq.xt xtVarJ2 = com.bytedance.msdk.core.az.j.j(xtVarJ.vl(), strJ);
            if (xtVarJ2 == null) {
                com.bytedance.msdk.up.m.j(xtVarJ.mi(), (String) null, !xtVarJ.v(), xtVarJ.wq().j, 81012, (Map<String, Object>) null);
                xtVarJ.j(new com.bytedance.msdk.api.xt.j(81012, com.bytedance.msdk.api.j.j(81012)));
                return;
            }
            xtVarJ.j(xtVarJ2);
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(xtVarJ2) + "测试工具加载广告........rit_id:" + xtVarMi.v() + " ,slot_id:" + strJ);
        }
        interfaceC0242j.j(interfaceC0242j.j());
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void xt(j.InterfaceC0242j interfaceC0242j) {
        interfaceC0242j.j((String) null);
    }
}
