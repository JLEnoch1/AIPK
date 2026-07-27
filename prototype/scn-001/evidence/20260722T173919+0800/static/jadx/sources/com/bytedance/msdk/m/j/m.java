package com.bytedance.msdk.m.j;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class m extends r {
    private String j;

    public m() {
        super(null);
        com.bytedance.msdk.core.oq.j jVarAe = ae();
        if (jVarAe != null) {
            this.j = jVarAe.j();
        }
    }

    @Override // com.bytedance.msdk.m.j.cw
    protected String cw() {
        if (!TextUtils.isEmpty(this.j)) {
            return "";
        }
        com.bytedance.msdk.core.oq.j jVarAe = ae();
        if (jVarAe != null) {
            this.j = jVarAe.j();
        }
        return TextUtils.isEmpty(this.j) ? "appId为空" : "";
    }

    @Override // com.bytedance.msdk.m.j.cw
    protected Map<String, Object> j() {
        HashMap map = new HashMap();
        map.put("app_id", this.j);
        return map;
    }

    @Override // com.bytedance.msdk.m.j.cw
    protected String xt() {
        return MediationConstant.ADN_KLEVIN;
    }

    public m(com.bytedance.msdk.api.r.qv qvVar) {
        super(qvVar);
        if (qvVar != null) {
            this.j = qvVar.cw();
        }
    }
}
