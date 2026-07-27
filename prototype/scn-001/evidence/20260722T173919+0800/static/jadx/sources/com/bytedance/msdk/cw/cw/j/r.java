package com.bytedance.msdk.cw.cw.j;

import com.bytedance.msdk.cw.cw.j.j;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r implements j {
    @Override // com.bytedance.msdk.cw.cw.j.j
    public void j(j.InterfaceC0242j interfaceC0242j) {
        com.bytedance.msdk.cw.m.j.xt xtVarJ = interfaceC0242j.j();
        xtVarJ.jy().j(0);
        int iCw = xtVarJ.mi().cw();
        List<com.bytedance.msdk.core.oq.oq> list = xtVarJ.vl().ch().get(0);
        JSONObject jSONObject = new JSONObject();
        String strJ = com.bytedance.msdk.core.jy.j.j().j(xtVarJ.tj(), xtVarJ.getContext(), xtVarJ.mi(), list, xtVarJ.vl(), iCw, !xtVarJ.v(), jSONObject);
        com.bytedance.msdk.up.m.j(xtVarJ.mi(), jSONObject);
        xtVarJ.j(strJ);
    }

    @Override // com.bytedance.msdk.cw.cw.j.j
    public void xt(j.InterfaceC0242j interfaceC0242j) {
        interfaceC0242j.j((String) null);
    }
}
