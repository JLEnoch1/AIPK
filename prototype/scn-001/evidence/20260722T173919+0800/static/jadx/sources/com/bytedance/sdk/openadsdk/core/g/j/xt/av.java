package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class av implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = "material_meta")
    private n cw;

    @com.bytedance.sdk.component.qv.xt.j(j = "type")
    private String j;

    @com.bytedance.sdk.component.qv.xt.j(j = MediationConstant.EXTRA_LOG_EXTRA)
    private String xt;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        if (!j()) {
            com.bytedance.sdk.component.utils.vl.r("UChain_ReportStatsAction", "ifHasAllRequiredParam = false");
            jVar.xt(map2);
            return false;
        }
        final JSONObject jSONObjectJ = j(map);
        final int iTl = uf.tl(this.cw);
        com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.av.1
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(av.this.j).tl(av.this.xt).j(iTl).xt(jSONObjectJ.toString());
            }
        }, this.j);
        jVar.j(map2);
        return true;
    }

    private JSONObject j(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            HashSet hashSet = new HashSet();
            hashSet.add("type");
            hashSet.add(MediationConstant.EXTRA_LOG_EXTRA);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!hashSet.contains(entry.getKey())) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private boolean j() {
        return (TextUtils.isEmpty(this.j) || TextUtils.isEmpty(this.xt)) ? false : true;
    }
}
