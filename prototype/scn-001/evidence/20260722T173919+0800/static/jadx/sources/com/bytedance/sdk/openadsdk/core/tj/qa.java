package com.bytedance.sdk.openadsdk.core.tj;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qa {
    private String cw;
    private JSONObject j;
    private String r;
    private boolean up;
    private int xt;

    public qa(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.j = jSONObject;
            this.xt = jSONObject.optInt("dialog_type");
            this.cw = jSONObject.optString("template_url");
            this.r = jSONObject.optString("template_md5");
        }
        com.bytedance.sdk.openadsdk.core.ugeno.m.j jVar = new com.bytedance.sdk.openadsdk.core.ugeno.m.j();
        jVar.xt(up());
        jVar.cw(r());
    }

    public int cw() {
        return this.xt;
    }

    public JSONObject j() {
        return this.j;
    }

    public boolean m() {
        return this.up;
    }

    public String r() {
        return this.cw;
    }

    public String up() {
        return this.r;
    }

    public JSONObject xt() {
        return this.j;
    }

    public void j(boolean z) {
        this.up = z;
    }
}
