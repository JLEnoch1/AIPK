package com.bytedance.msdk.m.j;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class tl extends r {
    private String j;
    private String xt;

    public tl() {
        super(null);
        com.bytedance.msdk.core.oq.j jVarAe = ae();
        if (jVarAe != null) {
            this.j = jVarAe.j();
            this.xt = jVarAe.xt();
        }
    }

    @Override // com.bytedance.msdk.m.j.cw
    protected String cw() {
        if (!TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.xt)) {
            return "";
        }
        com.bytedance.msdk.core.oq.j jVarAe = ae();
        if (jVarAe != null) {
            this.j = jVarAe.j();
            this.xt = jVarAe.xt();
        }
        return (TextUtils.isEmpty(this.j) || TextUtils.isEmpty(this.xt)) ? "appId为空或appKey为空" : "";
    }

    @Override // com.bytedance.msdk.m.j.cw
    protected Map<String, Object> j() {
        HashMap map = new HashMap();
        map.put("app_id", this.j);
        map.put("app_key", this.xt);
        return map;
    }

    @Override // com.bytedance.msdk.m.j.cw
    protected String xt() {
        return MediationConstant.ADN_MINTEGRAL;
    }

    public tl(com.bytedance.msdk.api.r.qv qvVar) {
        super(qvVar);
        if (qvVar != null) {
            this.j = qvVar.cw();
            this.xt = qvVar.r();
        }
    }
}
