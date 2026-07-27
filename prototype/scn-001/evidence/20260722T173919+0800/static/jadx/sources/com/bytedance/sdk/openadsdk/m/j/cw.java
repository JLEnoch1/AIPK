package com.bytedance.sdk.openadsdk.m.j;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements xt {
    xt j;

    @Override // com.bytedance.sdk.openadsdk.m.j.xt
    public void j(JSONObject jSONObject) throws JSONException {
        xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.j(jSONObject);
        }
        jSONObject.put("event_ts", System.currentTimeMillis());
    }
}
