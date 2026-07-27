package com.bytedance.sdk.openadsdk.core.i.j;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.tj.c;
import com.bytedance.sdk.openadsdk.core.tj.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class az extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private n j;

    public az(n nVar) {
        this.j = nVar;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, n nVar) {
        iVar.j("getLiveSaasAuthStatus", (com.bytedance.sdk.component.j.up<?, ?>) new az(nVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.j.m mVar) throws Exception {
        c cVarJ;
        n nVar;
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.sdk.openadsdk.core.tj.i iVar = null;
        if (jSONObject != null) {
            try {
                cVarJ = c.j(jSONObject.optJSONObject("live_info"));
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("deep_link");
                if (jSONObjectOptJSONObject != null) {
                    iVar = new com.bytedance.sdk.openadsdk.core.tj.i(jSONObjectOptJSONObject);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.r("glsas", "method:" + th.getMessage());
            }
        } else {
            cVarJ = null;
        }
        if (iVar == null && (nVar = this.j) != null) {
            iVar = nVar.m125if();
        }
        if (cVarJ == null) {
            cVarJ = this.j.yx();
        }
        boolean z = true;
        jSONObject2.put("has_live_silent_auth", cVarJ != null && cVarJ.cw());
        jSONObject2.put("has_install_douyin", com.bytedance.sdk.openadsdk.core.live.up.j.j(iVar));
        jSONObject2.put("has_live_authed", com.bytedance.sdk.openadsdk.core.live.xt.j().up() == 2);
        boolean z2 = cVarJ != null && cVarJ.r();
        if (z2) {
            if (com.bytedance.sdk.openadsdk.core.live.xt.j().cw() != 2) {
                z = false;
            }
            z2 = z;
        }
        jSONObject2.put("has_playable_auth_switch", z2);
        JSONObject jSONObject3 = new JSONObject();
        if (cVarJ != null) {
            jSONObject3.put("aweme_agreements", cVarJ.up());
            jSONObject3.put("aweme_privacy", cVarJ.m());
        }
        jSONObject2.put("aweme_auth_protocol", jSONObject3);
        return jSONObject2;
    }
}
