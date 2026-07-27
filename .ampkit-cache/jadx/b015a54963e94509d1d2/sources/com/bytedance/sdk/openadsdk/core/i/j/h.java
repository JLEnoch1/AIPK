package com.bytedance.sdk.openadsdk.core.i.j;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class h extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private n j;

    public h(n nVar) {
        this.j = nVar;
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, n nVar) {
        iVar.j("sendEventCode", (com.bytedance.sdk.component.j.up<?, ?>) new h(nVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    @Nullable
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar;
        JSONObject jSONObject2 = new JSONObject();
        n nVar = this.j;
        if (nVar != null && (xtVar = (com.bytedance.sdk.openadsdk.i.cw.j.xt) com.bytedance.sdk.openadsdk.core.x.j(nVar.uv(), com.bytedance.sdk.openadsdk.i.cw.j.xt.class)) != null) {
            HashMap map = new HashMap();
            int iOptInt = jSONObject.optInt("event_code", -1);
            if (iOptInt >= 200) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("info");
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObjectOptJSONObject.opt(next));
                    }
                }
                xtVar.j(iOptInt, map);
            }
        }
        return jSONObject2;
    }
}
