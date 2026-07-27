package com.bytedance.sdk.openadsdk.core.tj;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class f {
    int j = 1;
    int xt = 1;

    public JSONObject cw() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ah", this.j);
            jSONObject.put("am", this.xt);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.cw(e.toString());
        }
        return jSONObject;
    }

    public void j(int i) {
        this.j = i;
    }

    public void xt(int i) {
        this.xt = i;
    }

    public boolean j() {
        return this.j == 1;
    }

    public boolean xt() {
        return this.xt == 1;
    }
}
